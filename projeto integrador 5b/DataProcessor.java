package monitoramento;

import java.util.ArrayList;
import java.util.List;

/**
 * Processa e armazena os dados recebidos dos sensores.
 * Calcula médias e filtra alertas.
 */
public class DataProcessor {

    private final List<SensorData> historico = new ArrayList<>();

    public void processar(SensorData dado) {
        historico.add(dado);
        exibir(dado);

        if (dado.isAlerta()) {
            emitirAlerta(dado);
        }
    }

    private void exibir(SensorData dado) {
        System.out.println(">> Novo dado: " + dado);
    }

    private void emitirAlerta(SensorData dado) {
        System.out.println("!!! ALERTA DETECTADO: " + dado.getStatus() + " !!!");
    }

    public double mediaTemperatura() {
        return historico.stream()
                .mapToDouble(SensorData::getTemperatura)
                .average().orElse(0.0);
    }

    public double mediaUmidade() {
        return historico.stream()
                .mapToDouble(SensorData::getUmidade)
                .average().orElse(0.0);
    }

    public double mediaLuminosidade() {
        return historico.stream()
                .mapToInt(SensorData::getLuminosidade)
                .average().orElse(0.0);
    }

    public long totalAlertas() {
        return historico.stream().filter(SensorData::isAlerta).count();
    }

    public List<SensorData> getHistorico() {
        return historico;
    }

    public void exibirResumo() {
        System.out.println("\n===== RESUMO =====");
        System.out.printf("Leituras totais  : %d%n", historico.size());
        System.out.printf("Média Temperatura: %.1f°C%n", mediaTemperatura());
        System.out.printf("Média Umidade    : %.1f%%%n", mediaUmidade());
        System.out.printf("Média Luz        : %.0f%n", mediaLuminosidade());
        System.out.printf("Total de Alertas : %d%n", totalAlertas());
        System.out.println("==================");
    }
}
