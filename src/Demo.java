
public class Demo {
    int numberOne;
    int numberTwo;

    Demo(){
        this.numberOne = 10;
        this.numberTwo = 19;
    }

    Demo(int n1, int n2){
        this.numberOne = n1;
        this.numberTwo = n2;
    }

    public void fun(int n, int m){
        IO.println("fun function called" + n + " m : " + m);
    }
}
