import "./Sidebar.css";
import { Link } from "react-router-dom";
import logo from "../assets/logo.png";

function Sidebar({role}) {
  return (
    <div className="sidebar">
    <img src={logo} alt="WareFlow Logo" className="logo" />
      <nav>
        
        {role === "ADMIN" && (
          <Link to="/admin">Dashboard</Link>
        )}
        {role === "STAFF" && (
          <Link to="/staff">Dashboard</Link>
        )}
        {role === "CLIENT" && (
          <Link to="/client">Dashboard</Link>
        )}
        {role === "ADMIN" && (
          <Link to="/admin/staff">Staff</Link>
        )}
        {role === "ADMIN" && (
          <Link to="/admin/products">Products</Link>
        )}
        {role === "STAFF" && (
          <Link to="/products">Products</Link>
        )}

        
      </nav>
      <div>
        <Link to="/" className="hover:scale-110 transition-transform "  >Logout</Link>
      </div>
    </div>
  );
}

export default Sidebar;