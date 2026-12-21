package week04.day1221;

public class Box <T> {
    private T value;


    public Box() {
    }

    public Box(T value) {
        this.value = value;
    }

    /**
     * 获取
     * @return value
     */
    public T getValue() {
        return value;
    }

    /**
     * 设置
     * @param value
     */
    public void setValue(T value) {
        this.value = value;
    }

    public String toString() {
        return "Box{value = " + value + "}";
    }
}
