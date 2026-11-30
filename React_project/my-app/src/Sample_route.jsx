import { Routes, Route } from 'react-router-dom'  
import Sample from './Sample'
import App1 from './App1'

function Sample_route() {
  return (
    <Routes>
      <Route path="/" element={<App1 />} />
      <Route path="/Sample" element={<Sample />} />
    </Routes>
  )
}

export default Sample_route