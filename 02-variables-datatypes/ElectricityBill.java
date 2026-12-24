public class ElectricityBill{
    public static void main(String args[]){
        String name="Jofra Archer";
        long meter_no=62534335343l;
        int previous_reading=1250,current_reading=1410,units_used;
        double rate_per_unit=6.50,bill_amount;
        units_used=current_reading-previous_reading;
        bill_amount=rate_per_unit*units_used;
        System.out.println("=======Electricity Bill=======");
        System.out.println("Customer:\t"+name);
        System.out.println("Meter number:\t"+meter_no);
        System.out.println("Previous:\t"+previous_reading);
        System.out.println("Current:\t"+current_reading);
        System.out.println("Units used:\t"+units_used);
        System.out.println("Rate per unit:\t"+rate_per_unit);
        System.out.println("Bill amount:\t"+bill_amount);
        System.out.println("==============================");
    }
}