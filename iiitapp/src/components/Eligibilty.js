import React from "react";
import Tabs from "./Tabs";
import "../App.css";

const Eligibilty = () => {
    return (
        <div>
            {/* <h1>Dashboard</h1> */}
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

export default Eligibilty;
