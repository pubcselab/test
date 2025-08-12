public class HomeLoan extends Loan{
    float interestCalculation(){
        return super.principal*super.time*0.04f;
    }

    float interestCalculation(float rate){
        return super.principal*super.time*rate;
    }
}
