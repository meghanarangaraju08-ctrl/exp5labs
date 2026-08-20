class AdditionPipeline {

    static class Stage1 extends Thread {
        int a, b, result;

        Stage1(int a, int b) {
            this.a = a;
            this.b = b;
        }

        public void run() {
            result = a + b;
            System.out.println("Stage 1: " + a + " + " + b + " = " + result);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Stage1 s1 = new Stage1(10, 20);

        s1.start();
        s1.join();

        System.out.println("Final Result = " + s1.result);
    }
}
