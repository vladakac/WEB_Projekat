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
    <input type="text" placeholder="Enter Username" v-model="username" required>

    <label for="psw"><b>Password</b></label>
    <input type="password" placeholder="Enter Password" v-model="password" required>

    <button class="waves-effect waves-light btn" type="submit">Login</button>
    <label>
      <input type="checkbox" checked="checked" name="remember"> Remember me
    </label>
  </div>

</form>  

`,
	methods: {
		login : function(){
			
			axios
              .post('/login',{},{params:{username:this.username,password:this.password}}
              )
              .then(function(response){
                
                if(JSON.parse(JSON.stringify(response.data))[0]===" "){
                    alert("Wrong username and/or password!");
			                    
                }
				else{
                    
					localStorage.setItem('username', JSON.parse(JSON.stringify(response.data))[0]);
                    localStorage.setItem('role', JSON.parse(JSON.stringify(response.data))[1]);
					router.replace({ path: '/' });					
                }                
              });
			
		}
	}
});