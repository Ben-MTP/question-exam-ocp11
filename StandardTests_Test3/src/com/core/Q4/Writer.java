package com.core.Q4;

/**
 * @author manhkm
 * @created 15/4/2025
 * @project StandardTests_Test3
 * @description:
 */
class Writer{
    private static final int LOOPSIZE = 5;
    public synchronized void write(Data... da){
        for(int i=0; i<LOOPSIZE; i++){
            while(!da[0].own(this));
            while(!da[1].own(this));
            da[0].write(i); da[1].write(i);
            da[1].release();
            da[0].release();
        }
    }
}
