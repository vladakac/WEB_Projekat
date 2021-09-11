Vue.component("orders-managers", {
	
	data() {
		return {

			mode: 'BROWSE',
			orders: [],
			restaurantName: '', 
			search: '',		
			sortingField:''	,
			loggedManager: null,
			restaurants: []		
		}
	},
	
	template: ` 

<div>

<!-- PRIKAZ -->

<table class= "centered">
  <tr>
	<th>Restoran</th>
    <th>Artikli</th>
    <th>Price</th>
    <th>Datum</th>
    <th>Status</th>
  </tr>

  <tr v-for="o in orders">	
	<td>{{restaurantName}}</td>
	<td>{{o.articles}}</td>
	<td>{{o.priceOverall}}</td>
    <td>{{o.orderTime}}</td>	
	<td>{{o.status}}</td>
  </tr>
</table>
</div>

</div>

</div>		  

`,

	mounted: function() {
		
		axios
			.get('/findUser', {params:{username: localStorage.getItem('username'), role: localStorage.getItem('role')}})
			.then(response => {
				this.loggedManager = response.data;			
				console.log(this.loggedManager)
		});
		
		axios
			.get('/findOrdersOfUser', {params:{username: localStorage.getItem('username'), role: localStorage.getItem('role')}})
			.then(response => {
				this.orders = response.data;			
				console.log(this.loggedManager)
		});
			
		axios
          .get('rest/restaurants')
          .then(response => {
        	  this.restaurants = response.data;
			  //this.flagDeleted = response.data.flagDeleted;
	
          });
			
		
	},
	
	methods:{
		
		findRestaurantName: function(){
					
			axios
			.get('/ordersCustomers/getRestaurant', {}, {params:{restaurantId: this.orders.restaurantId}})
			.then(response => {
				this.restaurantName = response.data.name;	
			});
		}
	}
	
});