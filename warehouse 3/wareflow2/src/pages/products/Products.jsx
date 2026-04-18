import React, { useState, useEffect } from "react";
import ProductCard from "../../components/ProductCard";
import Sidebar from "../../components/Sidebar";
import Topbar from "../../components/Topbar";

function Products({ role }) {
  const [data, setData] = useState([]);

  useEffect(() => {
    const getProducts = async () => {
      try {
        const res = await fetch("http://localhost:8080/api/products/getproducts");
        const items = await res.json();
        setData(items);
      } catch (err) {
        console.error("Error fetching products:", err);
      }
    };

    getProducts(); // ✅ IMPORTANT
  }, []);

  return (
    <div className="" >
    <Sidebar role={role}/>
    <Topbar role={role} />
    <div className=" absolute inset-0 left-70 top-40 p-6 flex flex-col gap-5 ">
      <h1 className="text-2xl font-bold mb-6">Products</h1>

      <div className="flex flex-wrap gap-6"> 
        {data.length > 0 ? (
          data.map((p) => (
            <ProductCard
              key={p.id}
              productName={p.productName}
              category={p.category}
              price={p.price}
              client={p.client.companyName}
            />
          ))
        ) : (
          <p className="text-gray-500 ">No products available</p>
        )}
      </div>

    </div>
    </div>

  );
}

export default Products;