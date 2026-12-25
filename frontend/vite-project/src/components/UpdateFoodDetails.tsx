import React, { useEffect, useState } from 'react'
import type { Food } from '../model/Food';
import axios from 'axios';
import { useParams } from 'react-router';

const UpdateFoodDetails = () => {
    const [foods, setFoods] = useState<Food[]>([]);
    const { foodId } = useParams();
    const [newFood, setNewFood] = useState<Food>({
        fId: 0,
        foodName: "",
        fDescription: "",
        fPrice: 0,
        fQuantity: 0
    });

    const getFood = async () => {
        const res = await axios.get(`http://localhost:8080/api/foods/${foodId}`);
        setNewFood(res.data);
    }

    useEffect(() =>{
        getFood();
    },[])

    const handleChange = async(e: React.ChangeEvent<HTMLInputElement>) => {
        const {name, value} = e.target;
        setNewFood(prev => ({...prev, [name]:value}));
    }

    const updateFoodDetails = async() => {
        try {
            const res = await axios.put(`http://localhost:8080/api/foods`, newFood);
            setFoods(res.data);
        } catch (error) {
            console.log("Not able to delete Food details");
            
        }
    }
    return (
        <div className='main-container'>
            <h1>Food Details</h1>
            <div className='form-container'>
                Enter Food Id: 
                <input type="number" name="fId" id="fid" value={newFood?.fId} onChange={handleChange}/>
                Enter Food Name: 
                <input type="text" name="foodName" id="foodName" value={newFood?.foodName} onChange={handleChange}/>
                Enter Food Description: 
                <input type="text" name="fDescription" id="fdes" value={newFood?.fDescription} onChange={handleChange}/>
                Enter Food Price: 
                <input type="number" name="fPrice" id="fprice" value={newFood?.fPrice} onChange={handleChange}/>
                Enter Food Quantity: 
                <input type="number" name="fQuantity" id="fqnty" value={newFood?.fQuantity} onChange={handleChange}/>

                <button onClick={updateFoodDetails}>Update Food</button>
            </div>
        </div>
    )
}

export default UpdateFoodDetails


