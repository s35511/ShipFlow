public abstract class ShipmentOrder implements SummaryPrintable {
    private String orderNumber;
    private String customerName;
    private double distanceKm;
    private double baseFee;
    private boolean insured;
    private double lastCalculatedPrice;

    public ShipmentOrder(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.distanceKm = distanceKm;
        this.baseFee = baseFee;
        this.insured = insured;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    private void validateOrder(){
        if(orderNumber == null){
            throw new IllegalArgumentException("Order number can't be null");
        }
        if(customerName == null){
            throw new IllegalArgumentException("Customer name can't be null");
        }
        if(distanceKm<=0){
            throw new IllegalArgumentException("Distance must be greater than 0");
        }
        if(baseFee<=0){
            throw new IllegalArgumentException("Base fee must be greater than 0");
        }
    }
    protected void validateSpecificRules(){

    }
    private double applyInsurance(double price){
        if(insured){
            price+=price*0.07;
        }
        return price;
    }
    protected double applyBusinessDiscount(double price){
        return price;
    }
    private void printProcessingResult(){
        System.out.println("Order Number: " + orderNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Distance in km: " + distanceKm);
        System.out.println("Final price: " + lastCalculatedPrice);
    }

    public String buildSummaryLine(){
      return "Order Number: " + orderNumber
              + " Customer Name: " + customerName
              + " Distance in km: " + distanceKm
              + " Shipment type: " + getShipmentType()
              + " Final price: " + lastCalculatedPrice;
    }
    protected abstract double calculateBasePrice();
    protected abstract double calculateAdditionalFee();
    public abstract String getShipmentType();

    public final void processOrder() {
        validateOrder();
        validateSpecificRules();

        double price = calculateBasePrice();
        price += calculateAdditionalFee();
        price = applyInsurance(price);
        price = applyBusinessDiscount(price);

        lastCalculatedPrice = price;
        printProcessingResult();
    }
}
