package io.teknek.dysfx.tests;

import io.teknek.dysfx.Failure;
import io.teknek.dysfx.Try;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;

public class TryFailedTest {

    @Test
    void failureBecomesSuccessContainingOriginalThrowable() {
        IOException original = new IOException("disk failure");
        Try<Integer> source = Try.ofCheckedSupplier(() -> {
            throw original;
        });
        Try<Throwable> result = source.failed();
        assertSame(original, result.get());
    }

    @Test
    void successBecomesFailure() {
        Try<Integer> source = Try.of(() -> 42);
        Try<Throwable> result = source.failed();
        assertFalse(result.isSuccess());
        assertInstanceOf(UnsupportedOperationException.class, result.productElement(0));
        assertInstanceOf(UnsupportedOperationException.class, ((Failure<?>) result).getThrown());
    }
}
