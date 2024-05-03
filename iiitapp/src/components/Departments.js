import React, { useEffect, useState } from 'react';
import Tabs from "./Tabs";
import "../App.css";
import HttpService from '../services/HttpService';
import webServerUrl from '../configurations/WebServer';

function Departments() {

  const [dept, setDept] = useState([]);

  const pageStyle = {
    backgroundColor: '#E0FFFF', // bg-cyan-100 color
    minHeight: '100vh' // Ensure the content fills the entire viewport height
  };
  
  useEffect(() => {
    const fetchDepartments = async () => {
      try {
        const url = webServerUrl + "/departments";
        const response = await HttpService('GET', url);
        console.log(response);
        // Assuming response.data contains department information
        setDept(response.data);
      } catch (error) {
        console.error("Error fetching departments:", error);
      }
    };

    fetchDepartments();
  }, []); // Empty dependency array ensures this effect runs only once on component mount

  // Function to render only IIIT Bangalore departments
  const renderIIITBDepts = () => {
    // Filter only the iiitb departments
    const iiitbDepts = dept["iiitb"];

    // Render department data for IIIT Bangalore
    return (
      <div className="d-flex flex-row">
        {/* Map over iiitbDepts array and render department cards */}
        {iiitbDepts && iiitbDepts.map((department, index) => (
          <div key={index} className="mb-3" style={{margin:'2%'}}>
            <div className="card" style={{ width: '25rem', marginLeft: '2%', border: '2px solid #006666' }}>
              <div className="card-body">
                <h6 className="card-title">{department.DeptName}</h6>
                {/* Optionally, render other department details */}
              </div>
            </div>
          </div>
        ))}
      </div>
    );
  };

  const renderIIITHDepts = () => {
    // Render department data for IIIT Hyderabad
    const iiithDepts=dept["iiith"];
    return(
      <div className="d-flex flex-row flex-wrap">
      {/* Map over iiithDepts array and render department cards */}
        {iiithDepts && iiithDepts.map((department, index) => (
          <div key={index} className="mb-3" style={{ margin: '2%', maxWidth: '33.33%' }}>
            <div className="card" style={{ width: '25rem', marginLeft: '2%', border: '2px solid #006666' }}>
              <div className="card-body">
                <h6 className="card-title">{department.DeptName}</h6>
                {/* Optionally, render other department details */}
              </div>
            </div>
          </div>
        ))}
      </div>
    );
  };

  const renderIIITDDepts = () => {
    // Render department data for IIIT Delhi
    const iiitdDepts=dept["iiitd"];
    return(
      <div className="d-flex flex-row flex-wrap">
      {/* Map over iiithDepts array and render department cards */}
        {iiitdDepts && iiitdDepts.map((department, index) => (
          <div key={index} className="mb-3" style={{ margin: '2%', maxWidth: '33.33%' }}>
            <div className="card" style={{ width: '25rem', marginLeft: '2%', border: '2px solid #006666' }}>
              <div className="card-body">
                <h6 className="card-title">{department.DeptName}</h6>
                {/* Optionally, render other department details */}
              </div>
            </div>
          </div>
        ))}
      </div>
    );
  };

  return (
    <div style={pageStyle}>
      <Tabs>
        <div label="IIIT Bangalore">
          {renderIIITBDepts()}
        </div>
        <div label="IIIT H">
          {renderIIITHDepts()}
        </div>
        <div label="IIIT D">
          {renderIIITDDepts()}
        </div>
      </Tabs>
    </div>
  );
}

export default Departments;
