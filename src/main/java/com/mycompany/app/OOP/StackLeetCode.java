package com.mycompany.app.OOP;

import java.util.Stack;

public class StackLeetCode {

    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if ((s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '[')) {
                stack.add(s.charAt(i));
            } else {
                if (stack.empty()
                || (s.charAt(i) == ')' && stack.peek() != '(')
                || (s.charAt(i) == ']' && stack.peek() != '[')
                || (s.charAt(i) == '}' && stack.peek() != '{')) {
                    return false;
                } else {
                    stack.pop();
                }
            }
        }
        return stack.empty();
    }

    /**
     * Your MinStack object will be instantiated and called as such:
     * MinStack obj = new MinStack();
     * obj.push(val);
     * obj.pop();
     * int param_3 = obj.top();
     * int param_4 = obj.getMin();
     */
    class MinStack {

        class StackElem {
            int val;
            int min;
            StackElem(int val, int min) {
                this.val = val;
                this.min = min;
            }
        }

        Stack<StackElem> _stack;
        public MinStack() {
            this._stack = new Stack<>();
        }

        public void push(int val) {
            if (_stack.empty() || (val < this.getMin())) {
                this._stack.add(new StackElem(val, val));
            } else {
                this._stack.add(new StackElem(val, this.getMin()));
            }
        }

        public void pop() {
            this._stack.pop();
        }

        public int top() {
            return this._stack.peek().val;
        }

        public int getMin() {
            return this._stack.peek().min;
        }
    }

    public int evalRPN(String[] tokens) {
        Stack<Integer> operandsStack = new Stack<>();
        for (String token : tokens) {
            if (!(token.equals("+") || token.equals("-") || token.equals("/") || token.equals("*"))) {
                operandsStack.push(Integer.parseInt(token));
            } else {
                Integer operand1 = operandsStack.pop();
                Integer operand2 = operandsStack.pop();
                if (token.equals("+")) {
                    operandsStack.push(operand2 + operand1);
                } else if (token.equals("-")) {
                    operandsStack.push(operand2 - operand1);
                } else if (token.equals("*")) {
                    operandsStack.push(operand2 * operand1);
                } else {
                    // (int) remove the decimal part
                    operandsStack.push((int)(operand2 / operand1));
                }
            }
        }
        return operandsStack.pop();
    }
}
