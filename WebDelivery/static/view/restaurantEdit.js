Vue.component("edit-restaurant", {
	data () {
		    return {
		      title: "Prikaz restorana",
		      value: "Izmeni",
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
			  manager: null,
			  articles: null,
			  nameArticle: '',
			  priceArticle: '',
			  typeArticle: '',
			  restaurantArticle: '',
			  quantityArticle: '',
			  descriptionArticle: '',
			  articleImageToSend: '',
			  restaurantImageToSend: ''
			  
	
			  
		    }
	},
	template: ` 

<div class="mapouter container">

	<h1 class="center-align">{{this.title}}</h1>
	
	<form class="container"> 
			<div>
            	<img v-bind:src="logo" width="30%" height="30%">
            </div>
	    	<table class="input-table" style="margin-left: 50px;">
	        	<tr>
				<td>Naziv:</td>
	            <td><input type="text" v-model="name" autocomplete="off"></td> 
	            </tr>
	            <td>Tip:</td>
				<td>
				<input type="text" v-model="type" autocomplete="off"/>
				</td>
	            </tr>
	            <tr><td>Adresa: </td>
	            <td><input type="text" id="address" v-model="address" autocomplete="off"></td>
				</tr>
				<tr><td>Grad: </td>
                <td><input type="text" id="city" v-model="city" autocomplete="off"></td>
				<tr>
				<tr><td>Postanski broj: </td>
                <td><input type="text" id="postalCode" v-model="postalCode" autocomplete="off"></td>
				<tr>
				<tr><td>Drzava: </td>
                <td><input type="text" id="country" v-model="country" autocomplete="off"></td>
				</tr>
				<td>Latitude: </td>
				<td><input type="text" id="latitude" v-model="latitude" autocomplete="off"></td>
				</tr>
				<tr>
				<td>Longitude: </td>
				<td><input type="text" id="longitude" v-model="longitude" autocomplete="off"></td>
				<tr>
				<td>Menadzer:</td>
				<td><select/></td>
				</tr>
	            <tr><td>Pocetak radnog vremena: </td>
	            <td><input type="time" v-model="openTime"></td>
	            </tr>
	            <tr><td>Kraj radnog vremena: </td>
	            <td><input type="time" v-model="closeTime" ></td>
	            </tr>
	            <tr><td>Logo:</td>
	            <td><input type="file" @change="addImageRestaurant"/></td>
	            </tr>
				<tr><td></td></tr>
	    		<tr><td></td><td> <button v-on:click="updateRestaurant">Azuriraj</button></td> </tr>
			</table>
			</br></br>
			<table style="margin-left: 50px;" >
				<tr>
				<td></td><td>Dodaj artikal:</td>
				</tr>
				<tr>
				<td>Naziv:</td><td><input type="text" v-model="nameArticle"></td>
				<tr>
				<td>Cena:</td><td><input type="text" v-model="priceArticle"></td>
				<tr>
				<td>Tip:</td><td><input type="text" v-model="typeArticle"></td>
				</tr>
				<tr>
				<td>Kolicina:</td><td><input type="text" v-model="quantityArticle"></td>
				</tr>
				<tr>
				<td>Opis:</td><td><input type="text" v-model="descriptionArticle"></td>
				</tr>
				<tr>
				<td>Slika:</td><td><input type="file" @change="addImageArticle"/></td>
				</tr>
				<tr><td></td><td><button v-on:click="addArticle">Dodaj artikal</button></td></tr>
			</table>
			
		</br></br>
		<div v-for="a in articles">
			<table style="margin-left: 50px;" v-if="!a.flagDeleted">
				<tr>
				<td>Artikal:</td><td><img :src="a.articleImageId" width="5%"></td>
				</tr>
				<tr>
				<td>Naziv:</td><td>{{a.name}}</td>
				</tr>
				<tr>
				<td>Cena:</td><td>{{a.price}}</td>
				</tr>
				<tr>
				<td>Tip:</td><td>{{a.type}}</td>
				</tr>
				<tr>
				<td>Restoran:</td><td>{{name}}</td>
				</tr>
				<tr>
				<td>Kolicina:</td><td>{{a.quantity}}</td>
				</tr>
				<tr>
				<td>Opis:</td><td>{{a.description}}</td>
				</tr>
				<tr>
				<td><button v-on:click="DeleteArticle(a.articleId)">Obrisi</button></td>
				<td><button v-on:click="EditArticle" disabled="true">Izmeni</button></td>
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
				this.manager = null;
				this.openTime = response.data.openTime;
				this.closeTime = response.data.closeTime;
				this.comments = "u izradi";
				this.articles = response.data.articles;
				this.logo = response.data.imageId;
				//this.imagesArticle = respose.data.articles.imageId;
				
				
				
				});
				
				
	},
	
	
	methods : {
		updateRestaurant : function () {
			
			let restaurant2 = {
				
				restaurantId: this.restaurantId,
				name: this.name,
				type: this.type,
				manager: null,
				openTime: this.openTime,
				closeTime: this.closeTime,
				address: this.address,
				city: this.city,
				postalCode: this.postalCode,
				country: this.country,
				latitude: this.latitude,
				longitude: this.longitude,
				imageId: this.restaurantImageToSend
				
				
			}
			
			axios
			.post('/rest/restaurants/update', JSON.stringify(restaurant2)),
			alert("Restoran azuriran!");
		},
		
		addArticle : function() {
			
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
		
		
		
		LoadArticle : function(restaurant){
			
			nameArticle: restaurant.article.name;
			priceArticle: restaurant.article.price;
			typeArticle: restaurant.article.type;
			quantityArticle: restaurant.article.quantity;
			descriptionArticle: restaurant.article.description
			console.log("Ucitan aritkal" + restaurant.article.name)
			
		},
		
		EditArticle(){
			
			let newArticle = {
				
				name: this.nameArticle,
				price: this.priceArticle,
				type: this.typeArticle,
				quantity: this.quantityArticle,
				description: this.descriptionArticle,
				articleImageId: this.articleImageToSend
			}
			
			axios
			.post('/rest/restaurants/updateArticle', JSON.stringify(newArticle)),
			alert("Restoran azuriran!");
		},
		
		DeleteArticle : function(deleteId) {
			//console.log(deleteId);
			if (confirm("Da li ste sigurni povodom brisanja artikla?")) {
				axios
					.delete("restaurants/deleteArticle/" + this.$route.query.deleteId)
					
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
			
		
		
		formCheck : function()
       { 
	       
           if (this.restaurant.name=='') {
        	   alert("Nista popunili sve!");
        	   return false;
           }
           if( this.restaurant.type=='') {
        	   alert("Nista popunili sve!");
        	   return false;
           }

           if (this.restaurant.address == '') {
        	   alert("Nista popunili sve!");
        	   return false;
           }
           
           if (this.restaurant.latitude == '') {
        	   alert("Nista popunili sve!");
        	   return false;
           }
           
           if (this.restaurant.longitude == '') {
        	  alert("Nista popunili sve!");
        	   return false;
           }
           
           if (this.restaurant.image == '') {
        	   alert("Nista izabrali logo!");
        	   return false;
           }
           
           if (this.restaurant.manager == '') {
        	   alert("Nista izabrali managera!");
        	   return false;
           }
            if (this.restaurant.openTime == '') {
        	   alert("Morate odabrati radno vreme restorana!");
        	   return false;
           }
           
           if (this.restaurant.closeTime == '') {
        	  alert("Morate odabrati radno vreme restorana!");
        	   return false;
           } 
           return true;
       },
	},
	components : { 
		vuejsDatepicker
	}
	
});