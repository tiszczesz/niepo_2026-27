type Props = {
  content: string;
  data?: Date;
  klik?: string;
};

const Child1 = (props: Props) => {
  return (
    <div>
      <section>{props.content}</section>
      <section>{props.data?.toLocaleDateString()}</section>
      <section>{props.klik}</section>
    </div>
  );
};

export default Child1;
