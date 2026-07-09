void main() {
    IO.print("Enter  houre: ");
    int hours = Integer.parseInt(IO.readln());

    IO.print("Enter minutes: ");
    int minutes = Integer.parseInt(IO.readln());

    int totalMinutes = (hours * 60) + minutes;
    IO.println("total minutes = " + totalMinutes + " minutes");
}