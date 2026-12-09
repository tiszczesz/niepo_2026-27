

type Props = {
    infoToParent: (dd:string)=>{},
    myColor?:string
}

const Child2 = (props: Props) => {
    function handleClick(): string {
        const time = new Date().toLocaleTimeString();
        props.infoToParent(time);//reakcja u rodzica
        return time;
    }

  return (
    <div style={{color:props.myColor}}>
        
        <h2>Dziecko gaduła</h2>
        <button onClick={()=>handleClick()}
        >Info do rodzica</button>
        Lorem ipsum dolor sit amet consectetur, adipisicing elit. Libero assumenda aliquam nemo soluta quibusdam velit, est eos quae delectus unde ipsum ex voluptatibus mollitia optio labore minus omnis aut magni?
    </div>
  )
}

export default Child2