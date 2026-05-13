public class Client implements Comparable<Client> {

    // this class represents a client for art commissions.

    // instance variables: client info
    private String email; // client's email
    private int remainingDays; // remaining days until deadline
    private double basePrice; // base price
    
    public Client(String email, int remainingDays, double basePrice){

        this.email = email;
        this.remainingDays = remainingDays;
        this.basePrice = basePrice;

    }

    // setter and getter methods for all instance variables
    public String getEmail(){return email;}
    public void setEmail(String email){this.email = email;}

    public int getDays(){return remainingDays;}
    public void setDays(int remainingDays ){this.remainingDays = remainingDays;}

    public double getBasePrice(){return basePrice;}
    public void setBasePrice(double basePrice){this.basePrice = basePrice;}

    @Override
    public boolean equals(Object obj){

        // Two clients are equal if they have the same
        // base price and deadline.

        if (this == obj) return true;

        if (!(obj instanceof Client)) return false; // check if obj is a Client

        Client new_obj = (Client) obj;

        // check if base price and email are the same
        return this.basePrice == (new_obj.getBasePrice()) && this.remainingDays == new_obj.getDays();

    }

    @Override
    public int compareTo(Client other){

        // Clients are compared based on their deadlines.
        // ones with deadlines approaching soon should have more priority,
        // therefore they come first.
        // If two clients have the same deadline, they should be ordered
        // alphabetically by email.

        if (this.remainingDays > other.remainingDays){
            return 1;
        }
        else if (this.remainingDays < other.remainingDays){
            return -1;
        }
        else{
            return this.email.compareTo(other.email);
        }
    }

    @Override
    public String toString(){

        // Format: Client[email@example.com @ $basePrice, in remainingDays days]
        // For example: Client[leon.kennedy@hotmail.com @ $100.00, in 9 days]
        String new_str = String.format("Client[%s @ %.2f, in %s days]", this.getEmail(), this.getBasePrice(), this.getDays());
        return new_str;

    }
}
