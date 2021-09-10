Vue.component("profile-view", {
	
	data(){
		return{
			userId: 0,
			username: this.$route.params.username,
			password: '',
			passwordRepeat: '',
			passwordOriginal: '',
			firstName: '',
			lastName: '',
			dateOfBirth: null,
			gender: '',
			user: null,
			isNotEditing: true,
			role: "",
			path: "images/" + this.$route.params.username + ".jpg"
		}
	},
	
	template: 
	`
	<div class="container">
		<div class="row">		
		<div class="col s4">
			
				<h4 class="left-align roleText"> {{role}} </h4>
				<div>
				<img class="responsive-img circle" width="200" :src="path">
				</div>
				<div>
		         	<input placeholder="First Name" type="text" v-model="firstName" class="validate" :disabled = this.isNotEditing>
					<input placeholder="Last Name" type="text" v-model="lastName"" class="validate"  :disabled = this.isNotEditing>
					
					<div v-if="isNotEditing == false">
					
					<input placeholder="Enter New Password" type="password" v-model="password" class="validate" >
					<input placeholder="Repeat New Password" type="password" v-model="passwordRepeat" class="validate" >
					
					</div>
				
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
		console.log('FIND USER BY ROLE:' + localStorage.getItem("role"))	
		axios
		.get('/findUser', {params:{username: this.$route.params.username, role: localStorage.getItem('role')}})
		.then(response => {
			this.firstName = response.data.firstName;
			this.lastName = response.data.lastName;
			this.userId = response.data.userId;
			this.role = response.data.role;
			this.gender = response.data.gender;
			this.passwordOriginal = response.data.password;
			
			console.log("log: " + this.firstName + " " + this.lastName + " " + this.userId + " " + this.gender + " " + this.passwordOriginal)
	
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
			
			if(this.password == ''){
				this.password = this.passwordOriginal
				this.saveChangesComplete()
			} else {
				
				if (this.password.length < 5){
					alert("Password must be at least 5 characters long!")
					this.password=''
					this.passwordRepeat=''
					return
				}
				if (this.password == this.passwordRepeat){
					this.saveChangesComplete()
				}else{
					alert("Passwords do not match!")
					this.password=''
					this.passwordRepeat=''
				}
			}
		},
		
		saveChangesComplete: function(){
			
			this.isNotEditing = false;
			console.log("Before editing: " + this.firstName + " " + this.lastName + " " + this.role)
			
			axios
			.post("/profile/update", {firstName:this.firstName, lastName:this.lastName, userId:this.userId, password:this.password}, {params: {role:this.role}})
			
			this.$router.push('/profile/' + this.username)
			window.location.reload();	
		}
	}
	



});