---
title: "Street Selection Using Self-Organizing Maps"
permalink: /experience/projects/streetsom/
redirect_from:
  - /node/19/
  - /work/projects/streetsom/
generated: true
source_nodes: [19]
---
<p>
	I chose the paper <a href="http://www.blackwell-synergy.com/doi/abs/10.1111/j.1467-9671.2004.00186.x">Selection of Streets from a Network Using Self-Organizing Maps</a> as the basis of my final project for the GIS grad course (COMP 5204) I took fall 2007. I implemented a simple street selection demo application based on the research described within the paper using Java and some open source libraries.</p>
<p>
	There are two levels of work to be done when determining what roads should be shown at a particular level of detail. This whole process is known as generalization, since we must decide what subset of all the available information will be shown.<br />
	<br />
	The first step of generalization involves examining the model of the road network and using information about street connections, types, and so on to pick out the most important or relevant pieces to show.<br />
	<br />
	Once we have the data that is to be visualized, the second step analyzes the geometric properties of the chosen roads and uses the results to simplify the graphical rendering of the roads. For example, a road with many small bends that can&#39;t be rendered onto the screen as such will be simplified to a straight line instead.<br />
	<br />
	It is in the first step that <a href="http://en.wikipedia.org/wiki/Self-organizing_map">self-organizing maps </a> (or SOMs) can play a role. These maps are actually neural networks that are used to cluster and visualize data. To make a longish story short (and simplified), you create vectors with as many dimensions as you have numerical properties about each item you want to cluster. Using these numbers, the SOM sorts out the data so that items that are most alike end being &quot;close&quot; together. You might, for example, have a SOM that is represented by a two dimensional grid, and the input vectors will be organized into the cells based on their similarities.<br />
	<br />
	In the case of selecting roads from a network, there are some obvious numerical values that can be used to describe each street for use in the SOM, such as length. There are, however, also some less obvious choices that seem to help categorize roads in a more useful way. A good list of attributes for each road is as follows:</p>
<ul>
	<li>
		Number of streets that intersect this one</li>
	<li>
		A measure of closeness between this road and all others around it, using shortest path distances</li>
	<li>
		A measure of betweenness, the proportion of shortest paths between all other roads that pass through this one</li>
	<li>
		Length and width (i.e. number of lanes)</li>
	<li>
		A numerical representation of the class of road (i.e. avenue, street, highway, freeway, etc)</li>
	<li>
		Speed limit</li>
</ul>
<p>
	Using these properties, roads can be clustered into a SOM. We can then pick a group of similar roads very easily. If we are careful about using the numerical properties so that when the value increases, so does the corresponding importance of the road, we can simply pick the SOM cells with the highest average values for the vectors stored within. These roads will be used in the map&#39;s final generalization.</p>
<p>
	The main component of the project&#39;s implementation is the <a href="http://geotools.codehaus.org/">GeoTools open source Java Toolkit</a>. This library is fully featured for the general manipulation of geospatial data and adheres to the <a href="http://www.opengeospatial.org/standards">OpenGIS&reg; Specifications</a>. It is capable of opening several common data formats including ESRI shapefiles, geography markup language, and PostGIS, and has built in rendering capabilities.</p>
<p>
	<a href="http://javasom.sourceforge.net/">JavaSOM</a> is the implementation component of a student&#39;s work. It is a basic self-organizing map library that supports input and output of data via XML files.</p>
<p>
	Looking to the <span class="code">shapeReader</span> package, the main starting point of the implementation is the <span class="code">ShapeFile</span> class. It can load an ESRI shapefile and provide access to the features found within. In the example test run, a <a href="http://geodepot.statcan.ca/Diss2006/DataProducts/RNF2006%5C_e.jsp">shapefile from Statistics Canada</a> was obtained. The file contains a road network for the province of Ontario.</p>
<p>
	The <span class="code">AreaOfInterest</span> class facilitates a new view of a set of features filtered either by geometric bounds or a list of feature identifiers. The example creates an instance of this class in order to work with a smaller set of data (the original file has 473,252 features and the new interest contains just 239). The area of interest can be rendered from this class as well. The screenshot below shows the road network contained in the example&#39;s area of interest.</p>
<p align="center">
	<img alt="Original map" src="/sites/default/files/Test1Map.png" /></p>
<p>
	The <span class="code">shapeReader.graph</span> package contains classes that are used to build a connectivity graph from a set of features and extract information about the graph (namely, degree, closeness, and betweenness). The graph is implemented as a part of the GeoTools graph framework, and as such, the algorithms for computing this information are limited by the capabilities of GeoTools.</p>
<p>
	Finally, the <span class="code">streetClassifier</span> package contains the main driver for the street selection. The main class of note here is the <span class="code">StreetSelector</span> class. It can perform the whole process beginning with an area of interest and a percentage of important roads to select. A new area of interest with only the selected streets is returned. The next screenshot shows a reduced map with the top 80% of roads selected.</p>
<p align="center">
	<img src="/sites/default/files/Test1Map-Reduced.png" /></p>
<p>
	Most of the general shape has been preserved. There are some improvements that can be made to my impementation, particularly the classification of roads, which I had to do somewhat arbitrarily. Somebody with more knowledge could certainly provide a better assignment of numerical values to the various classes.</p>
<p>
	For more information , check out the <a href="http://compscigail.blogspot.com/2008/01/street-selection-and-self-organizing.html">blog post</a> I made about this project, and then have a look at the <a href="/sites/default/files/StreetSelection.pdf">project paper</a>.</p>
