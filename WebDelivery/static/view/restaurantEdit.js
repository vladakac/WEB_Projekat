Vue.component("edit-restaurant", {
	data () {
		    return {
		      title: "Edit restaurant",
		      value: "Update",
			  restaurant: null,
			  restaurantId: '',
			  name: '',
			  type: '',
			  address: '',
			  city: '',
			  postalCode: '',
			  country: '',
			  longitude: '',
			  latitude: '',
			  logo: "",
			  openTime: '',
			  closeTime:'',
			  managerId: '',
			  managers: [],
			  articles: null,
			  nameArticle: '',
			  priceArticle: '',
			  typeArticle: '',
			  restaurantArticle: '',
			  quantityArticle: '',
			  descriptionArticle: '',
			  articleImageToSend: '',
			  restaurantImageToSend: '',
			  isArticleNameAvailable: null,
			  role: ''
			  
	
			  
		    }
	},
	template: ` 

<div class="container">

	<h1 class="center-align">{{this.title}}</h1>
	
	<form class="container"> 
			<div class="center">
            	<img v-bind:src="logo" width="30%" height="30%">
            </div>
	    	<table class="input-table" style="margin-left: 50px;">
	        	<tr>
				<td>Name:</td>
	            <td><input type="text" v-model="name" autocomplete="off" required></td> 
	            </tr>
				<tr>
	            <td>Type:</td>
				<td>
				  <input list="allTypes" id="myType" name="myType" v-model="type" onkeydown="return false" required/>
					<datalist id="allTypes"></option>
					  <option value="Italian"></option>
					  <option value="Grill"></option>
					  <option value="Mexican"></option>
					  <option value="Grill"></option>
					  <option value="Chinese"></option>
					</datalist>
				</td>
				<td><button @click="deleteType">X</button></td>
	            </tr>
	            <tr><td>Address: </td>
	            <td><input type="text" id="address" v-model="address" autocomplete="off" required></td>
				</tr>
				<tr><td>City: </td>
                <td><input type="text" id="city" v-model="city" autocomplete="off" required></td>
				<tr>
				<tr><td>Postal code: </td>
                <td><input type="text" id="postalCode" v-model="postalCode" autocomplete="off" required></td>
				<tr>
				<tr><td>State: </td>
                <td><input type="text" id="country" v-model="country" autocomplete="off" required></td>
				</tr>
				<td>Latitude: </td>
				<td><input type="text" id="latitude" v-model="latitude" autocomplete="off" required></td>
				</tr>
				<tr>
				<td>Longitude: </td>
				<td><input type="text" id="longitude" v-model="longitude" autocomplete="off" required></td>
				<tr>
				<td>Manager's id:</td>
				<td>
					<div v-for="m in managers">
						<label>{{m.firstName}}, id: {{m.userId}}</label>
					</div>
					<input type="text" v-model="managerId" required>
				</td>
				</tr>
	            <tr><td>Open time: </td>
	            <td><input type="time" v-model="openTime" required></td>
	            </tr>
	            <tr><td>Close time: </td>
	            <td><input type="time" v-model="closeTime" required></td>
	            </tr>
	            <tr><td>Logo:</td>
	            <td><input type="file" @change="addImageRestaurant"/></td>
	            </tr>
	    		<tr><td></td><td> <button class="waves-effect waves-light btn" v-on:click="updateRestaurant">Update restaurant</button></td></tr>
			</table>
			
			</br></br></br></br>
		<div v-if="role == 'manager'">
			<table style="margin-left: 50px;" >
				<tr>
				<td></td><td>Add article:</td>
				</tr>
				<tr>
				<td>Name:</td><td><input type="text" v-model="nameArticle" @keyup="checkArticleName()" required></td>
				<tr>
				<td>Price:</td><td><input type="text" v-model="priceArticle" required></td>
				<tr>
				<td>Type:</td>
				<td>
				<input list="allTypesArticle" id="myType" name="myType" v-model="typeArticle" autocomplete="off" onkeydown="return false" required/>
					<datalist id="allTypesArticle">
					  <option value="Food"></option>
					  <option value="Drink"></option>
					</datalist>
				</td>
				<td><button @click="deleteTypeArticle">X</button></td>
				</tr>
				<tr>
				<td>Quantity:</td><td><input type="text" v-model="quantityArticle"></td>
				</tr>
				<tr>
				<td>Description:</td><td><input type="text" v-model="descriptionArticle"></td>
				</tr>
				<tr>
				<td>Image:</td><td><input type="file" @change="addImageArticle" required/></td>
				</tr>
				<tr><td></td><td><button class="waves-effect waves-light btn" v-on:click="addArticle">Add article</button></td></tr>
			</table>
		</div>
		</br></br>
		
		<div v-for="a in articles">
			<table style="margin-left: 50px;" v-if="!a.flagDeleted">
				<tr>
				<td>Article:</td><td><img :src="a.articleImageId" width="5%"></td>
				</tr>
				<tr>
				<td>Name:</td><td>{{a.name}}</td>
				</tr>
				<tr>
				<td>Price:</td><td>{{a.price}}</td>
				</tr>
				<tr>
				<td>Type:</td><td>{{a.type}}</td>
				</tr>
				<tr>
				<td>Restaurant:</td><td>{{name}}</td>
				</tr>
				<tr>
				<td>Quantity:</td><td>{{a.quantity}}</td>
				</tr>
				<tr>
				<td>Description:</td><td>{{a.description}}</td>
				</tr>
				<tr>
				<td><button class="waves-effect waves-light btn" v-if="role == 'manager'" v-on:click="DeleteArticle(a.articleId)">Delete</button></td>
				<td><button class="waves-effect waves-light btn" v-if="role == 'manager'" v-on:click="EditArticle(a.articleId)">Update</button></td>
				</tr>
			</table>
		</div>
			
			
		</form>
	
</div>
	  
`
	, 
	
	mounted () {
	
		axios
			.get("/restaurants/edit_restaurant/" + this.$route.query.id)
			.then(response => {
				
				this.restaurant = response.data;
				this.restaurantId = response.data.restaurantId;
				this.name = response.data.name;
				this.type = response.data.type;
				this.address = response.data.location.address;
				this.city = response.data.location.city;
				this.postalCode = response.data.location.postalCode;
				this.country = response.data.location.country;
				this.latitude = response.data.location.latitude;
				this.longitude = response.data.location.longitude;
				this.openTime = response.data.openTime;
				this.closeTime = response.data.closeTime;
				this.comments = "u izradi";
				this.articles = response.data.articles;
				this.logo = response.data.imageId;
				this.managerId = response.data.managerId;
				
				
				});
		
		this.role = window.localStorage.getItem('role');
		
		axios
		.get('/rest/users/managers')
		.then(response => {
			this.managers = response.data;
			console.log(this.managers)
		})
				
	},
	
	
	methods : {
		
		checkArticleName : function(){
			if(this.nameArticle != ''){
				console.log(this.nameArticle)
				axios
				.get('/articles/checkName',{params:{name: this.nameArticle, restaurantId: this.restaurantId}})
				.then(function (response) {
			         this.isArticleNameAvailable = response.data;
					console.log(this.isArticleNameAvailable);
			          })
		  		.catch(function (error) {
		         console.log(error);
		       			});
 			}else{
       			this.responseMessage = "";
     		}
		},
		
		deleteTypeArticle : function (){
			this.typeArticle = '';
		},
		
		deleteType : function (){
			this.type = '';
		},
		
		updateRestaurant : function () {
			
			let restaurant2 = {
				
				restaurantId: this.restaurantId,
				name: this.name,
				type: this.type,
				openTime: this.openTime,
				closeTime: this.closeTime,
				address: this.address,
				city: this.city,
				postalCode: this.postalCode,
				country: this.country,
				latitude: this.latitude,
				longitude: this.longitude,
				imageId: this.restaurantImageToSend,
				managerId: this.managerId
				
				
			}
			
			axios
			.post('/rest/restaurants/update', JSON.stringify(restaurant2)),
			alert("Restoran azuriran!");
		},
		
		addArticle : function() {
			
			if (app.isArticleNameAvailable == false){
				console.log("Po submit: " + this.isArticleNameAvailable);
				alert("Article name already exists!")
			} else {
				
				let article = {
				
				name: this.nameArticle,
				price: this.priceArticle,
				type: this.typeArticle,
				restaurantId: this.$route.query.id,
				quantity: this.quantityArticle,
				description: this.descriptionArticle,
				articleImageId: this.articleImageToSend
								
				}
			
			axios
			.post('rest/restaurants/addArticle', JSON.stringify(article)),
			alert("Artikal dodat!");
			}
			
		},
		
		addImageArticle(e) 
        {
            const file = e.target.files[0];
            this.createBase64ImageArticle(file);
            //this.images.push(URL.createObjectURL(file));
        },
        createBase64ImageArticle(file){
            const reader= new FileReader();
           
            reader.onload = (e) =>{
            	let img = e.target.result;
                this.articleImageToSend = img;
            }
            reader.readAsDataURL(file);
        },

		addImageRestaurant(e) 
        {
            const file = e.target.files[0];
            this.createBase64ImageRestaurant(file);
            //this.images.push(URL.createObjectURL(file));
        },
        createBase64ImageRestaurant(file){
            const reader= new FileReader();
           
            reader.onload = (e) =>{
            	let img = e.target.result;
                this.restaurantImageToSend = img;
            }
            reader.readAsDataURL(file);
        },
		
		EditArticle : function(id) {
			window.location.href = "#/edit_article?id=" + id;
			
    	},
		
		DeleteArticle : function(deleteId) {
			//console.log(deleteId);
			if (confirm("Da li ste sigurni povodom brisanja artikla?")) {
				axios
					.delete("restaurants/deleteArticle/" + deleteId)
					
					.then(response => {
						if (response.data) {
							toast("Artikal obrisan!");
							window.location.href = "#/edit_restaurant?id=" + this.$route.query.id;
						} else {
							toast("Greska!");
						}
					})
			}
		},
			
	},

});