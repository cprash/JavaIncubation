package Practice.Singleton;

public class SingletonPattern {

    static SingletonPattern patternInstance = null;

    private SingletonPattern() {
        // To Avoid Calling Constructor by Reflection
        if (patternInstance != null)
            throw new RuntimeException("This is not the right way of calling/initializing Singleton. Call by getInstance");
    }

    public SingletonPattern getInstance() {
        if (patternInstance == null)
            synchronized (SingletonPattern.class) {
                if (patternInstance == null)
                    patternInstance = new SingletonPattern();
            }

        return patternInstance;
    }
}

