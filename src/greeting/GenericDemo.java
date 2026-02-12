package greeting;
interface Service <T>{
    T run();
}

class ServiceImpl implements Service<String>{
    @Override
    public String run(){
        return "blah blah";
    }
}


public class GenericDemo {
    public static void main(String[] args) {

    }
}
