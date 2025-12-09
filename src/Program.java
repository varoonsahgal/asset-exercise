import java.util.ArrayList;

public class Program {
    public static void main(String[] args) {

        ArrayList<Asset> myAssets = new ArrayList<>();

        // Add Houses
        myAssets.add(new House(
                "My primary home", "2015-06-01", 250000,
                "123 Main St", 1, 2000, 8000));

        myAssets.add(new House(
                "Vacation home", "2020-08-10", 300000,
                "88 Beach Drive", 2, 1500, 5000));

        // Add Vehicles
        myAssets.add(new Vehicle(
                "Tom's truck", "2018-04-12", 40000,
                "Ford F-150", 2018, 120000));

        myAssets.add(new Vehicle(
                "My car", "2022-02-01", 28000,
                "Honda Civic", 2022, 30000));

        // LOOP THROUGH ASSETS
        for (int i = 0; i < myAssets.size(); i++) {
            Asset a = myAssets.get(i);

            System.out.println("\n------------------");
            System.out.println("Description: " + a.getDescription());
            System.out.println("Acquired:    " + a.getDateAcquired());
            System.out.println("Cost:        $" + a.getOriginalCost());

            // identify type and downcast
            if (a instanceof House) {
                House h = (House) a;
                System.out.println("House Address: " + h.getAddress());
            }
            else if (a instanceof Vehicle) {
                Vehicle v = (Vehicle) a;
                System.out.println("Vehicle: " + v.getYear() + " " + v.getMakeModel());
            }

            // polymorphic call
            System.out.println("Current Value: $" + a.getValue());
        }
    }
}
