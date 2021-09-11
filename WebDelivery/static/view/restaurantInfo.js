Vue.component("restaurant-info", {
	data () {
		    return {
		      value: "Izmeni",
			  restaurant: null,
			  name: '',
			  type: '',
			  address: '',
			  grade: '',
			  logo: "",
			  manager: null,
			  status: '',
			  comments: {},
			  articles: {},
			  
			  role: '',
			  customer: {},
			  articlesInCart: [],
	          flagAdd: false,
 			  singleArticle: {
			    article: '',
			    amount: 0,
				price: 0.0
			},
			  articlesInCart: [],
			  sumPrice: 0.0,
			  discount: 0.0,
			  discountedPrice: 0.0
			  
		    }
	},
	template: ` 



<div class="mapouter ">

	<div class='row'>

	<div>

	<h1 class= "center-align">{{this.name}}</h1>
	
	<form class= "container">
		<div>
			<img v-bind:src="logo" width="30%" height="30%">
        </div>
           <table class="input-table" style="margin-left: 50px;">
                <tr>
				<td>Naziv:</td>
                <td><input type="text" v-model="name" autocomplete="off"></td> 
                </tr>
                <td>Tip:</td>
				<td><input type="text" v-model="type" autocomplete="off"/></td>
                </tr>
				<tr>
				<td>Status:</td>
				<td><input type="text" v-model="status"/></td>
                </tr>
                <tr><td>Adresa: </td>
                <td><input type="text" id="address" v-model="address" autocomplete="off"></td>
				<td><button class="waves-effect waves-light btn" v-on:click="EditRestaurant" v-if="role == 'admin' || role == 'manager'">Edit Restaurant</button></td>
				<td><button class="waves-effect waves-light btn" v-on:click="DeleteRestaurant" v-if="role == 'admin'">Delete Restaurant</button></td>
				</tr>
          </table>
		</br></br>
		<div v-for="a in articles">
			<table style="margin-left: 50px;" v-if="!a.flagDeleted">
				<tr>
				<td></td><td><img :src="a.articleImageId" width="30%"></td>
				</tr>
				<tr>
				<td>Naziv:</td><td>{{a.name}}</td>
				</tr>
				<tr>
				<td>Cena:</td><td>{{a.price}}</td>
				</tr>
				<tr>
				<td>Opis:</td><td>{{a.description}}</td>
				</tr>
				<tr>
				<td> <button class="waves-effect waves-light btn" v-if="role == 'customer'" v-on:click="addItemToCart(a)" >Add</button> </td>
				<td> <button class="waves-effect waves-light btn" v-if="role == 'customer'" v-on:click="removeItem(a)" >Remove</button> </td>
				</tr>
			</table>
		</div>
		</br></br>
		<p>Dodati ocene i komentare></p>
		</form>
	</div>
	
	<div class="container">
	
	<h3> CART </h3>
	<div v-if="flagAdd == true" v-for="a in articlesInCart">
	
	<h4>{{a.article}} x {{a.amount}} ... {{a.price}} RSD</h4></br>		
	</div>
	<div v-if="flagAdd == true">
	
	<h3>Price: {{sumPrice}}</h3>
	<h4>with discount of {{discount}}% in total <b>{{discountedPrice}}</b> RSD</h4>
	</div>
	<div>
	<button class="waves-effect waves-light btn" v-if="flagAdd == true" v-on:click="saveCart" >Order
	<i class="material-icons right">send</i>
	</button> 
	
	<button class="waves-effect waves-light btn" v-if="flagAdd == true" v-on:click="cancel" >Cancel</button>
	</div>
	
	</div>
	
	</div>

</div>
	  
`
	, 
	
	mounted () {
		
		roleStorage = localStorage.getItem('role');
		if(roleStorage != null){
			this.role = roleStorage
		}else{
			this.role = ""
		}
		console.log(this.role)
		
		axios
		.get('/findUser', {params:{username: localStorage.getItem('username'), role: localStorage.getItem('role')}})
		.then(response => {
			this.customer = response.data;			
			console.log(this.customer)
	
		})
		
		axios
			.get("/restaurants/restaurant_info/" + this.$route.query.id)
			.then(response => {
				this.restaurant = response.data;
				this.name = response.data.name;
				this.type = response.data.type;
				this.status = "u izradi";
				this.grade = "u izradi";
				this.address = response.data.location.address;
				this.comments = "u izradi";
				this.logo = response.data.imageId;
				this.articles = response.data.articles;
				
				});
				
				
	},
	
	
	methods : {
		
		EditRestaurant(){
			window.location.href = "#/edit_restaurant?id=" + this.$route.query.id;
		},
		
		DeleteRestaurant : function() {
			if (confirm("Da li ste sigurni povodom brisanja restorana?")) {
				axios
					.delete("restaurants/deleteRestaurant/" + this.$route.query.id)
					.then(response => {
						console.log("restaurants/deleteRestaurant/" + this.$route.query.id);
						if (response.data) {
							toast("Restoran obrisan!");
							window.location.href = "#/restaurants";
						} else {
							toast("Greska!");
						}
					})
			}
		},
		
		addItemToCart : function(article){
			this.flagAdd = true
			articleName = article.name
			
			if(this.articlesInCart.length == 0){

				object = {article: articleName, amount: 1, price: article.price}
				this.articlesInCart.push(object)
				this.calculateSum()
			}else {

				for(var i = 0; i < this.articlesInCart.length; i++){

					if(this.articlesInCart[i].article==articleName){

						this.articlesInCart[i].amount++;
						this.articlesInCart[i].price += article.price;
						this.calculateSum()
						return
					}
				}
				object = {article: articleName, amount: 1, price: article.price}
				this.articlesInCart.push(object)								
			}
			
			this.calculateSum()
			
		},
		
		cancel : function(){
			this.flagAdd = false
			this.articlesInCart = []
			this.sumPrice = 0
		},
		
		saveCart : function(){
			
			if(this.discountedPrice == 0){
				alert("You must order something!'")
			}
			
			const url = window.location.href

			const parts = url.split("id=")
			restaurantId = parseInt(parts[1])

			
			axios
			.post('/createOrder', {articles: this.articlesInCart, restaurantId: restaurantId, orderTime: new Date().getDate, 
									priceOverall: this.discountedPrice, customerId: this.customer.userId, status: 'WAITING APPROVAL'})
			this.cancel()
											
		},
		
		removeItem: function(article){
			articleName = article.name
			for(var i = 0; i < this.articlesInCart.length; i++){

					if(this.articlesInCart[i].article==articleName && this.articlesInCart[i].amount > 0){

						this.articlesInCart[i].amount--;
						this.articlesInCart[i].price -= article.price;
						this.calculateSum()
						return
					}
			}
			
			for(var i = 0; i < this.articlesInCart.length; i++){

					if(this.articlesInCart[i].article==articleName){

						this.articlesInCart[i].amount = 0;
					}
			}
			
			alert("Nothing to remove!")
			
		},
		
		calculateSum(){
			this.sumPrice = 0
			console.log("Racunam eo pokusavam")
			for(var i = 0; i < this.articlesInCart.length; i++){
				this.sumPrice +=  this.articlesInCart[i].price
			}
			
			this.sumPrice.toFixed(2)
			this.calculateDiscount()			
		},
		
		calculateDiscount(){
			console.log("Racunam popust oof")
			this.discount = 0;
			if(this.customer.customerType=='Basic')
				this.discount = 0
			else if (this.customer.customerType=='Silver')
				this.discount = 10
			else if (this.customer.customerType=='Gold')
				discount = 20
			else
				this.discount = 30
				
			this.discountedPrice = this.sumPrice - (this.discount/100)*this.sumPrice
			this.discountedPrice.toFixed(2)
		}
	
	}
	
});