package io.teknek.dysfx.multiple;

public interface Product1<T> extends Product<Object> {
    @Override
    default int productArity(){
        return 1;
    }

}
