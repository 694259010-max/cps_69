void main() {
    IO.print("Enter initialsaving ");
    int initialsaving = Integer.parseInt(IO.readln());
    IO.print("Enter monthlysaving) ");
    int monthlysaving = Integer.parseInt(IO.readln());
    IO.print("Enter month ");
    int month = Integer.parseInt(IO.readln());
    IO.print("Enter interestpercent) ");
    int interestpercent = Integer.parseInt(IO.readln());

    double totalsaving = initialsaving + monthlysaving * month;
    double interest = totalsaving * interestpercent / 100;
    double finalsaving = totalsaving + interest;

    IO.println("Totalsaving before interest = " + totalsaving + "bath");
    IO.println("Interest = " + interest + "bath");
    IO.println("finalsaving =  " + finalsaving + "bath");
}
