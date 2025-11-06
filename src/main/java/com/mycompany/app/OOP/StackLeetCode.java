package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class StackLeetCode {

    class MyStack<T> {
        StackElem<T> head;
        int _size;
        class StackElem<T> {
            T value;
            StackElem<T> previous;
            StackElem(T value) {
                this.value = value;
                this.previous = null;
            }
        }

        MyStack() {
            _size = 0;
        }

        T pop() {
            if (isEmpty()) {
                return null;
            }
            T poppedValue = head.value;
            StackElem<T> newHead = head.previous;
            head.previous = null;
            head = newHead;
            _size--;
            return poppedValue;
        }

        T peek() {
            if (isEmpty()) {
                return null;
            }
            return head.value;
        }
        int size() {
            return _size;
        }
        boolean isEmpty() {
            return _size == 0;
        }
        void push(T value) {
            StackElem<T> newElem = new StackElem<>(value);
            if (head == null) {
                head = newElem;
            } else {
                newElem.previous = head;
                head = newElem;
            }
            _size++;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("[");

            StackElem<T> currentElem = this.head;
            while (currentElem != null) {
                sb.append(currentElem.value);
                currentElem = currentElem.previous;
                if (currentElem != null) {
                    sb.append(" ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }
    // https://leetcode.com/problems/valid-parentheses/
    public boolean isValid(String s) {
        MyStack<Character> stack = new MyStack<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ')' || s.charAt(i) == ']' ||s.charAt(i) == '}' ) {
                if (stack.size() == 0) {
                    return false;
                }
                Character top = stack.pop();
                if ((s.charAt(i) == ')' && top != '(')
                || (s.charAt(i) == ']' && top != '[')
                || (s.charAt(i) == '}' && top != '{')){
                    return false;
                }
            } else {
                stack.push(s.charAt(i));
            }
        }
        return stack.isEmpty();
    }

    /**
     * Your MinStack object will be instantiated and called as such:
     * MinStack obj = new MinStack();
     * obj.push(val);
     * obj.pop();
     * int param_3 = obj.top();
     * int param_4 = obj.getMin();
     */
    class MinStack2 {
        int size;
        StackElem head;
        StackElem minElem;

        class StackElem {
            int value;
            StackElem prev;
            StackElem nextMinElem;
            StackElem(int value) {
                this.value = value;
            }
        }

        public MinStack2() {
        }

        public void push(int val) {
            StackElem newElem = new StackElem(val);
            if (head != null) {
                newElem.prev = head;

                if (newElem.value <= minElem.value) {
                    newElem.nextMinElem = minElem;
                    minElem = newElem;
                }
            } else {
                minElem = newElem;
            }
            head = newElem;
            size++;
        }

        public void pop() {
            if (size == 0) {
                return;
            }
            if (head == minElem) {
                minElem = head.nextMinElem;
            }
            StackElem poppedElem = head;
            head = poppedElem.prev;
            poppedElem.prev = null;
            size--;
        }

        public int top() {
            if (size == 0) {
                return Integer.MAX_VALUE;
            }
            return head.value;
        }

        public int getMin() {
            if (size == 0) {
                return Integer.MAX_VALUE;
            }
            return minElem.value;
        }
    }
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

    // https://leetcode.com/problems/evaluate-reverse-polish-notation/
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

    // https://leetcode.com/problems/generate-parentheses/description/

    void generateParenthesisHelper(int n, int open, int close, List<String> result, StringBuilder sb) {
        if (open == n && close == n) {
            result.add(sb.toString());
            return;
        }
        if (open == n && close < n) {
            sb.append(')');
            generateParenthesisHelper(n, open, close+1, result, sb);
            sb.deleteCharAt(sb.length()-1);
        } else if (open == close) {
            sb.append('(');
            generateParenthesisHelper(n, open + 1, close, result, sb);
            sb.deleteCharAt(sb.length()-1);
        } else {
            sb.append('(');
            generateParenthesisHelper(n, open + 1, close, result, sb);
            sb.deleteCharAt(sb.length()-1);
            sb.append(')');
            generateParenthesisHelper(n, open, close + 1, result, sb);
            sb.deleteCharAt(sb.length()-1);
        }
    }

    public List<String> generateParenthesis(int n) {
        int open = 0;
        int close = 0;
        List<String> result = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        generateParenthesisHelper(n, open, close, result, sb);
        return result;
    }

    // https://leetcode.com/problems/daily-temperatures/description/
    public int[] dailyTemperatures(int[] temperatures) {
        class DailyTemperature {
            int index;
            int temperature;
            DailyTemperature(int index, int temperature) {
                this.index = index;
                this.temperature = temperature;
            }
            @Override
            public String toString() {
                return "index = " + index + " temp = " + temperature;
            }
        }
        int[] result = new int[temperatures.length];

        // in the brute force solution, while moving forward to find the next day with higher temperature
        // we might encounter result, not for the day we are actively trying to solve, but for the day we encounter along the way.
        // as soon as this happen, the day whose result is found is no longer of interest, and can be removed from consideration to save time
        // we can check the list of interest and repeat this removal process until the temperature of the current day is no longer higher than any in the list,
        // because of the way we remove checked days, the values in the list are decreasing
        // therefore this check "the temperature of the current day is no longer higher than any in the list" can be done against the top of the list
        // these operation basically models stack operations
        Stack<DailyTemperature> dailyTempStack = new Stack<>();
        result[result.length-1] = 0;
        dailyTempStack.add(new DailyTemperature(0, temperatures[0]));
        for (int i = 1; i < temperatures.length; i++) {
            if (temperatures[i] > dailyTempStack.peek().temperature) {
                while (!dailyTempStack.isEmpty() && (temperatures[i] > dailyTempStack.peek().temperature)){
                    DailyTemperature popped = dailyTempStack.pop();
                    result[popped.index] = i - popped.index;
                }
            }
            dailyTempStack.add(new DailyTemperature(i, temperatures[i]));
        }
        // empty() ?
        while (!dailyTempStack.isEmpty()) {
            result[dailyTempStack.pop().index] = 0;
        }
        return result;
    }

    // https://leetcode.com/problems/car-fleet/
    public int carFleet(int target, int[] position, int[] speed) {
        class Tuple {
            int position;
            int speed;
            Tuple(int position, int speed) {
                this.position = position;
                this.speed = speed;
            }
            @Override
            public String toString() {
                return("p = " + position + " s = " + speed);
            }
        }
        List<Tuple> tupleList = new ArrayList<>();
        for (int i = 0; i < position.length; i++) {
            tupleList.add(new Tuple(position[i], speed[i]));
        }
        tupleList.sort((a,b) -> (b.position - a.position));

        List<Tuple> fleetList = new ArrayList<>();
        for (Tuple tuple : tupleList) {
            if (fleetList.isEmpty()) {
                fleetList.add(tuple);
                continue;
            }
            Tuple nearestFleetAhead = fleetList.get(fleetList.size()-1);
            float remainingTimeNearestFleetAhead = (float)(target - nearestFleetAhead.position) / nearestFleetAhead.speed;
            float remainingTimeCurrentFleet = (float)(target - tuple.position) / tuple.speed;
            if (remainingTimeNearestFleetAhead < remainingTimeCurrentFleet) {
                fleetList.add(tuple);
            }
        }
        return fleetList.size();
    }
}
