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

			filterText: "",
			flag: true,
			sortingField: "",
			sorted: false,
			
			customersSorted: []
	
						
		}

	},

	template: ` 
<div class = "container">
 <ul id="tabs-swipe-demo" class="tabs">
    <li class="tab col s3"><a href="#test-swipe-1">Customers</a></li>
    <li class="tab col s3"><a class="active" href="#test-swipe-2">Deliverers</a></li>
    <li class="tab col s3"><a href="#test-swipe-3">Managers</a></li>
  
  </ul>
<!-- KUPCI -->
<!-- PRETRAGA -->
<div id="test-swipe-1" class="col s12">
	 <div class="input-field col s6 s12 red-text">
          <i class="red-text material-icons prefix">search</i>
          <input type="text" placeholder="Search..." v-model="filterText" class="autocomplete" />
     </div>  
<div>
</br>
<!-- SORTIRANJE -->

<div>
	
	<p><h6> Sort by: </h6></p>
	<label>
        <input name="group1" type="radio" v-model="sortingField" value="firstName" checked />
        <span>First Name</span>
      </label>
	<label>
        <input name="group1" type="radio" v-model="sortingField" value="lastName" />
        <span>Last Name</span>
      </label>
	<label>
        <input name="group1" type="radio" v-model="sortingField" value="collectedPoints"  />
        <span>Collected Points</span>
      </label>
	
	</div>

<!-- indikator 0 -> sortuje stringove, indikator 1 -> sortuje brojeve -->
 <button class="waves-effect waves-light btn" v-on:click="sortList(0, customers)">Sort</button>

</br>
</br>
<div id="customersDiv">
<!-- PRIKAZ -->

<table class= "centered">
  <tr>
    <th>First Name</th>
    <th>Last Name</th>
    <th>Gender</th>
	<th>Cart ID</th>
	<th>Orders</th>
	<th>Customer Type </th>
	<th>Number of points</th>	
  </tr>

  <tr v-for="c in customers">	
	<td>{{c.firstName}}</td>
    <td>{{c.lastName}}</td>
    <td>{{c.gender}}</td>
	<td>{{c.cartOfCustomerId}}</td>
	<td>view orders</td>
	<td>{{c.customerType}}</td>
	<td>{{c.collectedPoints}}</td>		
  </tr>
</table>
</div>
  
<!-- DOSTAVLJACI -->
<!-- PRIKAZ DOSTAVLJACA -->
		
  <div id="test-swipe-2" class="col s12 ">Test 2</div>
  <div id="test-swipe-3" class="col s12 ">Test 3</div>

</div>
</div>
</div>

`,
	mounted: function() {

		
			axios
			.get('/viewUsers/getcustomers')
			.then(response => {
				this.customers = response.data;
				this.sortList('firstName', 0, this.customers);
				
			});	
			
			axios
			.get('/viewUsers/getdeliverers')
			.then(response => {
				this.deliverers = response.data;
				this.sortList('firstName', 0, this.deliverers);
				
			});	
			
			axios
			.get('/viewUsers/getmanagers')
			.then(response => {
				this.managers = response.data;
				this.sortList('firstName', 0, this.managers);
				
			});	
			
	},

	methods: {
		sortby: (field, reverse, primer) => {

			
			const key = primer ?
				function(x) {
					return primer(x[field])
				} :
				function(x) {
					return x[field]
				};

			reverse = !reverse ? 1 : -1;

			return function(a, b) {
				return a = key(a), b = key(b), reverse * ((a > b) - (b > a));
			}
		},
		
		sortList: function(field, indicator, list){
			if(indicator == 0){
				console.log(this.sorted)
				const sortby = this.sortby('firstName', !this.flag, (a) =>  a.toUpperCase() );		
				list.sort(sortby);
				
				
			} else {
				const sortby = this.sortby(field, !this.flag, this.parseInt);	
				list.sort(sortby);
				window.location.reload();			
			}
			
					
		}
		
	}
	/*,

	computed: {
		sortedData: function() {
			return this.customers.sort(function(a, b) {
				return a.firstName > b.firstName;
			})
 		 }
	}
	*/

});