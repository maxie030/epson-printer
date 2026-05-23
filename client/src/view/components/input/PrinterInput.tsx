import styles from './PrinterInput.module.css'

interface PrinterInputProps {
    value?: string;
    name: string;
    maxLength?: number;
    onChange?: (value: string) => void;
}

const PrinterInput = ({ value, name, maxLength = 1024, onChange }: PrinterInputProps) => {
    return (
        <div 
            className={styles.container}
        >
            <textarea 
                className={styles.textarea} 
                name={name}
                value={value}
                placeholder='Type your message here...'
                maxLength={maxLength}
                onChange={(e) => onChange && onChange(e.target.value)}
            />
        </div>
    );
};

export default PrinterInput;