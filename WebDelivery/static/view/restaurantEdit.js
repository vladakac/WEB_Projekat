Vue.component("restaurant-edit", {
	data: function () {
		    return {
		      restaurant: null,
			  articles: null
		    }
	},
	template: `
	
	 
<div>
		<h1>Restoran</h1>
		
		
		<label>Logo:</label>
		
		<label>Naziv:</label>
		<input type = "text" v-model = "restaurant.name" name = "name" /><br/>
		<label>Tip:</label>
		<input type = "text" v-model = "restaurant.type" name = "type" /><br/>
		<label>Status:</label>
		<input type = "text" v-model = "restaurant.status" name = "status" /><br/>
		
		<label>Lokacija:</label>
		<input type = "text" v-model = "restaurant.location.address" name = "location" /><br/>
		
		<label>Ocena restorana:</label>
		<input type = "text" v-model = "restaurant.grade" name = "grade" /><br/>
		<label>Komentari o restoranu:</label><a href=" komentari">komentar</a>
		<label>Artikli u ponudi:</label>
		
		
	
</div>		  
`
	, 
	methods : { 
		updateRestaurant : function () {
			
		}, 
		
	},
	mounted () {
        axios
          .get('rest/about')
          .then(response => {
        	  this.articles = response.data;
          });
    }
});