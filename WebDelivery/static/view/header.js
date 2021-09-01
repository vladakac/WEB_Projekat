
Vue.component("header-view", {
	
	template: ` 


<div class="topnav">
  <a class="active" href="#/">Home</a>
  <a href="#/restaurants">Restaurants</a>
  <a href="#/contact">Contact</a>
  <div class="topnav-right">
    <a href="#/login">Login</a>
    <button v-on:click="registerForm" >Register</button>
  </div>
</div>
 
`
, 
	methods : {
		registerForm : function () {	
			router.push('/registration')
		} 
	}
});