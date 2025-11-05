package org.Metodo.Utilitarios;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class UtilitariosDataHora {

    public static String formatarData(LocalDate data, String padrao) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(padrao);
        return data.format(formatter);
    }

    public static String formatarDataHora(LocalDateTime dataHora, String padrao) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(padrao);
        return dataHora.format(formatter);
    }

    public static long calcularDiferencaEmDias(LocalDate dataInicial, LocalDate dataFinal) {
        return ChronoUnit.DAYS.between(dataInicial, dataFinal);
    }

    public static long calcularDiferencaEmMeses(LocalDate dataInicial, LocalDate dataFinal) {
        return ChronoUnit.MONTHS.between(dataInicial, dataFinal);
    }

    public static long calcularDiferencaEmAnos(LocalDate dataInicial, LocalDate dataFinal) {
        return ChronoUnit.YEARS.between(dataInicial, dataFinal);
    }

    public static boolean isAnoBissexto(int ano) {
        return LocalDate.of(ano, 1, 1).isLeapYear();
    }

    public static String obterDataAtualFormatada(String padrao) {
        return formatarData(LocalDate.now(), padrao);
    }
}