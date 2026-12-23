
function Product(props) {
  return (
    <div className="bg-white border rounded-xl shadow-lg p-8 w-64 text-center">

      <h2 className="text-2xl font-bold text-blue-700">
        {props.pdtName}
      </h2>

      <p className="text-gray-600 my-4">
        Price: ₹{props.price}
      </p>

      <button className="bg-blue-600 text-white px-5 py-2 rounded-lg hover:bg-blue-800">
        Add To Cart
      </button>

    </div>
  );
}

export default Product;
