// pages/annual.js

import React from "react";
import Tabs from "./Tabs";
import "../App.css";

const Programmes = () => {
    return (
        <div
            // style={{
            //     display: "flex",
            //     justifyContent: "centre",
            //     alignItems: "centre",
            //     height: "100vh",
            // }}
        >
            <h1>Programmes offered!</h1>
            <Tabs>
            <div label="IIIT B">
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
