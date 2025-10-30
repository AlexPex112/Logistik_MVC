package com.logistics;

import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Controller-Klasse für das Inventarsystem
 * Verarbeitet Benutzeraktionen und koordiniert Model und View
 * Implementiert die Geschäftslogik der Anwendung
 */
public class Controller {
    // Referenz auf das Model für Datenzugriff
    private Model model;
    // Referenz auf die View für UI-Updates
    private View view;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
        initController();
    }

    /**
     * Initialisiert den Controller
     * Fügt Event-Listener für alle UI-Komponenten hinzu
     * Lädt die initiale Tabellenansicht
     */
    private void initController() {
        view.getAddButton().addActionListener(e -> addItem());
        view.getSearchButton().addActionListener(e -> searchItems());
        view.getDeleteButton().addActionListener(e -> deleteSelectedItem());
        updateTable();
    }

    /**
     * Verarbeitet das Hinzufügen eines neuen Artikels
     * Validiert die Eingaben und fügt den Artikel zum Inventar hinzu
     */
    private void addItem() {
        String name = view.getNameField().getText();
        String category = view.getCategoryField().getText();
        String quantity = view.getQuantityField().getText();
        String price = view.getPriceField().getText();

        if (name.isEmpty() || category.isEmpty() || quantity.isEmpty() || price.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Alle Felder müssen ausgefüllt sein.", "Eingabefehler", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Integer.parseInt(quantity);
            Double.parseDouble(price);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Menge und Preis müssen gültige Zahlen sein.", "Eingabefehler", JOptionPane.ERROR_MESSAGE);
            return;
        }

        model.addItem(new String[]{name, category, quantity, price});
        clearInputFields();
        updateTable();
    }

    /**
     * Führt eine Suche im Inventar durch
     * Aktualisiert die Tabellenansicht mit den Suchergebnissen
     */
    private void searchItems() {
        String searchTerm = view.getSearchField().getText();
        List<String[]> results = model.searchItem(searchTerm);
        updateTable(results);
    }

    /**
     * Aktualisiert die Tabelle mit allen Artikeln
     */
    private void updateTable() {
        updateTable(model.getAllItems());
    }

    /**
     * Aktualisiert die Tabelle mit den übergebenen Artikeln
     * @param items Liste der anzuzeigenden Artikel
     */
    private void updateTable(List<String[]> items) {
        DefaultTableModel tableModel = view.getTableModel();
        tableModel.setRowCount(0); // Clear existing data
        tableModel.setColumnIdentifiers(new String[]{"Product Name", "Category", "Quantity", "Price"});

        for (String[] item : items) {
            tableModel.addRow(item);
        }
    }

    private void clearInputFields() {
        view.getNameField().setText("");
        view.getCategoryField().setText("");
        view.getQuantityField().setText("");
        view.getPriceField().setText("");
    }



    /**
     * Löscht den ausgewählten Artikel aus dem Inventar
     * Zeigt eine Bestätigungsdialog vor dem Löschen
     */
    private void deleteSelectedItem() {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Bitte wählen Sie einen Artikel zum Löschen aus.", "Auswahl erforderlich", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int option = JOptionPane.showConfirmDialog(view,
            "Sind Sie sicher, dass Sie diesen Artikel löschen möchten?", 
            "Löschen bestätigen", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (option == JOptionPane.YES_OPTION) {
            this.model.deleteItem(selectedRow);
            updateTable();
        }
    }
}
