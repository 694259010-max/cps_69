 void main() {

    IO.print("Enter Salaly: ");
    double salary= Double.parseDouble(IO.readln());
    double tax = (10.0 / 100.0 ) * salary;

     IO.println("Salaly = %.2f , Tax = %.2f ".formatted(salary,tax));
 } 
