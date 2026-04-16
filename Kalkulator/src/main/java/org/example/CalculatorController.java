package org.example;

public class CalculatorController {

    private CalculatorModel model;
    private CalculatorView view;

    private String current = "";
    private double firstNumber = 0;
    private String operator = "";

    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;

        for (int i = 0; i < 10; i++) {
            int digit = i;
            view.addListener(view.getNumberButtons()[i], e -> appendNumber(digit));
        }

        view.addListener(view.getAddBtn(), e -> setOperator("+"));
        view.addListener(view.getSubBtn(), e -> setOperator("-"));
        view.addListener(view.getMulBtn(), e -> setOperator("*"));
        view.addListener(view.getDivBtn(), e -> setOperator("/"));


        view.addListener(view.getEqBtn(), e -> calculate());
        view.addListener(view.getClearBtn(), e -> clear());
        view.addListener(view.getBackBtn(), e -> backspace());
    }

    private void appendNumber(int num) {
        current += num;
        view.setDisplay(current);
    }

    private void setOperator(String op) {
        try {
            firstNumber = Double.parseDouble(current);
            operator = op;
            current = "";
        } catch (Exception e) {
            view.showError("Введіть число");
        }
    }

    private void calculate() {
        try {
            double secondNumber = Double.parseDouble(current);
            double result = model.calculate(firstNumber, secondNumber, operator);
            current = String.valueOf(result);
            view.setDisplay(current);
        } catch (Exception e) {
            view.showError(e.getMessage());
        }
    }

    private void clear() {
        current = "";
        operator = "";
        firstNumber = 0;
        view.setDisplay("");
    }

    private void backspace() {
        if (!current.isEmpty()) {
            current = current.substring(0, current.length() - 1);
            view.setDisplay(current);
        }
    }
}
