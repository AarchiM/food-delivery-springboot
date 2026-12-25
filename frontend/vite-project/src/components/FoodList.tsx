import React, { useEffect, useState } from 'react'
import type { Food } from '../model/Food';
import { useNavigate } from 'react-router-dom';
import axios from "axios";

const FoodList = () => {
    const [foods, setFoods] = useState<Food[]>([]);
    const navigate = useNavigate();
    useEffect(()=>{
        fetchAllData();
    }, []);

    const fetchAllData = async () => {
        try {
            const response = await axios.get("http://localhost:8080/api/foods");
            console.log(response.data);
            setFoods(response.data);
            
        } catch (error) {
            console.log(error);
        }
    }
 
    const openFoodDetailsPage = (foodId: number) => {
        navigate(`/foods/${foodId}`); 
    }

    const addFoodDetails = async() => {
        navigate("/addFood")
    }

    const editFoodDetails = async (foodId: number) => {
        navigate(`/updateFood/${foodId}`)
    }

    const deleteFoodDetails = async (foodId: number) =>  {
        try {
            const res = await axios.delete(`http://localhost:8080/api/foods/${foodId}`);
            console.log("Response delete: ", res.data);
            
            setFoods(res.data);
            fetchAllData();
        } catch (error) {
            console.log("Not able to delete Food details");
            
        }
    }

    return (
        <div className='food-container'>
            <div>
                <button onClick={addFoodDetails}>Add Food</button>
            </div>
            {
                foods && foods.map((f) => {
                    return <div key={f.fId} className='box-container' onClick={() => openFoodDetailsPage(f.fId)}>
                        <h1>{f.fName}</h1>
                        <p>{f.fDescription}</p>
                        <h3>Price: INR {f.fPrice}</h3>
                        <p>Quantity : {f.fQuantity}</p>
                        <div className='buttons'>
                            <button onClick={(e) => {e.stopPropagation();editFoodDetails(f.fId)}}>Edit</button>
                            <button onClick={(e) => {e.stopPropagation();deleteFoodDetails(f.fId)}}>Delete</button>
                        </div>
                    </div>
                })
            }
        </div>
    )
}

export default FoodList
