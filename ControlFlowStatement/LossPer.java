// package DsaWithSir.ControlFlowStatement;

public class LossPer {

    public static void main(String[] args) {
        int sp = 60;
        int cp = 60;
        if(sp>cp){
            double profit = sp-cp;
            System.out.println("Profit is : "+profit);
            double profitPer = (profit * 100)/cp;
            System.out.println("Profit Percentage is : "+profitPer);
        }else if(cp>sp){

            double loss = cp-sp;
            System.out.println("Loss is : "+loss);
            double lossPer = (loss * 100)/cp;
            System.out.println("Losss Percentage is : "+lossPer);

        }else{
            System.out.println(sp==cp);
            System.out.println("No Loss and No Profit "+ "because of" + " " + cp + " is equals "+ sp);
        }
    }
}
