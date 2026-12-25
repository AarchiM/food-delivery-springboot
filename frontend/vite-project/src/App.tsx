import './App.css'
import AddFoodDetails from './components/AddFoodDetails';
import FoodDetailsPage from './components/FoodDetailsPage';
import FoodList from './components/FoodList'
import { BrowserRouter, Routes, Route, Navigate } from "react-router"; 
import UpdateFoodDetails from './components/UpdateFoodDetails';

function App() {

  return (
    <BrowserRouter>
      <Routes>
        <Route path='/' element={<Navigate to="/foods" replace />}/>
        <Route path='/addFood' element={<AddFoodDetails/>}/>
        <Route path='/updateFood/:foodId' element={<UpdateFoodDetails/>}/>
        <Route path='/foods' element={<FoodList/>}/>
        <Route path='/foods/:foodId' element={<FoodDetailsPage/> } />
      </Routes>
    </BrowserRouter>
  )
}

export default App
