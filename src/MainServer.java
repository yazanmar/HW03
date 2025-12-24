public class MainServer {

    public static void main(String[] args) {

        new Thread(() -> {
            try {
                KnockKnockServer.main(null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        new Thread(() -> {
            try {
                RuppinServer.main(null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        System.out.println("MainServer started:");
        System.out.println("KnockKnockServer -> port 4444");
        System.out.println("RuppinServer -> port 4445");
    }
}
