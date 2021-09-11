Vue.component("orders-customers", {
	
	data() {
		return {

			mode: 'BROWSE',
			orders: [],
			restaurantName: '', 
			selectedCustomer: {},
			search: '',		
			sortingField:''				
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
			.get('/ordersCustomers/getOrders')
			.then(response => {
				this.orders = response.data;
				console.log(this.orders)			
			});	
			
					
			axios
			.get('/ordersCustomers/getRestaurant', {}, {params:{restaurantId: this.orders.restaurantId}})
			.then(response => {
				this.restaurantName = response.data.name;	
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