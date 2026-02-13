 interface  FirstProgram {
     void pay();
 }

 class UPI implements FirstProgram{

     @Override
     public void pay() {
         System.out.println("Payments are done using UPI");
     }
 }
 class CreditCard implements  FirstProgram{

     @Override
     public void pay() {
         System.out.println("Payments are done using Credit card");
     }
 }
 class Payment{

    public static void main(String[] args){

        CreditCard credit = new CreditCard();
        credit.pay();

        UPI upi = new UPI();
        upi.pay();
    }
 }



