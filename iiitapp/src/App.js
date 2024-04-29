// filename -App.js

import React from "react";
import "./App.css";
import Navbar from "./components/Menubar";
import {
    BrowserRouter as Router,
    Routes,
    Route,
} from "react-router-dom";
import Dashboard from "./components/Dashboard";
import About from "./components/about";
import Eligibilty from "./components/Eligibilty";
import Programmes from "./components/programmes";

function App() {
    return (
      
        <Router>
            <Navbar />
            <Routes>
                <Route path="/dashboard" element={<Dashboard />} />
                <Route path="/about" element={<About />} />
                <Route
                    path="/eligibilty"
                    element={<Eligibilty/>}
                />
                <Route
                    path="/programmes"
                    element={<Programmes/>}
                />
            </Routes>
        </Router>
    );
}

export default App;
