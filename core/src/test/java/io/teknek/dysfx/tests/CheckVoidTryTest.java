package io.teknek.dysfx.tests;

import io.teknek.dysfx.Failure;
import io.teknek.dysfx.Success;
import io.teknek.dysfx.Try;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class CheckVoidTryTest {

    @Test
    void checkedSuccess(){
        BufferedReader br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream("to".getBytes())));
        Try<Void> l = Try.ofCheckedVoid(() -> br.close());
        assertInstanceOf(Success.class, l);
    }

    @Test
    void checkedFailure(){
        BufferedReader br = null;
        Try<Void> l = Try.ofCheckedVoid(() -> br.close());
        assertInstanceOf(Failure.class, l);
        Failure f = (Failure) l;
        Exception e = (Exception) f.productIterator().next();
        assertInstanceOf(NullPointerException.class, e);
    }

    @Test
    void consumerTest(){
        Failure<Void> f = (Failure<Void>) Try.ofVoid(() -> { throw new RuntimeException("ex");} );
        Exception e = (Exception) f.productIterator().next();
        assertInstanceOf(RuntimeException.class, e);
    }

    @Test
    void voidRunnable(){
        Failure<Void> f = (Failure<Void>) Try.ofVoid(new Runnable() {
            @Override
            public void run() {
                throw new RuntimeException("ex");
            }
        }  );
        Exception e = (Exception) f.productIterator().next();
        assertInstanceOf(RuntimeException.class, e);
    }
}
