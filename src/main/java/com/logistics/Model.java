
package com.logistics;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Model-Klasse für das Inventarsystem
 * Verwaltet die Datenspeicherung und -verarbeitung
 * Arbeitet mit CSV-Dateien für die persistente Datenspeicherung
 */
public class Model {
    // Pfad zur CSV-Datei für die Datenspeicherung
    private String csvFile;
    // Liste zur Speicherung der Inventardaten im Format [Produktname, Kategorie, Menge, Preis]
    private List<String[]> data;

    /**
     * Konstruktor für das Model
     * @param csvFile Pfad zur CSV-Datei
     */
    public Model(String csvFile) {
        this.csvFile = csvFile;
        this.data = new ArrayList<>();
        loadData();
    }

    /**
     * Lädt die Daten aus der CSV-Datei
     * Erstellt eine neue Datei, falls diese noch nicht existiert
     */
    private void loadData() {
        File file = new File(csvFile);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            // Skip header
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",(?=(?:[^\"]*(\"[^\"]*\")*[^\"]*$))", -1);
                for (int i = 0; i < values.length; i++) {
                    values[i] = values[i].trim().replaceAll("^\"|\"$", "");
                }
                data.add(values);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Speichert die aktuellen Daten in der CSV-Datei
     * Schreibt Spaltenüberschriften und alle Datensätze
     */
    public void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(csvFile))) {
            pw.println("\"Product Name\",\"Category\",\"Quantity\",\"Price\"");
            for (String[] values : data) {
                pw.println(String.join(",", values));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Fügt einen neuen Artikel zum Inventar hinzu
     * @param item Array mit [Produktname, Kategorie, Menge, Preis]
     */
    public void addItem(String[] item) {
        data.add(item);
        saveData();
    }

    /**
     * Sucht nach Artikeln im Inventar
     * @param searchTerm Suchbegriff (kann Produktname, Kategorie etc. sein)
     * @return Liste der gefundenen Artikel
     */
    public List<String[]> searchItem(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return getAllItems();
        }

        String lowerCaseSearchTerm = searchTerm.toLowerCase();

        return data.stream()
                .filter(item -> {
                    for (String value : item) {
                        if (value.toLowerCase().contains(lowerCaseSearchTerm)) {
                            return true;
                        }
                    }
                    return false;
                })
                .collect(Collectors.toList());
    }

    /**
     * Gibt eine Liste aller Artikel im Inventar zurück
     * @return Kopie der Artikelliste
     */
    public List<String[]> getAllItems() {
        return new ArrayList<>(data);
    }

    /**
     * Löscht einen Artikel aus dem Inventar
     * @param index Index des zu löschenden Artikels
     */
    public void deleteItem(int index) {
        if (index >= 0 && index < data.size()) {
            data.remove(index);
            saveData();
        }
    }
}
