package abstractclass;

public class Circle extends AbstractDemo {
    private float r;

    public Circle(float r) {
        this.r = r;
    }

    @Override
    void calculate() {
        area = 3.14f * r * r;
    }

    @Override
    public String toString() {
        return "Circle[r=" + r + "]";
    }
}
