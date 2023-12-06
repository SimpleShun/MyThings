let teachername = document.getElementById("teacher").value
function handleSubmit(){
  console.log(teachername)
  storedata(teachername)
}

function storedata(value){
  let tempdata = JSON.stringify(value)
  localStorage.setItem("TeacherName",tempdata)
}
