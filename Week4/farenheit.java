 void main() {
    IO.print("Enter Fahrenheit: ");
    double fahrenheit = Double.parseDouble(IO.readln());
    double celsius = (5 / 9.0) * (fahrenheit - 32);

     IO.println("fahrenheit = %.2f , celsius = %.2f ".formatted(fahrenheit,celsius));
}
