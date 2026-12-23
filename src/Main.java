//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    //throws in exception handling
    BankAccount bankAccount = new BankAccount();
    bankAccount.deposit(12000.00);

//    bankAccount.withdraw(230000.00);            //without exception handling

    //with exception handling, withdraw method throws an exception
    try {
        bankAccount.withdraw(190000.00);
    } catch (Exception e) {
        IO.println("Your Transaction has failed!" + "\nbecause of "+ e);
    }

    //exception handling basics
    int numberOne = 10;
    int numberTwo = 0;
    int result;

    try {
        if (numberTwo <= 0) {
            throw new ArithmeticException("Enter non negative and non zero number");
        }else{
            result = (numberOne / numberTwo);
            IO.println("result is : " + result);
        }
    } catch (ArithmeticException e) {
        IO.println("Inside Catch Block");
        IO.println(e);
    } catch (ClassCastException e) {
        IO.println("Inside Catch Block");
        IO.println(e);
    } finally {
        IO.println("Finally block gets executed");
    }
}