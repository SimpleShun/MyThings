const teachername = document.getElementById("teacher").value
function handleSubmit(){
  console.log(teachername)
<<<<<<< HEAD
  storedata(teachername)
}

function storedata(value){
  const tempdata = JSON.stringify(value)
  localStorage.setItem("TeacherName",tempdata)
=======
>>>>>>> b9d54f0ff6ef75834f8d9836c50cfc55b8d4d1e4
}
