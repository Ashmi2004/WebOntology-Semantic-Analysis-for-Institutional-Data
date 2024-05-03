import React, { useEffect, useState } from 'react';
import Tabs from "./Tabs";
import "../App.css";
import HttpService from '../services/HttpService';
import webServerUrl from '../configurations/WebServer';

const Institute = () => {
    const [institute, setInstitute] = useState([]);

    const pageStyle = {
        backgroundColor: '#E0FFFF', // bg-cyan-100 color
        minHeight: '100vh' // Ensure the content fills the entire viewport height
    };

    useEffect(() => {
        const fetchInstitutes = async () => {
          try {
            const url = webServerUrl + "/institute";
            const response = await HttpService('GET', url);
            console.log(response);
            // Assuming response.data contains department information
            setInstitute(response.data);
          } catch (error) {
            console.error("Error fetching departments:", error);
          }
        };
    
        fetchInstitutes();
      }, []); // Empty dependency array ensures this effect runs only once on component mount

      const renderIIITBDetails=()=>{
        const iiitb = institute["iiitb"];
        if (!iiitb || iiitb.length === 0) {
            console.log("details not received yet")
            return null; // Return null if iiitb is undefined or empty
        }
        const { Name, address, emailAddress, phone } = iiitb[0]; // Assuming there's only one entry for iiitb

        return (
            <div>
                <h1 className="text-center" style={{marginTop:'2%'}}>{Name}</h1>
                <h5 style={{marginLeft:'5%',marginTop:'5%'}}>Reach out to us:</h5>
                <div className="d-flex" style={{marginLeft:'5%',marginTop:'2%'}}>
                    {/* Card for Location */}
                    <div className="card mx-2" style={{ width: "18rem"}}>
                        <div className="card-body">
                            <h5 className="card-title">Location</h5>
                            <p className="card-text">{address}</p>
                        </div>
                    </div>
                    {/* Card for Email Address */}
                    <div className="card mx-2" style={{ width: "18rem" }}>
                        <div className="card-body">
                            <h5 className="card-title">Email Address</h5>
                            <p className="card-text">{emailAddress}</p>
                        </div>
                    </div>
                    {/* Card for Phone */}
                    <div className="card mx-2" style={{ width: "18rem" }}>
                        <div className="card-body">
                            <h5 className="card-title">Phone</h5>
                            <p className="card-text">{phone}</p>
                        </div>
                    </div>
                </div>
            </div>
        )
      }

      const renderIIITHDetails=()=>{
        const iiith = institute["iiith"];
        if (!iiith || iiith.length === 0) {
            console.log("details not received yet")
            return null; // Return null if iiitb is undefined or empty
        }
        const { Name, address, emailAddress, phone } = iiith[0]; // Assuming there's only one entry for iiitb

        return (
            <div>
                <h1 className="text-center" style={{marginTop:'2%'}}>{Name}</h1>
                <h5 style={{marginLeft:'5%',marginTop:'5%'}}>Reach out to us:</h5>
                <div className="d-flex" style={{marginLeft:'5%',marginTop:'2%'}}>
                    {/* Card for Location */}
                    <div className="card mx-2" style={{ width: "18rem"}}>
                        <div className="card-body">
                            <h5 className="card-title">Location</h5>
                            <p className="card-text">{address}</p>
                        </div>
                    </div>
                    {/* Card for Email Address */}
                    <div className="card mx-2" style={{ width: "18rem" }}>
                        <div className="card-body">
                            <h5 className="card-title">Email Address</h5>
                            <p className="card-text">{emailAddress}</p>
                        </div>
                    </div>
                    {/* Card for Phone */}
                    <div className="card mx-2" style={{ width: "18rem" }}>
                        <div className="card-body">
                            <h5 className="card-title">Phone</h5>
                            <p className="card-text">{phone}</p>
                        </div>
                    </div>
                </div>
            </div>
        )
      }

      const renderIIITDDetails=()=>{
        const iiitd = institute["iiitd"];
        if (!iiitd || iiitd.length === 0) {
            console.log("details not received yet")
            return null; // Return null if iiitb is undefined or empty
        }
        const { Name, address, emailAddress, phone } = iiitd[0]; // Assuming there's only one entry for iiitb

        return (
            <div>
                <h1 className="text-center" style={{marginTop:'2%'}}>{Name}</h1>
                <h5 style={{marginLeft:'5%',marginTop:'5%'}}>Reach out to us:</h5>
                <div className="d-flex" style={{marginLeft:'5%',marginTop:'2%'}}>
                    {/* Card for Location */}
                    <div className="card mx-2" style={{ width: "18rem"}}>
                        <div className="card-body">
                            <h5 className="card-title">Location</h5>
                            <p className="card-text">{address}</p>
                        </div>
                    </div>
                    {/* Card for Email Address */}
                    <div className="card mx-2" style={{ width: "18rem" }}>
                        <div className="card-body">
                            <h5 className="card-title">Email Address</h5>
                            <p className="card-text">{emailAddress}</p>
                        </div>
                    </div>
                    {/* Card for Phone */}
                    <div className="card mx-2" style={{ width: "18rem" }}>
                        <div className="card-body">
                            <h5 className="card-title">Phone</h5>
                            <p className="card-text">{phone}</p>
                        </div>
                    </div>
                </div>
            </div>
        )
      }

    return (
        <div style={pageStyle}>
        {/* <h1>Dashboard</h1> */}
        <Tabs>
          <div label="IIIT Bangalore">
            {renderIIITBDetails()}
          </div>
          <div label="IIIT H">
            {renderIIITHDetails()}
          </div>
          <div label="IIIT D">
            {renderIIITDDetails()}
          </div>
        </Tabs>
      </div>
    );
};

export default Institute;