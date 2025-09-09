
/* FPS controlling and counting with using THread */
// And consider nanoseconds for accurate
class FPS implements Runnable {

    final int FPS = 60; //60 frames in 1s
    Thread gameThread;

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

	@Override
    public void run() {
        double drawIntervel = 1000000000 / FPS;  //eg: 1000/60-->16.6s one frame
        double nextDrawTime = System.nanoTime() + drawIntervel; //measure the distance of one frame
        double lastTime = System.nanoTime() + 1000000000; //for counting FBS in 1s
        int count = 0;
        while (gameThread != null) {
            update();
            if (lastTime <= System.nanoTime()) { //function of counting
                System.out.println("FPS:" + count);
                lastTime += 1000000000;
                count = 0;
            }
            count++;

            try {
                double remainingTime = nextDrawTime - System.nanoTime(); //different from starting to ending one loop
                remainingTime = remainingTime / 1000000; // Thread sleep work only in milliseconds
                if (remainingTime < 0) {
                    remainingTime = 0;
                }
//				System.out.println(remainingTime);
                Thread.sleep((long) remainingTime);  //any balance time to sleep
                nextDrawTime += drawIntervel;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
    }

    public void update() {
        //Functions
    }

}

/* One more thing, This thread method not more accurate */
/* Thank You */