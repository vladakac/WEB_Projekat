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
			  
		    }
	},
	template: ` 

<div class="mapouter">

	<h1>{{this.name}}</h1>
	
	<form>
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
				<td><button v-on:click="EditRestaurant">Izmeni restoran</button></td>
				<td><button v-on:click="DeleteRestaurant">Obrisi restoran</button></td>
				</tr>
          </table>
		</br></br>
		<div v-for="a in articles">
			<table style="margin-left: 50px;" v-if="!a.flagDeleted">
				<tr>
				<td></td><td><img :src="a.articleImageId" width="5%"></td>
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
			</table>
		</div>
		</br></br>
		<p>Dodati ocene i komentare></p>
		</form>
</div>
	  
`
	, 
	
	mounted () {
		
		
		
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
	},
	
});