void main() {
    IO.print("Enter your midterm  ");
    int midterm = Integer.parseInt(IO.readln());

    IO.print("Enter your final ");
    int finalscore = Integer.parseInt(IO.readln());
    int total = midterm + finalscore;
    if (total >= 50) {

        IO.println(" Your total score is " + total + "the result is pass!! ");
    } else {

        IO.println(" Your total score is " + total + "the result is fail!! ");
    }

}
