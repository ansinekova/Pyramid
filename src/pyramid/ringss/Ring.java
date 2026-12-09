package pyramid.ringss;

public abstract class Ring {

    public final void draw() {
        int width = getWidth();
        int indent = (9 - width) / 2;
        String spaceStr = spaces(indent);
        String image = getImage();
        System.out.println(spaceStr + image);
    }

    public abstract String getImage();
    public abstract int getWidth();
    public abstract int getNumber();

    protected String spaces(int n) {
        if (n <= 0) {
            return "";
        }
        return " " + spaces(n - 1);
    }
}