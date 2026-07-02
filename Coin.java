public class Coin{
    protected int faceValue;

    public Coin() {
    }

    public void toss() {
        faceValue = (int)(Math.random() * 2 + 1);
    }

    public int getFacevalue() {
        return faceValue;
    }
}