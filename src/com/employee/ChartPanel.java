
package com.employee;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ChartPanel extends JPanel {

    private List<Employee> employees = new ArrayList<>();

    private final String[] salaryRanges = {
            "Below Rs. 30,000",
            "Rs. 30,000 - 39,999",
            "Rs. 40,000 - 49,999",
            "Rs. 50,000 and above"
    };

    // Final project colour palette
    private static final Color DEEP_EMERALD =
            new Color(0, 127, 95);       // #007f5f

    private static final Color FRESH_GREEN =
            new Color(43, 147, 72);      // #2b9348

    private static final Color LIGHT_GREEN =
            new Color(226, 242, 232);

    private static final Color TEXT_COLOR =
            new Color(24, 59, 42);

    public ChartPanel() {

        setBackground(Color.WHITE);

        // Enough space for all four salary ranges
        setPreferredSize(new Dimension(600, 140));
        setMinimumSize(new Dimension(350, 120));

        setBorder(
                BorderFactory.createEmptyBorder(
                        8, 12, 8, 12
                )
        );
    }

    // Receive employee records from PostgreSQL
    public void setEmployees(List<Employee> employeeList) {

        employees = employeeList == null
                ? new ArrayList<>()
                : new ArrayList<>(employeeList);

        repaint();
    }

    // Calculate employees in each salary range
    private int[] calculateSalaryCounts() {

        int[] counts = new int[4];

        for (Employee employee : employees) {

            if (employee == null || employee.getSalary() == null) {
                continue;
            }

            BigDecimal salary = employee.getSalary();

            if (salary.compareTo(
                    new BigDecimal("30000")) < 0) {

                counts[0]++;

            } else if (salary.compareTo(
                    new BigDecimal("40000")) < 0) {

                counts[1]++;

            } else if (salary.compareTo(
                    new BigDecimal("50000")) < 0) {

                counts[2]++;

            } else {

                counts[3]++;
            }
        }

        return counts;
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        int[] counts = calculateSalaryCounts();

        int maxCount = 1;

        for (int count : counts) {
            maxCount = Math.max(maxCount, count);
        }

        int leftLabelWidth = 155;
        int topPadding = 5;
        int bottomPadding = 5;

        int usableHeight = Math.max(
                salaryRanges.length,
                getHeight() - topPadding - bottomPadding
        );

        // Dynamically calculate row height
        int rowHeight = Math.max(
                1,
                usableHeight / salaryRanges.length
        );

        int barHeight = Math.min(
                20,
                Math.max(12, rowHeight - 5)
        );

        int countSpace = 28;

        int availableBarWidth = Math.max(
                35,
                getWidth() - leftLabelWidth - countSpace - 25
        );

        g2.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        FontMetrics metrics = g2.getFontMetrics();

        for (int i = 0; i < salaryRanges.length; i++) {

            int rowY = topPadding + i * rowHeight;

            int barY = rowY + (rowHeight - barHeight) / 2;

            int textY = rowY
                    + (rowHeight - metrics.getHeight()) / 2
                    + metrics.getAscent();

            // Salary range label
            g2.setColor(TEXT_COLOR);

            g2.drawString(
                    salaryRanges[i],
                    5,
                    textY
            );

            // Light green background track
            g2.setColor(LIGHT_GREEN);

            g2.fillRoundRect(
                    leftLabelWidth,
                    barY,
                    availableBarWidth,
                    barHeight,
                    8,
                    8
            );

            // Calculate bar width
            int barWidth = (int) (
                    (double) counts[i] / maxCount
                            * availableBarWidth
            );

            // Draw salary bar
            if (counts[i] > 0) {

                barWidth = Math.max(8, barWidth);

                g2.setColor(FRESH_GREEN);

                g2.fillRoundRect(
                        leftLabelWidth,
                        barY,
                        barWidth,
                        barHeight,
                        8,
                        8
                );
            }

            // Employee count
            g2.setColor(DEEP_EMERALD);

            g2.drawString(
                    String.valueOf(counts[i]),
                    leftLabelWidth + availableBarWidth + 8,
                    textY
            );
        }

        g2.dispose();
    }
}
