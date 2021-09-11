Vue.component("edit-article", {
	data () {
		    return {
		      title: "Izmena artikla",
		      value: "Sacuvaj izmenu",
			  article: null,
			  articleId: '',
			  name: '',
			  price: '',
			  type: '',
			  quantity: '',
			  description: '',
			  image: "",
			  
			  
		    }
	},
	template: ` 

<div class="mapouter">

	<h1>{{this.title}}</h1>
	
	<form>
			<div>
            <table>	
				<tr>
					<td><img v-bind:src="image" width="30%" height="30%"></td>
					<td><input type="file" @change="addImageArticle"/></td>
				</tr>
			</table>	
            </div>
	    	
			<table style="margin-left: 50px;" >
				<tr>
				<td></td><td>Dodaj artikal:</td>
				</tr>
				<tr>
				<td>Naziv:</td><td><input type="text" v-model="name"></td>
				</tr>
				<tr>
				<td>Cena:</td><td><input type="text" v-model="price"></td>
				</tr>
				<tr>
				<td>Tip:</td><td><input type="text" v-model="type"></td>
				</tr>
				<tr>
				<td>Kolicina:</td><td><input type="text" v-model="quantity"></td>
				</tr>
				<tr>
				<td>Opis:</td><td><input type="text" v-model="description"></td>
				</tr>
				<tr><td></td><td><button v-on:click="updateArticle">{{value}}</button></td></tr>
			</table>
			
		</form>
	
</div>
	  
`
	, 
	
	mounted () {
	
		axios
			.get("/restaurants/edit_article/" + this.$route.query.id)
			.then(response => {
				
				this.article = response.data;
				this.articleId = response.data.articleId;
				this.name = response.data.name;
				this.price = response.data.price;
				this.type = response.data.type;
				this.quantity = response.data.quantity;
				this.description = response.data.description;
				this.image = response.data.articleImageId;
				
				});
				
				
	},
	
	
	methods : {
		updateArticle : function () {
			
			let article1 = {
				
				articleId: this.articleId,
				name: this.name,
				price: this.price,
				type: this.type,
				quantity: this.quantity,
				description: this.description,
				articleImageId: this.image
				
			}
			
			axios
			.post('/rest/articles/update', JSON.stringify(article1)),
			alert("Artikal poslat na azuriranje!");
		},
		
		addImageArticle(e) 
        {
            const file = e.target.files[0];
            this.createBase64ImageArticle(file);
            //this.images.push(URL.createObjectURL(file));
        },
        createBase64ImageArticle(file){
            const reader= new FileReader();
           
            reader.onload = (e) =>{
            	let img = e.target.result;
                this.articleImageToSend = img;
            }
            reader.readAsDataURL(file);
        },

		addImageArticle(e) 
        {
            const file = e.target.files[0];
            this.createBase64Image(file);
        },
        createBase64Image(file){
            const reader= new FileReader();
           
            reader.onload = (e) =>{
            	let img = e.target.result;
                this.image = img;
            }
            reader.readAsDataURL(file);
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