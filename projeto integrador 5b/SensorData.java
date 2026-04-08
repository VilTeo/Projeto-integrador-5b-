package monitoramento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa os dados capturados pelos sensores do Arduino.
 * Contém temperatura, umidade, luminosidade, status e timestamp.
 */
public class SensorData {

    private double temperatura;
    private double umidade;
    private int luminosidade;
    private String status;
    private LocalDateTime timestamp;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public SensorData(double temperatura, double umidade, int luminosidade, String status) {
        this.temperatura  = temperatura;
        this.umidade      = umidade;
        this.luminosidade = luminosidade;
        this.status       = status;
        this.timestamp    = LocalDateTime.now();
    }

    // ---- Getters ----
    public double getTemperatura()  { return temperatura; }
    public double getUmidade()      { return umidade; }
    public int getLuminosidade()    { return luminosidade; }
    public String getStatus()       { return status; }
    public LocalDateTime getTimestamp() { return timestamp; }

    public boolean isAlerta() {
        return status != null && status.startsWith("ALERTA");
    }

    @Override
    public String toString() {
        return String.format("[%s] Temp: %.1f°C | Umid: %.1f%% | Luz: %d | Status: %s",
                timestamp.format(FORMATTER), temperatura, umidade, luminosidade, status);
    }
}
