Vue.component("restaurants-page", {
	
	data () {
		    return {
		      restaurants: null,
			  mode: "BROWSE",
        	  selectedRestaurant: {},
		    }
	},
	
	template: ` 
	
<div class="main-div" style="width:20%">

	<h1> Restorani </h1>
	<button v-on:click = "addNewRestaurant"> Dodaj nov restoran </button>
	
		<div v-for="r in restaurants">
			<div>
				<div class="content" v-on:click="showRestaurant(r.restaurantId)" v-if="!r.flagDeleted">
      				<img src="https://marketplace.canva.com/EAEgoJn7738/2/0/1600w/canva-yellow-healthy-restaurant-logo-__6luq53u1w.jpg" 
							alt="Restaurant" style="width:100%">
					<div class="container" >
      					<h4><b>{{r.name}}</b></h4>
      					<p>Tip: {{r.type}}</p>
						<p>Adresa: {{r.location.address}}</p>
						
					</div>
				</div>
			</div>
			</br>
   		</div>

</div>  
`
,
	
	mounted () {
		
		axios
          .get('rest/restaurants')
          .then(response => {
        	  this.restaurants = response.data;
			  this.flagDeleted = response.data.flagDeleted;
          });

    },
	methods: {
		addNewRestaurant : function() {
			router.push(`/restaurants/addForm`);
			
    	},

		showRestaurant : function(id){
			window.location.href = "#/restaurant_info?id=" + id;
		},
	}	

});