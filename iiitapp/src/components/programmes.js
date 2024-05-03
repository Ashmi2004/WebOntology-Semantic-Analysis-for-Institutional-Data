
import React, { useEffect, useState } from 'react';
import Tabs from "./Tabs";
import "../App.css";
import HttpService from '../services/HttpService';
import webServerUrl from '../configurations/WebServer';

function Programmes() {

  const [Prog, setProg] = useState([]);

  const pageStyle = {
    backgroundColor: 'white',
  };
  
  useEffect(() => {
    const fetchDepartments = async () => {
      try {
        const url = webServerUrl + "/programmes";
        const response = await HttpService('GET', url);
        console.log(response);
        setProg(response.data);
      } catch (error) {
        console.error("Error fetching Prog:", error);
      }
    };

    fetchDepartments();
  }, []); 

  
  const renderIIITBProg = () => {

    const iiitbProg = Prog["iiitb"];
    return (
      <div className="d-flex flex-row">
           <table className="table table-bordered">
          <thead>
            <tr>
              <th scope="col">No.</th>
              <th scope="col">Program Name</th>
              <th scope="col">Duration</th>
              <th scope="col">Credit Requirements</th>
              <th scope="col">Course Fees</th>
              <th scope="col">Program Intake</th>
              <th scope="col">Scholar Type</th>

            </tr>
          </thead>
        {iiitbProg && iiitbProg.map((Prog, index) => (
          <tbody key={index}>
            <tr>
              <th scope="row">{index}</th>
              <td>{Prog.programmeName}</td>
              <td>{Prog.programmeDuration}</td>
              <td>{Prog.courseCredits}</td>
              <td>{Prog.courseFees}</td>
              <td>{Prog.programmeInTake}</td>
              <td>{Prog.scholarType}</td>
            </tr>
          </tbody>
      
        ))}
          </table>
      </div>
    );
  };

  const renderIIITHProg = () => {
    const iiithProg=Prog["iiith"];
    return(
        <div className="d-flex flex-row">
            <table className="table table-bordered">
          <thead>
            <tr>
            <th scope="col">No.</th>
              <th scope="col">Program Name</th>
              <th scope="col">Duration</th>
              <th scope="col">Credit Requirements</th>
            </tr>
          </thead>
        {iiithProg && iiithProg.map((Prog, index) => (
          <tbody key={index}>
            <tr>
              <th scope="row">{index}</th>
              <td>{Prog.programmeName}</td>
              <td>{Prog.programmeDuration}</td>
              <td>{Prog.courseCredits}</td>
            </tr>
          </tbody>
      
        ))}
          </table>
      </div>
    );
  };

  const renderIIITDProg = () => {
    const iiitdProg=Prog["iiitd"];
    return(
        <div className="d-flex flex-row">
            <table className="table table-bordered">
          <thead>
            <tr>
            <th scope="col">No.</th>
              <th scope="col">Program Name</th>
              <th scope="col">Duration</th>
              <th scope="col">Credit Requirements</th>
            </tr>
          </thead>
        {iiitdProg && iiitdProg.map((Prog, index) => (
          <tbody key={index}>
            <tr>
              <th scope="row">{index}</th>
              <td>{Prog.programmeName}</td>
              <td>{Prog.programmeDuration}</td>
              <td>{Prog.courseCredits}</td>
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
          {renderIIITBProg()}
        </div>
        <div label="IIIT H">
          {renderIIITHProg()}
        </div>
        <div label="IIIT D">
          {renderIIITDProg()}
        </div>
      </Tabs>
    </div>
  );
}

export default Programmes;
