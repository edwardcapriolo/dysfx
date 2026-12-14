package io.teknek.dysfx;

@FunctionalInterface
public interface CheckedVoid {
    void apply() throws Throwable;
}
