function handleSubmit(){
  const teachername = document.getElementById("teacher").value  
  console.log(teachername)
  swtLocalStorage(teachername)
}

function swtLocalStorage(value){
  const tempdata = JSON.stringify(value)
  localStorage.setItem("TeacherName",tempdata)
}

function createTable(){
  const tab = document.querySelector(".table");
  let row = document.createElement("tr");
  let col1_data = document.createElement("td");
  let col2_data = document.createElement("td");
    const name = document.querySelector("#teacher").value;
    const subject = document.querySelector("#subject").value;
    col1_data.textContent = name;
    col2_data.textContent = subject;
  row.appendChild(col1_data);
  row.appendChild(col2_data);
  document.querySelector("tbody").appendChild(row);
}

createTable();