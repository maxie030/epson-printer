import stuyles from './Counter.module.css';

interface CounterProps {
    text: string;
    count: number;
    max: number;
}

const Counter = ({ text, count, max }: CounterProps) => {

    return (
        <div 
            className={stuyles.counter}
        > 
            <span>MAX: {max} {text}</span>
            <span>COUNT: {count} / {max}</span>
        </div>
    );
};

export default Counter;