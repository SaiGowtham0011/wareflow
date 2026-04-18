import "./Topbar.css";

function Topbar({role}) {
  return (
    <div className="topbar">
      <h3>Warehouse Management</h3>
      <span>{role}</span>
    </div>
  );
}

export default Topbar;