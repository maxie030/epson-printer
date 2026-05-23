import styles from './PrinterForm.module.css';

interface PrinterFormProps {
    children: React.ReactNode;
    onSubmit?: () => void;
}

const PrinterForm = ({ children, onSubmit }: PrinterFormProps) => {
  return (
    <form 
      className={styles.form}
      onSubmit={(e) => {
        e.preventDefault();
        onSubmit?.();
      }}
    >
      {children}
    </form>
  );
};

export default PrinterForm;