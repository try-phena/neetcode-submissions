class MinStack {

    private int[] stack;
    private int[] mins;
    private int size;

    public MinStack() {
        stack = new int[1000];
        mins = new int[1000];
        size = 0;
    }

    public void push(int val) {
        if (size == stack.length) {
            resize();
        }

        stack[size] = val;

        if (size == 0 || val < mins[size - 1]) {
            mins[size] = val;
        } else {
            mins[size] = mins[size - 1];
        }

        size++;
    }

    public void pop() {
        size--;
    }

    public int top() {
        return stack[size - 1];
    }

    public int getMin() {
        return mins[size - 1];
    }

    private void resize() {
        int[] newStack = new int[stack.length * 2];
        int[] newMins = new int[mins.length * 2];
        for (int i = 0; i < size; i++) {
            newStack[i] = stack[i];
            newMins[i] = mins[i];
        }
        stack = newStack;
        mins = newMins;
    }
}