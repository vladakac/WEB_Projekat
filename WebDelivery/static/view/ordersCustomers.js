Vue.component("orders-customers", {
	
	data() {
		return {

			mode: 'BROWSE',
			orders: [],
			restaurantName: '', 
			selectedCustomer: {},
			search: '',		
			sortingField:'',	
			
			selectedOrderId: '',
			selectedOrderRestaurant: '',
			selectedOrderArticles: [],
			selectedOrderPrice: '',
			selectedOrderTime: '',
			selectedOrderStatus: '',	
			isHidden: true,
			grade: '',
			commentToSend: '',	
			custId: '',
			restId: '',
		}
	},
	
	template: ` 

<div class="container">

<!-- PRIKAZ -->

<table class= "centered">
  <tr>
	<th>Restaurant</th>
    <th>Articles</th>
    <th>Price</th>
    <th>Date</th>
    <th>Status</th>
  </tr>

  <tr v-for="o in orders">	
	<td>{{o.restaurant.name}}</td>
	<td v-for>{{o.articles}}</td>
	<td>{{o.priceOverall}}</td>
    <td>{{o.orderTime}}</td>	
	<td>{{o.status}}</td>
	<td v-if="o.status=='DELIVERED'"><button class="waves-effect waves-light btn" @click="checkOrder(o.orderId, o.restaurant.name, o.articles, o.priceOverAll, o.orderTime, o.status, o.restaurant.restaurantId, o.customerId)">Rate order</td>
  </tr>
</table>
	
	<div v-if="!isHidden">
	<br><br><br><br>
		<table>
		<tr>	
			<td>{{selectedOrderId}}</td>
			<td>{{selectedOrderArticles}}</td>
			<td>{{selectedOrderPrice}}</td>
		    <td>{{selectedOrderTime}}</td>	
			<td>{{selectedOrderStatus}}</td>
  		</tr>
		</table>
		<br><br>
		<h6>Ostavite komentar:</h6>
		<textarea v-if="!isHidden" id="w3review" name="w3review" v-model="commentToSend" rows="4" cols="50"></textarea>
		<br><br>
		<label style="font-size:15px; color:black;">Izaberite ocenu: </label>&#8195
		<input type="radio" id="one" value="1" v-model="grade">
		<label for="one" style="font-size:20px; color:black; cursor:pointer;">1</label>&#8195
		<input type="radio" id="two" value="2" v-model="grade">
		<label for="two" style="font-size:20px; color:black; cursor:pointer;">2</label>&#8195
		<input type="radio" id="three" value="3" v-model="grade">
		<label for="three" style="font-size:20px; color:black; cursor:pointer;">3</label>&#8195
		<input type="radio" id="four" value="4" v-model="grade">
		<label for="four" style="font-size:20px; color:black; cursor:pointer;">4</label>&#8195
		<input type="radio" id="five" value="5" v-model="grade">
		<label for="five" style="font-size:20px; color:black; cursor:pointer;">5</label>
		<br><br>
		<span>Komentar: {{commentToSend}}</span><br>
		<span>Ocena: {{ grade }}</span><br>
		<br><br>
		<button class="waves-effect waves-light btn" v-on:click="PostComment">Posaljite komentar</button>
		
	</div>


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
			
	},
	
	methods:{
		
		
		
		checkOrder : function (id, restaurantName, articles, price, time, status, restaurantId, customerId){
			this.isHidden = !this.isHidden;
			this.selectedOrderId = id;
			this.selectedOrderRestaurant = restaurantName;
			this.selectedOrderArticles = articles;
			this.selectedOrderPrice = price;
			this.selectedOrderTime = time;
			this.selectedOrderStatus = status;
			this.restId = restaurantId;
			this.custId = customerId;
			
		},
		
		PostComment : function(){
			
			let commentToPost = {
				comment: this.commentToSend,
				grade: this.grade,
				customerId: this.custId,
				restaurantId: this.restId
			}
			
			axios
			.post('/rest/comments/add', JSON.stringify(commentToPost)),
			alert("Komentar poslat na odobravanje.");
			
		},
		
		findRestaurantName: function(){
					
			axios
			.get('/ordersCustomers/getRestaurant', {}, {params:{restaurantId: this.orders.restaurantId}})
			.then(response => {
				this.restaurantName = response.data.name;	
			});
		}
	}
	
});