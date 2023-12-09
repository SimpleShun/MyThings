const express = require('express')
const app = express();


async function func(){
	const dog_url = "https://dog.ceo/api/breeds/image/random"
	 const doggoDiv = document.querySelector("#doggo");
	 const response =await fetch(dog_url);
	 const dogData = await response.json();

	 doggoDiv.src = dogData.message;
 }
 func();

app.get('/get_images',(res) =>{res.send(swap.html)})
