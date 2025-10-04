package SingletonPattern;

public class EagerSingleton {
    private static final EagerSingleton eagerSingleton = new EagerSingleton();
    private EagerSingleton(){
        System.out.println("Created EagerSingleton constructor");
    }
    public static EagerSingleton getInstance(){
        return eagerSingleton;
    }
}
