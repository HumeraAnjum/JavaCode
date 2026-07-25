package org.java;

interface Computer {
    void code();
}
class Laptop implements Computer {

    @Override
    public void code() {
        System.out.println("code compile run inside Laptop");

    }
}

class Desktop implements Computer {

    @Override
    public void code() {
        System.out.println("code complie run inside Desktop");
    }
}

class Developer {
    public void devApp(Computer comp) {
        comp.code();
    }
}

public class InterfacesDemo {
    public static void main(String[] a) {

        Computer laptop = new Laptop();
        Computer desktop = new Desktop();

        Developer developer = new Developer();
        developer.devApp(laptop);
        developer.devApp(desktop);
    }
}


