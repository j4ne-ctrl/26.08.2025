public class Bond {
    public String name;
    public double saldo, bunga;
    public int term, monthsRemaining;

    public void setTermAndRate (int t){
        if (t>=0 && t<12){
            bunga = 0.005;
        }else if (t>=12 && t<=24){
            bunga = 0.010;
        }else if (t>=24 && t<=36){
            bunga = 0.15;
        }else if (t>=36 && t<=48){
            bunga = 0.020;
        }else if (t>=48 && t<=60){
            bunga = 0.025;
        }else {
            System.out.println("Invalid Term");
            t = 0;
        }
        term = t;
        monthsRemaining = t;
    }
    public void earnInterest (){
        if (monthsRemaining > 0){
            saldo += saldo * bunga / 12;
            monthsRemaining--;
            System.out.println("Saldo         : Rp" + saldo);
            System.out.println("Bunga         : "+bunga);
            System.out.println("Months Remaining : "+monthsRemaining);
        }
        else{
            System.out.println("Bond Matured (jatuh tempo)");
        }
    }
}
