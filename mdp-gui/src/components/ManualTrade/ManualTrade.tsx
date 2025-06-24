import './ManualTrade.scss'
interface ManualTradeProps {
    
}
 
const ManualTrade: React.FunctionComponent<ManualTradeProps> = () => {
    return ( 
        <>
        <div className="ManualTrade">
            <div className="container-title">
                <div className="title">Manual Trade</div>
            </div>
            <div className="body">
                <div className="box-1"></div>
                <div className="text">
                    <span className="login">Login</span> or <span className="sign-up">Sign Up</span> to access
                </div>           
                <div className="box-2"></div>
                <div className="box-1"></div>
                <div className="box-1"></div>
            </div>
        </div>
        </>
     );
}
 
export default ManualTrade;