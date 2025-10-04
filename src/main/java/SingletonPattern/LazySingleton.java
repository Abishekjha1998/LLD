package SingletonPattern;

public class LazySingleton {
    private static LazySingleton lazySingleton;
    private LazySingleton(){
        System.out.println("creating the constructor of LazySingleton");
    }
    public static LazySingleton getInstance(){
        if(lazySingleton != null) return lazySingleton;
        return lazySingleton = new LazySingleton();
    }
}
