function ProductCard({ productName, category, price, client }) {
  return (
    <div className="bg-gray-200 shadow-lg rounded-2xl p-6 w-full max-w-xs hover:shadow-xl transition duration-300">
      
      {/* Product Name */}
      <h2 className="text-xl font-bold text-gray-800">
        {productName}
      </h2>

      {/* Details */}
      <div className="space-y-1 mt-2">
        <p className="text-sm text-gray-500">
          Category: <span className="font-medium text-gray-700">{category}</span>
        </p>

        <p className="text-sm text-gray-500">
          Client: <span className="font-medium text-gray-700">{client}</span>
        </p>
      </div>

      {/* Price */}
      <div className="text-lg font-semibold text-green-600 mt-4">
        ₹{price}
      </div>

    </div>
  );
}

export default ProductCard;