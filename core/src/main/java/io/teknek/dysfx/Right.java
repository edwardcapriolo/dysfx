package io.teknek.dysfx;

import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;

public non-sealed class Right<L,R> implements Either<L, R>{
    private final R right;
    public Right(R right){
        this.right = right;
    }

    @Override
    public boolean isLeft() {
        return false;
    }

    @Override
    public boolean isRight() {
        return true;
    }

    @Override
    public boolean contains(R r) {
        return Objects.equals(right, r);
    }

    @Override
    public void forEach(@Nonnull Consumer<R> action) {
        Objects.requireNonNull(action, "action must be non null");
        action.accept(right);
    }

    @Override
    public boolean exists(@Nonnull Predicate<R> predicate) {
        Objects.requireNonNull(predicate, "predicate must be non null");
        return predicate.test(right);
    }

    @Override
    public Either<R, L> swap() {
        return new Left<>(this.right);
    }

    @Override
    public R get() {
        return right;
    }

    @Override
    public R productElement(int n) {
        if (n == 0){
            return right;
        }
        throw new ArrayIndexOutOfBoundsException("Right has arity of 1 not " +  n);
    }

    @Override
    public Iterator<R> productIterator() {
        return Either.super.productIterator();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Right<?, ?> other = (Right<?, ?>) o;
        return Objects.equals(right, other.right);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(right);
    }

    @Override
    public String toString() {
        return "Right{" +
                "right=" + right +
                '}';
    }
}
