public class Stack {
    private static int top;
    private static int capacity;
    private static Customer stack[];

    Stack(int size){
        top = -1;
        capacity = size;
        stack = new Customer[capacity];
    }

    static void stackPush(Customer item){
        if(top == capacity - 1){
            System.out.printf("\nStack is full\n");
            return;
        }
        stack[++top] = item;
    }

    static Customer stackPop(){
        if(top == -1){
            System.out.printf("\nStack is Empty\n");
            return null;
        }

        return stack[top--];
    }

    static void stackDisplay(){
        if (top == -1) {
            System.out.printf("Stack is Empty\n");
            return;
        }

        for(int i= top; i >= 0; i--){
            System.out.printf(" %s", stack[i].toString());
        }
        System.out.println();
    }

    static void stackTop(){
        if (top == -1) {
            System.out.printf("Stack is Empty\n");
            return;
        }
        System.out.printf("\nTop Element of the stack: %s\n", stack[top].toString());
    }
}
