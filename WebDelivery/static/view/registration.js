Vue.component("registration-page", {
	
	data() {
		return {			
			username: '',
			password: '',
			repeatPassword: '',
			isUsernameAvailable: false,
			responseMessage: ''
		}		
	}
	
	,
	
	template: ` 

<form @submit.prevent="register">
  <div class="container">
    <h1 class="teal-text lighten-2-text">Sign Up</h1>
    <p>Please fill in this form to create an account.</p>
    <hr>

    <label for="username"><b>Username</b></label>
    <input type="text" placeholder="Enter Username" v-model="username" @keyup="checkUsername()" required>
	<span v-bind:class="[isUsernameAvailable ? 'notavailable' : 'available']" >{{responseMessage}}</span>
	

    <label for="psw"><b>Password</b></label>
    <input type="password" placeholder="Enter Password" v-model="password" required>

    <label for="psw-repeat"><b>Repeat Password</b></label>
    <input type="password" placeholder="Repeat Password" v-model="repeatPassword" required>
    <hr>

    <button class="waves-effect waves-light btn">Sign Up
		<i class="material-icons right">check</i>
	</button>
  </div>

  <div class="container signin">
    <p>Already have an account? <a href="#/login">Sign in</a>.</p>
  </div>
</form>

`
, 
	methods : {
		register : function () {
			if (this.username.length < 5){
				alert("Username must be at least 5 characters long!")
			}	
			else if(this.password != this.repeatPassword){
				alert("Passwords do not match!")				
			}
			else if(app.isUsernameAvailable == false){
				 console.log("Po submit: " + this.isUsernameAvailable);
				alert("Username already exists!")	
			}
			else {
				axios
				.post('/register',{username:this.username, password:this.password})
				const data = {
					username: this.username,
					password: this.password,
					repeatPassword: this.repeatPassword
				}
				console.log(data)
				this.$router.push('/login')
			}
		},
		
		checkUsername : function(){
			if(this.username != ''){
				console.log(this.username)
				axios
				.get('/register/checkUsername',{params:{username: this.username}})
				.then(function (response) {
			         app.isUsernameAvailable = response.data;
				 	 console.log("Nakon fje: " + this.isUsernameAvailable);
			          })
		  		.catch(function (error) {
		         console.log(error);
		       			});
 			}else{
       			this.responseMessage = "";
     		}
		} 
	}
});