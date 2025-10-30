public class CupcakeMachineTester {
    public static void main(String[] args) throws Exception {
        String info;

        CupcakeMachine c1 = new CupcakeMachine(10, 1.75);

        System.out.println(c1.takeOrder(2));
        System.out.println(c1.takeOrder(3));
        System.out.println(c1.takeOrder(10));
        System.out.println(c1.takeOrder(1));

        CupcakeMachine c2 = new CupcakeMachine(10, 1.5);
        System.out.println(c2.takeOrder(10));

    }
}
