Vue.component("add-restaurant", {
	data () {
		    return {
		      title: "Register a restaurant",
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


	
	<form @submit.prevent="addRestaurant">
		<div class="container">
			<h1>{{this.title}}</h1>
			
            <table style="margin-left: 50px;">
                <tr>
				<td>Name:</td>
                <td><input type="text" v-model="name" autocomplete="off" required></td> 
                </tr>
				<tr>
                <td>Type:</td>
				<td>
				  <input list="allTypes" id="myType" name="myType" v-model="type" onkeydown="return false" />
					<datalist id="allTypes">
					  <option value="Italian"></option>
					  <option value="Grill"></option>
					  <option value="Mexican"></option>
					  <option value="Grill"></option>
					  <option value="Chinese"></option>
					</datalist>
				</td>
				<td><button @click="deleteType">X</button></td>
                </tr>
                <tr><td>Address: </td>
                <td><input type="text" id="address" v-model="addressFormal" autocomplete="off" required></td>
				<tr>
				<tr><td>City: </td>
                <td><input type="text" id="city" v-model="city" autocomplete="off" required></td>
				<tr>
				<tr><td>Postal code: </td>
                <td><input type="text" id="postalCode" v-model="postalCode" autocomplete="off" required></td>
				<tr>
				<tr><td>Country: </td>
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
				<td>Manager's id:</td>
				<td>
					<div v-for="m in managers">
						<label>{{m.firstName}}, id: {{m.userId}}</label>
					</div>
					<input type="text" v-model="managerId" required>
				</td>
				</tr>
                <tr><td>Open time: </td>
                <td><input type="time" v-model="openTime" required></td>
                </tr>
                <tr><td>Close time: </td>
                <td><input type="time" v-model="closeTime" required></td>
                </tr>
                <tr><td>Image:</td>
                <td><input type="file" @change="addImage" required/></td>
                </tr>
    			<tr><td></td><td> <button v-on:click="addRestaurant">Finish</button></td> </tr>
            </table>
		</div>
	  </form>
`
	, 
	
	methods : {
		
		deleteType : function (){
			this.type = '';
		},
		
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
		
	},
	
	mounted () {
		this.openTime = "08:00",
		this.closeTime = "22:00",
		
		axios
		.get('/rest/users/managers')
		.then(response => {
			this.managers = response.data;
			console.log(this.managers)
		})
	},
	
});

