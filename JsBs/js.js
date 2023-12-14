let global = {
    one:"",
    two:"",
    three:""
}

let studentArray=[] 
let teacherArray=[]

function handleSubmit(who){
    global.one = document.querySelector("#one").value
    global.two = document.querySelector("#two").value
    global.three = document.querySelector("#two").value
    if (who == "std") {
        studentArray.push(global);
        setLocalStorage(studentArray,"student")
        studentArray = JSON.parse(localStorage.getItem("student"))
        createTable("#stdTable");    
    } else {
        teacherArray.push(global);
        setLocalStorage(teacherArray,"teacher")
        teacherArray = JSON.parse(localStorage.getItem("teacher"))
        createTable("#tTable");
    }
}

function setLocalStorage(value,string){
    const temp = JSON.stringify(value)
    localStorage.setItem(string,temp);
}

function createTable(string){
    if(string == "#stdTable" ){
        let tr1;
        for(const ar of studentArray){
        const tr = document.createElement('tr')
        const td1 = document.createElement('td');
        const td2 = document.createElement('td');
        const td3 = document.createElement('td');
        td1.textContent = ar.one;
        td2.textContent = ar.two;
        td3.textContent = ar.three;
        tr.appendChild(td1);
        tr.appendChild(td2);
        tr.appendChild(td3);
        tr1 = tr;
        }
    document.querySelector(string).appendChild(tr1);
    }else{
        let tr2;
        for(const ar of teacherArray){
        const tr = document.createElement('tr')
        const td1 = document.createElement('td');
        const td2 = document.createElement('td');
        const td3 = document.createElement('td');
        td1.textContent = ar.one;
        td2.textContent = ar.two;
        td3.textContent = ar.three;
        tr.appendChild(td1);
        tr.appendChild(td2);
        tr.appendChild(td3);
        tr2 = tr;
    }
    document.querySelector(string).appendChild(tr2);
    }
}

function instantTable(){
    setTimeout(()=>{
        let arrey = JSON.parse(localStorage.getItem("student"));
    arrey.map((ey)=>{
        const tr = document.createElement('tr')
        const td1 = document.createElement('td');
        const td2 = document.createElement('td');
        const td3 = document.createElement('td');
        td1.textContent = ey.one;
        td2.textContent = ey.two;
        td3.textContent = ey.three;
        tr.appendChild(td1);
        tr.appendChild(td2);
        tr.appendChild(td3);
        document.getElementById("stdTable").appendChild(tr)
    });
    },1000)
    }

    instantTable();
