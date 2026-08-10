void main() {
    IO.print("Enter Number1 ");
    int num1 = Integer.parseInt(IO.readln());
    IO.print("Enter Number2 ");
    int num2 = Integer.parseInt(IO.readln());
    IO.println("Current -> number1 = " + num1 + " and num 2 = " + num2);
    IO.println("Swapping ............ ");

    int temp = num1;
    num1 = num2;
    num2 = temp;

    IO.println("Now -> num1 = " + num1 + " num2 =" + num2);
}
