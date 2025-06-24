import './Header.scss';
import logo from './iris.jpeg';

const Header = () => {
    return (
        <div className="header">
            <div className="header-container">
                <div className="logo-container">
                    <img src={logo} alt="Logo" className="logo" />
                    <span className="platform-title">Market Data Platform</span>
                </div>
            </div>
        </div>
    );
};

export default Header;