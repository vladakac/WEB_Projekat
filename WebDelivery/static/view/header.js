
Vue.component("header-view", {
	
	template: ` 

<nav class="teal lighten-2 z-depth-2">
<div class="nav-wrapper">
	<ul id="nav-mobile" class="left hide-on-med-and-down" >
        <li class="active"><a href="#/">Home</a></li>
        <li><a href="#/restaurants">Restaurants</a></li>
        <li><a href="#/contact">Contact</a></li>
		
    </ul>
	<ul id="nav-mobile" class="right hide-on-med-and-down">
		<li><a href="#/login" right>Login</a></li>
		<li><a class="waves-effect waves-light btn" v-on:click="registerForm" >Register</a></li>
	</ul>
</div>
</nav>
 
`
, 
	methods : {
		registerForm : function () {	
			router.push('/registration')
		} 
	}
});