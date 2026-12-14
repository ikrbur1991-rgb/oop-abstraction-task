public class Cat extends Animal {

    public Cat() {
    }

    public Cat(String name) {
        super(name);
    }

    @Override
    public String sound() {
        return "meow meow";
    }

    @Override
    public String getName() {
        return getNameInternal();
    }
}
