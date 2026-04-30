# Inventarverwaltungssystem - Projektdokumentation

> ⚠️ **This project is no longer maintained.** No further updates, bug fixes, or support will be provided.

## Projektziel
Das Ziel dieses Projekts ist die Entwicklung eines Inventarverwaltungssystems mit einer grafischen Benutzeroberfläche. Das System ermöglicht:
- Erfassung und Verwaltung von Lagerbeständen
- Hinzufügen neuer Artikel
- Suchen nach vorhandenen Artikeln
- Löschen von Artikeln
- Persistente Datenspeicherung in CSV-Format

## Architektur
Das Projekt folgt dem Model-View-Controller (MVC) Architekturmuster:

### Model (Datenmanagement)
```java
public class Model {
    private String csvFile;
    private List<String[]> data;

    // Laden der Daten aus CSV
    private void loadData() {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",(?=(?:[^\"]*(\"[^\"]*\")*[^\"]*$))", -1);
                for (int i = 0; i < values.length; i++) {
                    values[i] = values[i].trim().replaceAll("^\"|\"$", "");
                }
                data.add(values);
            }
        }
    }

    // Speichern der Daten in CSV
    public void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(csvFile))) {
            pw.println("\"Product Name\",\"Category\",\"Quantity\",\"Price\"");
            for (String[] values : data) {
                pw.println(String.join(",", values));
            }
        }
    }
}
```

### View (Benutzeroberfläche)
```java
public class View extends JFrame {
    private JButton addButton, searchButton, deleteButton;
    private JTextField searchField, nameField, categoryField, quantityField, priceField;
    private DefaultTableModel tableModel;
    private JTable table;

    public View() {
        setTitle("Inventory Management System");
        setSize(800, 600);
        // Layout-Aufbau mit:
        // - Eingabebereich für neue Artikel
        // - Suchbereich
        // - Tabelle für Artikelübersicht
        // - Aktionsbuttons
    }
}
```

### Controller (Geschäftslogik)
```java
public class Controller {
    private Model model;
    private View view;

    private void initController() {
        // Event-Handler für Benutzeraktionen
        view.getAddButton().addActionListener(e -> addItem());
        view.getSearchButton().addActionListener(e -> searchItems());
        view.getDeleteButton().addActionListener(e -> deleteSelectedItem());
    }

    private void addItem() {
        // Validierung und Hinzufügen neuer Artikel
        String name = view.getNameField().getText();
        String category = view.getCategoryField().getText();
        String quantity = view.getQuantityField().getText();
        String price = view.getPriceField().getText();
        
        // Validierung der Eingaben
        if (name.isEmpty() || category.isEmpty() || 
            quantity.isEmpty() || price.isEmpty()) {
            JOptionPane.showMessageDialog(view, 
                "Alle Felder müssen ausgefüllt sein.", 
                "Eingabefehler", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
    }
}
```

## Hauptfunktionen

### 1. Artikelverwaltung
- Neue Artikel hinzufügen mit Name, Kategorie, Menge und Preis
- Eingabevalidierung für numerische Werte
- Automatische Aktualisierung der Tabellenansicht

### 2. Suchfunktion
- Echtzeit-Suche über alle Artikelattribute
- Filterung der Tabellenansicht nach Suchergebnissen

### 3. Löschfunktion
- Auswahl von Artikeln in der Tabelle
- Sicherheitsabfrage vor dem Löschen
- Automatische Aktualisierung der Ansicht

### 4. Datenpersistenz
- CSV-basierte Datenspeicherung
- Automatisches Laden beim Programmstart
- Automatisches Speichern bei Änderungen

## Technische Details

### Datenformat
Die Daten werden in einer CSV-Datei mit folgender Struktur gespeichert:
```csv
"Product Name","Category","Quantity","Price"
"Laptop","Electronics",50,1200.50
"Smartphone","Electronics",200,800.75
```

### Fehlerbehandlung
- Validierung aller Benutzereingaben
- Sicherstellung gültiger numerischer Werte
- Benutzerfreundliche Fehlermeldungen
- Robuste CSV-Verarbeitung mit Quote-Handling

## Zusammenfassung
Das Inventarverwaltungssystem bietet eine benutzerfreundliche Oberfläche für die grundlegende Lagerverwaltung. Die MVC-Architektur ermöglicht eine klare Trennung von Daten, Präsentation und Logik, was die Wartbarkeit und Erweiterbarkeit des Systems sicherstellt.
