const API="http://localhost:8081";

/* ---------- TOAST ---------- */

function toast(msg,type){
 const t=document.createElement("div");
 t.className=`toast ${type}`;
 t.innerText=msg;
 document.body.appendChild(t);

 setTimeout(()=>t.classList.add("show"),50);
 setTimeout(()=>{
   t.classList.remove("show");
   setTimeout(()=>t.remove(),300);
 },2500);
}

/* ---------- BUTTON LOADER ---------- */

function loading(btn,on){
 if(on){
  btn.dataset.text=btn.innerHTML;
  btn.innerHTML='<div class="loader"></div>';
  btn.disabled=true;
 }else{
  btn.innerHTML=btn.dataset.text;
  btn.disabled=false;
 }
}

/* ---------- AUTH ---------- */

function register(){
 if(!username.value || !password.value){
   toast("Fill all fields","error");
   return;
 }

 const btn=event.target;
 loading(btn,true);

 fetch(API+"/auth/register",{
  method:"POST",
  headers:{"Content-Type":"application/json"},
  body:JSON.stringify({
    username:username.value,
    password:password.value
  })
 }).then(()=>{
   loading(btn,false);
   toast("Registered successfully 🎉","success");
 });
}

function login(){
 if(!username.value || !password.value){
   toast("Fill all fields","error");
   return;
 }

 const btn=event.target;
 loading(btn,true);

 fetch(API+"/auth/login",{
  method:"POST",
  headers:{"Content-Type":"application/json"},
  body:JSON.stringify({
    username:username.value,
    password:password.value
  })
 })
 .then(r=>r.text())
 .then(token=>{
   loading(btn,false);

   if(token==="INVALID"){
     toast("Wrong credentials ❌","error");
   }else{
     localStorage.setItem("token",token);
     toast("Login successful ✅","success");
     setTimeout(()=>window.location="chat.html",800);
   }
 });
}

/* ---------- CHAT ---------- */

function logout(){
 localStorage.clear();
 window.location="index.html";
}

function sendMessage(){
 if(!message.value.trim()) return;

 fetch(API+"/message/send",{
  method:"POST",
  headers:{
    "Content-Type":"application/json",
    "Authorization":"Bearer "+localStorage.getItem("token")
  },
  body:JSON.stringify({
    sender:"User",
    content:message.value
  })
 }).then(()=> message.value="");
}

function loadMessages(){
 fetch(API+"/messages",{
  headers:{
   "Authorization":"Bearer "+localStorage.getItem("token")
  }
 })
 .then(r=>r.json())
 .then(data=>{
   if(!chatBox) return;

   chatBox.innerHTML="";
   data.forEach(m=>{
     chatBox.innerHTML+=
      `<div class="msg"><b>${m.sender}</b>: ${m.content}</div>`;
   });

   chatBox.scrollTop=chatBox.scrollHeight;
 });
}

setInterval(loadMessages,1200);
loadMessages();
