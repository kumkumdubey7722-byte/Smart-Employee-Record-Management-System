
package com.employee;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.Locale;

public class EmployeeManagementFrame extends JFrame {

    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    private JTable employeeTable;
    private DefaultTableModel tableModel;

    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextField departmentField;
    private JTextField designationField;
    private JTextField salaryField;
    private JTextField joiningDateField;
    private JTextField searchField;

    private JComboBox<String> genderBox;
    private JComboBox<String> departmentFilter;

    private JLabel totalEmployeesLabel;
    private JLabel averageSalaryLabel;
    private JLabel highestSalaryLabel;
    private JLabel totalDepartmentsLabel;

    private DepartmentChartPanel departmentChart;
    private ChartPanel salaryChart;
    private GenderChartPanel genderChart;
    private DepartmentSalaryChartPanel departmentSalaryChart;

    private List<Employee> allEmployees = new ArrayList<>();

    // PREMIUM PROFESSIONAL FOREST GREEN THEME

    private static final Color PRIMARY_COLOR =
            new Color(18, 59, 50);          // Deep Forest Green

    private static final Color FRENCH_BLUE =
            new Color(38, 65, 55);          // Dark Green Text

    private static final Color ACCENT_COLOR =
            new Color(25, 135, 84);         // Emerald Green

    private static final Color BACKGROUND_COLOR =
            new Color(245, 248, 246);       // Warm White

    private static final Color CHART_BLUE =
            new Color(25, 135, 84);         // Emerald

    private static final Color CHART_CYAN =
            new Color(32, 167, 121);        // Fresh Green

    private static final Color CHART_PURPLE =
            new Color(18, 95, 75);          // Deep Teal Green

    private static final Color CHART_LIGHT_PURPLE =
            new Color(117, 190, 150);       // Soft Sage Green

    private static final Color TEXT_COLOR =
            new Color(38, 65, 55);          // Dark Text

    private static final Color BORDER_COLOR =
            new Color(213, 228, 218);       // Soft Green Border

    private static final Color LIGHT_GREEN =
            new Color(228, 242, 233);       // Pale Mint

    private static final Color WHITE_COLOR =
            new Color(255, 255, 255);

    private final Color primaryColor = PRIMARY_COLOR;
    private final Color accentColor = ACCENT_COLOR;
    private final Color backgroundColor = BACKGROUND_COLOR;

    // CONSTRUCTOR

    public EmployeeManagementFrame() {

        setTitle("Smart Employee Record Management System");

        setSize(1450, 900);

        setMinimumSize(new Dimension(1050, 650));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        createHeader();

        createApplicationContent();

        refreshApplicationData();
    }

    // HEADER

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(primaryColor);

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        18, 25, 18, 25
                )
        );

        JLabel title = new JLabel(
                "SMART EMPLOYEE MANAGEMENT SYSTEM"
        );

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 25)
        );

        JLabel subtitle = new JLabel(
                "Employee Records | Database Management | Analytics"
        );

        subtitle.setForeground(
                new Color(220, 239, 226)
        );

        subtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        JPanel titlePanel = new JPanel(
                new GridLayout(2, 1, 0, 5)
        );

        titlePanel.setOpaque(false);

        titlePanel.add(title);
        titlePanel.add(subtitle);

        // LOGOUT BUTTON

        JButton logoutButton = new JButton("Logout");

        logoutButton.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        logoutButton.setForeground(Color.WHITE);

        logoutButton.setBackground(
                new Color(153, 55, 65)
        );

        logoutButton.setFocusPainted(false);

        logoutButton.setBorderPainted(false);

        logoutButton.setOpaque(true);

        logoutButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        logoutButton.setPreferredSize(
                new Dimension(110, 40)
        );

        logoutButton.addActionListener(
                e -> logoutUser()
        );

        header.add(titlePanel, BorderLayout.WEST);

        header.add(logoutButton, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }

    // LOGOUT FUNCTION

    private void logoutUser() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {

            LoginFrame loginFrame = new LoginFrame();

            loginFrame.setVisible(true);

            dispose();
        }
    }

    // MAIN CONTENT AND SCROLLING

    private void createApplicationContent() {

        JPanel content = new JPanel(
                new BorderLayout(12, 12)
        );

        content.setBackground(backgroundColor);

        content.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 20, 20, 20
                )
        );

        content.add(
                createDashboardPanel(),
                BorderLayout.NORTH
        );

        content.add(
                createMainPanel(),
                BorderLayout.CENTER
        );

        JScrollPane mainScrollPane = new JScrollPane(
                content,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        mainScrollPane.setBorder(
                BorderFactory.createEmptyBorder()
        );

        mainScrollPane.getVerticalScrollBar()
                .setUnitIncrement(22);

        mainScrollPane.getViewport()
                .setBackground(backgroundColor);

        add(mainScrollPane, BorderLayout.CENTER);
    }

    // DASHBOARD

    private JPanel createDashboardPanel() {

        JPanel dashboard = new JPanel(
                new BorderLayout(10, 12)
        );

        dashboard.setBackground(backgroundColor);

        JPanel cardsPanel = new JPanel(
                new GridLayout(1, 4, 15, 0)
        );

        cardsPanel.setBackground(backgroundColor);

        totalEmployeesLabel = new JLabel("0");

        averageSalaryLabel = new JLabel("Rs. 0.00");

        highestSalaryLabel = new JLabel("Rs. 0.00");

        totalDepartmentsLabel = new JLabel("0");

        cardsPanel.add(
                createStatCard(
                        "TOTAL EMPLOYEES",
                        totalEmployeesLabel,
                        CHART_BLUE
                )
        );

        cardsPanel.add(
                createStatCard(
                        "AVERAGE SALARY",
                        averageSalaryLabel,
                        accentColor
                )
        );

        cardsPanel.add(
                createStatCard(
                        "HIGHEST SALARY",
                        highestSalaryLabel,
                        CHART_PURPLE
                )
        );

        cardsPanel.add(
                createStatCard(
                        "TOTAL DEPARTMENTS",
                        totalDepartmentsLabel,
                        CHART_LIGHT_PURPLE
                )
        );

        departmentChart = new DepartmentChartPanel();

        JPanel departmentContainer =
                createChartContainer(
                        "Department-wise Employee Distribution"
                );

        departmentContainer.add(
                departmentChart,
                BorderLayout.CENTER
        );

        salaryChart = new ChartPanel();

        JPanel salaryContainer =
                createChartContainer("Salary Distribution");

        salaryContainer.add(
                salaryChart,
                BorderLayout.CENTER
        );

        genderChart = new GenderChartPanel();

        JPanel genderContainer =
                createChartContainer("Gender Distribution");

        genderContainer.add(
                genderChart,
                BorderLayout.CENTER
        );

        departmentSalaryChart =
                new DepartmentSalaryChartPanel();

        JPanel departmentSalaryContainer =
                createChartContainer(
                        "Average Salary by Department"
                );

        departmentSalaryContainer.add(
                departmentSalaryChart,
                BorderLayout.CENTER
        );

        JPanel chartsPanel = new JPanel(
                new GridLayout(2, 2, 12, 10)
        );

        chartsPanel.setBackground(backgroundColor);

        chartsPanel.add(departmentContainer);
        chartsPanel.add(salaryContainer);
        chartsPanel.add(genderContainer);
        chartsPanel.add(departmentSalaryContainer);

        dashboard.add(cardsPanel, BorderLayout.NORTH);

        dashboard.add(chartsPanel, BorderLayout.CENTER);

        return dashboard;
    }

    // COMMON CHART CONTAINER

    private JPanel createChartContainer(String title) {

        JPanel container = new JPanel(
                new BorderLayout()
        );

        container.setBackground(WHITE_COLOR);

        container.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER_COLOR
                        ),
                        BorderFactory.createTitledBorder(
                                BorderFactory.createEmptyBorder(),
                                title,
                                javax.swing.border.TitledBorder.LEADING,
                                javax.swing.border.TitledBorder.TOP,
                                new Font(
                                        "Segoe UI",
                                        Font.BOLD,
                                        12
                                ),
                                PRIMARY_COLOR
                        )
                )
        );

        return container;
    }

    // DASHBOARD STATISTICS CARDS

    private JPanel createStatCard(
            String heading,
            JLabel valueLabel,
            Color valueColor
    ) {

        JPanel card = new JPanel(
                new GridLayout(2, 1, 5, 5)
        );

        card.setBackground(WHITE_COLOR);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER_COLOR
                        ),
                        BorderFactory.createEmptyBorder(
                                12, 15, 12, 15
                        )
                )
        );

        JLabel headingLabel = new JLabel(heading);

        headingLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        headingLabel.setForeground(
                PRIMARY_COLOR
        );

        valueLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 23)
        );

        valueLabel.setForeground(valueColor);

        card.add(headingLabel);
        card.add(valueLabel);

        card.setPreferredSize(
                new Dimension(200, 72)
        );

        return card;
    }

    // MAIN PANEL

    private JPanel createMainPanel() {

        JPanel mainPanel = new JPanel(
                new BorderLayout(15, 10)
        );

        mainPanel.setBackground(backgroundColor);

        mainPanel.add(
                createEmployeeForm(),
                BorderLayout.WEST
        );

        mainPanel.add(
                createEmployeeTablePanel(),
                BorderLayout.CENTER
        );

        return mainPanel;
    }

    // EMPLOYEE FORM

    private JPanel createEmployeeForm() {

        JPanel formPanel = new JPanel(
                new GridBagLayout()
        );

        formPanel.setBackground(WHITE_COLOR);

        formPanel.setPreferredSize(
                new Dimension(340, 420)
        );

        formPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER_COLOR),
                        BorderFactory.createTitledBorder(
                                BorderFactory.createEmptyBorder(),
                                "Employee Information",
                                javax.swing.border.TitledBorder.LEADING,
                                javax.swing.border.TitledBorder.TOP,
                                new Font("Segoe UI", Font.BOLD, 13),
                                PRIMARY_COLOR
                        )
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        nameField = new JTextField(16);

        emailField = new JTextField(16);

        phoneField = new JTextField(16);

        departmentField = new JTextField(16);

        designationField = new JTextField(16);

        salaryField = new JTextField(16);

        joiningDateField = new JTextField(
                LocalDate.now().toString(), 16
        );

        genderBox = new JComboBox<>(
                new String[]{
                        "Select Gender",
                        "Male",
                        "Female",
                        "Other"
                }
        );

        addFormField(
                formPanel, gbc, 0,
                "Employee Name:", nameField
        );

        addFormField(
                formPanel, gbc, 1,
                "Email:", emailField
        );

        addFormField(
                formPanel, gbc, 2,
                "Phone:", phoneField
        );

        addFormField(
                formPanel, gbc, 3,
                "Gender:", genderBox
        );

        addFormField(
                formPanel, gbc, 4,
                "Department:", departmentField
        );

        addFormField(
                formPanel, gbc, 5,
                "Designation:", designationField
        );

        addFormField(
                formPanel, gbc, 6,
                "Salary:", salaryField
        );

        addFormField(
                formPanel, gbc, 7,
                "Joining Date:", joiningDateField
        );

        JPanel buttonPanel = new JPanel(
                new GridLayout(2, 2, 8, 8)
        );

        buttonPanel.setBackground(WHITE_COLOR);

        JButton addButton =
                createButton(
                        "Add Employee",
                        new Color(25, 135, 84)
                );

        JButton updateButton =
                createButton(
                        "Update Employee",
                        new Color(18, 95, 75)
                );

        JButton deleteButton =
                createButton(
                        "Delete Employee",
                        new Color(190, 65, 75)
                );

        JButton clearButton =
                createButton(
                        "Clear Form",
                        new Color(92, 112, 102)
                );

        addButton.addActionListener(
                e -> addEmployee()
        );

        updateButton.addActionListener(
                e -> updateEmployee()
        );

        deleteButton.addActionListener(
                e -> deleteEmployee()
        );

        clearButton.addActionListener(
                e -> clearForm()
        );

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.weightx = 1;

        formPanel.add(buttonPanel, gbc);

        return formPanel;
    }

    // FORM FIELD HELPER

    private void addFormField(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label,
            JComponent field
    ) {

        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;

        JLabel fieldLabel = new JLabel(label);

        fieldLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        fieldLabel.setForeground(TEXT_COLOR);

        panel.add(fieldLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(field, gbc);
    }

    // BUTTON DESIGN

    private JButton createButton(
            String text,
            Color color
    ) {

        JButton button = new JButton(text);

        button.setBackground(color);

        button.setForeground(Color.WHITE);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 12, 10, 12
                )
        );

        return button;
    }

    // EMPLOYEE TABLE AND FILTER PANEL

    private JPanel createEmployeeTablePanel() {

        JPanel rightPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        rightPanel.setBackground(backgroundColor);

        JPanel searchPanel = new JPanel(
                new FlowLayout(
                        FlowLayout.LEFT, 8, 8
                )
        );

        searchPanel.setBackground(WHITE_COLOR);

        searchPanel.setBorder(
                BorderFactory.createLineBorder(BORDER_COLOR)
        );

        searchField = new JTextField(16);

        departmentFilter = new JComboBox<>();

        departmentFilter.addItem("All Departments");

        JButton searchButton =
                createButton(
                        "Search",
                        primaryColor
                );

        JButton refreshButton =
                createButton(
                        "Refresh",
                        accentColor
                );

        searchButton.addActionListener(
                e -> applyFilters()
        );

        refreshButton.addActionListener(e -> {

            searchField.setText("");

            departmentFilter.setSelectedIndex(0);

            refreshApplicationData();
        });

        departmentFilter.addActionListener(
                e -> applyFilters()
        );

        searchPanel.add(new JLabel("Search:"));

        searchPanel.add(searchField);

        searchPanel.add(new JLabel("Department:"));

        searchPanel.add(departmentFilter);

        searchPanel.add(searchButton);

        searchPanel.add(refreshButton);

        String[] columns = {
                "S.No.",
                "Employee ID",
                "Name",
                "Email",
                "Phone",
                "Gender",
                "Department",
                "Designation",
                "Salary",
                "Joining Date"
        };

        tableModel = new DefaultTableModel(
                columns, 0
        ) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {
                return false;
            }
        };

        employeeTable = new JTable(tableModel);

        employeeTable.setRowHeight(28);

        employeeTable.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        employeeTable.setForeground(TEXT_COLOR);

        employeeTable.setBackground(WHITE_COLOR);

        employeeTable.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        employeeTable.getTableHeader().setBackground(
                PRIMARY_COLOR
        );

        employeeTable.getTableHeader().setForeground(
                Color.WHITE
        );

        employeeTable.getTableHeader().setOpaque(true);

        employeeTable.setGridColor(BORDER_COLOR);

        employeeTable.setSelectionBackground(
                LIGHT_GREEN
        );

        employeeTable.setSelectionForeground(
                PRIMARY_COLOR
        );

        employeeTable.setShowGrid(true);

        employeeTable.setIntercellSpacing(
                new Dimension(1, 1)
        );

        employeeTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        employeeTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );

        int[] widths = {
                55, 85, 130, 165, 110,
                75, 105, 155, 100, 110
        };

        for (int i = 0; i < widths.length; i++) {

            employeeTable.getColumnModel()
                    .getColumn(i)
                    .setPreferredWidth(widths[i]);
        }

        employeeTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()
                            && employeeTable.getSelectedRow() != -1) {

                        fillFormFromSelectedRow();
                    }
                });

        JScrollPane tableScroll =
                new JScrollPane(employeeTable);

        tableScroll.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER_COLOR),
                        BorderFactory.createTitledBorder(
                                BorderFactory.createEmptyBorder(),
                                "Employee Records",
                                javax.swing.border.TitledBorder.LEADING,
                                javax.swing.border.TitledBorder.TOP,
                                new Font("Segoe UI", Font.BOLD, 13),
                                PRIMARY_COLOR
                        )
                )
        );

        rightPanel.add(
                searchPanel,
                BorderLayout.NORTH
        );

        rightPanel.add(
                tableScroll,
                BorderLayout.CENTER
        );

        return rightPanel;
    }

    // POPULATE DEPARTMENT FILTER

    private void populateDepartmentFilter() {

        String selectedDepartment =
                (String) departmentFilter.getSelectedItem();

        departmentFilter.removeAllItems();

        departmentFilter.addItem("All Departments");

        TreeSet<String> departments =
                new TreeSet<>(
                        String.CASE_INSENSITIVE_ORDER
                );

        for (Employee employee : allEmployees) {

            String department = employee.getDepartment();

            if (department != null
                    && !department.trim().isEmpty()) {

                departments.add(department.trim());
            }
        }

        for (String department : departments) {

            departmentFilter.addItem(department);
        }

        if (selectedDepartment != null) {

            for (int i = 0;
                 i < departmentFilter.getItemCount();
                 i++) {

                if (departmentFilter.getItemAt(i)
                        .equalsIgnoreCase(selectedDepartment)) {

                    departmentFilter.setSelectedIndex(i);

                    break;
                }
            }
        }
    }

    // SEARCH AND DEPARTMENT FILTER

    private void applyFilters() {

        if (tableModel == null
                || searchField == null
                || departmentFilter == null) {

            return;
        }

        String keyword = searchField.getText()
                .trim()
                .toLowerCase(Locale.ROOT);

        String selectedDepartment =
                (String) departmentFilter.getSelectedItem();

        tableModel.setRowCount(0);

        int serialNumber = 1;

        for (Employee employee : allEmployees) {

            String id = String.valueOf(
                    employee.getEmployeeId()
            );

            String name = safeText(
                    employee.getEmployeeName()
            );

            String email = safeText(
                    employee.getEmail()
            );

            String department = safeText(
                    employee.getDepartment()
            );

            String designation = safeText(
                    employee.getDesignation()
            );

            boolean matchesSearch =
                    keyword.isEmpty()
                    || id.toLowerCase(Locale.ROOT).contains(keyword)
                    || name.toLowerCase(Locale.ROOT).contains(keyword)
                    || email.toLowerCase(Locale.ROOT).contains(keyword)
                    || department.toLowerCase(Locale.ROOT).contains(keyword)
                    || designation.toLowerCase(Locale.ROOT).contains(keyword);

            boolean matchesDepartment =
                    selectedDepartment == null
                    || selectedDepartment.equals("All Departments")
                    || department.equalsIgnoreCase(selectedDepartment);

            if (matchesSearch && matchesDepartment) {

                addEmployeeToTable(
                        employee,
                        serialNumber
                );

                serialNumber++;
            }
        }

        employeeTable.clearSelection();
    }

    // SAFE TEXT HELPER

    private String safeText(String value) {

        return value == null ? "" : value;
    }

    private String safeCellText(Object value) {

        return value == null ? "" : value.toString();
    }

    // ADD EMPLOYEE

    private void addEmployee() {

        try {

            Employee employee = getEmployeeFromForm();

            int id = employeeDAO.addEmployee(employee);

            if (id > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Employee added successfully!\n"
                                + "Employee ID: " + id,
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearForm();

                refreshApplicationData();
            }

        } catch (IllegalArgumentException ex) {

            showError(ex.getMessage());

        } catch (SQLException ex) {

            showDatabaseError(ex);
        }
    }

    // COMPLETE FORM VALIDATION

    private Employee getEmployeeFromForm() {

        String name = nameField.getText()
                .trim()
                .replaceAll("\\s+", " ");

        String email = emailField.getText()
                .trim()
                .toLowerCase(Locale.ROOT);

        String phone = phoneField.getText().trim();

        String department = departmentField.getText()
                .trim()
                .replaceAll("\\s+", " ");

        String designation = designationField.getText()
                .trim()
                .replaceAll("\\s+", " ");

        String salaryText = salaryField.getText().trim();

        String dateText = joiningDateField.getText().trim();

        String gender =
                (String) genderBox.getSelectedItem();

        // 1. EMPTY FIELD VALIDATION

        if (name.isEmpty()) {

            throw new IllegalArgumentException(
                    "Employee name is required."
            );
        }

        if (email.isEmpty()) {

            throw new IllegalArgumentException(
                    "Email address is required."
            );
        }

        if (phone.isEmpty()) {

            throw new IllegalArgumentException(
                    "Phone number is required."
            );
        }

        if (department.isEmpty()) {

            throw new IllegalArgumentException(
                    "Department is required."
            );
        }

        if (designation.isEmpty()) {

            throw new IllegalArgumentException(
                    "Designation is required."
            );
        }

        if (salaryText.isEmpty()) {

            throw new IllegalArgumentException(
                    "Salary is required."
            );
        }

        if (dateText.isEmpty()) {

            throw new IllegalArgumentException(
                    "Joining date is required."
            );
        }

        // 2. EMPLOYEE NAME VALIDATION

        if (!name.matches(
                "[\\p{L}][\\p{L}\\p{M} .'-]*"
        )) {

            throw new IllegalArgumentException(
                    "Employee name must contain letters only.\n"
                    + "Spaces, hyphens, apostrophes and dots are allowed."
            );
        }

        // 3. EMAIL VALIDATION

        String emailPattern =
                "^[A-Za-z0-9.!#$%&'*+/=?^_`{|}~-]+@"
                + "[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}"
                + "[A-Za-z0-9])?"
                + "(?:\\.[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}"
                + "[A-Za-z0-9])?)+$";

        if (!email.matches(emailPattern)) {

            throw new IllegalArgumentException(
                    "Please enter a valid email address.\n"
                    + "Example: employee@gmail.com"
            );
        }

        // 4. PHONE NUMBER VALIDATION

        if (!phone.matches("[0-9]{10}")) {

            throw new IllegalArgumentException(
                    "Phone number must contain exactly 10 digits."
            );
        }

        // 5. GENDER VALIDATION

        if (gender == null
                || gender.equals("Select Gender")) {

            throw new IllegalArgumentException(
                    "Please select a gender."
            );
        }

        // 6. DEPARTMENT VALIDATION

        if (department.length() < 2) {

            throw new IllegalArgumentException(
                    "Please enter a valid department name."
            );
        }

        // 7. DESIGNATION VALIDATION

        if (designation.length() < 2) {

            throw new IllegalArgumentException(
                    "Please enter a valid designation."
            );
        }

        // 8. SALARY VALIDATION

        BigDecimal salary;

        try {

            salary = new BigDecimal(salaryText);

            if (salary.compareTo(BigDecimal.ZERO) <= 0) {

                throw new IllegalArgumentException(
                        "Salary must be greater than zero."
                );
            }

        } catch (NumberFormatException ex) {

            throw new IllegalArgumentException(
                    "Please enter a valid numeric salary."
            );
        }

        // 9. JOINING DATE VALIDATION

        LocalDate joiningLocalDate;

        try {

            joiningLocalDate = LocalDate.parse(dateText);

        } catch (DateTimeParseException ex) {

            throw new IllegalArgumentException(
                    "Invalid joining date.\n"
                    + "Please use YYYY-MM-DD format.\n"
                    + "Example: 2026-11-16"
            );
        }

        if (joiningLocalDate.isAfter(LocalDate.now())) {

            throw new IllegalArgumentException(
                    "Joining date cannot be in the future."
            );
        }

        Date joiningDate = Date.valueOf(joiningLocalDate);

        // RETURN VALIDATED EMPLOYEE

        return new Employee(
                name,
                email,
                phone,
                gender,
                department,
                designation,
                salary,
                joiningDate
        );
    }

    // ADD ROW TO TABLE

    private void addEmployeeToTable(
            Employee employee,
            int serialNumber
    ) {

        tableModel.addRow(new Object[]{

                serialNumber,

                employee.getEmployeeId(),

                employee.getEmployeeName(),

                employee.getEmail(),

                employee.getPhone(),

                employee.getGender(),

                employee.getDepartment(),

                employee.getDesignation(),

                employee.getSalary(),

                employee.getJoiningDate()
        });
    }

    // LOAD ALL EMPLOYEES

    private void loadEmployees() {

        try {

            allEmployees = employeeDAO.getAllEmployees();

            populateDepartmentFilter();

            applyFilters();

        } catch (SQLException ex) {

            showDatabaseError(ex);
        }
    }

    // SELECT EMPLOYEE AND FILL FORM

    private void fillFormFromSelectedRow() {

        int row = employeeTable.getSelectedRow();

        if (row < 0) {
            return;
        }

        nameField.setText(
                safeCellText(tableModel.getValueAt(row, 2))
        );

        emailField.setText(
                safeCellText(tableModel.getValueAt(row, 3))
        );

        phoneField.setText(
                safeCellText(tableModel.getValueAt(row, 4))
        );

        genderBox.setSelectedItem(
                safeCellText(tableModel.getValueAt(row, 5))
        );

        departmentField.setText(
                safeCellText(tableModel.getValueAt(row, 6))
        );

        designationField.setText(
                safeCellText(tableModel.getValueAt(row, 7))
        );

        salaryField.setText(
                safeCellText(tableModel.getValueAt(row, 8))
        );

        joiningDateField.setText(
                safeCellText(tableModel.getValueAt(row, 9))
        );
    }

    // UPDATE EMPLOYEE

    private void updateEmployee() {

        int row = employeeTable.getSelectedRow();

        if (row == -1) {

            showError(
                    "Please select an employee from the table."
            );

            return;
        }

        try {

            int employeeId = Integer.parseInt(
                    tableModel.getValueAt(row, 1).toString()
            );

            Employee employee = getEmployeeFromForm();

            employee.setEmployeeId(employeeId);

            boolean updated =
                    employeeDAO.updateEmployee(employee);

            if (updated) {

                JOptionPane.showMessageDialog(
                        this,
                        "Employee updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearForm();

                refreshApplicationData();

            } else {

                showError(
                        "Employee record was not found."
                );
            }

        } catch (IllegalArgumentException ex) {

            showError(ex.getMessage());

        } catch (SQLException ex) {

            showDatabaseError(ex);
        }
    }

    // DELETE EMPLOYEE

    private void deleteEmployee() {

        int row = employeeTable.getSelectedRow();

        if (row == -1) {

            showError(
                    "Please select an employee to delete."
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this employee?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int employeeId = Integer.parseInt(
                    tableModel.getValueAt(row, 1).toString()
            );

            boolean deleted =
                    employeeDAO.deleteEmployee(employeeId);

            if (deleted) {

                JOptionPane.showMessageDialog(
                        this,
                        "Employee deleted successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearForm();

                refreshApplicationData();

            } else {

                showError(
                        "Employee record was not found."
                );
            }

        } catch (SQLException ex) {

            showDatabaseError(ex);
        }
    }

    // CLEAR FORM

    private void clearForm() {

        nameField.setText("");

        emailField.setText("");

        phoneField.setText("");

        departmentField.setText("");

        designationField.setText("");

        salaryField.setText("");

        joiningDateField.setText(
                LocalDate.now().toString()
        );

        genderBox.setSelectedIndex(0);

        employeeTable.clearSelection();
    }

    // REFRESH APPLICATION

    private void refreshApplicationData() {

        loadEmployees();

        updateDashboard();
    }

    // DASHBOARD STATISTICS AND CHART DATA

    private void updateDashboard() {

        try {

            int total =
                    employeeDAO.getTotalEmployees();

            BigDecimal average =
                    employeeDAO.getAverageSalary();

            BigDecimal highest =
                    employeeDAO.getHighestSalary();

            Map<String, Integer> departments =
                    employeeDAO.getDepartmentCounts();

            List<Employee> employees =
                    employeeDAO.getAllEmployees();

            totalEmployeesLabel.setText(
                    String.valueOf(total)
            );

            averageSalaryLabel.setText(
                    String.format("Rs. %,.2f", average)
            );

            highestSalaryLabel.setText(
                    String.format("Rs. %,.2f", highest)
            );

            totalDepartmentsLabel.setText(
                    String.valueOf(departments.size())
            );

            departmentChart.setDepartmentData(
                    departments
            );

            salaryChart.setEmployees(employees);

            // GENDER COUNTS

            Map<String, Integer> genderCounts =
                    new LinkedHashMap<>();

            // DEPARTMENT SALARY CALCULATIONS

            Map<String, BigDecimal> salaryTotals =
                    new LinkedHashMap<>();

            Map<String, Integer> salaryCounts =
                    new LinkedHashMap<>();

            for (Employee employee : employees) {

                String gender = employee.getGender();

                if (gender == null
                        || gender.trim().isEmpty()) {

                    gender = "Not specified";

                } else {

                    gender = gender.trim();
                }

                genderCounts.put(
                        gender,
                        genderCounts.getOrDefault(gender, 0) + 1
                );

                String department =
                        employee.getDepartment();

                if (department == null
                        || department.trim().isEmpty()) {

                    department = "Unassigned";

                } else {

                    department = department.trim();
                }

                BigDecimal employeeSalary =
                        employee.getSalary();

                if (employeeSalary != null) {

                    salaryTotals.put(
                            department,
                            salaryTotals.getOrDefault(
                                    department,
                                    BigDecimal.ZERO
                            ).add(employeeSalary)
                    );

                    salaryCounts.put(
                            department,
                            salaryCounts.getOrDefault(
                                    department, 0
                            ) + 1
                    );
                }
            }

            genderChart.setGenderData(
                    genderCounts
            );

            Map<String, BigDecimal> averageSalaryByDepartment =
                    new LinkedHashMap<>();

            for (String department : salaryTotals.keySet()) {

                int count = salaryCounts.get(department);

                if (count > 0) {

                    averageSalaryByDepartment.put(
                            department,
                            salaryTotals.get(department).divide(
                                    BigDecimal.valueOf(count),
                                    2,
                                    java.math.RoundingMode.HALF_UP
                            )
                    );
                }
            }

            departmentSalaryChart.setSalaryData(
                    averageSalaryByDepartment
            );

        } catch (SQLException ex) {

            showDatabaseError(ex);
        }
    }

    // DATABASE ERROR HANDLING

    private void showDatabaseError(SQLException ex) {

        SQLException current = ex;

        while (current != null) {

            if ("23505".equals(current.getSQLState())) {

                showError(
                        "This email address is already registered.\n"
                        + "Please use a different email address."
                );

                return;
            }

            current = current.getNextException();
        }

        showError(
                "Database Error:\n" + ex.getMessage()
        );
    }

    // GENERAL ERROR MESSAGE

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Smart Employee Management System",
                JOptionPane.ERROR_MESSAGE
        );
    }

    // APPLICATION MAIN METHOD

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            LoginFrame login = new LoginFrame();

            login.setVisible(true);
        });
    }

    // DEPARTMENT CHART

    private static class DepartmentChartPanel
            extends JPanel {

        private Map<String, Integer> departmentData =
                new LinkedHashMap<>();

        private final Color barColor = CHART_CYAN;

        public DepartmentChartPanel() {

            setBackground(WHITE_COLOR);

            setPreferredSize(
                    new Dimension(500, 140)
            );
        }

        public void setDepartmentData(
                Map<String, Integer> data
        ) {

            departmentData = data == null
                    ? new LinkedHashMap<>()
                    : new LinkedHashMap<>(data);

            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setFont(
                    new Font("Segoe UI", Font.PLAIN, 12)
            );

            if (departmentData.isEmpty()) {

                g2.setColor(FRENCH_BLUE);

                g2.drawString(
                        "No department records available.",
                        20, 35
                );

                g2.dispose();

                return;
            }

            int maxCount = 1;

            for (int count : departmentData.values()) {

                maxCount = Math.max(maxCount, count);
            }

            int startY = 12;

            int rowHeight = 32;

            int labelWidth = 115;

            int availableWidth = Math.max(
                    80,
                    getWidth() - labelWidth - 70
            );

            int index = 0;

            for (Map.Entry<String, Integer> entry
                    : departmentData.entrySet()) {

                String department = entry.getKey();

                int count = entry.getValue();

                int y = startY + index * rowHeight;

                g2.setColor(TEXT_COLOR);

                g2.drawString(
                        department == null
                                ? "Unassigned"
                                : department,
                        10, y + 18
                );

                int barWidth = (int) (
                        (double) count / maxCount
                                * availableWidth
                );

                if (count > 0) {

                    barWidth = Math.max(8, barWidth);
                }

                g2.setColor(barColor);

                if (barWidth > 0) {

                    g2.fillRoundRect(
                            labelWidth,
                            y + 3,
                            barWidth,
                            20,
                            8, 8
                    );
                }

                g2.setColor(TEXT_COLOR);

                g2.drawString(
                        String.valueOf(count),
                        labelWidth + barWidth + 10,
                        y + 18
                );

                index++;
            }

            g2.dispose();
        }
    }

    // GENDER DISTRIBUTION CHART

    private static class GenderChartPanel
            extends JPanel {

        private Map<String, Integer> genderData =
                new LinkedHashMap<>();

        public GenderChartPanel() {

            setBackground(WHITE_COLOR);

            setPreferredSize(
                    new Dimension(500, 140)
            );
        }

        public void setGenderData(
                Map<String, Integer> data
        ) {

            genderData = data == null
                    ? new LinkedHashMap<>()
                    : new LinkedHashMap<>(data);

            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setFont(
                    new Font("Segoe UI", Font.PLAIN, 12)
            );

            if (genderData.isEmpty()) {

                g2.setColor(FRENCH_BLUE);

                g2.drawString(
                        "No gender records available.",
                        15, 30
                );

                g2.dispose();

                return;
            }

            int maxCount = 1;

            for (int count : genderData.values()) {

                maxCount = Math.max(maxCount, count);
            }

            int labelWidth = 105;

            int availableWidth = Math.max(
                    50,
                    getWidth() - labelWidth - 55
            );

            int rowHeight = Math.max(
                    25,
                    Math.min(32, getHeight() / genderData.size())
            );

            int index = 0;

            for (Map.Entry<String, Integer> entry
                    : genderData.entrySet()) {

                int y = 8 + index * rowHeight;

                int count = entry.getValue();

                int barWidth = (int) (
                        (double) count / maxCount
                                * availableWidth
                );

                g2.setColor(TEXT_COLOR);

                g2.drawString(
                        entry.getKey(),
                        10, y + 17
                );

                if (count > 0) {

                    barWidth = Math.max(7, barWidth);

                    g2.setColor(CHART_PURPLE);

                    g2.fillRoundRect(
                            labelWidth,
                            y + 2,
                            barWidth,
                            19,
                            8, 8
                    );
                }

                g2.setColor(TEXT_COLOR);

                g2.drawString(
                        String.valueOf(count),
                        labelWidth + barWidth + 7,
                        y + 17
                );

                index++;
            }

            g2.dispose();
        }
    }

    // AVERAGE SALARY BY DEPARTMENT CHART

    private static class DepartmentSalaryChartPanel
            extends JPanel {

        private Map<String, BigDecimal> salaryData =
                new LinkedHashMap<>();

        public DepartmentSalaryChartPanel() {

            setBackground(WHITE_COLOR);

            setPreferredSize(
                    new Dimension(500, 140)
            );
        }

        public void setSalaryData(
                Map<String, BigDecimal> data
        ) {

            salaryData = data == null
                    ? new LinkedHashMap<>()
                    : new LinkedHashMap<>(data);

            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setFont(
                    new Font("Segoe UI", Font.PLAIN, 11)
            );

            if (salaryData.isEmpty()) {

                g2.setColor(FRENCH_BLUE);

                g2.drawString(
                        "No salary records available.",
                        15, 30
                );

                g2.dispose();

                return;
            }

            BigDecimal maxSalary = BigDecimal.ZERO;

            for (BigDecimal salary : salaryData.values()) {

                if (salary != null
                        && salary.compareTo(maxSalary) > 0) {

                    maxSalary = salary;
                }
            }

            if (maxSalary.compareTo(BigDecimal.ZERO) == 0) {

                maxSalary = BigDecimal.ONE;
            }

            int labelWidth = 105;

            int valueSpace = 90;

            int availableWidth = Math.max(
                    40,
                    getWidth() - labelWidth - valueSpace - 15
            );

            int rowHeight = Math.max(
                    25,
                    Math.min(32, getHeight() / salaryData.size())
            );

            int index = 0;

            for (Map.Entry<String, BigDecimal> entry
                    : salaryData.entrySet()) {

                BigDecimal salary =
                        entry.getValue() == null
                                ? BigDecimal.ZERO
                                : entry.getValue();

                int y = 8 + index * rowHeight;

                int barWidth = (int) (
                        salary.doubleValue()
                                / maxSalary.doubleValue()
                                * availableWidth
                );

                g2.setColor(TEXT_COLOR);

                g2.drawString(
                        entry.getKey(),
                        10, y + 17
                );

                if (salary.compareTo(BigDecimal.ZERO) > 0) {

                    barWidth = Math.max(7, barWidth);

                    g2.setColor(CHART_LIGHT_PURPLE);

                    g2.fillRoundRect(
                            labelWidth,
                            y + 2,
                            barWidth,
                            19,
                            8, 8
                    );
                }

                g2.setColor(TEXT_COLOR);

                g2.drawString(
                        String.format("Rs. %,.0f", salary),
                        labelWidth + barWidth + 6,
                        y + 17
                );

                index++;
            }

            g2.dispose();
        }
    }
}
