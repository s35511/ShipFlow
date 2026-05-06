public class PickupPointShipment extends ShipmentOrder{
    private String lockerSize;
    private boolean fragile;

    public PickupPointShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, String lockerSize, boolean fragile) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.lockerSize = lockerSize;
        this.fragile = fragile;
    }

    @Override
    protected double calculateBasePrice() {
        return getBaseFee() + getDistanceKm() * 0.75 ;
    }

    @Override
    protected double calculateAdditionalFee() {
        double additionalFee=0;
        if(lockerSize.equals("S")){
            additionalFee+=5;
        }
        if(lockerSize.equals("M")) {
            additionalFee+=10;
        }
        if(lockerSize.equals("L")){
            additionalFee+=18;
        }
        if(fragile){
           additionalFee+=12;
        }
        return additionalFee;
    }

    @Override
    public String getShipmentType() {
        return "Pickup point";
    }
    @Override
    protected void validateSpecificRules(){
        if(!"S".equals(lockerSize) && !"M".equals(lockerSize) && !"L".equals(lockerSize)){
            throw new IllegalArgumentException("Locker size must be S, M or L");
        }
    }

}
