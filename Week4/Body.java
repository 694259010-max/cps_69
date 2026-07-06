void main() {
    IO.print("Enter Your width ");
    double widht = Double.parseDouble(IO.readln());

    IO.print("Enter Your length ");
    double length = Double.parseDouble(IO.readln());

    Double area = (widht * length) / 360;

    IO.println("area = " + area);
}
