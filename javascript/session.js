///window.addEventListener("dblclick",()=>{
///    alert("hello");
///})

document.getElementById("click").addEventListener("mouseenter",()=>{
    const new_div = document.createElement("div");
    new_div.textContent=("yo, lol why do u click on this div lol!!")
    document.getElementById("click").appendChild(new_div);
})
document.getElementById("click").addEventListener("mouseleave",()=>{
    document.getElementById("click").removeChild(document.getElementById("click").firstChild)
})