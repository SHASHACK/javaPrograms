package coding;

import java.util.*;

class Intern {
    String id;
    boolean prefersShared; // true = shared, false = single
    Set<String> blacklist;

    Intern(String id, boolean prefersShared, Set<String> blacklist) {
        this.id = id;
        this.prefersShared = prefersShared;
        this.blacklist = blacklist;
    }
}

class Apartment {
    String id;
    int capacity; // 1 for single, >=2 for shared

    Apartment(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
    }
}

public class InternHousingAllocator {

    Map<String, Intern> interns = new HashMap<>();
    List<Apartment> singleApartments = new ArrayList<>();
    List<Apartment> sharedApartments = new ArrayList<>();

    Map<String, String> internToApartment = new HashMap<>();
    Set<String> assignedInterns = new HashSet<>();

    public void assignApartments() {
        // Step 1: Assign single apartments to those who prefer them
        Iterator<Apartment> singleIt = singleApartments.iterator();
        for (Intern intern : interns.values()) {
            if (!intern.prefersShared && singleIt.hasNext()) {
                Apartment apt = singleIt.next();
                internToApartment.put(intern.id, apt.id);
                assignedInterns.add(intern.id);
                singleIt.remove();
            }
        }

        // Step 2: Build compatibility graph for shared apartments
        List<String> unassignedSharedPref = new ArrayList<>();
        for (Intern intern : interns.values()) {
            if (intern.prefersShared && !assignedInterns.contains(intern.id)) {
                unassignedSharedPref.add(intern.id);
            }
        }

        // Step 3: Greedily pair compatible interns and assign shared apartments
        Set<String> used = new HashSet<>();
        Iterator<Apartment> sharedIt = sharedApartments.iterator();

        for (int i = 0; i < unassignedSharedPref.size(); i++) {
            String internA = unassignedSharedPref.get(i);
            if (used.contains(internA)) continue;

            for (int j = i + 1; j < unassignedSharedPref.size(); j++) {
                String internB = unassignedSharedPref.get(j);
                if (used.contains(internB)) continue;

                Intern a = interns.get(internA);
                Intern b = interns.get(internB);

                if (!a.blacklist.contains(b.id) && !b.blacklist.contains(a.id) && sharedIt.hasNext()) {
                    Apartment apt = sharedIt.next();
                    internToApartment.put(a.id, apt.id);
                    internToApartment.put(b.id, apt.id);
                    assignedInterns.add(a.id);
                    assignedInterns.add(b.id);
                    used.add(a.id);
                    used.add(b.id);
                    break;
                }
            }
        }

        // Step 4: Assign remaining interns to any available singles
        singleIt = singleApartments.iterator();
        for (Intern intern : interns.values()) {
            if (!assignedInterns.contains(intern.id) && singleIt.hasNext()) {
                Apartment apt = singleIt.next();
                internToApartment.put(intern.id, apt.id);
                assignedInterns.add(intern.id);
                singleIt.remove();
            }
        }

        // Print final assignment
        for (Map.Entry<String, String> entry : internToApartment.entrySet()) {
            System.out.println("Intern " + entry.getKey() + " -> Apartment " + entry.getValue());
        }

        // Interns who couldn't be assigned
        for (Intern intern : interns.values()) {
            if (!assignedInterns.contains(intern.id)) {
                System.out.println("Intern " + intern.id + " could not be assigned.");
            }
        }
    }

    // Method to add data
    public void addIntern(String id, boolean prefersShared, Set<String> blacklist) {
        interns.put(id, new Intern(id, prefersShared, blacklist));
    }

    public void addApartment(String id, int capacity) {
        Apartment apt = new Apartment(id, capacity);
        if (capacity == 1)
            singleApartments.add(apt);
        else
            sharedApartments.add(apt);
    }

    public static void main(String[] args) {
        InternHousingAllocator allocator = new InternHousingAllocator();

        // Sample interns
        allocator.addIntern("Alice", false, Set.of("Bob"));
        allocator.addIntern("Bob", true, Set.of("Alice"));
        allocator.addIntern("Charlie", true, Set.of());
        allocator.addIntern("David", true, Set.of());

        // Sample apartments
        allocator.addApartment("Apt1", 1);
        allocator.addApartment("Apt2", 2);
        allocator.addApartment("Apt3", 1);

        allocator.assignApartments();
    }
}
