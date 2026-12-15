package lab_week_12;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab_Week_12 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrame frame = new JFrame("Lab Stopwatch");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(450, 350);
                frame.setLocationRelativeTo(null);
                frame.add(new StopWatchPanel());
                frame.setVisible(true);
            }
        });
    }
}

class StopWatchPanel extends JPanel {
    private int elapsedSeconds = 0;
    private int recordCount = 0;
    private JLabel timeLabel;
    private JTextArea recordedArea;
    private Timer timer;

    public StopWatchPanel() {
        setLayout(new BorderLayout(15, 15));

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        JPanel displayPanel = new JPanel(new BorderLayout());
        JLabel headerLabel = new JLabel("Elapsed time");
        headerLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        timeLabel = new JLabel("00:00", SwingConstants.CENTER);
        timeLabel.setFont(new Font("SansSerif", Font.BOLD, 42));
        displayPanel.add(headerLabel, BorderLayout.NORTH);
        displayPanel.add(timeLabel, BorderLayout.CENTER);

        JPanel controlsWrapper = new JPanel(new BorderLayout());
        JLabel controlsHeader = new JLabel("Controls");
        controlsHeader.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel buttonGrid = new JPanel(new GridLayout(2, 2, 10, 10));
        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        JButton recordButton = new JButton("Record");
        JButton restartButton = new JButton("Restart");

        buttonGrid.add(startButton);
        buttonGrid.add(stopButton);
        buttonGrid.add(recordButton);
        buttonGrid.add(restartButton);

        controlsWrapper.add(controlsHeader, BorderLayout.NORTH);
        controlsWrapper.add(buttonGrid, BorderLayout.CENTER);

        topPanel.add(displayPanel, BorderLayout.WEST);
        topPanel.add(controlsWrapper, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        JLabel recordedHeader = new JLabel("Recorded times");
        recordedHeader.setFont(new Font("SansSerif", Font.PLAIN, 14));

        recordedArea = new JTextArea();
        recordedArea.setEditable(false);
        recordedArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(recordedArea);

        bottomPanel.add(recordedHeader, BorderLayout.NORTH);
        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.CENTER);

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                elapsedSeconds++;
                updateDisplay();
            }
        });

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!timer.isRunning()) {
                    timer.start();
                }
            }
        });

        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.stop();
            }
        });

        recordButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                recordCount++;
                recordedArea.append(recordCount + " " + timeLabel.getText() + "\n");
            }
        });

        restartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                elapsedSeconds = 0;
                recordCount = 0;
                updateDisplay();
                recordedArea.setText("");
                timer.restart();
            }
        });
    }

    private void updateDisplay() {
        int minutes = elapsedSeconds / 60;
        int seconds = elapsedSeconds % 60;
        timeLabel.setText(String.format("%02d:%02d", minutes, seconds));
    }
}