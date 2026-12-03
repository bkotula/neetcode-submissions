class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();
        int total = 0;
        for (String operation : operations) {
            switch (operation) {
                case "D" -> {
                    int doubled = stack.peek() * 2;
                    stack.push(doubled);
                    total += doubled;
                }
                case "+" -> {
                    int last = stack.pop();
                    int sum = last + stack.peek();
                    stack.push(last);
                    stack.push(sum);
                    total += sum;
                }
                case "C" -> total -= stack.pop();
                default -> {
                    int current = Integer.parseInt(operation);
                    stack.push(current);
                    total += current;
                }
            }
        }
        return total;
    }
}

// 1, 2, 3, 4, + , 5

// [1] -> total: 1

// [1, 2] -> total: 3

// [1,2, 3] -> total: 6

// [1,2,3,4] - > total:10

// [1,2,3,4,7] -> total: 17
