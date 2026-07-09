void main() {
    IO.print("Enter salaly ");
    int salaly = Integer.parseInt(IO.readln());

    IO.print("Enter detuctionpercent ");
    int detuctionpercent = Integer.parseInt(IO.readln());
    float detuction = salaly * detuctionpercent / 100;
    float netsalary = salaly - detuction;
    IO.println("Detuction = " + detuction + " baht");
    IO.println("Net sarary = " + netsalary + " baht");
}