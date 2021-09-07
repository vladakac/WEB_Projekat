Vue.component("restaurants-page", {
	
	data () {
		    return {
		      restaurants: null,
			  location: null,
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
				<div class="content" v-on:click="showRestaurant">
      				<img src="https://marketplace.canva.com/EAEgoJn7738/2/0/1600w/canva-yellow-healthy-restaurant-logo-__6luq53u1w.jpg" 
							alt="Restaurant" style="width:100%">
					<div class="container">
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
          });

    },
	methods: {
		addNewRestaurant : function() {
			router.push(`/restaurants/-1`);
			
    	},

		showRestaurant : function(restaurant){
			router.push(`/restaurants/about`);
			if (this.mode == 'BROWSE') {
    			this.selectedRestaurant = restaurant;
    		}    
			return restaurant;
		},
	}	

});