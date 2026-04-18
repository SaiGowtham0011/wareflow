import Sidebar from "../../components/Sidebar";
import Topbar from "../../components/Topbar";
import { useEffect, useState } from "react";
import API from "../../services/api";
import { Navigate } from "react-router-dom";
function StaffDashboard({role}) {
  const [products, setProducts] = useState([]);
  const [total,setTotal] = useState(50)
  const [completed,setCompleted] = useState(18);
  const increment = () =>{
    setTotal(total + 1);
  }
  const decrement = () =>{
    setCompleted(completed + 1);
  }
  useEffect(() => {
    API.get("/products/getproducts")
      .then(res => setProducts(res.data))
      .catch(err => console.error(err));
  }, []);
 if (role === "wrong") {
  return <Navigate to="/" />;
}
  if(role === "CLIENT"){
  return(
      <h1>You are not Authorized to View this page</h1>
  )
  }
  return (
    <>
    <Sidebar role={role}/>
    <Topbar role={role}/>
      <div className="main ml-64 mt-16 p-6 bg-gray-100 min-h-screen ">

  <h1 className="text-3xl font-bold mb-6">Staff Dashboard</h1>

  {/* 🔹 TASK SECTION */}
  <div className="bg-white rounded-2xl shadow-md p-6 mb-6 h-[40%]">
    <h1 className="text-2xl font-semibold mb-4">Today's Tasks : {total}</h1>

    <div className="flex gap-6 mb-4">
      <div className="bg-green-100 text-green-700 px-4 py-2 rounded-lg font-medium">
        Completed: {completed}
      </div>
      <div className="bg-yellow-100 text-yellow-700 px-4 py-2 rounded-lg font-medium">
        Pending: {total - completed}
      </div>
    </div>

    <div className="flex gap-6">

      <div className="bg-gray-50 p-4 rounded-xl shadow flex justify-between items-center w-60">
        <span className="font-medium">Receiving</span>
        <button 
          onClick={decrement}
          className="bg-blue-500 text-white px-3 py-1 rounded-lg hover:bg-blue-600"
        >
          Done
        </button>
      </div>

      <div className="bg-gray-50 p-4 rounded-xl shadow flex justify-between items-center w-60">
        <span className="font-medium">Shipping</span>
        <button 
          onClick={decrement}
          className="bg-blue-500 text-white px-3 py-1 rounded-lg hover:bg-blue-600"
        >
          Done
        </button>
      </div>

    </div>
  </div>

  {/* 🔹 PRODUCTS SECTION */}
  <div className="bg-white rounded-2xl shadow-md p-6">
    <h2 className="text-xl font-semibold mb-4">Products</h2>

    <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
      {products.map(p => (
        <div 
          key={p.id}
          className="bg-gray-50 p-4 rounded-xl shadow hover:shadow-lg transition"
        >
          <h3 className="text-lg font-bold">{p.productName}</h3>
          <p className="text-gray-500 text-sm">Quantity: {p.quantity}</p>
        </div>
      ))}
    </div>
  </div>

</div>
    </>
  );
}

export default StaffDashboard;