import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.util.Stack;

public class Controller {

    @FXML
    private Label mainDisplay; 
    @FXML
    private Label resultDisplay; 

    private StringBuilder expression = new StringBuilder();
    private double lastAnswer = 0.0;

    /**
     * Handles number and decimal button clicks.
     */
    @FXML
    private void getButtonValue(javafx.event.ActionEvent event) {
        Button source = (Button) event.getSource();
        String value = source.getText();
        expression.append(value);
        updateMainDisplay();
    }

    /**
     * Handles operator button clicks (+, -, *, /).
     */
    @FXML
    private void getOperator(javafx.event.ActionEvent event) {
        Button source = (Button) event.getSource();
        String op = source.getText();

        if (expression.length() == 0 && op.equals("-")) {
            // allow negative numbers at start
            expression.append(op);
        } else if (expression.length() > 0) {
            char lastChar = expression.charAt(expression.length() - 1);
            if ("+-*/".indexOf(lastChar) >= 0) {
                // replace last operator if double pressed
                expression.setCharAt(expression.length() - 1, op.charAt(0));
            } else {
                expression.append(op);
            }
        }
        updateMainDisplay();
    }

    /**
     * Clears the whole display (AC).
     */
    @FXML
    private void clearDisplay() {
        expression.setLength(0);
        resultDisplay.setText("");
        mainDisplay.setText("");
    }

    /**
     * Deletes the last character (DEL).
     */
    @FXML
    private void deleteValue() {
        if (expression.length() > 0) {
            expression.deleteCharAt(expression.length() - 1);
        }
        updateMainDisplay();
    }

    /**
     * Closes the application (CLOSE button).
     */
    @FXML
    private void close() {
        System.exit(0);
    }

    /**
     * Evaluates the expression (= button).
     */
    @FXML
    private void calculate() {
        try {
            double result = evaluateExpression(expression.toString());
            resultDisplay.setText(String.valueOf(result));
            lastAnswer = result;
        } catch (Exception e) {
            resultDisplay.setText("Error");
        }
    }

    /**
     * ANS button – reuses last result.
     */
    @FXML
    private void insertAnswer() {
        expression.append(lastAnswer);
        updateMainDisplay();
    }

    private void updateMainDisplay() {
        mainDisplay.setText(expression.toString());
    }

    /**
     * Very basic math expression evaluator (handles +, -, *, /).
     */
    private double evaluateExpression(String exp) {
        // Convert to postfix (shunting yard) and evaluate
        Stack<Double> values = new Stack<>();
        Stack<Character> ops = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                StringBuilder sb = new StringBuilder();
                while (i < exp.length() &&
                        (Character.isDigit(exp.charAt(i)) || exp.charAt(i) == '.')) {
                    sb.append(exp.charAt(i));
                    i++;
                }
                i--;
                values.push(Double.parseDouble(sb.toString()));
            } else if (c == '(') {
                ops.push(c);
            } else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    values.push(applyOp(ops.pop(), values.pop(), values.pop()));
                }
                ops.pop();
            } else if ("+-*/".indexOf(c) >= 0) {
                while (!ops.isEmpty() && hasPrecedence(c, ops.peek())) {
                    values.push(applyOp(ops.pop(), values.pop(), values.pop()));
                }
                ops.push(c);
            }
        }

        while (!ops.isEmpty()) {
            values.push(applyOp(ops.pop(), values.pop(), values.pop()));
        }
        return values.pop();
    }

    private boolean hasPrecedence(char op1, char op2) {
        if (op2 == '(' || op2 == ')') return false;
        if ((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-')) return false;
        return true;
    }

    private double applyOp(char op, double b, double a) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': 
                if (b == 0) throw new ArithmeticException("Divide by zero");
                return a / b;
        }
        return 0;
    }
}
