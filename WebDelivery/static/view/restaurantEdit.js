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
			  longitude: '',
			  latitude: '',
			  logo: '',
			  openTime: '',
			  closeTime:'',
			  manager: null,
			  articles: null
			  
		    }
	},
	template: ` 

<div class="mapouter">

	<h1>{{this.title}}</h1>
	
	<form>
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
				<tr>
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
                <tr>
				<td>Restoran radi 24/7?</td>
				<td><input type="checkbox" id="radi24">Da</td>
                </tr>
                <tr><td>Logo:</td>
                <td><input type="file"/></td>
                </tr>
				<tr><td></td></tr>
    			<tr><td></td><td> <button v-on:click="updateRestaurant">Azuriraj</button></td> </tr>
            </table>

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
				this.latitude = response.data.location.latitude;
				this.longitude = response.data.location.longitude;
				this.manager = null;
				
				
				//let openTimeVar = moment(response.data.openTime).format("HH:mm");
				this.openTime = response.data.openTime;
				//console.log(openTimeVar);
				this.closeTime = response.data.closeTime;
				//this.logo = response.data.image;
				this.comments = "u izradi";
				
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
				latitude: this.latitude,
				longitude: this.longitude
				
			}
			
			axios
			.post('/rest/restaurants/update', JSON.stringify(restaurant2)),
			
    		//router.push(`/restaurants/`);
			alert("Restoran azuriran!");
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