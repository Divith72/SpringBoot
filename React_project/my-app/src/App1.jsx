import React from 'react'
import User1 from './User1'

function App1() {
    const user = {
        name:"divith",
        age:20,
        phoneno:9869872391,
        email:"divith@gmail.com"
    };
  return (
    <>
    <div>App1</div>
    <User1 name={user.name} age = {user.age} phoneno = {user.phoneno} email={user.email}/>
    </>
  );
}

export default App1