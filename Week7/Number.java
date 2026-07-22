void main() {
    IO.print("Enter Number1 ");
    int number1 = Integer.parseInt(IO.readln());

    IO.print("Enter Number2 ");
    int number2 = Integer.parseInt(IO.readln());
    int result;
    if (number1 > number2) {

        result = number1 - number2;
        IO.println("total number = " + result);
    } else {
        result = number1 + number2;
        IO.println("total number = " + result);
    }

}
