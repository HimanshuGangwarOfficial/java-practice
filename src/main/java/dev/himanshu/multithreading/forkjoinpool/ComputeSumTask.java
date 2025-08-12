package dev.himanshu.multithreading.forkjoinpool;

import java.util.concurrent.RecursiveTask;

public class ConputeSumTask extends RecursiveTask<Integer> {

    int start;
    int end;

    public ConputeSumTask(int start, int end){
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {

        if(end - start <= 4){
            int totalSum = 0;
            for(int i=start; i<=end;i++){
                totalSum+=i;
            }
            return totalSum;
        } else{
            int mid = (start + end)/2;
            
        }
        return 0;
    }
}
