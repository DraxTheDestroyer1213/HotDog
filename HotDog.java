/**
 * Prints all possible hot dog combinations and their prices.
 */
public class HotDog {
   // returns the number of combinations
   public long printMenu( ) {
    
      String[] toppings = {"Ketchup", "Mustard", "Chopped Onions", // Store the topping names and prices
            "Tomato Wedge", "Sweet Relish", "Sport Peppers", "Sauerkraut"};
      int[] prices = {15, 17, 20, 25, 30, 35, 45};

      long count = 1; // Find the total number of combinations

      for (int i = 0; i < toppings.length; i++) { // Double the count for each topping
         count *= 2;
      }
    
      for (int i = 0; i < count; i++) { // Go through every combination
         int price = 99;
         String description = "Dog in Bun";

         for (int j = 0; j < toppings.length; j++) { // Check which toppings are included
            if ((i & (1 << j)) != 0) {

               if (description.equals("Dog in Bun")) { // Add the topping to the description
                  description += " with " + toppings[j];
               } else {
                  description += ", " + toppings[j];
               }
              
               price += prices[j]; // Add the topping price
            }
         }
        
         System.out.printf("%3d %-80s $%4.2f%n", // Print the hot dog and its price
               i, description, price / 100.0);
      }

      return count;
   }

   public static void main( String [ ] args ) {
      HotDog obj = new HotDog( );
      long count = obj.printMenu( );
      assert count == 128;
   }
}