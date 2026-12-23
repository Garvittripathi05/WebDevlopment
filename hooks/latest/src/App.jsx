
import { useState } from "react";
import Sample from "./sample";

const App = () => {
  const [text, setText] = useState("");

  function taketext(e) {
    setText(e.target.value);
  }

  return (
    <>
      <div>App</div>

      <input
        type="text"
        name="sometext"
        id="sometext"
        className="border"
        onChange={taketext}
      />

      <p>{text}</p>

      <Sample />
    </>
  );
};

export default App;