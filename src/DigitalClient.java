public class DigitalClient extends Client {

    // This is a subclass of 'Client' for art done digitally. It takes
    // considerations of software used and canvas size.

    private String software; // software options are Procreate & Clip Studio Paint (CSP)
    private String canvasSize; // in inches

    public DigitalClient(String email, int remainingDays, double basePrice, String software, String canvasSize){

        super(email, remainingDays, basePrice);

        this.software = software;
        this.canvasSize = canvasSize;

    }
    
    // setter and getter methods for all instance variables declared in this subclass
    public String getSoftware(){return software;}
    public void setSoftware(String software){this.software = software;}

    public String getCanvasSize(){return canvasSize;}
    public void setCanvasSize(String canvasSize ){this.canvasSize = canvasSize;}

    public double calculatePrice(){
        // For digital pieces, the price is based on this formula:
        // (width x height) x multiplier, where our multiplier is $1.25 per square inch.
        // However, if the program is CSP, there is a %5 added fee to the calculated price.
        // CSP is a subscription-based art program, therefore you charge this fee if a piece
        // requires more time.

        double new_price = this.getBasePrice();
        String[] getCanvas = canvasSize.split("x"); // ex. 4x5 --> [4,5]
        int width = Integer.parseInt(getCanvas[0]); // ex. 4
        int height = Integer.parseInt(getCanvas[1]); // ex. 5

        if (software.equalsIgnoreCase("CSP")){
            new_price += (width * height) * 1.25;
            new_price = (new_price * 1.05);
        }
        else if (software.equalsIgnoreCase("procreate")){
            new_price += (width * height) * 1.25;
        }

        return new_price;
    }

     @Override
    public String toString(){

        // Format: Client[email@example.com @ $basePrice, in remainingDays days] medium[software, fileFormat, canvasSize]
        // For example: Client[leon.kennedy@hotmail.com @ $100.00, in 9 days] Digital[Procreate, PSD, 3000X3000]
        String new_str = String.format("Client[%s @ %.2f, in %s days] Digital[%s, PSD, %s] ", this.getEmail(), this.calculatePrice(), this.getDays(),
                                        software, canvasSize);
        return new_str;

    }
}
