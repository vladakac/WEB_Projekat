Vue.component("add-restaurant", {
	data () {
		    return {
		      title: "Dodaj restoran",
		      value: "Dodaj",
		      id : -1,
			  
				name: '',
				type: '',
				address: '',
				addressFormal: '',
				city: '',
				postalCode: '',
				country: '',
				longitude: '',
				latitude: '',
				images: [],
				openTime: '',
				closeTime:'',
				imageToSend: '',
				restaurantId: '',
				
				
				
			  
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
				<select v-model="type">
				<option disabled value="">Izaberite tip</option>
				<option>Italian</option>
  				<option>Grill</option>
  				<option>Mexican</option>
				<option>Pizza</option>
				<option>Chinese</option>
				</select>
				</td>
                </tr>
                <tr><td>Adresa: </td>
                <td><input type="text" id="address" v-model="addressFormal" autocomplete="off"></td>
				<tr>
				<tr><td>Grad: </td>
                <td><input type="text" id="city" v-model="city" autocomplete="off"></td>
				<tr>
				<tr><td>Postanski broj: </td>
                <td><input type="text" id="postalCode" v-model="postalCode" autocomplete="off"></td>
				<tr>
				<tr><td>Drzava: </td>
                <td><input type="text" id="country" v-model="country" autocomplete="off"></td>
				</tr>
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
                <tr><td>Logo:</td>
                <td><input type="file" @change="addImage"/></td>
                </tr>
				<tr><td></td></tr>
    			<tr><td></td><td> <button v-on:click="addRestaurant">Dodaj</button></td> </tr>
            </table>

		</form>

			
	
</div>
	  
`
	, 
	methods : {
		addRestaurant : function () {
			
			let restaurant1 = {
				
				name: this.name,
				type: this.type,
				manager: null,
				openTime: this.openTime,
				closeTime: this.closeTime,
				address: this.addressFormal,
				city: this.city,
				postalCode: this.postalCode,
				country: this.country,
				latitude: this.latitude,
				longitude: this.longitude,
				imageId: this.imageToSend
				
			}
			
			axios
			.post('/rest/restaurants/add', JSON.stringify(restaurant1)),
			
    		//router.push(`/restaurants/`);
			alert("Restoran uspesno dodat!");
		},
		
		addImage(e) 
        {
            const file = e.target.files[0];
            this.createBase64Image(file);
            //this.images.push(URL.createObjectURL(file));
        },
        createBase64Image(file){
            const reader= new FileReader();
           
            reader.onload = (e) =>{
            	let img = e.target.result;
                this.imageToSend = img;
            }
            reader.readAsDataURL(file);
        },
		
		formCheck : function()
       { 
	       
           let flag = true;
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
	
	mounted () {
		this.openTime = "08:00",
		this.closeTime = "22:00"
		
	},
	
	components : { 
		vuejsDatepicker
	}
	
});