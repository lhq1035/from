package 完整的javabean类;

public  abstract class athlete extends person{
    public athlete() {
    }

    public athlete(String name, int age) {
        super(name, age);
    }

    public abstract void learn();

}
