let student={
    firstname:"",
    lastname:"",
    turegnum:""
};

let studentlist=[];

let first=document.getElementById("firstname").value;
let last=document.getElementById("lastname").value;
let regNumber=document.getElementById("regNumber").value;

function handlesubmit(){
    student.firstname = first
    student.lastname = last
    student.turegnum = regNumber
    studentlist.push(student)
    console.log(studentlist)
    setlocalstorage(studentlist)
}

function setlocalstorage(value){
    let tempdata=JSON.stringify(value)
    localStorage.setItem("studentlist",tempdata)
}