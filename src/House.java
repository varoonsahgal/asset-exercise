public class House extends Asset {
    private String address;
    private int condition;    // 1 - excellent, 2 - good, 3 - fair, 4 - poor
    private int squareFoot;
    private int lotSize;

    public House(String description, String dateAcquired, double cost,
                 String address, int condition, int squareFoot, int lotSize) {
        super(description, dateAcquired, cost);
        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }

    public String getAddress() { return address; }
    public int getCondition() { return condition; }
    public int getSquareFoot() { return squareFoot; }
    public int getLotSize() { return lotSize; }

    @Override
    public double getValue() {
        double baseRate = 0;

        switch (condition) {
            case 1: baseRate = 180; break; // excellent
            case 2: baseRate = 130; break; // good
            case 3: baseRate = 90;  break; // fair
            case 4: baseRate = 80;  break; // poor
        }

        double houseValue = squareFoot * baseRate;
        houseValue += lotSize * 0.25;

        return houseValue;
    }
}
