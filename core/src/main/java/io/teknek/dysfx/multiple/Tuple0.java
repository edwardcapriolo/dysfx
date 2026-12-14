package io.teknek.dysfx.multiple;

import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;

public class Tuple0 implements Product0, Serializable {
    private static final long serialVersionUID = 1L;

    @Override
    public Object productElement(int n) {
        throw new IndexOutOfBoundsException(0);
    }

    @Override
    public Iterator<Object> productIterator() {
        return Collections.emptyIterator();
    }

    @Override
    public boolean equals(Object o) {
        return o != null && getClass() == o.getClass();
    }

    @Override
    public int hashCode() {
        return 1;
    }

    @Override
    public String toString() {
        return "()";
    }
}
