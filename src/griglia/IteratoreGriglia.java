package griglia;

import java.util.Iterator;

public class IteratoreGriglia<T> implements Iterator<T>{
    private final Griglia<T> griglia;
    private int riga = 0;
    private int colonna = 0;

    public IteratoreGriglia(Griglia<T> griglia){
        
    }
    
    @Override 
    public boolean hasNext(){
        for(T i : griglia){
            if(i != null){
                return true;
            }
        }
        return false;
    }

    @Override 
    public T next(){
        return null;
    }

}
