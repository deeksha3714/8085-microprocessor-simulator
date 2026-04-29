package cpu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Scanner;

import cpu.CPU;

public class CPUUI extends JFrame {

    private JTextArea stateArea;
    private JTextArea inputArea;
    private JTextArea outputArea;
    private JTextField addressField;

    private CPU cpu;
    private Scanner sc;

    public CPUUI(CPU cpu) {
        this.cpu = cpu;
        this.sc = new Scanner(System.in); // placeholder (you may replace later)

        setTitle("CPU Simulator");
        setSize(1000, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== LEFT: STATE DISPLAY =====
        stateArea = new JTextArea();
        stateArea.setEditable(false);
        JScrollPane leftPane = new JScrollPane(stateArea);
        leftPane.setBorder(BorderFactory.createTitledBorder("States"));

        // ===== CENTER: INPUT + ADDRESS =====
        JPanel centerPanel = new JPanel(new BorderLayout());

        inputArea = new JTextArea();
        JScrollPane inputScroll = new JScrollPane(inputArea);
        inputScroll.setBorder(BorderFactory.createTitledBorder("Input"));

        JPanel addressPanel = new JPanel(new BorderLayout());
        addressPanel.setBorder(BorderFactory.createTitledBorder("Initial Address"));
        addressField = new JTextField();
        addressPanel.add(addressField, BorderLayout.CENTER);

        centerPanel.add(inputScroll, BorderLayout.CENTER);
        centerPanel.add(addressPanel, BorderLayout.SOUTH);

        // ===== RIGHT: OUTPUT =====
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane rightPane = new JScrollPane(outputArea);
        rightPane.setBorder(BorderFactory.createTitledBorder("Output"));

        // ===== MAIN GRID =====
        JPanel grid = new JPanel(new GridLayout(1, 3));
        grid.add(leftPane);
        grid.add(centerPanel);
        grid.add(rightPane);

        add(grid, BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel();

        JButton inputBtn = new JButton("Input");
        JButton memoryBtn = new JButton("Memory Access");
        JButton executeBtn = new JButton("Execute");

        // ===== BUTTON ACTIONS =====

        inputBtn.addActionListener(e -> {
            // TODO: Connect UI inputArea to Scanner if needed
            cpu.input(sc);
        });

        memoryBtn.addActionListener(e -> {
            // TODO: Use addressField value if needed
            cpu.memoryAccess(sc);
        });

        executeBtn.addActionListener(e -> {
            cpu.execute(sc);

            // TODO: Update UI areas after execution
            // stateArea.setText(...);
            // outputArea.setText(...);
        });

        buttonPanel.add(inputBtn);
        buttonPanel.add(memoryBtn);
        buttonPanel.add(executeBtn);

        add(buttonPanel, BorderLayout.SOUTH);
    }
}