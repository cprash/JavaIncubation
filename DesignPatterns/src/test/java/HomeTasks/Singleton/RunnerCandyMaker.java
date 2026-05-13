package HomeTasks.Singleton;

public class RunnerCandyMaker {
    public static void main(String[] args) {
        CandyMaker candyMaker=CandyMaker.getInstance();
        candyMaker.fill();
        System.out.println("isEmpty: "+candyMaker.isEmpty());
        candyMaker.boil();
        System.out.println("isBoiled: "+candyMaker.isBoiled());
        candyMaker.drain();
        System.out.println("isEmpty: "+candyMaker.isEmpty());
        System.out.println(candyMaker);
        CandyMaker candyMaker1=CandyMaker.getInstance();
        System.out.println("isEmpty: "+candyMaker.isEmpty());
        System.out.println("isBoiled: "+candyMaker.isBoiled());
        candyMaker1.fill();
        System.out.println("isEmpty: "+candyMaker.isEmpty());
        candyMaker1.boil();
        System.out.println("isBoiled: "+candyMaker.isBoiled());
        candyMaker.drain();
        System.out.println("isEmpty: "+candyMaker.isEmpty());
        System.out.println(candyMaker1);
    }
}
