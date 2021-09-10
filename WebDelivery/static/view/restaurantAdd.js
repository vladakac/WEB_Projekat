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
				openTime: '',
				closeTime:'',
				imageToSend: '',
				restaurantId: '',
				managers: [],
				managerId: null,
				
				
				
			  
		    }
	},
	template: ` 

<div class="container">

	<h1>{{this.title}}</h1>
	
	<form>
            <table style="margin-left: 50px;">
                <tr>
				<td>Naziv:</td>
                <td><input type="text" v-model="name" autocomplete="off"></td> 
                </tr>
				<tr>
                <td>Tip:</td>
				<td>
				<input v-model="type" list="types" name="type" autocomplete="off">
				  <datalist id="types">
				    <option value="Italian">
   					<option value="Chinese">
    				<option value="Grill">
				    <option value="Pizza">
				    <option value="Mexican">
				  </datalist>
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
				<td>
				<input v-model="manager" list="managers" name="browser">
				  <datalist id="managers">
				    <option v-for="manager in managers">{{manager.firstName}}</option>
				  </datalist>
				</td>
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
				manager: this.manager,
				openTime: this.openTime,
				closeTime: this.closeTime,
				address: this.addressFormal,
				city: this.city,
				postalCode: this.postalCode,
				country: this.country,
				latitude: this.latitude,
				longitude: this.longitude,
				imageId: this.imageToSend,
				managerId: this.manager.userId
				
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
		
		axios
		.get('/rest/users/managers')
		.then(response => {
			this.managers = response.data;
			console.log(this.managers)
		})
	},
	
	components : { 
		vuejsDatepicker
	}
	
});

