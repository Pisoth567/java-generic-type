package greeting;

import lombok.Data;

import java.util.List;

//@Data
//class User<T,U,V>{
//    private T id;
//    private U name;
//    private V email;
//}

// Bounded Type
//@Data
//class User <T extends Number, V extends String> {
//    private T id;
//    private V email;
//    private V password;
//}

class User{}

class Product{
    private String uuid;
    private String name;
    private String password;

    public void setUuid(String uuid){
        this.uuid = uuid;
    }

    public String getUuid(){
        return this.uuid;
    }
}

interface Repository <T, U> {
    T save(T object);
    List<T> findAll();
    U delete(T object);
}

class UserRepository implements Repository <User, Integer>{
    @Override
    public User save(User object) {
        return null;
    }
    @Override
    public List<User> findAll() {
        return List.of();
    }
    @Override
    public Integer delete(User object) {
        return 0;
    }
}

class ProductRepository<T, U> implements Repository<T, U>{

    @Override
    public T save(T object) {
        return null;
    }

    @Override
    public List<T> findAll() {
        return List.of();
    }

    @Override
    public U delete(T object) {
        return null;
    }
}


public class Test {
    public static <Product> void main() {
//        User<String, String, String> user = new User<>();
//        user.setId("123");
//        System.out.println("This is id: " + user.getId());

//        User<Integer, String> user = new User<>();
//        user.setId(1);
//        user.setPassword("Bro Vy 1234");
//        user.setEmail("vy12@gmail.com");
//        System.out.println(user);


//        UserRepository repository = new UserRepository();
//        ProductRepository<Product, Integer> productRepository = new ProductRepository<>();

        List<List<String>> names = List.of(List.of("VanLy","Vanda","Mocha"));
        names.forEach(System.out::println);

        String json = """
                {
                    "name"    : "Pisoth",
                    "password": "pisoth1234@#$"
                }
                """;
        System.out.println(json);
    }
}