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
				managers: null,
				managerId: ''
				
				
				
			  
		    }
	},
	template: ` 

<div class="container">

	<h1>{{this.title}}</h1>
	
	<form>
            <table style="margin-left: 50px;">
                <tr>
				<td>Naziv:</td>
                <td><input type="text" v-model="name" autocomplete="off" required></td> 
                </tr>
				<tr>
                <td>Tip:</td>
				<td>
				  <select v-model="type">
					<option disabled value="">Izaberite tip...</option>
				    <option>Italian</option>
   					<option>Chinese</option>
    				<option>Grill</option>
				    <option>Pizza</option>
				    <option>Mexican</option>
				  </select>
				</td>
                </tr>
                <tr><td>Adresa: </td>
                <td><input type="text" id="address" v-model="addressFormal" autocomplete="off" required></td>
				<tr>
				<tr><td>Grad: </td>
                <td><input type="text" id="city" v-model="city" autocomplete="off" required></td>
				<tr>
				<tr><td>Postanski broj: </td>
                <td><input type="text" id="postalCode" v-model="postalCode" autocomplete="off" required></td>
				<tr>
				<tr><td>Drzava: </td>
                <td><input type="text" id="country" v-model="country" autocomplete="off" required></td>
				</tr>
				<tr>
				<td>Latitude: </td>
				<td><input type="text" id="latitude" v-model="latitude" autocomplete="off" required></td>
				</tr>
				<tr>
				<td>Longitude: </td>
				<td><input type="text" id="longitude" v-model="longitude" autocomplete="off" required></td>
				<tr>
				<td>Menadzer id:</td>
				<td>
					<div v-for="m in managers">
						<label>{{m.firstName}}, id: {{m.userId}}</label>
					</div>
					<input type="text" v-model="managerId">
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
				openTime: this.openTime,
				closeTime: this.closeTime,
				address: this.addressFormal,
				city: this.city,
				postalCode: this.postalCode,
				country: this.country,
				latitude: this.latitude,
				longitude: this.longitude,
				managerId: this.managerId,
				imageId: this.imageToSend,
				
				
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

