package org.Metodo.Gerenciador;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GerenciadorLog {

    public enum DestinoLog {
        CONSOLE,
        ARQUIVO
    }

    private static DestinoLog destinoAtual = DestinoLog.CONSOLE;

    private static final String CAMINHO_ARQUIVO_LOG = "aplicacao.log";

    private static final DateTimeFormatter FORMATADOR = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


    public static void logInfo(String mensagem) {
        registrarLog("INFO", mensagem);
    }

    public static void logWarn(String mensagem) {
        registrarLog("WARN", mensagem);
    }

    public static void logError(String mensagem) {
        registrarLog("ERROR", mensagem);
    }

    public static void setDestino(DestinoLog destino) {
        destinoAtual = destino;
        System.out.println("Destino de log alterado para: " + destino);
    }

    private static void registrarLog(String nivel, String mensagem) {
        String dataHora = LocalDateTime.now().format(FORMATADOR);
        String logCompleto = String.format("[%s] [%s] %s", dataHora, nivel, mensagem);

        if (destinoAtual == DestinoLog.CONSOLE) {
            System.out.println(logCompleto);
        } else {
            escreverNoArquivo(logCompleto);
        }
    }

    private static void escreverNoArquivo(String mensagem) {
        try (FileWriter writer = new FileWriter(CAMINHO_ARQUIVO_LOG, true)) {
            writer.write(mensagem + System.lineSeparator());
        } catch (IOException e) {
            System.err.println("Erro ao escrever no arquivo de log: " + e.getMessage());
        }
    }
}
