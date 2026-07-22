void main() {
    IO.print("Enter A number");
    int number = Integer.parseInt(IO.readln());
    if (number == 1) {
        IO.print("Enter the base of the triangle");
        double base = Double.parseDouble(IO.readln());

        IO.print("Enter the height of the triangle");
        double height = Double.parseDouble(IO.readln());
        double area = (base * height) / 2;
        IO.println("Area of triangle" + area);
    } else if (number == 2) {

        IO.print("enter your weight in kilogram");
        double weight = Double.parseDouble(IO.readln());
        IO.print("enter your height in meters");
        double height = Double.parseDouble(IO.readln());
        double bmi = weight / (height * height);
        IO.println("Your BMI for weight = " + weight + "kg and height = " + height + "meters is " + bmi);
    } else {

        IO.println("Invalid choice");
    }
}
