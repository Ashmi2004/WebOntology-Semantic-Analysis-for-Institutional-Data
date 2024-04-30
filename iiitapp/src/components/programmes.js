// pages/annual.js
import React from "react";
import Tabs from "./Tabs";
import "../App.css";

const Programmes = () => {
    
    return (
        <div>
            {/* <div className="title"> 
                <h1 className='h1'>Programmes offered!</h1> 
            </div>  */}
            <Tabs>
                <div label="IIIT Bangalore">
                    IIIT <em>Bangalore</em>!
                </div>
                <div label="IIIT H">
                    IIIT <em>Hyderabad</em>!
                </div>
                <div label="IIIT D">
                    IIIT <em>Delhi</em>!
                </div>
            </Tabs>
        </div>
    );
};

export default Programmes;
