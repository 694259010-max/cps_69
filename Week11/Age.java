void main() {
    IO.print("Enter your age");
    int age = Integer.parseInt(IO.readln());
    if (age <= 0) {
        IO.println("eror input");
    } else if (age <= 9) {
        IO.println("your are in child");
    } else if (age <= 19) {
        IO.println("your are in teenager");
    } else if (age <= 59) {
        IO.println("your are in adult");
    } else if (age <= 100) {
        IO.println("your are in senior");
    } else {
        IO.println("Please!!!!! enter you age again");
    }
}