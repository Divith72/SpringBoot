import { useState, useMemo } from 'react';

function slowDouble(num) {
  for (let i = 0; i < 1000000000; i++) {}
  return num * 2;
}

function Sample() {
  const [number, setNumber] = useState(0);
  const [dark, setDark] = useState(false);

  const doubleNum = useMemo(() => {
    return slowDouble(Number(number));
  }, [number]);

  const themeStyles = {
    backgroundColor: dark ? 'black' : 'white',
    color: dark ? 'white' : 'black',
  };

  return (
    <div>
      <h1>home</h1>
      <input
        type="number"
        value={number}
        onChange={(e) => setNumber(Number(e.target.value))}
      />
      <button onClick={() => setDark((c) => !c)}>theme Change</button>
      <div style={themeStyles}>{doubleNum}</div>
    </div>
  );
}

export default Sample;





// import React, { useEffect, useState } from 'react'

// function Sample() {

//     const[x,setx] = useState(0);
//     const[y,sety] = useState(99);

//     useEffect(() =>{
//       setx(100)
//       sety(200)
//     },[x])

//     console.log("-------#####----------");
//     console.log(x);
//     console.log(y);
//     //console.log("-------#####----------");


//   return (
//     <>
//     <h1>home page</h1>
//     <h1>{x}</h1>
//     <button onClick={()=>setx(x+1)}>Add</button>
//     <h1>{y}</h1>
//     <button onClick={()=>sety(y+1)} >Sub</button>
//     </>
//   )
// }

// export default Sample