public class TraditionalClient extends Client {

    // This is a subclass of 'Client' for art done traditionally. It takes
    // considerations of material used and canvas size.

    private String material; // acrylic, oil, watercolour
    private String canvasSize; // in inches
    private int hours;

    public TraditionalClient(String email, int remainingDays, double basePrice, String material, String canvasSize, int hours){

        super(email, remainingDays, basePrice);

        this.canvasSize = canvasSize;
        this.material = material;

    }
    
    // setter and getter methods for all instance variables declared in this subclass
    public String getMaterial(){return material;}
    public void setMaterial(String material){this.material = material;}

    public String getCanvasSize(){return canvasSize;}
    public void setCanvasSize(String canvasSize ){this.canvasSize = canvasSize;}

    public double calculatePrice(double hours){
        // For traditional pieces, the price is based on this formula:
        // (Hourly wage x hours spent) + cost of materials, where your hourly wage is $10.50/hr.
        // Acrylic: $45, Oil Paint: $50, Watercolour: $30

        double new_price = this.getBasePrice();

        if (material.equalsIgnoreCase("acrylic")){
            new_price += (10.15 * hours) + 45;
        }
        else if (material.equalsIgnoreCase("oil")){
            new_price += (10.15 * hours) + 50;
        }
        else if (material.equalsIgnoreCase("watercolour")){
            new_price += (10.15 * hours) + 30;
        }

        return new_price;
    }

    @Override
    public String toString(){

        // Format: Client[email@example.com @ $basePrice, in remainingDays days] medium[material, canvasSize]
        // For example: Client[leon.kennedy@hotmail.com @ $100.00, in 9 days] Traditional[acrylic, 3000X3000]
        String new_str = String.format("Client[%s @ %.2f, in %s days] Traditional[%s, %s]", this.getEmail(), this.calculatePrice(hours), this.getDays(),
                                        material, canvasSize);
        return new_str;

    }
}
