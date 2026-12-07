import { useState } from "react";
import Child1 from "./Child1";
import Child2 from "./Child2";

const Parent = () => {
  const [info, setInfo] = useState("");
  const [list, setList] = useState<string[]>([]);
  const inParent = (txt: string): string => {
    console.log(`${txt} ---  ${Math.random()}`);
    setList((prev) => [...prev, txt]);
    return txt;
  };
  return (
    <div>
      <h1>Parent</h1>
      <button onClick={() => setInfo("kliknięto " + Math.random())}>
        Wyślij info
      </button>
      <section>
        <Child1 content="ala ma kota" data={new Date()} />
        <Child1 content="gggggg" />
        <Child1 content="gggggg" klik={info} />
        <hr />
        <Child2 infoToParent={(txt) => inParent(txt)} />
      </section>
      <section>
        <ul>
          {list.map((elem, index) => (
            <li key={index}>{elem}</li>
          ))}
        </ul>
      </section>
    </div>
  );
};

export default Parent;
