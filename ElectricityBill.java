public class ElectricityBill {

    public static void main(String[] args) {
        
        int units = 345;
        double totalBill = 0.0;

        if(units <= 100){
            totalBill = units * 2.5;
        }

        else if(units <= 200){
            totalBill = (100 * 2.5) + ((units - 100) * 3.5);
        }

        else if(units <= 300){
            totalBill = (100 * 2.5) + (100 * 3.5) + ((units - 200) * 4.5);

        }

        else{
            totalBill = (100 * 2.5) + (100 * 3.5) + (100 * 4.5) + ((units - 300) * 6);
        }

        System.out.println("Total Electricity Bill for " + units + " units is: " + totalBill);
    }
    
}
