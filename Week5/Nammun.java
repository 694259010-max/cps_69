void main() {
    IO.print("Enter distance (Km) :");
    float kilo = Float.parseFloat(IO.readln());

    IO.print("Enter fuelEfficiency(km/L) : ");
    float fuelEfficiency = Float.parseFloat(IO.readln());

    IO.print("Enter fuelPrice (Bath) ");
    float fuelPrice = Float.parseFloat(IO.readln());

    float fueluse = (kilo / fuelEfficiency);
    float totalCost = fueluse * fuelPrice;

    IO.println("Fuel used " + fueluse + "liters");
    IO.print("Total cost " + totalCost + "Bath");
}