import { useState } from "react";
import Child1 from "./Child1";

const Parent = () => {
  const [info, setInfo] = useState("");
  return (
    <div>
      <h1>Parent</h1>
      <button onClick={() => setInfo("kliknięto "+Math.random())}>Wyślij info</button>
      <section>
        <Child1 content="ala ma kota" data={new Date()} />
        <Child1 content="gggggg" />
        <Child1 content="gggggg" klik={info} />
      </section>
    </div>
  );
};

export default Parent;
