package io.teknek.dysfx.tests;

import io.teknek.dysfx.Failure;
import io.teknek.dysfx.Recovery;
import io.teknek.dysfx.Try;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TryRecoverTest {

    @Test
    void definedRecoveryConvertsFailureToSuccess() {
        Try<Integer> source = Try.ofCheckedSupplier(() -> {
            throw new NumberFormatException("bad number");
        });
        Recovery<Integer> recovery = Recovery.of(
                error -> error instanceof NumberFormatException,
                error -> 0);

        Try<Integer> result = source.recover(recovery);

        assertTrue(result.isSuccess());
        assertEquals(0, result.get());
    }

    @Test
    void undefinedRecoveryPreservesFailure() {
        IOException original = new IOException("disk failure");
        Try<Integer> source = Try.ofCheckedSupplier(() -> {
            throw original;
        });
        Recovery<Integer> recovery = Recovery.of(
                error -> error instanceof NumberFormatException,
                error -> 0);

        Try<Integer> result = source.recover(recovery);

        assertFalse(result.isSuccess());
        assertSame(original, ((Failure<?>) result).productElement(0));
    }

    @Test
    void successPassesThroughRecovery() {
        Try<Integer> source = Try.of(() -> 42);
        Recovery<Integer> recovery = Recovery.of(
                error -> true,
                error -> 0);

        Try<Integer> result = source.recover(recovery);

        assertTrue(result.isSuccess());
        assertEquals(42, result.get());
    }
}
