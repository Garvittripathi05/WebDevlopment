
import Navbar from "./components/Navbar";
import Product from "./components/Product";

function App() {
  return (
    <div className="min-h-screen bg-blue-600">

      <Navbar />

      <div className="text-center text-white py-20">
        <h1>
          Welcome To MY STORE

        </h1>
        

        <p className="mt-4 text-lg">
       

        <div className="flex justify-center gap-8 flex-wrap">
          <Product pdtName="Laptop" price="45000" />
          <Product pdtName="Mobile" price="15000" />
          <Product pdtName="Headphones" price="2000" />
        </div>
      </div>
      

    </div>
  );
}

export default App;
