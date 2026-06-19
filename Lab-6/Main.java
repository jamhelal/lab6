class Main {
  public static void main(String[] args) {

    // Step 3: Create map called creditHours
    MyHashMap<String, Integer> creditHours = new MyHashMap<>();

    // Step 4: put values
    creditHours.put("IT-1025", 3);
    creditHours.put("IT-1050", 3);
    creditHours.put("IT-1150", 3);
    creditHours.put("IT-2310", 3);
    creditHours.put("IT-2320", 4);
    creditHours.put("IT-2351", 4);
    creditHours.put("IT-2650", 4);
    creditHours.put("IT-2660", 4);
    creditHours.put("IT-2030", 4);

    // Step 5: check keys
    System.out.println("IT-1025: " + creditHours.containsKey("IT-1025"));
    System.out.println("IT-2110: " + creditHours.containsKey("IT-2110"));

    // Step 6: print all values in map
    System.out.println("\nAll values:");
    for (Integer v : creditHours.values()) {
      System.out.println(v);
    }

    // Step 7: remove two entries
    creditHours.remove("IT-2030");
    creditHours.remove("IT-1150");

    // Step 8: print values again
    System.out.println("\nValues after removal:");
    for (Integer v : creditHours.values()) {
      System.out.println(v);
    }
  }
}