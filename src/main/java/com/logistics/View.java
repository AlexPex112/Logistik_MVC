
package com.logistics;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * View-Klasse für das Inventarsystem
 * Stellt die grafische Benutzeroberfläche dar
 * Verwendet Swing-Komponenten für das Layout
 */
public class View extends JFrame {
    // Schaltflächen für Benutzerinteraktionen
    private JButton addButton, searchButton, deleteButton;
    // Eingabefelder für Artikel-Details und Suche
    private JTextField searchField, nameField, categoryField, quantityField, priceField;
    // Tabellenmodell für die Anzeige der Inventardaten
    private DefaultTableModel tableModel;
    // Tabelle zur Anzeige der Inventardaten
    private JTable table;

    public View() {
        setTitle("Inventory Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Item"));
        inputPanel.add(new JLabel("Product Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Category:"));
        categoryField = new JTextField();
        inputPanel.add(categoryField);
        inputPanel.add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        inputPanel.add(quantityField);
        inputPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        inputPanel.add(priceField);
        addButton = new JButton("Add Item");
        inputPanel.add(new JLabel()); // Placeholder
        inputPanel.add(addButton);

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search Inventory"));
        searchPanel.add(new JLabel("Search:"));
        searchField = new JTextField(20);
        searchPanel.add(searchField);
        searchButton = new JButton("Search");
        searchPanel.add(searchButton);
        deleteButton = new JButton("Delete Selected");
        searchPanel.add(deleteButton);

        // Table
        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(table);

        // Main Panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.WEST);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(tableScrollPane, BorderLayout.CENTER);
    }

    public JButton getAddButton() { return addButton; }
    public JButton getSearchButton() { return searchButton; }
    public JButton getDeleteButton() { return deleteButton; }
    public JTextField getSearchField() { return searchField; }
    public JTextField getNameField() { return nameField; }
    public JTextField getCategoryField() { return categoryField; }
    public JTextField getQuantityField() { return quantityField; }
    public JTextField getPriceField() { return priceField; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JTable getTable() { return table; }
}
