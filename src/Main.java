//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Demo d = new Demo();
    //Demo d1 = new Demo(67.23,18.93);          //argument type mismatch

//    d.fun(3.9,9.9);                           //argument type mismatch
//      d1.fun(2,1);

    // array
    int [] arr = {12,67,90,34,55};

    //for loop and iterating on an array --> this will generate an unchecked exception
    for(int i = 0; i < 7; i++){
        IO.println("value of each element : " + arr[i]);
    }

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