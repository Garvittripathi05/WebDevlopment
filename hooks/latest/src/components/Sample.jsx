import { useState } from "react";

const Sample = () => {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  function handleLogin(e) {
    e.preventDefault();
    alert("Login Successful!");
    console.log(email, password);
  }

  return (
    <div className="min-h-screen flex items-center justify-center bg-gray-100">

      <div className="bg-white p-8 rounded-xl shadow-lg w-96">

        <h1 className="text-3xl font-bold text-center mb-6">
          Login Page
        </h1>

        <form onSubmit={handleLogin}>

          <input
            type="email"
            placeholder="Enter Email"
            className="border p-3 w-full rounded-lg mb-4"
            value={email}
            onChange={(e) => setEmacdil(e.target.value)}
            required
          />

          <input
            type="password"
            placeholder="Enter Password"
            className="border p-3 w-full rounded-lg mb-4"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />

          <button
            type="submit"
            className="bg-blue-600 text-white p-3 w-full rounded-lg"
          >
            Login
          </button>

        </form>

      </div>
    </div>
  );
};

export default Sample;