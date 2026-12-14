package io.teknek.dysfx;

import javax.annotation.Nonnull;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * A recovery function that is defined only for selected throwables.
 *
 * @param <T> the value produced when recovery applies
 */
public interface Recovery<T> {
    /**
     * Determines whether this recovery handles the supplied error.
     *
     * @param error the failure to inspect
     * @return {@code true} when {@link #apply(Throwable)} can recover the error
     */
    boolean isDefinedAt(@Nonnull Throwable error);

    /**
     * Produces a recovered value for an error handled by this recovery.
     *
     * @param error the failure to recover
     * @return the recovered value
     */
    T apply(@Nonnull Throwable error);

    /**
     * Creates a recovery from a condition and a value-producing function.
     *
     * @param condition determines whether the recovery applies
     * @param recovery produces the recovered value
     * @param <T> the recovered value type
     * @return a recovery composed from the supplied functions
     */
    static <T> @Nonnull Recovery<T> of(
            @Nonnull Predicate<Throwable> condition,
            @Nonnull Function<Throwable, T> recovery) {
        Objects.requireNonNull(condition, "condition cannot be null");
        Objects.requireNonNull(recovery, "recovery cannot be null");
        return new Recovery<>() {
            @Override
            public boolean isDefinedAt(Throwable error) {
                return condition.test(error);
            }

            @Override
            public T apply(Throwable error) {
                return recovery.apply(error);
            }
        };
    }
}
