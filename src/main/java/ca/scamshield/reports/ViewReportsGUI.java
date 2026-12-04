/*
 * ViewReportsGUI.java
 * Rev 3.0
 * 28/11/2026
 * @author Inès Khabkhabi - x25116169@student.ncirl.ie
 *
 * Form 2 of the Scam Reports section: shows every saved report with its risk
 * level, lets the user search by keyword and/or type, see all the details of
 * one report, and delete a report. The reports come from ReportList, which
 * loads them from reports.txt.
 */
package ca.scamshield.reports;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class ViewReportsGUI extends JFrame {

    private JTextField txtSearch;
    private JComboBox<String> cmbFilterType;
    private JButton btnSearch;
    private JButton btnShowAll;
    private JTable tblReports;
    private DefaultTableModel tableModel;
    private JButton btnDetails;
    private JButton btnDelete;
    private JButton btnBack;
    private ReportList reportList;

    public ViewReportsGUI() {
        ReportsStyle.setUpFrame(this, "View & Search Reports");
        initComponents();

        // Load the saved reports and show them all when the screen opens
        reportList = new ReportList();
        reportList.loadFromFile();
        showReports(reportList.getAllReports());
    }

    private void initComponents() {
        add(ReportsStyle.createHeader("View & Search Reports", "See all reports, search or delete a report"),
                BorderLayout.NORTH);

        // ---------- search bar ----------
        txtSearch = new JTextField(16);
        txtSearch.setFont(ReportsStyle.LABEL_FONT);
        txtSearch.setBorder(ReportsStyle.fieldBorder());
        cmbFilterType = new JComboBox<>(new String[]{"All types", "Phishing email", "Phone scam", "Fake website"});
        btnSearch = ReportsStyle.createPrimaryButton("Search");
        btnShowAll = ReportsStyle.createButton("Show All");

        JPanel searchBar = ReportsStyle.transparentPanel();
        searchBar.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 4));
        searchBar.add(ReportsStyle.createLabel("Keyword"));
        searchBar.add(txtSearch);
        searchBar.add(ReportsStyle.createLabel("  Type"));
        searchBar.add(cmbFilterType);
        searchBar.add(btnSearch);
        searchBar.add(btnShowAll);

        // ---------- table of reports ----------
        String[] columns = {"Report ID", "Type", "Date", "Reporter", "Risk level"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;                         // the table is for viewing only
            }
        };
        tblReports = new JTable(tableModel);
        tblReports.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        ReportsStyle.styleTable(tblReports);

        JScrollPane tableScroll = new JScrollPane(tblReports);
        tableScroll.setBorder(BorderFactory.createLineBorder(ReportsStyle.LINE));
        tableScroll.getViewport().setBackground(Color.WHITE);

        JPanel centre = ReportsStyle.transparentPanel();
        centre.setLayout(new BorderLayout(0, 6));
        centre.add(searchBar, BorderLayout.NORTH);
        centre.add(tableScroll, BorderLayout.CENTER);
        add(centre, BorderLayout.CENTER);

        // ---------- buttons and footer ----------
        btnDetails = ReportsStyle.createPrimaryButton("View Details");
        btnDelete = ReportsStyle.createButton("Delete Selected");
        btnBack = ReportsStyle.createButton("Back");
        JPanel buttons = ReportsStyle.transparentPanel();
        buttons.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        buttons.add(btnBack);
        buttons.add(btnDelete);
        buttons.add(btnDetails);

        JPanel bottom = ReportsStyle.transparentPanel();
        bottom.setLayout(new BorderLayout());
        bottom.add(buttons, BorderLayout.NORTH);
        bottom.add(ReportsStyle.createFooter("View & Search Reports"), BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);

        // ---------- events ----------
        btnSearch.addActionListener(e -> searchReports());
        btnShowAll.addActionListener(e -> showAllReports());
        btnDetails.addActionListener(e -> showSelectedDetails());
        btnDelete.addActionListener(e -> deleteSelectedReport());
        btnBack.addActionListener(e -> backToReportsMenu());
    }

    /** Fills the table with the given reports (used for "show all" and for search results). */
    private void showReports(ArrayList<ScamReport> list) {
        tableModel.setRowCount(0);                       // empty the table first
        for (ScamReport r : list) {
            tableModel.addRow(new Object[]{r.getReportId(), r.getType(), r.getDateReported(),
                r.getReporterName(), r.getRiskLevel()}); // getRiskLevel(): each subclass answers differently
        }
    }

    private void showAllReports() {
        txtSearch.setText("");
        cmbFilterType.setSelectedIndex(0);
        showReports(reportList.getAllReports());
    }

    /** Search by type, then narrow down by keyword if one was typed. */
    private void searchReports() {
        String keyword = txtSearch.getText().trim();
        String type = (String) cmbFilterType.getSelectedItem();

        // Copy into a new list so searching never changes the real list of reports
        ArrayList<ScamReport> results = new ArrayList<>("All types".equals(type)
                ? reportList.getAllReports()
                : reportList.searchByType(type));

        if (!keyword.isEmpty()) {
            results.retainAll(reportList.searchByKeyword(keyword));   // keep only reports found by both
        }
        showReports(results);
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No reports match your search.",
                    "Search Reports", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /** The ID of the report selected in the table, or null if none is selected. */
    private String selectedReportId() {
        int row = tblReports.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a report in the table first.",
                    "No report selected", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return (String) tableModel.getValueAt(row, 0);
    }

    /** Shows every detail of the selected report, including the details of its own type. */
    private void showSelectedDetails() {
        String id = selectedReportId();
        if (id == null) {
            return;
        }
        ScamReport report = reportList.findById(id);
        if (report != null) {
            JOptionPane.showMessageDialog(this, report.getDetails(),
                    "Report " + id, JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void deleteSelectedReport() {
        String id = selectedReportId();
        if (id == null) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this, "Delete report " + id + "?",
                "Delete Report", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION && reportList.removeReport(id)) {
            reportList.saveToFile();
            showReports(reportList.getAllReports());
        }
    }

    private void backToReportsMenu() {
        new ReportsMenuFrame().setVisible(true);
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewReportsGUI().setVisible(true));
    }
}
