package Snake;

public class SnakeSection {
    private int x;
    private int y;

    public SnakeSection(int x, int y){
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == null || obj.getClass() != getClass()) return false;
        if (this == obj) return true;
        SnakeSection section = (SnakeSection) obj;
        if(section.x != x) return false;
        else return section.y == y;
    }

    @Override
    public int hashCode() {
        return (x + y) * 31;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

