package abstractclass;

public abstract class AbstractDemo {
    protected float area;

    
    abstract void calculate();

    public void display() {
        System.out.println("Area of the given shape: " + area);
    }
}