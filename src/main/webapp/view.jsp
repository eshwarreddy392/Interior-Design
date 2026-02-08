<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" import="com.eshwar.registration.RegisterModel"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Details</title>

<meta name="viewport" content="width=device-width, initial-scale=1">

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
<script
	src="https://cdn.jsdelivr.net/npm/jquery@3.7.1/dist/jquery.slim.min.js"></script>
<script
	src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>

<style>
body {
	font-family: Arial, sans-serif;
	margin: 0;
	padding: 0;
}

.welcome {
	background-color: #f5f5f5;
	text-align: center;
	margin: 20px 0;
}

.welcome-title {
	color: red;
	padding: 15px;
	background-color: #333;
}

.navbar {
	display: flex;
	justify-content: space-between;
	background-color: pink;
	padding: 15px;
}


.wal {
	width: 100%;
	height: auto;
	padding: 15px;
	border: 5px solid black;
}

.wal:hover {
	padding: 20px;
	border: 5px solid red;
	border-radius: 50%;
}

.col-sm-4 img {
	width: 100%;
	height: auto;
	background-color: blue;
	
}
.logo{
 width:100px;
 height:auto;
 }
 .links{
 width:80%;
 }
 .links a{
 margin-right:30px;
 background-color: orange;
	text-decoration: none;
	font-weight: bold;
	color: #333;
	border: 5px solid red;
	padding: 10px 15px;
 }
 
 .links a:hover {
	color: red;
	background-color: blue;
	border-radius: 50%;
}
 
</style>
</head>

<body>

	<%
    RegisterModel user = (RegisterModel) request.getAttribute("user");
%>

	<div class="welcome">
		<%
    if (user == null) {
%>
		<h1 class="welcome-title">Welcome to Sai Venith Reddy Interior
			Designers, Hyderabad</h1>
		<%
    } else {
%>
		<h1 class="welcome-title">
			<%= user.getFirstname() %>, Welcome to Sai Venith Reddy Interior
			Designers, Hyderabad
		</h1>
		<%
    }
%>
	</div>

	<div class="navbar">
<a href="./index.html"><img  class="logo" src="./images/logo.jpeg" alt="Interior Design Image"></a>
		<div class="links">
		<a href="./view.jsp">HOME</a>
		 <a href="./index.html">DESIGN</a> 
		 <a href="./home.html">ABOUT</a>
		</div>
	</div>
	<div>
		<img class="wal" src="./images/tv2.jpg" alt="Interior Design Image">
	</div>

		<h1>START WITH AN INTERIOR DESIGN THEME</h1>

		<pre>
Choosing the right interior design theme can transform your living space and reflect your personality and lifestyle.
</pre>

		<pre>
Modern minimalist designs focus on clean lines, neutral tones, and clutter-free spaces, while bohemian styles embrace vibrant colors and creativity.
</pre>

		<pre>
Scandinavian interiors offer calmness with white palettes and natural wood, while traditional Indian interiors bring richness and cultural depth.
</pre>
	


		<!-- <div class="container mt-4">
			<div class="row">
				<div class="col-sm-4">
					<h3>tv room</h3>
					<p>Lorem ipsum dolor sit amet...</p>
					<img src="./images/tv2.jpg" alt="Interior Design Image">
				</div>
				<div class="col-sm-4">
					<h3>Hall</h3>
					<p>Lorem ipsum dolor sit amet...</p>
					<img src="./images/tv2.jpg" alt="Interior Design Image">
				</div>
				<div class="col-sm-4">
					<h3>Kitchen</h3>
					<p>Lorem ipsum dolor sit amet...</p>
					<img src="./images/tv2.jpg" alt="Interior Design Image">
				</div>
			</div>
		</div> -->
     
		<footer>
		
		
		<div class="container-fluid crds">
        <div class="row mt-4">

        <div class="col-sm-2 text-center1">
            <h5>wardrobe </h5>
            <a href="./wardrode.html"> <img src="./images/unit 7.jpg" class="img-fluid section-img" alt="TV Room"></a>
        </div>

        <div class="col-sm-2 text-center1">
            <h5>wallpaper</h5>
            <a href="./warpaper.html"> <img src="./images/unit.jpg" class="img-fluid section-img" alt="TV Room"></a>
        </div>

        <div class="col-sm-2 text-center1">
            <h5>modular kitchen </h5>
            <a href="./modular kitchen.html"> <img src="./images/modular kitchen 8.jpg" class="img-fluid section-img" alt="TV Room"></a>
        </div>
         <div class="col-sm-2 text-center1">
            <h5>key horld</h5>
            <a href="./key.html"> <img src="./images/key.jpg" class="img-fluid section-img" alt="TV Room"></a>
        </div>
         <div class="col-sm-2 text-center1">
            <h5>foyer desidn</h5>
            <a href="./foyer design.html"> <img src="./images/foyer desigs.jpg" class="img-fluid section-img" alt="TV Room"></a>
        </div> <div class="col-sm-2 text-center1">
            <h5>Bedroom</h5>
            <a href="./bedroom.html"> <img src="./images/badroom 4.jpg" class="img-fluid section-img" alt="TV Room"></a>
        </div>
        <!--  <div class="col-sm-4 text-center1">
            <h3>pooja :-3</h3>
            <a href="./index.html"> <img src="./images/pooja unit.jpg" class="img-fluid section-img" alt="TV Room"></a>
        </div> -->

    </div>

</div>
		</footer>
	
	


</body>
</html>
