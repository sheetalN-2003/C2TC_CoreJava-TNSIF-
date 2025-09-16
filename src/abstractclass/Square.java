package abstractclass;

public class Square extends AbstractDemo {
    private float s;

    public Square(float s) {
        this.s = s;
    }

    @Override
    void calculate() {
        area = s * s;
    }

    @Override
    public String toString() {
        return "Square[s=" + s + "]";
    }
}
