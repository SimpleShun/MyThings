 const dog_url = "https://dog.ceo/api/breeds/image/random"


async function func(){
	 let doggoDiv = document.querySelector("#doggo");
	 const response =await fetch(dog_url);
	 const dogData = await response.json();

	 doggoDiv.src = dogData.message;
 }
 func();

