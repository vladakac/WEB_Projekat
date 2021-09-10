Vue.component("registration-page", {
	
	data() {
		return {			
			username: '',
			password: '',
			firstName: '',
			lastName: '',
			gender: '',
			repeatPassword: '',
			isUsernameAvailable: false,
			responseMessage: '',
			role: '',
			roleReg: '',
			isAdmin: this.checkIsAdmin()
		}		
	}
	
	,
	
	template: ` 

<form @submit.prevent="register">
  <div class="container">

    <h1 class="teal-text lighten-2-text" v-if="isAdmin == false">Sign Up</h1>
	<h1 class="teal-text lighten-2-text" v-else>Add User</h1>

	
    <p>Please fill in this form to create an account.</p>
    <hr>

	<div v-if="isAdmin == true">
	<h6 /> Role: <br /> <br />
	<label>
        <input name="group2" type="radio" v-model="roleReg" value="manager" checked />
        <span>Manager</span>
      </label>
	<label>
        <input name="group2" type="radio" v-model="roleReg" value="deliverer" />
        <span>Deliverer</span>
      </label>
	
	</div>
	<br /> 
    <label for="username"><b>Username</b></label>
    <input type="text" placeholder="Enter Username" v-model="username" @keyup="checkUsername()" required>
	
    <label for="psw"><b>Password</b></label>
    <input type="password" placeholder="Enter Password" v-model="password" required>

    <label for="psw-repeat"><b>Repeat Password</b></label>
    <input type="password" placeholder="Repeat Password" v-model="repeatPassword" required>

	<label for="firstName"><b>First Name</b></label>
    <input type="text" placeholder="Enter First Name" v-model="firstName"" required >

	<label for="lastName"><b>Last Name</b></label>
    <input type="text" placeholder="Enter Last Name" v-model="lastName"" required >
    <hr>

	<div>
	
	<p><h6> Gender: </h6></p>
	<label>
        <input name="group1" type="radio" v-model="gender" value="Male" checked />
        <span>Male</span>
      </label>
	<label>
        <input name="group1" type="radio" v-model="gender" value="Female" />
        <span>Female</span>
      </label>
	<label>
        <input name="group1" type="radio" v-model="gender" value="Other"  />
        <span>Other</span>
      </label>
	
	</div>
	<br />
    <button class="waves-effect waves-light btn" v-if="isAdmin == false"> Sign Up
		<i class="material-icons right">check</i>
	</button>
	<button class="waves-effect waves-light btn" v-else>Add User
		<i class="material-icons right">plus</i>
	</button>
  </div>
	<br />
  <div class="container signin" v-if="isAdmin == false">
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
				
				if(this.isAdmin == false){
					
					this.registerCustomer();
				}
				else {
					this.registerOther();
				}
			}
		},
		
		registerCustomer : function(){
			axios
				.post('/register',{username:this.username, password:this.password, firstName:this.firstName, lastName:this.lastName, gender:this.gender, role:"customer"})
				const data = {
					username: this.username,
					password: this.password,
					repeatPassword: this.repeatPassword,
					firstName: this.firstName,
					lastName: this.lastName
				}
				console.log(data)
				this.$router.push('/login')
		},
		
		registerOther : function(){
			
			axios
				.post('/register',{username:this.username, password:this.password, firstName:this.firstName, lastName:this.lastName, gender:this.gender, role: this.roleReg})
				this.$router.push('/')
		},
		
		checkUsername : function(){
			if(this.username != ''){
				console.log(this.username)
				axios
				.get('/register/checkUsername',{params:{username: this.username, roleReg: "customer"}})
				.then(function (response) {
			         app.isUsernameAvailable = response.data;
			          })
		  		.catch(function (error) {
		         console.log(error);
		       			});
 			}else{
       			this.responseMessage = "";
     		}
		},
		
		checkIsAdmin : function(){
			
			this.role = localStorage.getItem("role");
			console.log("REGISTRACIJA ROLE: " + this.role)
			if (this.role == 'admin'){
				return true;
			}
			else {
				return false;
			}
			
		} 
	}
});