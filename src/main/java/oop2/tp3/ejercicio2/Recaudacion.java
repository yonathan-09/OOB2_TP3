package oop2.tp3.ejercicio2;

import com.opencsv.CSVReader;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Recaudacion {
	// Extraemos los índices a constantes para evitar "Numeros Magicos"
    private static final int INDEX_COMPANY = 1;
    private static final int INDEX_CITY = 4;
    private static final int INDEX_STATE = 5;
    private static final int INDEX_ROUND = 9;

    public static List<Map<String, String>> where(Map<String, String> options) throws IOException {
        List<String[]> csvData = leerArchivoCsv("src/main/resources/data.csv");

        // Aplicamos los filtros de forma encadenada
        if (options.containsKey("company_name")) {
            csvData = filtrar(csvData, INDEX_COMPANY, options.get("company_name"));
        }
        if (options.containsKey("city")) {
            csvData = filtrar(csvData, INDEX_CITY, options.get("city"));
        }
        if (options.containsKey("state")) {
            csvData = filtrar(csvData, INDEX_STATE, options.get("state"));
        }
        if (options.containsKey("round")) {
            csvData = filtrar(csvData, INDEX_ROUND, options.get("round"));
        }

        return mapearResultados(csvData);
    }

    // Metodo extraido para la lectura del archivo
    private static List<String[]> leerArchivoCsv(String ruta) throws IOException {
        List<String[]> data = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(ruta))) {
            String[] row;
            while ((row = reader.readNext()) != null) {
                data.add(row);
            }
        }
        if (!data.isEmpty()) {
            data.remove(0); // Eliminar encabezado
        }
        return data;
    }

    // Metodo para filtrar (Elimina la duplicacion de los 4 bloques if)
    private static List<String[]> filtrar(List<String[]> data, int indice, String valorBusqueda) {
        return data.stream()
                .filter(row -> row[indice].equals(valorBusqueda))
                .collect(Collectors.toList());
    }

    // Metodo extraido para transformar el array en el Map de salida
    private static List<Map<String, String>> mapearResultados(List<String[]> data) {
        List<Map<String, String>> output = new ArrayList<>();
        for (String[] row : data) {
            Map<String, String> mapped = new HashMap<>();
            mapped.put("permalink", row[0]);
            mapped.put("company_name", row[1]);
            mapped.put("number_employees", row[2]);
            mapped.put("category", row[3]);
            mapped.put("city", row[4]);
            mapped.put("state", row[5]);
            mapped.put("funded_date", row[6]);
            mapped.put("raised_amount", row[7]);
            mapped.put("raised_currency", row[8]);
            mapped.put("round", row[9]);
            output.add(mapped);
        }
        return output;
    }
}
