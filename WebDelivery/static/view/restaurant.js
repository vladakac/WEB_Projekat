Vue.component("add-restaurant", {
	data: function () {
		    return {
		      //title: "Dodaj restoran",
		      value: "Dodaj",
		      id : -1,
		      restaurant: {id: '', name:null, type:null},
			  location: {id: '', address: null, latitude:null, longitude:null}
		    }
	},
	template: ` 

<div class="mapouter">

	<h1>Dodaj restoran</h1>
	<form>
			<label>Naziv: </label>
			<input type = "text" v-model = "restaurant.name" name = "name" /><br/>
			<label>Tip:</label>
			<input type = "text" v-model = "restaurant.type" name = "type" /><br/>
			<label>Adresa:</label>	
			<input type = "text" v-model = "location.address" name = "address" />
			<input type = "submit" v-on:click = "addRestaurant" v-bind:value = "this.value"><br/>
			<label>Geografska sirina:</label>
			<input type = "text" v-model = "location.latitude" name = "latitude" /><br/>
			<label>Geografska duzina:</label>
			<input type = "text" v-model = "location.longitude" name = "longitude" />
			
			
	</form>
	
	<div class="my-map">
		<iframe width="1860" height="350" frameborder="0" scrolling="no" marginheight="0" marginwidth="0" 
		src="https://www.openstreetmap.org/export/embed.html?bbox=19.847322106361393%2C45.244440657573%2C19.854183197021488%2C45.247779426497125&amp;
		layer=mapnik" style="border: 1px solid black"></iframe><br/><small>
		<a href="https://www.openstreetmap.org/#map=18/45.24611/19.85075">Cela mapa za unos adrese i geografskih podataka</a></small>
		
		
	</div>
	
</div>
	  
`
	, 
	methods : {
		addRestaurant : function () {
			event.preventDefault();
			axios.post('rest/restaurants/add', this.restaurant).
			then(response => (router.push(`/`)));
		}
	}
	
});