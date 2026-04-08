package monitoramento;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.function.Consumer;

/**
 * Simula a leitura serial do Arduino.
 * Em produção, substitua por jssc ou RXTX para porta COM/ttyUSB real.
 * Para fins didáticos, gera dados simulados em loop.
 */
public class SerialReader {

    private final String porta;
    private final int baudRate;
    private volatile boolean rodando = false;

    public SerialReader(String porta, int baudRate) {
        this.porta    = porta;
        this.baudRate = baudRate;
    }

    /**
     * Inicia a leitura simulada e chama o callback para cada linha recebida.
     */
    public void iniciar(Consumer<String> callback) {
        rodando = true;
        System.out.println("Conectando à porta " + porta + " @ " + baudRate + " baud...");

        // --- Simulação de dados (substitua por leitura real da porta serial) ---
        Thread thread = new Thread(() -> {
            String[] dadosSimulados = {
                "TEMP:25.3;UMID:62.5;LUZ:620;STATUS:OK",
                "TEMP:27.8;UMID:58.0;LUZ:580;STATUS:OK",
                "TEMP:31.2;UMID:55.3;LUZ:540;STATUS:ALERTA:TEMPERATURA_ALTA",
                "TEMP:22.1;UMID:29.0;LUZ:510;STATUS:ALERTA:UMIDADE_BAIXA",
                "TEMP:18.4;UMID:70.0;LUZ:150;STATUS:ALERTA:POUCA_LUZ",
                "TEMP:24.5;UMID:65.0;LUZ:700;STATUS:OK"
            };

            int i = 0;
            while (rodando) {
                callback.accept(dadosSimulados[i % dadosSimulados.length]);
                i++;
                try { Thread.sleep(2000); } catch (InterruptedException e) { break; }
            }
        });

        thread.setDaemon(true);
        thread.start();
    }

    public void parar() {
        rodando = false;
        System.out.println("Leitura serial encerrada.");
    }

    public String getPorta()   { return porta; }
    public int getBaudRate()   { return baudRate; }
}
