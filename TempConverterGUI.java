import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TempConverterGUI extends JFrame {

    private JTextField tempInput;
    private JComboBox<String> fromScale;
    private JComboBox<String> toScale;
    private JLabel resultLabel;

    public TempConverterGUI() {
        setTitle("Temperature Converter");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Temperature input
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Enter Temperature:"), gbc);

        tempInput = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(tempInput, gbc);

        // From scale dropdown
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("From:"), gbc);

        String[] scales = {"Celsius (C)", "Fahrenheit (F)", "Kelvin (K)"};
        fromScale = new JComboBox<>(scales);
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(fromScale, gbc);

        // To scale dropdown
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("To:"), gbc);

        toScale = new JComboBox<>(scales);
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(toScale, gbc);

        // Convert button
        JButton convertButton = new JButton("Convert");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        add(convertButton, gbc);

        // Result label
        resultLabel = new JLabel(" ");
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        add(resultLabel, gbc);

        // Button action listener
        convertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                convertTemperature();
            }
        });
    }

    private void convertTemperature() {
        String tempText = tempInput.getText();
        if (tempText.isEmpty()) {
            resultLabel.setText("Please enter a temperature.");
            return;
        }

        double temp;
        try {
            temp = Double.parseDouble(tempText);
        } catch (NumberFormatException e) {
            resultLabel.setText("Invalid temperature value.");
            return;
        }

        String from = (String) fromScale.getSelectedItem();
        String to = (String) toScale.getSelectedItem();

        if (from.equals(to)) {
            resultLabel.setText(String.format("Temperature is already in %s: %.2f", to, temp));
            return;
        }

        // Extract scale character
        char fromChar = from.charAt(from.length() - 2);
        char toChar = to.charAt(to.length() - 2);

        double result = 0;

        // Convert from input scale to Celsius
        double tempInCelsius;
        switch (fromChar) {
            case 'C': tempInCelsius = temp; break;
            case 'F': tempInCelsius = (temp - 32) * 5 / 9; break;
            case 'K': tempInCelsius = temp - 273.15; break;
            default:
                resultLabel.setText("Unknown from scale.");
                return;
        }

        // Convert from Celsius to target scale
        switch (toChar) {
            case 'C': result = tempInCelsius; break;
            case 'F': result = (tempInCelsius * 9 / 5) + 32; break;
            case 'K': result = tempInCelsius + 273.15; break;
            default:
                resultLabel.setText("Unknown to scale.");
                return;
        }

        resultLabel.setText(String.format("%.2f %c is %.2f %c", temp, fromChar, result, toChar));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TempConverterGUI converterGUI = new TempConverterGUI();
            converterGUI.setVisible(true);
        });
    }
}
