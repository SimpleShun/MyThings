const teachername = document.getElementById("teacher").value
function handleSubmit(){
  console.log(teachername)
  storedata(teachername)
}

function storedata(value){
  const tempdata = JSON.stringify(value)
  localStorage.setItem("TeacherName",tempdata)
}
