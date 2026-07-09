void main() {
    IO.print("Enter price of one dress : ");
    int price = Integer.parseInt(IO.readln());
    IO.print("Enter price of one dresses to buy : ");
    int number = Integer.parseInt(IO.readln());
    IO.print("Enter discount rate : ");
    int discount = Integer.parseInt(IO.readln());
    IO.println("------------------------------------------");
    float totalcost = price * number;
    float discountamount = number * discount;
    float netpay = totalcost - discountamount;
    IO.println("Total cost = " + "total cost = " + totalcost + "bath");
    IO.println("Discount Amount= " + "total cost = " + discount + "bath");
    IO.println("Net pay = " + "net pay = " + totalcost + "bath");
}
