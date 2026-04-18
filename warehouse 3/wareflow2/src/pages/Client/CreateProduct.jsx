import React, { useState } from "react";
import Sidebar from "../../components/Sidebar";
import Topbar from "../../components/Topbar";
import { Navigate } from "react-router-dom";

const CreateProduct = ({ role, company , setCompany}) => {
  const [form, setForm] = useState({
    productName: "",
    sku: "",
    category: "CLOTHING",
    price: "",
    quantity: "",
    reorderLevel: "",
  });

  if (role === "wrong" || role != "CLIENT") {
    return <Navigate to="/" />;
  }

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };
const handleSubmit = async (e) => {
  e.preventDefault();

  try {
    // 1. Fetch the ID
    const response = await fetch(`http://localhost:8080/api/clients/${company}/id`);
    if (!response.ok) throw new Error("Could not find Client ID");
    
    const data = await response.json(); 
    
    // 2. Extract the number safely
    const clientId = typeof data === 'object' ? data.id : data;

    // 3. Construct payload with strict Types
    const payload = {
      productName: form.productName,
      sku: form.sku,
      category: form.category.toUpperCase(),
      price: parseFloat(form.price),
      quantity: parseInt(form.quantity),
      reorderLevel: parseInt(form.reorderLevel),
      client: {
        id: Number(clientId), // 👈 Ensure this is a Number, not a String
      },
    };

    console.log("SENDING TO BACKEND:", JSON.stringify(payload, null, 2));

    const res = await fetch("http://localhost:8080/api/products/addproducts", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload),
    });

    if (res.ok) {
      alert("Product added successfully! ✅");
    } else {
      const errorData = await res.json();
      alert(`Backend Error: ${errorData.message}`);
    }

  } catch (err) {
    console.error(err);
    alert("Request failed: " + err.message);
  }
};
  return (
    <>
      <Sidebar role={role} />
      <Topbar role={role} />

      <div className=" absolute left-70 top-40 ml-64 mt-16 p-6 bg-gray-100 min-h-screen">
        
        <h1 className="text-3xl font-bold mb-6">Create Product</h1>

        <div className="bg-white p-6 rounded-2xl shadow-md max-w-lg">

          {/* Company */}
          <div className="mb-4">
            <label className="text-gray-600 text-sm">Company</label>
            <input
              value={company}
              disabled
              className="w-full mt-1 p-2 border rounded-lg bg-gray-100"
            />
          </div>

          {/* Form */}
          <form onSubmit={handleSubmit} className="space-y-4">

            <input
              type="text"
              name="productName"
              placeholder="Product Name"
              onChange={handleChange}
              className="w-full p-2 border rounded-lg"
              required
            />

            <input
              type="text"
              name="sku"
              placeholder="SKU"
              onChange={handleChange}
              className="w-full p-2 border rounded-lg"
              required
            />

            <select
              name="category"
              onChange={handleChange}
              className="w-full p-2 border rounded-lg"
            >
              <option value="CLOTHING">CLOTHING</option>
              <option value="ELECTRONICS">ELECTRONICS</option>
            </select>

            <input
              type="number"
              name="price"
              placeholder="Price"
              onChange={handleChange}
              className="w-full p-2 border rounded-lg"
              required
            />

            <input
              type="number"
              name="quantity"
              placeholder="Quantity"
              onChange={handleChange}
              className="w-full p-2 border rounded-lg"
              required
            />

            <input
              type="number"
              name="reorderLevel"
              placeholder="Reorder Level"
              onChange={handleChange}
              className="w-full p-2 border rounded-lg"
              required
            />

            <button
              type="submit"
              className="create-product px-5 py-2 text-2xl "
            >
              Create Product
            </button>

          </form>
        </div>
      </div>
    </>
  );
};

export default CreateProduct;