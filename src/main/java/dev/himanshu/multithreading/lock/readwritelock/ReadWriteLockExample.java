package dev.himanshu.multithreading.lock.readwritelock;

import dev.himanshu.multithreading.lock.readwritelock.Menu;

public class ReadWriteLockExample {

    public static void main(String[] args) {
        Menu menu = new Menu();

        Thread chef = new Thread(()->{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            menu.updateMenu(new String[]{"Tea", "Coffee"});
        });

        chef.start();


        for(int i=0;i<10;i++){
            Thread customer = new Thread(()->{
                String[] items = menu.viewMenu();
                System.out.println("Items Viewed: "+String.join(",",items));
            });

            customer.start();
        }




    }

}
