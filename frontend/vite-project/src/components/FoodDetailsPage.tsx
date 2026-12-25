import React, { useEffect, useState } from 'react'
import type { Food } from '../model/Food';
import axios from 'axios';
import { useParams } from 'react-router-dom';

const FoodDetailsPage = () => {
    const [food, setFood] = useState<Food>();
    const {foodId} = useParams();
    
    const getFoodDetails = async () => {
        const response = await axios.get(`http://localhost:8080/api/foods/${foodId}`)
        setFood(response.data);
        console.log("Food : ", food);
        console.log("id : ", foodId);
    }

    useEffect(() => {
        getFoodDetails();
    },[])

    return (
        <div key={food?.fId} className='box-container'>
            <h1>{food?.foodName}</h1>
            <p>{food?.fDescription}</p>
            <h3>Price: INR {food?.fPrice}</h3>
            <p>Quantity : {food?.fQuantity}</p>
        </div>
    )
}

export default FoodDetailsPage
