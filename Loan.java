public class Loan {
    int principal;
    float rate;
    int time;

    float interestCalculation(){
        return principal*rate*time;
    }
}
