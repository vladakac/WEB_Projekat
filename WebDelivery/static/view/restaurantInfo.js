Vue.component("restaurant-info", {
	data () {
		    return {
		      value: "Izmeni",
			  restaurant: null,
			  name: '',
			  type: '',
			  address: '',
			  grade: '',
			  logo: '',
			  manager: null,
			  status: '',
			  comments: {},
			  Articles: {},
			  
		    }
	},
	template: ` 

<div class="mapouter">

	<h1>{{this.name}}</h1>
	
	<form>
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
				
				</br>
				<p>Dodati ocene i komentare</p>
				
            </table>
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
				//this.logo = response.data.image;
				this.comments = "u izradi";
				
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