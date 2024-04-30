// import React from "react";
// import Tabs from "./Tabs";
// import "../App.css";

// function Eligibilty () {

//     const [eligibilty, setEligibilty] = useState([]);

//     const pageStyle = {
//       backgroundColor: '#E0FFFF', // bg-cyan-100 color
//       minHeight: '100vh' // Ensure the content fills the entire viewport height
//     };

//     return (
//         <div>
//             {/* <h1>Dashboard</h1> */}
//             <Tabs>
//                 <div label="IIIT Bangalore">
//                     IIIT <em>Bangalore</em>!
//                 </div>
//                 <div label="IIIT H">
//                     IIIT <em>Hyderabad</em>!
//                 </div>
//                 <div label="IIIT D">
//                     IIIT <em>Delhi</em>!
//                 </div>
//             </Tabs>
//         </div>
//     );
// }

// export default Eligibilty;



import React, { useEffect, useState } from 'react';
import Tabs from "./Tabs";
import "../App.css";
import HttpService from '../services/HttpService';
import webServerUrl from '../configurations/WebServer';

function Eligibilty() {

  const [eligibilty, setEligibilty] = useState([]);

  const pageStyle = {
    backgroundColor: 'white',
  };
  
  useEffect(() => {
    const fetchDepartments = async () => {
      try {
        const url = webServerUrl + "/eligibility";
        const response = await HttpService('GET', url);
        console.log(response);
        // Assuming response.data contains department information
        setEligibilty(response.data);
      } catch (error) {
        console.error("Error fetching eligibilty:", error);
      }
    };

    fetchDepartments();
  }, []); 

  
  const renderIIITBEligibilty = () => {

    const iiitbElig = eligibilty["iiitb"];
    return (
      <div className="d-flex flex-row">
           <table class="table table-bordered">
          <thead>
            <tr>
              <th scope="col">No.</th>
              <th scope="col">Program Name</th>
              <th scope="col">Eligibility</th>
            </tr>
          </thead>
        {iiitbElig && iiitbElig.map((eligibilty, index) => (
          <tbody>
            <tr>
              <th scope="row">{index}</th>
              <td>{eligibilty.programmeName}</td>
              <td>{eligibilty.eligibility}</td>
            </tr>
          </tbody>
      
        ))}
          </table>
      </div>
    );
  };

  const renderIIITHEligibilty = () => {
    const iiithElig=eligibilty["iiith"];
    return(
        <div className="d-flex flex-row">
            <table class="table table-bordered">
          <thead>
            <tr>
              <th scope="col">No.</th>
              <th scope="col">Program Name</th>
              <th scope="col">Eligibility</th>
            </tr>
          </thead>
        {iiithElig && iiithElig.map((eligibilty, index) => (
          <tbody>
            <tr>
              <th scope="row">{index}</th>
              <td>{eligibilty.programmeName}</td>
              <td>{eligibilty.eligibility}</td>
            </tr>
          </tbody>
      
        ))}
          </table>
      </div>
    );
  };

  const renderIIITDEligibilty = () => {
  };

  return (
    <div style={pageStyle}>
      <Tabs>
        <div label="IIIT Bangalore">
          {renderIIITBEligibilty()}
        </div>
        <div label="IIIT H">
          {renderIIITHEligibilty()}
        </div>
        <div label="IIIT D">
          {renderIIITDEligibilty()}
        </div>
      </Tabs>
    </div>
  );
}

export default Eligibilty;
