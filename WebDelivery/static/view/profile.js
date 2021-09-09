Vue.component("profile-view", {
	
	data(){
		return{
			username: this.$route.params.username,
			password: '',
			firstName: '',
			lastName: '',
			dateOfBirth: null,
			gender: '',
			user: null
		}
	},
	
	template: 
	`
	<div class="container">
		<div class="row">		
		<div class="col s4">
			
				<h4 class="left-align"> {{firstName}} {{lastName}} </h4>
				<div>
				<img class="responsive-img circle center-align" width="200" src="images/iodum.png">
				</div>
				<div>
		         	<input placeholder="First Name" type="text" class="validate">
					<input placeholder="Last Name" type="text" class="validate">
				</div>
				<div>
		      <form action="#">
			<p> Gender: </p>
		   
		    <p>
		      <label>
		        <input name="group1" type="radio" checked />
		        <span>Male</span>
		      </label>
		    </p>
		    <p>
		      <label>
		        <input name="group1" type="radio" />
		        <span>Female</span>
		      </label>
		    </p>
		    <p>
		      <label>
		        <input class="with-gap" name="group1" type="radio"  />
		        <span>Other</span>
		      </label>
		    </p>
		  </form>

		</div>
		
		</div>
		
	</div>	
	</div>
	`
	,
	
	mounted: function() { 
			
		axios
		.get('/findUser', {params:{username: this.username, role: localStorage.getItem('role')}})
		.then(response => {
			this.firstName = response.data.firstName;
			this.lastName = response.data.lastName;
			console.log("log: " + this.firstName + " " + this.lastName)
	
		})
	}
	



});