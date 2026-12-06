package griglia;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class IteratoreGriglia<T> implements Iterator<T>{
    private final Griglia<T> griglia;
    private int riga = 0;
    private int colonna = 0;

    public IteratoreGriglia(Griglia<T> griglia){
        this.griglia = griglia;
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
     public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }

        while (riga < griglia.getRighe()) {
            while (colonna < griglia.getColonne()) {
                T elemento = griglia.get(riga, colonna);
                colonna++;

                if (elemento != null) {
                    return elemento;
                }
            }

            riga++;
            colonna = 0;
        }

        throw new NoSuchElementException();
    }

}
