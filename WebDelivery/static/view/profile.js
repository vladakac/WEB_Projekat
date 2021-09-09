Vue.component("profile-view", {
	
	data(){
		return{
			userId: 0,
			username: this.$route.params.username,
			password: '',
			firstName: '',
			lastName: '',
			dateOfBirth: null,
			gender: '',
			user: null,
			isNotEditing: true,
			role: ""
		}
	},
	
	template: 
	`
	<div class="container">
		<div class="row">		
		<div class="col s4">
			
				<h4 class="left-align roleText"> {{role}} </h4>
				<div>
				<img class="responsive-img circle" width="200" src="images/iodum.png">
				</div>
				<div>
		         	<input placeholder="First Name" type="text" v-model="firstName" class="validate" :disabled = this.isNotEditing>
					<input placeholder="Last Name" type="text" v-model="lastName"" class="validate"  :disabled = this.isNotEditing>
				</div>
				<div>
		      
			<p> Gender: </p>
			<tr>
		   	<td>
				<input type="radio" id="male" name="gender" v-bind:checked="gender=='Male'" style="width:70px;">
				<span for="male" style="width:70px;">Male</span>
				</td>
				<td>
				<input type="radio" id="female" name="gender" v-bind:checked="gender=='Female'"   style="width:70px;">
				<span for="female"  style="width:80px;">Female</span>
				</td>
				<td>
				<input type="radio" id="other" name="gender" v-bind:checked="gender=='Other'"  style="width:70px;">
				<span for="other"  style="width:70px;">Other</span>
				</td>
			</tr>

			<div> 
			<button class="waves-effect waves-light btn" v-if="isNotEditing == true" v-on:click="editProfile" >Edit Profile</button>
			<button class="waves-effect waves-light btn" v-if="isNotEditing == false" v-on:click="saveChanges">Save Changes</button>
			<button class="waves-effect waves-light btn" v-if="isNotEditing == false" v-on:click="cancel" >Cancel</button>			
			</div>
					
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
			this.userId = response.data.userId;
			this.role = response.data.role;
			this.gender = response.data.gender;
			console.log("log: " + this.firstName + " " + this.lastName + " " + this.userId + " " + this.gender)
	
		})
	},
	
	methods: {
		
		editProfile: function(){
			this.isNotEditing = false;
			console.log(this.isNotEditing);
		},
		
		cancel: function(){
			this.isNotEditing = true;
		},
		
		saveChanges: function(){
			this.isNotEditing = false;
			console.log("Before editing: " + this.firstName + " " + this.lastName + " " + this.role)
			axios
			.post("/profile/update", {firstName:this.firstName, lastName:this.lastName, userId:this.userId}, {params: {role:this.role}})
			
			this.$router.push('/profile/' + this.username)
			window.location.reload();	
		}
	}
	



});