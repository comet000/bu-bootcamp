public class Contact {

    // FIELDS: the data each Contact object holds 
    private String name;
    private String phone;
    private boolean active;

    // CONSTRUCTOR: runs when you write new Contact(...)
    public Contact(String name, String phone) {
        // 'this.name' is the field; 'name' is the parameter 
        this.name = name;
        this.phone = phone;
        // all new contacts start active 
        this.active = true;
    }

    // GETTERS: controlled read access to private fields
     public String getName()    { return name; }
     public String getPhone()   { return phone; }
     public boolean isActive()  { return active;}

    // TOSTRING: what prints when you System.out.println(contact) @Override
    // public String toString() {
    //     return "Geoffrey Hinton | +1 646 888 1717";
    // }
    @Override
    public String toString() {
        return name + " | " + phone;
    }
}
