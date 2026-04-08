package monitoramento;

import java.util.Scanner;

/**
 * Ponto de entrada do módulo Java de monitoramento.
 * Inicializa o leitor serial, o parser e o processador de dados.
 */
public class Main {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("========================================");
        System.out.println("  Sistema de Monitoramento Inteligente  ");
        System.out.println("  PUC Goiás — Projeto Integrador V-B    ");
        System.out.println("========================================\n");

        SerialReader reader     = new SerialReader("COM3", 9600);
        DataParser   parser     = new DataParser();
        DataProcessor processor = new DataProcessor();

        // Inicia leitura: cada linha recebida é parseada e processada
        reader.iniciar(linha -> {
            try {
                SensorData dado = parser.parse(linha);
                processor.processar(dado);
            } catch (IllegalArgumentException e) {
                System.err.println("Linha ignorada: " + e.getMessage());
            }
        });

        // Roda por 15 segundos (demo) e depois exibe resumo
        System.out.println("Monitorando... (pressione Enter para encerrar)\n");
        new Scanner(System.in).nextLine();

        reader.parar();
        processor.exibirResumo();
    }
}
