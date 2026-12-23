
function Navbar() {
  return (
    <nav className="bg-blue-900 text-white px-8 py-5 flex justify-between items-center">

      <h1 className="text-3xl font-bold">
        MY STORE
      </h1>

      <div className="flex gap-8">
        <a href="#" className="hover:text-yellow-300">Home</a>
        <a href="#" className="hover:text-yellow-300">Products</a>
        <a href="#" className="hover:text-yellow-300">About</a>
        <a href="#" className="hover:text-yellow-300">Contact</a>
      </div>

    </nav>
  );
}

export default Navbar;
