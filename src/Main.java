//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        🟢 Variables in Java
//
//        A variable is a container that stores data.
//        In Java, you must declare a type before using a variable.
        int age = 30;
        double salary = 55000.75;
        boolean isEmployed = true;
        char level = 'B';
        String name = "Tosin";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: $" + salary);
        System.out.println("Employed: " + isEmployed);
        System.out.println("Level: " + level);

//        Operators in Java
//        Operators are symbols that perform operations on variables and values.
//        1. Arithmetic Operators
//        Used for math operations.
        int a = 10, b = 3;

        System.out.println(a + b); // 13  (Addition)
        System.out.println(a - b); // 7   (Subtraction)
        System.out.println(a * b); // 30  (Multiplication)
        System.out.println(a / b); // 3   (Division → integer division)
        System.out.println(a % b); // 1   (Modulus → remainder)

//        🟢 2. Assignment Operators
//        Used to assign values.
        int x = 5;   // assign 5
        x += 3;      // x = x + 3 → 8
        x -= 2;      // x = x - 2 → 6
        x *= 4;      // x = x * 4 → 24
        x /= 6;      // x = x / 6 → 4
        x %= 3;      // x = x % 3 → 1
//        🟢  3. Comparison (Relational) Operators
//        Return a boolean (true/false).

         b = 20;

        System.out.println(a == b); // false (equal)
        System.out.println(a != b); // true  (not equal)
        System.out.println(a > b);  // false
        System.out.println(a < b);  // true
        System.out.println(a >= 10); // true
        System.out.println(b <= 10); // false

//        4. Logical Operators
//        Work with boolean values.

        boolean xl = true;
        boolean y = false;

        System.out.println(xl && y); // false (AND → both must be true)
        System.out.println(xl || y); // true  (OR → at least one true)
        System.out.println(!xl);     // false (NOT → reverses value)

//        5. Increment & Decrement
//        Increase or decrease by 1.

        int n = 5;

        System.out.println(++n); // 6 (pre-increment → add first, then use)
        System.out.println(n++); // 6 (post-increment → use first, then add)
        System.out.println(n);   // 7

        System.out.println(--n); // 6 (pre-decrement)
        System.out.println(n--); // 6 (post-decrement)
        System.out.println(n);   // 5

//        Day 4: Control Flow (if-else & switch)
//        Control flow decides what code runs based on conditions.
//        🟢 1. if Statement
//        Executes code only if condition is true.
         age = 18;

        if (age >= 18) {
            System.out.println("You are an adult.");
        }
//        🟢 2. if-else
//        Runs one block if condition is true, otherwise another block.
         age = 16;

        if (age >= 18) {
            System.out.println("You are an adult.");
        } else {
            System.out.println("You are underage.");
        }

//        🟢 3. if-else if-else
//        Checks multiple conditions.
        int score = 75;

        if (score >= 90) {
            System.out.println("Grade A");
        } else if (score >= 75) {
            System.out.println("Grade B");
        } else if (score >= 50) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }

//        🟢 4. switch Statement
//        Used when you have many possible values of a single variable.
        int day = 3;

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Invalid day");
        }

//        Day 5: Loops in Java
//        Loops let you repeat code without writing it many times.

//        🟢 1. for Loop
//        Used when you know how many times to repeat.
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i);
        }

//        🟢 2. while Loop
//        Used when you don’t know how many times to repeat (condition-based).

        int i = 1;
        while (i <= 5) {
            System.out.println("Count: " + i);
            i++;
        }

//        🟢 3. do-while Loop
//        Similar to while, but it runs at least once.
         i = 1;
        do {
            System.out.println("Count: " + i);
            i++;
        } while (i <= 5);

//        🟢 4. for-each Loop
//        Used to loop through arrays or collections.
        String[] fruits = {"Apple", "Banana", "Orange"};

        for (String fruit : fruits) {
            System.out.println(fruit);
        }

    }
}