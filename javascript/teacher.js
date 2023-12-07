let teachername
function handleSubmit(){
  teachername = document.getElementById("teacher").value
  console.log(teachername)
  storedata(teachername)
}

function storedata(value){
  const tempdata = JSON.stringify(value)
  localStorage.setItem("TeacherName",tempdata)
}
