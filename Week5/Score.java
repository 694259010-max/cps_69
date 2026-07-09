void main() {
    IO.print("Enter score 1: ");
    double score1 = Double.parseDouble(IO.readln());
    IO.print("Enter score 2: ");
    double score2 = Double.parseDouble(IO.readln());
    IO.print("Enter score 3: ");
    double score3 = Double.parseDouble(IO.readln());
    IO.print("Enter bonus: ");
    double bonus = Double.parseDouble(IO.readln());
    double totalScore = score1 + score2 + score3;
    double totalwithBonus = totalScore + bonus;
    double average = totalwithBonus / 3;
    IO.println("Total Score = " + totalScore + " points");
    IO.println("Total with bonus = " + totalwithBonus + " points");
    IO.println("Average of Total with Bonus = " + average + " points");
}