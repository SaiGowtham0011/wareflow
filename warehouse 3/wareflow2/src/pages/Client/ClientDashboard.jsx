import Sidebar from "../../components/Sidebar";
import Topbar from "../../components/Topbar";
import { useState, useEffect } from "react";
import { Navigate } from "react-router-dom";
import ProductCard from "../../components/ProductCard";
import { Link } from "react-router-dom";

function ClientDashboard({ role, company }) {
  const [products, setProducts] = useState([]);

  useEffect(() => {
    const fetchProducts = async () => {
      try {
        const res = await fetch(
          `http://localhost:8080/api/clients/${company}/products`
        );
        const data = await res.json();
        setProducts(data);
        console.log(data);
      } catch (err) {
        console.error("Error fetching products:", err);
      }
    };

    if (company) fetchProducts();
  }, [company]); // ✅ FIX

  if (role === "wrong") {
    return <Navigate to="/" />;
  }

  if (role === "STAFF") {
    return <h1>You are not Authorized to View this page</h1>;
  }

  return (
    <>
      <Sidebar role={role} />
      <Topbar role={role} />

      <div className=" absolute left-70 top-20 ml-64 mt-16 p-6 bg-gray-100 min-h-screen">
        <h1 className="text-3xl font-bold mb-6">Client Dashboard</h1>

          <h2 className="text-xl font-semibold mb-4">Products</h2>
        <div className="bg-white p-6 rounded-2xl shadow  " >

          <div className="flex flex-wrap gap-6">
            {products.length > 0 ? (
              products.map((p) => (
                <ProductCard
                  key={p.id}
                  productName={p.productName}
                  category={p.category}
                  price={p.price}
                  client={company}
                />
              ))
            ) : (
              <p className="text-gray-500">No products available</p>
            )}
          </div>
        </div>
        <div className=" absolute bottom-50 hover:scale-110 transition-transform " >
          <Link to="/createproduct" className="bg-gray-600 text-white text-2xl px-5 py-2 rounded-2xl hover:scale-110 transition-transform active:bg-green-700 " >CreateProduct</Link>
        </div>
      </div>
    </>
  );
}

export default ClientDashboard;