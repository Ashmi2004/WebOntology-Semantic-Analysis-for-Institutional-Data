// components/Navbar/index.js

import React from "react";
import {Nav,NavLink,Bars,NavMenu, NavBtn,NavBtnLink} from "./Menubar";

const Navbar = () => {
    return (
        <>
            <Nav>
                <Bars />

                <NavMenu>
                    <NavLink to="/about" >
                        About
                    </NavLink>
                    <NavLink to="/dashboard" >
                        Dashboard
                    </NavLink>
                    <NavLink to="/programmes" activeStyle>
                       Programmes
                    </NavLink>
                    <NavLink to="/eligibilty" activeStyle>
                        Eligibilty
                    </NavLink>
                    
                </NavMenu>
            </Nav>
        </>
    );
};

export default Navbar;
