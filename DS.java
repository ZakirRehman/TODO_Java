
import com.sun.jdi.Value;

// class jarvis {
//     public static void main(String[] args) {
//         System.out.println("Hello, World!");
//     }
// }
// class DS {
//     public static void main(String[] args) {
//         System.out.println("Data Structures");
//     }
// }



// class Alog {
//    int a = 10;
//    int b = 20;
//     public void sum() {
//         System.out.println(a + b);
//     }
// }
// class DS {
//     public static void main(String[] args) {
//         Alog obj = new Alog();
//         obj.sum();
//     }
// }

// class game {
//     public static void main(String[] args) {
//         int a = int(input("Enter a number: "));
//         System.out.println("You entered: " + a);
//     }
// }
// class game {
//     public static void main(String[] args) {
//         System.out.println("Hello World");
//     }
// 
class StackAllFunction{
    int size = 5;
    int top = -1;
    int Stack[] = new int[size];
    void Push (intValue){
        if(isFull())
        System.out.println("Stack Over Flow");
        
    }
    else {
      top ++
      Stack[top] = value;
      System.out.println(Stack[top] + "Pushed to Stack");
      top --;

    }
}
// POP
    void pop(){
        {
            if(isEmpty())
            System.out.println("Stack Under Flow");
        }
        else {
            int value = Stack[top];
            top --;
            System.out.println(value + "Popped from Stack");
        }
    }
    
    // Peek
    void peek(){
        if(isEmpty())
        System.out.println("Stack is Empty");
    }
    else {
        System.out.println("Top element is: " + Stack[top]);
    }