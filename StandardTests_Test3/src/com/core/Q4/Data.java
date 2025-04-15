package com.core.Q4;

/**
 * @author manhkm
 * @created 15/4/2025
 * @project StandardTests_Test3
 * @description:
 */
class Data{
    Writer writer;  int id;
    public Data(int id){ this.id = id; }
    public synchronized boolean own(Writer w){
        if(writer == null){
            writer  = w; return true;
        }
        else return false;
    }
    public synchronized void release(){ writer = null; }
    public void write(int i){
        System.out.println("data written W"+i+" D"+id);
    }
}
