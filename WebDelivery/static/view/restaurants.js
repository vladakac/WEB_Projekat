Vue.component("restaurants-page", {
	
	data () {
		    return {
		      restaurants: [],
			  mode: "BROWSE",
        	  selectedRestaurant: {},
			  search: '',
			  filteredList: [],
			  searchMode: "",
			  searchApproved: '',
			  role: '',
			  comments: {},
			  average: '',
		    }
	},
	
	template: ` 
	
<div class="main-div container" style="width:20%">
	</br>
	<div class="search-wrapper">
	<table class="container">
	<tr><td><h5><i>Search restaurants by name, type, city, state or grade.</i></h5></td></tr>
	<tr><td><input type="text" v-model="search" placeholder="Search restaurants..." /></td></tr>
	
	</table>
   
	</br>
	
  </div>
	
	<h1> Restaurants </h1>
	<button v-if="role == 'admin'" v-on:click = "addNewRestaurant"> Add new restaurant </button>
	
		<div v-for="r in filteredByName">
			<div>
				<div class="content" v-on:click="showRestaurant(r.restaurantId)" v-if="!r.flagDeleted">
      				<img :src="r.imageId" style="width:100%">
					<div class="container" >
      					<h4><b>{{r.name}}</b></h4>
						<table>
						<tr><td>Tip:</td><td>{{r.type}}</td></tr>
						<tr>
						<td>Adresa:</td>
						<td>{{r.location.address}}, {{r.location.city}} {{r.location.postalCode}}</td>
						<tr><td>{{r.status}}</td>
						</tr>
						
						</br>
						</table>
						
	
						
					</div>
				</div>
			</div>
			</br>
   		</div>

</div>  
`
,
	
	mounted () {
		
		searchApproved = false;
		axios
          .get('rest/restaurants')
          .then(response => {
        	  this.restaurants = response.data;
			  this.flagDeleted = response.data.flagDeleted;
	
          });
		this.role = localStorage.getItem("role");
		
		axios
			.get("/restaurants/comments")
			.then(response => {
				this.comments = response.data;
			})
			
    },
	methods: {
		
		getAverageGrade : function (comms){
			
			let grades;
			let counter = 0;
			let ukupno = 0;
			let prosek = 0;
			let brOcena = comms.size;
			for(let i; i<brOcena; i++){
				ukupno += comms.grade[i];
			}
			prosek = ukupno/brOcena;
			this.average = prosek;
		},
		
		addNewRestaurant : function() {
			router.push(`/restaurants/addForm`);
			
    	},

		addComment : function() {
			router.push(`/comment`);
			
    	},
	
		showRestaurant : function(id){
			window.location.href = "#/restaurant_info?id=" + id;
		},	
		
		sorting : function() {
			if (this.sort_type == 'najskuplje') {
				this.opadajuce = true;
				this.rastuce = false;
			} else if (this.sort_type == 'najjeftinije') {
				this.opadajuce = false;
				this.rastuce = true;
			} else {
				this.opadajuce = false;
				this.rastuce = false;
			}
		},
		
	},
	computed: {
		
		filteredByName: function(){
			
			return this.restaurants.filter((r) => {
				return r.name.toLowerCase().match(this.search.toLowerCase()) ||
				r.type.toLowerCase().match(this.search.toLowerCase()) ||
				r.location.city.toLowerCase().match(this.search.toLowerCase()) ||
				r.location.country.toLowerCase().match(this.search.toLowerCase())
			})
		},
		//fali filter po oceni
		
		
	}	

});