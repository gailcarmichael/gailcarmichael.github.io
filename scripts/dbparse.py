import gzip, re, sys, json, collections
sql=gzip.open("/Users/gacarmic/src/portfolio-site/backup/db/drupal.sql.gz","rt",encoding="utf-8",errors="replace").read()
def rows(table):
    out=[]
    for m in re.finditer(r"INSERT INTO `%s` VALUES (.*?);\n"%table, sql, re.S):
        s=m.group(1); i=0; n=len(s)
        while i<n:
            if s[i]=='(':
                i+=1; row=[]; 
                while True:
                    if s[i]=="'":
                        i+=1; buf=[]
                        while True:
                            c=s[i]
                            if c=='\\': buf.append({'n':'\n','r':'\r','t':'\t','0':'\0'}.get(s[i+1],s[i+1])); i+=2
                            elif c=="'" and s[i+1]=="'": buf.append("'"); i+=2
                            elif c=="'": i+=1; break
                            else: buf.append(c); i+=1
                        row.append(''.join(buf))
                    else:
                        j=i
                        while s[j] not in ',)': j+=1
                        v=s[i:j]; row.append(None if v=='NULL' else v); i=j
                    if s[i]==',': i+=1; continue
                    if s[i]==')': i+=1; break
                out.append(row)
            else: i+=1
    return out
def cols(table):
    m=re.search(r"CREATE TABLE `%s` \((.*?)\n\) ENGINE"%table, sql, re.S)
    return [re.match(r"\s*`(\w+)`",l).group(1) for l in m.group(1).split("\n") if re.match(r"\s*`\w+`",l)]
def tbl(t): c=cols(t); return [dict(zip(c,r)) for r in rows(t)]
if __name__=="__main__":
    nodes=tbl("node")
    print("NODES:",len(nodes), collections.Counter((n['type'],n['status']) for n in nodes))
    print("\nALIASES:"); al=tbl("url_alias")
    for a in sorted(al,key=lambda a:a['alias']): print(" ",a['source'],"->",a['alias'])
    print("\nNODE TITLES:")
    for n in sorted(nodes,key=lambda n:int(n['nid'])): print(" ",n['nid'],n['type'],"pub" if n['status']=="1" else "UNPUB",n['title'][:70])
    print("\nENABLED CONTRIB MODULES/THEMES:")
    for s in tbl("system"):
        if s['status']=="1" and "sites/all" in s['filename'] or (s['status']=="1" and s['type']=='theme'): print(" ",s['type'],s['name'])
    print("\nDEFAULT THEME:",[v for v in tbl("variable") if v['name']=='theme_default'])
    print("\nUSERS:",len(tbl("users")),"COMMENTS:",len(tbl("comment")))
    print("\nFIELD TABLES:",[ (t,len(rows(t))) for t in re.findall(r"CREATE TABLE `(field_data_\w+)`",sql)])
