void main() {
    IO.print("Enter productprice");
    int productPrice = Integer.parseInt(IO.readln());
    IO.print("Enter product");
    int product = Integer.parseInt(IO.readln());
    IO.print("enter amount");
    int amount = Integer.parseInt(IO.readln());
    int total = productPrice * product;
    if (total >= amount) {
        IO.println("“Not enough money");
    } else {
        int change = amount - total;

        int b500, b100, b50, b20;
        int c10, c5, c2;

        b500 = change / 500;
        change = change % 500;

        b100 = change / 100;
        change = change % 100;

        b50 = change / 50;
        change = change % 50;

        b20 = change / 20;
        change = change % 20;

        c10 = change / 10;
        change = change % 10;

        c5 = change / 5;
        change = change % 5;

        c2 = change / 2;
        change = change % 2;

        IO.println(" Frive-hundred note =" + b500 + "note (s) ");
        IO.println(" Hundred note =" + b100 + "note (s) ");
        IO.println(" fifty note=" + b50 + "note (s) ");
        IO.println(" Twenty note =" + b20 + "note (s) ");
        IO.println(" Ten coin =" + c10 + "coin (s) ");
        IO.println(" Five coin =" + c5 + "coin (s) ");
        IO.println(" Two coin =" + c2 + "coin (s) ");
        IO.println(" one coin =" + change + "coin (s) ");
    }
}