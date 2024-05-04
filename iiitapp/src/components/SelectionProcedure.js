
import React, { useEffect, useState } from 'react';
import Tabs from "./Tabs";
import "../App.css";
import HttpService from '../services/HttpService';
import webServerUrl from '../configurations/WebServer';

function SelectionProcedure() {

  const [SelProc, setSelProc] = useState([]);

  const pageStyle = {
    backgroundColor: 'white',
  };
  
  useEffect(() => {
    const fetchDepartments = async () => {
      try {
        const url = webServerUrl + "/selectionProcedure";
        const response = await HttpService('GET', url);
        console.log(response);
        setSelProc(response.data);
      } catch (error) {
        console.error("Error fetching SelProc:", error);
      }
    };

    fetchDepartments();
  }, []); 

  
  const renderIIITBSelProc = () => {

    const iiitbSelec = SelProc["iiitb"];
    return (
      <div className="d-flex flex-row" style={{margin:'4%'}}>
           <table className="table table-bordered">
          <thead className='thead-dark'>
            <tr >
              <th scope="col">No.</th>
              <th scope="col">Program Name</th>
              <th scope="col">Application Url</th>
              <th scope="col">Application Start Date</th>
              <th scope="col">Application End Date</th>
              <th scope="col">Application Fees</th>

            </tr>
          </thead>
        {iiitbSelec && iiitbSelec.map((SelProc, index) => (
          <tbody key={index}>
            <tr>
              <th scope="row">{index}</th>
              <td>{SelProc.programmeName}</td>
              <td>{SelProc.applicationURL}</td>
              <td>{SelProc.StartDate}</td>
              <td>{SelProc.Deadline}</td>
              <td>{SelProc.applicationFees}</td>
            </tr>
          </tbody>
      
        ))}
          </table>
      </div>
    );
  };

  const renderIIITHSelProc = () => {
    const iiithSelec=SelProc["iiith"];
    return(
        <div className="d-flex flex-row" style={{margin:'4%'}}>
            <table className="table table-bordered">
          <thead>
            <tr>
            <th scope="col">No.</th>
              <th scope="col">Program Name</th>
              <th scope="col">Exam Name</th>
              <th scope="col">Application Url</th>
              <th scope="col">Application Start Date</th>
              <th scope="col">Application End Date</th>
              <th scope="col">Application Fees</th>
            </tr>
          </thead>
        {iiithSelec && iiithSelec.map((SelProc, index) => (
          <tbody key={index}>
            <tr>
              <th scope="row">{index}</th>
              <td>{SelProc.programmeName}</td>
              <td>{SelProc.examName}</td>
              <td>{SelProc.applicationURL}</td>
              <td>{SelProc.StartDate}</td>
              <td>{SelProc.Deadline}</td>
              <td>{SelProc.applicationFees}</td>
            </tr>
          </tbody>
      
        ))}
          </table>
      </div>
    );
  };

  const renderIIITDSelProc = () => {
    const iiitdSelec=SelProc["iiitd"];
    return(
        <div className="d-flex flex-row" style={{margin:'4%'}}>
            <table className="table table-bordered">
          <thead>
            <tr>
            <th scope="col">No.</th>
              <th scope="col">Program Name</th>
              <th scope="col">Exam Details</th>
              <th scope="col">Application Url</th>
              <th scope="col">Application Start Date</th>
              <th scope="col">Application End Date</th>
              <th scope="col">Application Fees</th>
            </tr>
          </thead>
        {iiitdSelec && iiitdSelec.map((SelProc, index) => (
          <tbody key={index}>
            <tr>
              <th scope="row">{index}</th>
              <td>{SelProc.programmeName}</td>
              <td>{SelProc.examName}</td>
              <td>{SelProc.applicationURL}</td>
              <td>{SelProc.StartDate}</td>
              <td>{SelProc.Deadline}</td>
              <td>{SelProc.applicationFees}</td>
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
          {renderIIITBSelProc()}
        </div>
        <div label="IIIT H">
          {renderIIITHSelProc()}
        </div>
        <div label="IIIT D">
          {renderIIITDSelProc()}
        </div>
      </Tabs>
    </div>
  );
}

export default SelectionProcedure;
