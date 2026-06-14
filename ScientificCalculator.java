// ScientificCalculator.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Ellipse2D;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class ScientificCalculator extends JFrame implements ActionListener {
    
    // Display fields
    private JTextField expressionField;
    private JTextField resultField;
    
    // Calculator variables
    private String currentExpression = "";
    private boolean lastActionWasEquals = false;
    private boolean isRadians = true;
    private boolean isInverse = false;
    
    // Button references for color changes
    private JButton radButton;
    private JButton degButton;
    private JButton invButton;
    
    public ScientificCalculator() {
        setTitle("Taskin Ahmad   ID-242910701126");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 680);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);
        
        initComponents();
        setVisible(true);
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(0, 0));
        
        // Display Panel - Original style
        JPanel displayPanel = new JPanel(new GridLayout(2, 1, 0, 0));
        displayPanel.setBackground(Color.WHITE);
        displayPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        
        expressionField = new JTextField("");
        expressionField.setFont(new Font("Arial", Font.PLAIN, 18));
        expressionField.setHorizontalAlignment(JTextField.RIGHT);
        expressionField.setEditable(false);
        expressionField.setBorder(null);  // Original - no border
        expressionField.setBackground(Color.WHITE);
        expressionField.setForeground(Color.GRAY);
        
        resultField = new JTextField("0");
        resultField.setFont(new Font("Arial", Font.BOLD, 40));
        resultField.setHorizontalAlignment(JTextField.RIGHT);
        resultField.setEditable(false);
        resultField.setBorder(null);  // Original - no border
        resultField.setBackground(Color.WHITE);
        resultField.setForeground(Color.BLACK);
        
        displayPanel.add(expressionField);
        displayPanel.add(resultField);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.insets = new Insets(4, 4, 4, 4);
        
        // Button layout
        String[][] buttons = {
            {"sin", "cos", "tan", "rad", "deg"},
            {"log", "ln", "(", ")", "inv"},
            {"!", "AC", "%", "←", "÷"},
            {"^", "7", "8", "9", "*"},
            {"√", "4", "5", "6", "-"},
            {"π", "1", "2", "3", "+"},
            {"e", "00", "0", ".", "="}
        };
        
        int row = 0;
        for (String[] buttonRow : buttons) {
            int col = 0;
            for (String text : buttonRow) {
                if (text != null && !text.isEmpty()) {
                    JButton button = createCircularButton(text);
                    button.addActionListener(this);
                    
                    // Store references to specific buttons
                    if (text.equals("rad")) {
                        radButton = button;
                    } else if (text.equals("deg")) {
                        degButton = button;
                    } else if (text.equals("inv")) {
                        invButton = button;
                    }
                    
                    gbc.gridx = col;
                    gbc.gridy = row;
                    buttonPanel.add(button, gbc);
                }
                col++;
            }
            row++;
        }
        
        // Set initial button colors
        updateModeButtonColors();
        
        add(displayPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }
    
    private JButton createCircularButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int size = Math.min(getWidth(), getHeight());
                int x = (getWidth() - size) / 2;
                int y = (getHeight() - size) / 2;
                
                // Fill background (circular)
                g2.setColor(getBackground());
                g2.fillOval(x, y, size, size);
                
                // Draw border
                g2.setColor(new Color(200, 200, 200));
                g2.drawOval(x, y, size, size);
                
                // Draw text
                FontMetrics fm = g2.getFontMetrics();
                String buttonText = getText();
                int textX = (getWidth() - fm.stringWidth(buttonText)) / 2;
                int textY = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                g2.setColor(getForeground());
                g2.setFont(getFont());
                g2.drawString(buttonText, textX, textY);
                
                g2.dispose();
            }
            
            @Override
            protected void paintBorder(Graphics g) {
                // Border is drawn in paintComponent
            }
            
            @Override
            public boolean contains(int x, int y) {
                int size = Math.min(getWidth(), getHeight());
                int centerX = getWidth() / 2;
                int centerY = getHeight() / 2;
                int radius = size / 2;
                return Math.pow(x - centerX, 2) + Math.pow(y - centerY, 2) <= Math.pow(radius, 2);
            }
            
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(70, 70);
            }
            
            @Override
            public Dimension getMinimumSize() {
                return new Dimension(60, 60);
            }
        };
        
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        
        // Color scheme
        if (text.equals("=")) {
            button.setBackground(new Color(66, 133, 244));
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Arial", Font.BOLD, 20));
        } 
        else if (text.equals("÷") || text.equals("*") || text.equals("+") || text.equals("-")) {
            button.setBackground(new Color(245, 245, 245));
            button.setForeground(new Color(255, 100, 0));
            button.setFont(new Font("Arial", Font.BOLD, 18));
        }
        else if (text.equals("AC") || text.equals("%") || text.equals("inv") || 
                 text.equals("rad") || text.equals("deg") || text.equals("log") || 
                 text.equals("ln") || text.equals("sin") || text.equals("cos") || 
                 text.equals("tan") || text.equals("(") || text.equals(")") ||
                 text.equals("!") || text.equals("^") || text.equals("√")) {
            button.setBackground(new Color(240, 240, 245));
            button.setForeground(new Color(50, 50, 50));
            button.setFont(new Font("Arial", Font.PLAIN, 12));
        }
        else if (text.equals("π") || text.equals("e")) {
            button.setBackground(new Color(240, 240, 245));
            button.setForeground(new Color(100, 100, 100));
            button.setFont(new Font("Arial", Font.BOLD, 14));
        }
        else if (text.equals("←")) {
            button.setBackground(new Color(240, 240, 245));
            button.setForeground(new Color(50, 50, 50));
            button.setFont(new Font("Arial", Font.BOLD, 16));
        }
        else if (text.equals("00")) {
            button.setBackground(Color.WHITE);
            button.setForeground(Color.BLACK);
            button.setFont(new Font("Arial", Font.BOLD, 14));
        }
        else {
            button.setBackground(Color.WHITE);
            button.setForeground(Color.BLACK);
            button.setFont(new Font("Arial", Font.BOLD, 16));
        }
        
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    private void updateModeButtonColors() {
        if (isRadians) {
            radButton.setBackground(new Color(255, 140, 0));
            radButton.setForeground(Color.WHITE);
            degButton.setBackground(new Color(240, 240, 245));
            degButton.setForeground(new Color(50, 50, 50));
        } else {
            degButton.setBackground(new Color(255, 140, 0));
            degButton.setForeground(Color.WHITE);
            radButton.setBackground(new Color(240, 240, 245));
            radButton.setForeground(new Color(50, 50, 50));
        }
    }
    
    private void updateInvButtonColor() {
        if (isInverse) {
            invButton.setBackground(new Color(255, 140, 0));
            invButton.setForeground(Color.WHITE);
        } else {
            invButton.setBackground(new Color(240, 240, 245));
            invButton.setForeground(new Color(50, 50, 50));
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        
        // Handle number buttons
        if (command.matches("[0-9]")) {
            handleNumber(command);
        }
        else if (command.equals("00")) {
            handleNumber("00");
        }
        else if (command.equals(".")) {
            handleDecimal();
        }
        // Handle operators
        else if (command.equals("+") || command.equals("-")) {
            handleOperator(command);
        }
        else if (command.equals("*")) {
            handleOperator("*");
        }
        else if (command.equals("÷")) {
            handleOperator("/");
        }
        // Handle equals
        else if (command.equals("=")) {
            calculateResult();
        }
        // Handle clear
        else if (command.equals("AC")) {
            clearAll();
        }
        // Handle backspace/delete
        else if (command.equals("←")) {
            backspace();
        }
        // Handle percentage
        else if (command.equals("%")) {
            percentage();
        }
        // Handle constants
        else if (command.equals("π")) {
            handleConstant(String.valueOf(Math.PI));
        }
        else if (command.equals("e")) {
            handleConstant(String.valueOf(Math.E));
        }
        // Handle mode with visual feedback
        else if (command.equals("rad")) {
            isRadians = true;
            updateModeButtonColors();
        }
        else if (command.equals("deg")) {
            isRadians = false;
            updateModeButtonColors();
        }
        // Handle inverse toggle with visual feedback
        else if (command.equals("inv")) {
            isInverse = !isInverse;
            updateInvButtonColor();
        }
        // Handle parentheses
        else if (command.equals("(")) {
            addParentheses("(");
        }
        else if (command.equals(")")) {
            addParentheses(")");
        }
        // Handle scientific functions with inverse support
        else if (command.equals("sin")) {
            if (isInverse) {
                arcsin();
            } else {
                sin();
            }
            isInverse = false;
            updateInvButtonColor();
        }
        else if (command.equals("cos")) {
            if (isInverse) {
                arccos();
            } else {
                cos();
            }
            isInverse = false;
            updateInvButtonColor();
        }
        else if (command.equals("tan")) {
            if (isInverse) {
                arctan();
            } else {
                tan();
            }
            isInverse = false;
            updateInvButtonColor();
        }
        else if (command.equals("log")) {
            if (isInverse) {
                power10();
            } else {
                log10();
            }
            isInverse = false;
            updateInvButtonColor();
        }
        else if (command.equals("ln")) {
            if (isInverse) {
                powerE();
            } else {
                naturalLog();
            }
            isInverse = false;
            updateInvButtonColor();
        }
        // Handle other functions
        else if (command.equals("√")) {
            squareRoot();
        }
        else if (command.equals("^")) {
            handleOperator("^");
        }
        else if (command.equals("!")) {
            factorial();
        }
    }
    
    private void handleNumber(String num) {
        if (lastActionWasEquals) {
            currentExpression = "";
            expressionField.setText("");
            lastActionWasEquals = false;
        }
        
        if (currentExpression.isEmpty()) {
            currentExpression = num;
        } else {
            currentExpression += num;
        }
        expressionField.setText(currentExpression);
        resultField.setText(currentExpression);
    }
    
    private void handleDecimal() {
        if (lastActionWasEquals) {
            currentExpression = "";
            expressionField.setText("");
            lastActionWasEquals = false;
        }
        
        String[] parts = currentExpression.split("[+\\-*/^()]");
        String lastPart = parts.length > 0 ? parts[parts.length - 1] : "";
        
        if (!lastPart.contains(".")) {
            if (currentExpression.isEmpty() || isOperator(currentExpression.charAt(currentExpression.length() - 1) + "")) {
                currentExpression += "0.";
            } else {
                currentExpression += ".";
            }
            expressionField.setText(currentExpression);
            resultField.setText(currentExpression);
        }
    }
    
    private void handleOperator(String op) {
        if (lastActionWasEquals) {
            lastActionWasEquals = false;
        }
        
        if (!currentExpression.isEmpty()) {
            char lastChar = currentExpression.charAt(currentExpression.length() - 1);
            if (isOperator(lastChar + "")) {
                currentExpression = currentExpression.substring(0, currentExpression.length() - 1) + op;
            } else {
                currentExpression += op;
            }
            expressionField.setText(currentExpression);
            resultField.setText(currentExpression);
        } else if (op.equals("-")) {
            currentExpression = "-";
            expressionField.setText(currentExpression);
            resultField.setText(currentExpression);
        }
    }
    
    private void handleConstant(String constant) {
        if (lastActionWasEquals) {
            currentExpression = "";
            expressionField.setText("");
            lastActionWasEquals = false;
        }
        currentExpression += constant;
        expressionField.setText(currentExpression);
        resultField.setText(currentExpression);
    }
    
    private void backspace() {
        if (lastActionWasEquals) {
            currentExpression = "";
            expressionField.setText("");
            lastActionWasEquals = false;
        }
        if (currentExpression.length() > 0) {
            currentExpression = currentExpression.substring(0, currentExpression.length() - 1);
            expressionField.setText(currentExpression);
            resultField.setText(currentExpression.isEmpty() ? "0" : currentExpression);
        } else {
            resultField.setText("0");
        }
    }
    
    private void calculateResult() {
        if (currentExpression.isEmpty()) return;
        
        try {
            double result = evaluateExpression(currentExpression);
            String formattedResult = formatResult(result);
            
            expressionField.setText(currentExpression + " =");
            resultField.setText(formattedResult);
            
            currentExpression = formattedResult;
            lastActionWasEquals = true;
        } catch (Exception e) {
            expressionField.setText(currentExpression + " =");
            resultField.setText("Error");
            currentExpression = "";
        }
    }
    
    private double evaluateExpression(String expression) throws Exception {
        expression = expression.replaceAll("\\s", "");
        return parseExpression(expression);
    }
    
    private int index = 0;
    private String expr;
    
    private double parseExpression(String expression) throws Exception {
        expr = expression;
        index = 0;
        return parseAddSubtract();
    }
    
    private double parseAddSubtract() throws Exception {
        double result = parseMultiplyDivide();
        
        while (index < expr.length()) {
            char op = expr.charAt(index);
            if (op == '+') {
                index++;
                result += parseMultiplyDivide();
            } else if (op == '-') {
                index++;
                result -= parseMultiplyDivide();
            } else {
                break;
            }
        }
        return result;
    }
    
    private double parseMultiplyDivide() throws Exception {
        double result = parsePower();
        
        while (index < expr.length()) {
            char op = expr.charAt(index);
            if (op == '*') {
                index++;
                result *= parsePower();
            } else if (op == '/') {
                index++;
                double divisor = parsePower();
                if (divisor == 0) throw new Exception("Division by zero");
                result /= divisor;
            } else {
                break;
            }
        }
        return result;
    }
    
    private double parsePower() throws Exception {
        double result = parseUnary();
        
        if (index < expr.length() && expr.charAt(index) == '^') {
            index++;
            double exponent = parsePower();
            result = Math.pow(result, exponent);
        }
        return result;
    }
    
    private double parseUnary() throws Exception {
        if (index >= expr.length()) {
            throw new Exception("Unexpected end");
        }
        
        char ch = expr.charAt(index);
        if (ch == '+') {
            index++;
            return parseUnary();
        } else if (ch == '-') {
            index++;
            return -parseUnary();
        } else {
            return parsePrimary();
        }
    }
    
    private double parsePrimary() throws Exception {
        if (index >= expr.length()) {
            throw new Exception("Unexpected end");
        }
        
        char ch = expr.charAt(index);
        
        if (ch == '(') {
            index++;
            double result = parseAddSubtract();
            if (index >= expr.length() || expr.charAt(index) != ')') {
                throw new Exception("Missing )");
            }
            index++;
            return result;
        } else if (Character.isDigit(ch) || ch == '.') {
            return parseNumber();
        } else {
            if (index + 2 < expr.length() && expr.substring(index, index + 3).equals("sin")) {
                index += 3;
                double arg = parsePrimary();
                if (!isRadians) arg = Math.toRadians(arg);
                return Math.sin(arg);
            } else if (index + 2 < expr.length() && expr.substring(index, index + 3).equals("cos")) {
                index += 3;
                double arg = parsePrimary();
                if (!isRadians) arg = Math.toRadians(arg);
                return Math.cos(arg);
            } else if (index + 2 < expr.length() && expr.substring(index, index + 3).equals("tan")) {
                index += 3;
                double arg = parsePrimary();
                if (!isRadians) arg = Math.toRadians(arg);
                return Math.tan(arg);
            } else if (index + 2 < expr.length() && expr.substring(index, index + 3).equals("log")) {
                index += 3;
                double arg = parsePrimary();
                if (arg <= 0) throw new Exception("Log error");
                return Math.log10(arg);
            } else if (index + 1 < expr.length() && expr.substring(index, index + 2).equals("ln")) {
                index += 2;
                double arg = parsePrimary();
                if (arg <= 0) throw new Exception("Ln error");
                return Math.log(arg);
            } else {
                throw new Exception("Unknown: " + ch);
            }
        }
    }
    
    private double parseNumber() throws Exception {
        int start = index;
        boolean hasDecimal = false;
        
        while (index < expr.length()) {
            char ch = expr.charAt(index);
            if (Character.isDigit(ch)) {
                index++;
            } else if (ch == '.' && !hasDecimal) {
                hasDecimal = true;
                index++;
            } else {
                break;
            }
        }
        
        return Double.parseDouble(expr.substring(start, index));
    }
    
    private void squareRoot() {
        try {
            double value = evaluateCurrentExpression();
            if (value >= 0) {
                double result = Math.sqrt(value);
                expressionField.setText("√(" + currentExpression + ") =");
                resultField.setText(formatResult(result));
                currentExpression = formatResult(result);
                lastActionWasEquals = true;
            } else {
                resultField.setText("Error");
            }
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void factorial() {
        try {
            double value = evaluateCurrentExpression();
            if (value >= 0 && value == (int) value) {
                long result = factorialRecursive((int) value);
                expressionField.setText("(" + currentExpression + ")! =");
                resultField.setText(String.valueOf(result));
                currentExpression = String.valueOf(result);
                lastActionWasEquals = true;
            } else {
                resultField.setText("Error: Integer only");
            }
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private long factorialRecursive(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorialRecursive(n - 1);
    }
    
    private void sin() {
        try {
            double value = evaluateCurrentExpression();
            if (!isRadians) value = Math.toRadians(value);
            double result = Math.sin(value);
            expressionField.setText("sin(" + currentExpression + ") =");
            resultField.setText(formatResult(result));
            currentExpression = formatResult(result);
            lastActionWasEquals = true;
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void arcsin() {
        try {
            double value = evaluateCurrentExpression();
            if (value >= -1 && value <= 1) {
                double result = Math.asin(value);
                if (!isRadians) result = Math.toDegrees(result);
                expressionField.setText("sin⁻¹(" + currentExpression + ") =");
                resultField.setText(formatResult(result));
                currentExpression = formatResult(result);
                lastActionWasEquals = true;
            } else {
                resultField.setText("Error: Value out of range [-1, 1]");
            }
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void cos() {
        try {
            double value = evaluateCurrentExpression();
            if (!isRadians) value = Math.toRadians(value);
            double result = Math.cos(value);
            expressionField.setText("cos(" + currentExpression + ") =");
            resultField.setText(formatResult(result));
            currentExpression = formatResult(result);
            lastActionWasEquals = true;
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void arccos() {
        try {
            double value = evaluateCurrentExpression();
            if (value >= -1 && value <= 1) {
                double result = Math.acos(value);
                if (!isRadians) result = Math.toDegrees(result);
                expressionField.setText("cos⁻¹(" + currentExpression + ") =");
                resultField.setText(formatResult(result));
                currentExpression = formatResult(result);
                lastActionWasEquals = true;
            } else {
                resultField.setText("Error: Value out of range [-1, 1]");
            }
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void tan() {
        try {
            double value = evaluateCurrentExpression();
            if (!isRadians) value = Math.toRadians(value);
            double result = Math.tan(value);
            expressionField.setText("tan(" + currentExpression + ") =");
            resultField.setText(formatResult(result));
            currentExpression = formatResult(result);
            lastActionWasEquals = true;
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void arctan() {
        try {
            double value = evaluateCurrentExpression();
            double result = Math.atan(value);
            if (!isRadians) result = Math.toDegrees(result);
            expressionField.setText("tan⁻¹(" + currentExpression + ") =");
            resultField.setText(formatResult(result));
            currentExpression = formatResult(result);
            lastActionWasEquals = true;
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void log10() {
        try {
            double value = evaluateCurrentExpression();
            if (value > 0) {
                double result = Math.log10(value);
                expressionField.setText("log(" + currentExpression + ") =");
                resultField.setText(formatResult(result));
                currentExpression = formatResult(result);
                lastActionWasEquals = true;
            } else {
                resultField.setText("Error: Log of non-positive");
            }
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void power10() {
        try {
            double value = evaluateCurrentExpression();
            double result = Math.pow(10, value);
            expressionField.setText("10^(" + currentExpression + ") =");
            resultField.setText(formatResult(result));
            currentExpression = formatResult(result);
            lastActionWasEquals = true;
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void naturalLog() {
        try {
            double value = evaluateCurrentExpression();
            if (value > 0) {
                double result = Math.log(value);
                expressionField.setText("ln(" + currentExpression + ") =");
                resultField.setText(formatResult(result));
                currentExpression = formatResult(result);
                lastActionWasEquals = true;
            } else {
                resultField.setText("Error: Ln of non-positive");
            }
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void powerE() {
        try {
            double value = evaluateCurrentExpression();
            double result = Math.exp(value);
            expressionField.setText("e^(" + currentExpression + ") =");
            resultField.setText(formatResult(result));
            currentExpression = formatResult(result);
            lastActionWasEquals = true;
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void percentage() {
        try {
            double value = evaluateCurrentExpression();
            double result = value / 100;
            expressionField.setText(currentExpression + "% =");
            resultField.setText(formatResult(result));
            currentExpression = formatResult(result);
            lastActionWasEquals = true;
        } catch (Exception e) {
            resultField.setText("Error");
        }
    }
    
    private void addParentheses(String parentheses) {
        if (lastActionWasEquals) {
            currentExpression = "";
            expressionField.setText("");
            lastActionWasEquals = false;
        }
        currentExpression += parentheses;
        expressionField.setText(currentExpression);
        resultField.setText(currentExpression);
    }
    
    private double evaluateCurrentExpression() throws Exception {
        if (currentExpression.isEmpty()) return 0;
        return evaluateExpression(currentExpression);
    }
    
    private boolean isOperator(String ch) {
        return ch.equals("+") || ch.equals("-") || ch.equals("*") || ch.equals("/") || ch.equals("^");
    }
    
    private void clearAll() {
        currentExpression = "";
        expressionField.setText("");
        resultField.setText("0");
        lastActionWasEquals = false;
        isInverse = false;
        updateInvButtonColor();
    }
    
    private String formatResult(double result) {
        if (Double.isNaN(result) || Double.isInfinite(result)) return "Error";
        if (result == (long) result) return String.valueOf((long) result);
        BigDecimal bd = new BigDecimal(result);
        bd = bd.setScale(10, RoundingMode.HALF_UP);
        String formatted = bd.toPlainString();
        formatted = formatted.replaceAll("0*$", "");
        formatted = formatted.replaceAll("\\.$", "");
        return formatted;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ScientificCalculator());
    }
}