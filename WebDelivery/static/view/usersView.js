Vue.component("users-view", {


	data() {
		return {

			mode: 'BROWSE',
			customers: [],
			deliverers: [],
			managers: [],
			admins: [],
			selectedCustomer: {},
			selectedDeliverer: {},
			selectedManager: {},
			selectedAdmin: {},

			search: '',		
			sortingField:''				
		}

	},

	template: ` 
<div class = "container">
 <ul id="tabs-swipe-demo" class="tabs">
    <li class="tab col s3"><a href="#test-swipe-1">Customers</a></li>
    <li class="tab col s3"><a href="#test-swipe-2">Managers</a></li>
    <li class="tab col s3"><a href="#test-swipe-3">Deliverers</a></li>  
  </ul>

<!-- PRETRAGA -->
<div class="input-field col s6 s12 red-text">
     <i class="red-text material-icons prefix">search</i>
     <input type="text" placeholder="Search..." v-model="search" class="autocomplete" />
</div>  

<!-- KUPCI -->

<div id="test-swipe-1" class="col s12">
	 
<!-- PRIKAZ -->

<table class= "centered">
  <tr>
	<th>Username</th>
    <th>First Name</th>
    <th>Last Name</th>
    <th>Gender</th>
	<th>Customer Type </th>
	<th>Number of points</th>	
  </tr>

  <tr v-for="c in filteredCustomers">	
	<td>{{c.username}}</td>
	<td>{{c.firstName}}</td>
    <td>{{c.lastName}}</td>
    <td>{{c.gender}}</td>
	<td>{{c.customerType}}</td>
	<td>{{c.collectedPoints}}</td>		
  </tr>
</table>
</div>
 
<!-- DOSTAVLJACI -->
<!-- PRIKAZ DOSTAVLJACA -->
		
<div id="test-swipe-2" class="col s12 ">

<!-- PRIKAZ -->

<table class= "centered">
  <tr>
	<th>Username</th>
    <th>First Name</th>
    <th>Last Name</th>
    <th>Gender</th>
  </tr>

  <tr v-for="m in filteredManagers">	
	<td>{{m.username}}</td>
	<td>{{m.firstName}}</td>
    <td>{{m.lastName}}</td>	
	<td>{{m.gender}}</td>
  </tr>
</table>
</div>

</div>
  
<div id="test-swipe-3" class="col s12 ">

<!-- PRIKAZ -->

<table class= "centered">
  <tr>
	<th>Username</th>
    <th>First Name</th>
    <th>Last Name</th>
    <th>Gender</th>
  </tr>

  <tr v-for="d in filteredDeliverers">	
	<td>{{d.username}}</td>
	<td>{{d.firstName}}</td>
    <td>{{d.lastName}}</td>	
	<td>{{d.gender}}</td>
  </tr>
</table>
</div>


</div>


`,
	mounted: function() {

		
			axios
			.get('/viewUsers/getcustomers')
			.then(response => {
				this.customers = response.data;

				
			});	
			
			axios
			.get('/viewUsers/getdeliverers')
			.then(response => {
				this.deliverers = response.data;
				console.log(this.deliverers)

				
			});	
			
			axios
			.get('/viewUsers/getmanagers')
			.then(response => {
				this.managers = response.data;

				
			});	
			
	},

	methods: {
		
	
					
	},
	
	computed: {
		
		filteredCustomers: function(){
			
			return this.customers.filter((c) => {
				return c.firstName.toLowerCase().match(this.search.toLowerCase()) ||
				c.lastName.toLowerCase().match(this.search.toLowerCase()) ||
				c.username.toLowerCase().match(this.search.toLowerCase()) 
			})
		},
		
		filteredManagers: function(){
			
			return this.managers.filter((m) => {
				return m.firstName.toLowerCase().match(this.search.toLowerCase()) ||
				m.lastName.toLowerCase().match(this.search.toLowerCase()) ||
				m.username.toLowerCase().match(this.search.toLowerCase()) 
			})
		},
		
		filteredDeliverers: function(){
			
			return this.deliverers.filter((d) => {
				return d.firstName.toLowerCase().match(this.search.toLowerCase()) ||
				d.lastName.toLowerCase().match(this.search.toLowerCase()) ||
				d.username.toLowerCase().match(this.search.toLowerCase())  
			})
		}
	}
		
	
});