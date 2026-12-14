public class Duck extends Animal {

    public Duck() {
    }

    public Duck(String name) {
        super(name);
    }

    @Override
    public String sound() {
        return "quack quack";
    }

    @Override
    public String getName() {
        return getNameInternal();
    }
}
