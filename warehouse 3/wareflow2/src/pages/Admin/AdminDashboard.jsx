import Sidebar from "../../components/Sidebar";
import Topbar from "../../components/Topbar";
import Card from "../../components/Card";
import Table from "../../components/Table";
import "./Admin.css";
import { Navigate } from "react-router-dom";
import { useEffect, useState } from "react";
import API from "../../services/api";

function AdminDashboard({role }) {
  const [staff, setStaff] = useState([]);
  const [clients, setClients] = useState([]);

  useEffect(() => {
    API.get("/staff/getstaff").then(res => setStaff(res.data));
    API.get("/clients/getcompanies").then(res => setClients(res.data));
  }, []);

if (role === "wrong") {
  return <Navigate to="/" />;
}
  if(role != "ADMIN"){
    return (
      <h1>You are not Authorized to View this page</h1>
    )
  }

  return (
  
    <>
      <Sidebar role={role} />
      <Topbar role={role} />

      <div className="main">
        <div className="cards">
          <Card title="Total Staff" value={staff.length} />
          <Card title="Total Clients" value={clients.length} />
        </div>

        <h2>Staff</h2>
        <Table
          data={staff}
          columns={["name", "designation"]}
        />

        <h2>Clients</h2>
        <Table
          data={clients}
          columns={["companyName"]}
        />
      </div>
    </>
  );
}

export default AdminDashboard;