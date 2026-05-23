import { useState } from "react"
import Submit from "../components/button/Submit"
import Counter from "../components/counter/Counter"
import PrinterForm from "../components/form/PrinterForm"
import PrinterInput from "../components/input/PrinterInput"
import styles from './Home.module.css'
import { PrinterService } from "../../services/PrinterService"
import ThemeToggle from "../components/Toggle/ThemeToggle"

const MAX_LENGTH: number = 1024;

const Home = () => {
    const [message, setMessage] = useState('');

    const handleSubmit = () => {
        const printerService = new PrinterService();
        const PrintRequest = {
            message: message
        }
        printerService.print(PrintRequest);
        setMessage('');
    }

    return (
        <div className={styles.container}>
            <ThemeToggle />
            <div className={styles.innerContainer}>
                <h1 className={styles.h1}>Send a message</h1>
                <PrinterForm onSubmit={handleSubmit}>
                    <PrinterInput 
                        name="message" 
                        maxLength={MAX_LENGTH} 
                        value={message}
                        onChange={setMessage}
                    />
                    <Submit text="Print" />
                    <Counter
                            text="characters"
                            count={message.length}
                            max={MAX_LENGTH}
                        />
                </PrinterForm>
            </div>
        </div>
    )
}

export default Home