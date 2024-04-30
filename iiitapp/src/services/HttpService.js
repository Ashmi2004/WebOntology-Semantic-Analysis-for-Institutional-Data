import axios from 'axios';

const HttpService = async(method,url) => {
    try{
        const response=await axios(
            {
                method:method,
                url:url,
            }
        )
        console.log(response);
        return response;
    }catch(error){
        console.log("threw error:")
        console.log(error.message)
        throw error.response || error; 
    }
      
}

// const handleHttpError =(error)=>{
//     if (error.response) {
//         if(error.response.status===401)
//             alert(error.response.data.message);
//         else
//             console.log(error.response.data.message);
//     } else {
//         console.log(error.message);
//     }
// }

export default HttpService