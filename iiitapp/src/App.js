// filename -App.js

import React from "react";
import "./App.css";
import Navbar from "./components/Menubar";
import {
    BrowserRouter as Router,
    Routes,
    Route,
} from "react-router-dom";
import Dashboard from "./components/Tabs";
import Departments from "./components/Departments";
import Institute from "./components/Institute";
import Eligibilty from "./components/Eligibilty";
import Programmes from "./components/programmes";
import SelectionProcedure from "./components/SelectionProcedure";

function App() {
    return (
      
        <Router>
            <Navbar />
            <Routes>
                <Route path="/" element={<Institute />} />
                <Route path="/institute" element={<Institute />} />
                <Route path="/departments" element={<Departments />} />
                <Route
                    path="/eligibilty"
                    element={<Eligibilty/>}
                />
                <Route
                    path="/programmes"
                    element={<Programmes/>}
                />
                <Route
                    path="/selectionProcedure"
                    element={<SelectionProcedure/>}
                />
            </Routes>
        </Router>
    );
}

export default App;
