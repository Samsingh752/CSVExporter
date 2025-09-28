package com.CSV.Exporter.Util;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;
import java.util.Collections;
import java.lang.reflect.Method;
import java.util.Arrays;

public class CSVExporter {
    /**
     * Generic CSV export utility function
     * @param items List of objects to export
     * @param columns Map where key is column header and value is function to extract data
     * @return CSV as byte array
     */
    public static <T> byte[] convertToCSV(List<T> items, Map<String, Function<T, Object>> columns) {
        if (items == null || items.isEmpty() || columns == null || columns.isEmpty()) {
            return new byte[0];
        }

        // Create header row
        String headerRow = String.join(",", columns.keySet());

        // Create data rows
        String dataRows = items.stream()
                .map(item -> columns.values().stream()
                        .map(extractor -> escapeCSV(extractor.apply(item)))
                        .collect(Collectors.joining(",")))
                .collect(Collectors.joining("\n"));

        return (headerRow + "\n" + dataRows + (dataRows.isEmpty() ? "" : "\n"))
                .getBytes(StandardCharsets.UTF_8);
    }

    // Helper method for CSV escaping
    private static String escapeCSV(Object value) {
        if (value == null) return "";
        String str = value.toString();
        if (str.contains(",") || str.contains("\"") || str.contains("\n")) {
            str = str.replace("\"", "\"\"");
            return '"' + str + '"';
        }
        return str;
    }
}
