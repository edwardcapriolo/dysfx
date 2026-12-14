package io.teknek.dysfx;

import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;

public non-sealed class Left<L,R> implements Either<L,R> {
    private final L left;
    public Left(L left){
        this.left = left;
    }

    @Override
    public boolean isLeft() {
        return true;
    }

    @Override
    public boolean isRight() {
        return false;
    }

    @Override
    public boolean contains(R r) {
        return false;
    }

    @Override
    public void forEach(@Nonnull Consumer<R> action) {
        Objects.requireNonNull(action, "action must be non null");
        //do nothing
    }

    @Override
    public boolean exists(@Nonnull Predicate<R> predicate) {
        Objects.requireNonNull(predicate, "predicate must be non null");
        return false;
    }

    @Override
    public Either<R, L> swap() {
        return new Right<>(this.left);
    }

    @Override
    public L get() {
        return left;
    }

    @Override
    public L productElement(int n) {
        if (n == 0){
            return left;
        }
        throw new ArrayIndexOutOfBoundsException("Left has arity of 1 not " + n);
    }

    @Override
    public Iterator<Object> productIterator() {
        return Either.super.productIterator();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Left<?, ?> other = (Left<?, ?>) o;
        return Objects.equals(left, other.left);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(left);
    }

    @Override
    public String toString() {
        return "Left{" +
                "left=" + left +
                '}';
    }
}
