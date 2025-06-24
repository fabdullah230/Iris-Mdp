import './Header.scss';
import AuthButton from '../Buttons/AuthButton';
import NavButton from '../Buttons/NavButton';
import irisImage from './iris.jpeg';
import arrowImage from '../../assets/icons/down-arrow-white.png'
import React, { useState } from 'react';



interface HeaderProps {

}

const Header: React.FunctionComponent<HeaderProps> = () => {
    const [showDropdown, setShowDropdown] = useState(false);
  
    const handleTradeButtonHover = () => {
      setShowDropdown(true);
    };
  
    const handleTradeButtonLeave = () => {
      setShowDropdown(false);
    };
  
    return (
      <header className="header">
        <img className="logo" src={irisImage} alt="Iris" />
  
        <div className="content-container">
          <div className="nav-container">
            <div 
                className="dropdown"
                onMouseEnter={handleTradeButtonHover} 
                onMouseLeave={handleTradeButtonLeave}>
                <div className="nav-button-container">
                    <div className={`nav-button ${showDropdown ? 'active' : ''}`}>Trade</div>
                    <div className={`arrow-img-container ${showDropdown ? 'rotate' : ''}`}>
                      <img className="arrow-image" src={arrowImage} alt="Arrow"></img>
                    </div>
                </div>
                {showDropdown && (
                    <div className="dropdown-content">
                    <a href="#">SPOT</a>
                    <a href="#">Futures</a>
                    <a href="#">Margin</a>
                    </div>
                )}
            </div>
            <div className="nav-button-container">
                <div className='nav-button'>Orders</div>
            </div>
            <div className="nav-button-container">
                <div className='nav-button'>Portfolio</div>
            </div>
          </div>
          <div className="auth-container">
            <AuthButton backgroundcolor="#555" textcolor="#fff">
              Login
            </AuthButton>
            <AuthButton backgroundcolor="#567f9c" textcolor="#fff">
              Signup
            </AuthButton>
          </div>
        </div>
      </header>
    );
  };
  
  export default Header;
