import App from '../App';
import { AppConfig } from '../config/AppConfig'; 

export interface PrinterRequest {
    message: string;
}

export class PrinterService {
    private readonly baseUrl: string = AppConfig.API_BASE_URL;
    private readonly endPoint: string = '/print';

    async print(request: PrinterRequest): Promise<void> {
        const response = await fetch(`${this.baseUrl}${this.endPoint}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(request)
        })

        if (!response.ok) {
            throw new Error(`Failed to print: ${response.statusText}`);
        }
    }
}

export default new PrinterService();