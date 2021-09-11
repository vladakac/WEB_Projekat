Vue.component("header-view", {
	
	data(){
		return{
			username: '',
			role: '',
			userIsLoggedIn: false
		}
	},
	
	template: ` 

<nav class="teal lighten-2 z-depth-2">
<div class="nav-wrapper">
	<ul id="nav-mobile" class="left hide-on-med-and-down" >
        <li class="active"><a href="#/">Home</a></li>
        <li><a href="#/restaurants">Restaurants</a></li>
		<li v-if="userIsLoggedIn == true && role == 'admin' "><a href="#/registration">Add User</a></li>
		<li v-if="userIsLoggedIn == true && role == 'admin' "><a href="#/viewUsers">View Users</a></li>
		<!-- <li v-if="userIsLoggedIn == true && role == 'customer' "><a href="#/cart">Cart</a></li> -->
		<li v-if="userIsLoggedIn == true && role == 'customer' "><a href="#/ordersCustomers">Orders</a></li>

		
    </ul>
	<ul id="nav-mobile" class="right hide-on-med-and-down">
		<li v-if="userIsLoggedIn != true"> <a href="#/login" right>Login</a></li>		
		<li v-if="userIsLoggedIn != true"> <a class="waves-effect waves-light btn" v-on:click="registerForm" >Register</a></li>	
		<li v-if="userIsLoggedIn == true"> <a v-on:click="showProfile(username)" right>Profile</a></li>	
		<li v-if="userIsLoggedIn == true"> <a v-on:click="logout" right>Log Out</a></li>
	</ul>
</div>
</nav>
 
`
, 
	
	mounted: function() {
		this.username = window.localStorage.getItem('username');
		this.role = window.localStorage.getItem('role');
		console.log('Role: ' + this.role);
		console.log('Username: ' + this.username);
		if (this.role != null){
			this.userIsLoggedIn = true;
		} else {
			this.userIsLoggedIn = false;
		}
		
	},
	
	methods : {
		registerForm : function () {	
			router.push('/registration')
		},
		
		logout : function(event){
			event.preventDefault();
			this.userIsLoggedIn = false;
			localStorage.removeItem("username");
			localStorage.removeItem("role");
			router.replace({ path: '/' });
			window.location.reload();	
		},
		
		showProfile : function (username) {	
			router.replace({ path: "/profile/" + username  });
		} 
	}
});