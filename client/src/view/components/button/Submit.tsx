import styles from './Submit.module.css';

interface SubmitProps {
    text: string;
    onClick?: () => void;
}

const Submit = ({ text, onClick }: SubmitProps) => {
  return (
    <button 
        className={styles.submit} 
        type="submit"
        onClick={onClick}
    >
        <span>
            {text}
        </span>
    </button>
  );
};

export default Submit;