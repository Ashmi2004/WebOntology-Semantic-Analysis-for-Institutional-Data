// components/Navbar/index.js

import React from "react";
import {Nav,NavLink,Bars,NavMenu, NavBtn,NavBtnLink} from "./Menubar";

const Navbar = () => {
    return (
        <>
            
            <Nav>
                <h1 className="h1">Jignyasa</h1>
                <Bars />

                <NavMenu>
                    <NavLink to="/institute" >
                        Institute
                    </NavLink>
                    <NavLink to="/departments" >
                        Departments
                    </NavLink>
                    <NavLink to="/programmes">
                       Programmes
                    </NavLink>
                    <NavLink to="/eligibilty">
                        Eligibilty
                    </NavLink>
                    <NavLink to="/selectionProcedure">
                        Selection Procedure
                    </NavLink>
                    
                </NavMenu>
            </Nav>
        </>
    );
};

export default Navbar;
