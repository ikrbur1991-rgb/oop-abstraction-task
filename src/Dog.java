public class Dog extends Animal {

    public Dog() {
    }

    public Dog(String name) {
        super(name);
    }

    @Override
    public String sound() {
        return "bow bow";
    }

    @Override
    public String getName() {
        return getNameInternal();
    }
}
