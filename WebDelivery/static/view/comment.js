Vue.component("comment", {
	data () {
		    return {
		      value: "Izmeni",
			  commentText: '',
			  isHidden: false,
			  commentToSend: '',
			  grade: '',
			  picked: ''
			  
		    }
	},
	template: ` 

<div class="container">


	</br></br>
	
	  <button v-on:click="isHidden = !isHidden"> Ostavi komentar / odustani </button>
	  
	<div v-if="!isHidden">
	  <h6>Ostavite komentar:</h6>
		<textarea v-if="!isHidden" id="w3review" name="w3review" v-model="commentToSend" rows="4" cols="50"></textarea>
		<br><br>
		<label style="font-size:20px; color:black">Izaberite ocenu: </label>
		<input type="radio" id="one" value="1" v-model="grade">
		<label for="one" style="font-size:20px; color:black">1</label>
		<input type="radio" id="two" value="2" v-model="grade">
		<label for="two" style="font-size:20px; color:black">2</label>
		<input type="radio" id="three" value="3" v-model="grade">
		<label for="three" style="font-size:20px; color:black">3</label>
		<input type="radio" id="four" value="4" v-model="grade">
		<label for="four" style="font-size:20px; color:black">4</label>
		<input type="radio" id="five" value="5" v-model="grade">
		<label for="five" style="font-size:20px; color:black">5</label>
		<br><br>
		<span>Komentar: {{commentToSend}}</span><br>
		<span>Ocena: {{ grade }}</span><br>
		<br><br>
		<button v-on:click="PostComment">Posaljite komentar</button>
		
	</div>

</div>	  
`
	, 
	
	mounted () {
	
	
		
	},
	
	
	methods : {
		
		PostComment : function(){
			
			let commentToPost = {
				comment: this.commentToSend,
				grade: this.grade
			}
			
			axios
			.post('/rest/comments/add', JSON.stringify(commentToPost)),
			alert("Komentar poslat na odobravanje.");
			
		},

	},
	
});