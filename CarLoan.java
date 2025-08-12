public class CarLoan extends Loan{
    float interestCalculation(){
        return super.principal*super.time*0.06f;
    }

    float interestCalculation(float rate){
        return super.principal*super.time*rate;
    }
}