import { BrowserRouter, Routes, Route, Link } from "react-router-dom";
import Login from "./pages/Login";
import AdminDashboard from "./pages/Admin/AdminDashboard";
import StaffDashboard from "./pages/Staff/StaffDashboard";
import ClientDashboard from "./pages/Client/ClientDashboard";
import Products from "./pages/products/Products";
import CreateProduct from "./pages/Client/CreateProduct";
import { useState } from "react";

function App() {
  const [role, setRole] = useState("wrong");
    const [company, setCompany] = useState("");

  return (
    <BrowserRouter>
      <Routes>
      <Route path="/" element={<Login role={role} setRole={setRole} setCompany={setCompany}/>} />
      <Route path="/admin" element={<AdminDashboard role={role} />} />
      <Route path="/admin/staff" element={<StaffDashboard role={role} company={company} />} />
      <Route path="/admin/client" element={<ClientDashboard role={role} />} />
      <Route path="/admin/products" element={<Products role={role} />} />
      <Route path="/products" element={<Products role={role} />} />
      <Route path="/createproduct" element={<CreateProduct role={role} company={company} setCompany={setCompany} />} />

      <Route path="/admin/clients/products" element={<ClientDashboard role={role} company={company} />} />
      <Route path="/staff" element={<StaffDashboard role={role} />} />
      <Route path="/client" element={<ClientDashboard role={role} company={company} />} />
    </Routes>

    </BrowserRouter>
   
  );
}

export default App;