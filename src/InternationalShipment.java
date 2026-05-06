public class InternationalShipment extends ShipmentOrder{
    private String destinationCountry;
    private boolean customsSocumentsRequired;
    private boolean expressDelivery;

    public InternationalShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, String destinationCountry, boolean customsSocumentsRequired, boolean expressDelivery) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.destinationCountry = destinationCountry;
        this.customsSocumentsRequired = customsSocumentsRequired;
        this.expressDelivery = expressDelivery;
    }
    @Override
    public String getShipmentType(){
        return "International";
    }
    @Override
    protected double calculateBasePrice(){
        return getBaseFee() + getDistanceKm()*2.1;
    }
    @Override
    protected double calculateAdditionalFee(){
        if(expressDelivery){
            return 80;
        }
        return 0;
    }
    @Override
    protected void validateSpecificRules(){
        if(destinationCountry == null){
            throw new IllegalArgumentException("Destintion country can't be null");
        }
    }
    @Override
    protected double applyBusinessDiscount(double price){
        if(!expressDelivery && getDistanceKm()>1000){
            return price*0.97;
        }
        return price;
    }

}
