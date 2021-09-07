Vue.component("login-page", {
	
	data(){
		return{
			username: '',
			password: ''
		}
	},
	
	template: ` 

<form @submit.prevent="login" action="#/">

  <div class="container">
    <label for="username"><b>Username</b></label>
    <input type="text" placeholder="Enter Username" name="username" required>

    <label for="psw"><b>Password</b></label>
    <input type="password" placeholder="Enter Password" name="password" required>

    <button class="waves-effect waves-light btn" type="submit">Login</button>
    <label>
      <input type="checkbox" checked="checked" name="remember"> Remember me
    </label>
  </div>

</form>  

`,
	methods: {
		login : function(){
			
		}
	}
});