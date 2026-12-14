package io.teknek.dysfx.multiple;

public interface Product0 extends Product<Object> {
    @Override
    default int productArity(){
        return 0;
    }

}
