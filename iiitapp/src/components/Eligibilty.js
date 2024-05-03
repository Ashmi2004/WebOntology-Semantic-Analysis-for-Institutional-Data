
import React, { useEffect, useState } from 'react';
import Tabs from "./Tabs";
import "../App.css";
import HttpService from '../services/HttpService';
import webServerUrl from '../configurations/WebServer';

function Eligibilty() {

  const [eligibilty, setEligibilty] = useState([]);

  const pageStyle = {
    backgroundColor: 'white',
    minHeight: '100vh',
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
      <div className="d-flex flex-row" style={{margin:'4%'}}>
           <table className="table table-bordered">
          <thead>
            <tr>
              <th scope="col">No.</th>
              <th scope="col">Program Name</th>
              <th scope="col">Eligibility</th>
            </tr>
          </thead>
        {iiitbElig && iiitbElig.map((eligibilty, index) => (
          <tbody key={index}>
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
        <div className="d-flex flex-row" style={{margin:'4%'}}>
            <table className="table table-bordered">
          <thead>
            <tr>
              <th scope="col">No.</th>
              <th scope="col">Program Name</th>
              <th scope="col">Eligibility</th>
            </tr>
          </thead>
        {iiithElig && iiithElig.map((eligibilty, index) => (
          <tbody key={index}>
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
    const iiitdElig=eligibilty["iiitd"];
    return(
        <div className="d-flex flex-row" style={{margin:'4%'}}>
            <table className="table table-bordered">
          <thead>
            <tr>
              <th scope="col">No.</th>
              <th scope="col">Program Name</th>
              <th scope="col">Eligibility</th>
            </tr>
          </thead>
        {iiitdElig && iiitdElig.map((eligibilty, index) => (
          <tbody key={index}>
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
