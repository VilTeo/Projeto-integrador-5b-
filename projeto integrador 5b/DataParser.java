package monitoramento;

/**
 * Responsável por interpretar a string recebida via Serial do Arduino.
 * Formato esperado: TEMP:25.3;UMID:60.0;LUZ:512;STATUS:OK
 */
public class DataParser {

    public SensorData parse(String rawLine) {
        if (rawLine == null || rawLine.trim().isEmpty()) {
            throw new IllegalArgumentException("Linha de dados vazia ou nula.");
        }

        try {
            String[] parts = rawLine.trim().split(";");
            double temperatura  = extrairDouble(parts[0], "TEMP");
            double umidade      = extrairDouble(parts[1], "UMID");
            int luminosidade    = (int) extrairDouble(parts[2], "LUZ");
            String status       = extrairString(parts[3], "STATUS");

            return new SensorData(temperatura, umidade, luminosidade, status);

        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao interpretar linha: [" + rawLine + "]. " + e.getMessage());
        }
    }

    private double extrairDouble(String segmento, String chave) {
        String[] kv = segmento.split(":");
        if (!kv[0].equalsIgnoreCase(chave)) {
            throw new IllegalArgumentException("Chave esperada: " + chave + " | encontrada: " + kv[0]);
        }
        return Double.parseDouble(kv[1]);
    }

    private String extrairString(String segmento, String chave) {
        int idx = segmento.indexOf(":");
        return segmento.substring(idx + 1);
    }
}
