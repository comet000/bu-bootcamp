import java.util.*; 
 
public class ContactManager { 
 
    public static void main(String[] args) { 
 
        HashMap<String, Contact> contacts = new HashMap<>(); 
 
        // Step 4: add contacts here
        contacts.put("Homer Simpson", new Contact("Homer Simpson", "+1 333 222 1111"));
        contacts.put("Mr. Burns", new Contact("Mr. Burns", "+1 333 222 2222"));  
        contacts.put("Groundskeeper Willy", new Contact("Groundskeeper Willy", "+1 333 222 3333"));  
        contacts.put("Sideshow Bob", new Contact("Sideshow Bob", "+1 333 222 4444"));  
        contacts.put("Smithers", new Contact("Smithers", "+1 333 222 5555"));    
 
        // Step 5: look up a contact
        String[] namesToSearch = {"Mr. Burns", "Lisa Simpson"};

        for (String name : namesToSearch) {
            Contact found = contacts.get(name);
            if (found == null) {
                System.out.println("\n" + "Contact not found." + "\n");
            } else {
                System.out.println("\n" + found + "\n");
            }
        }
 
        // Step 6: print sorted list
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println("=== All Contacts ===");

        for (Contact contact : sorted) {
            System.out.println(contact);
        }
    } 
}