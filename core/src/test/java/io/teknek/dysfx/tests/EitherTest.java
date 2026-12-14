package io.teknek.dysfx.tests;

import io.teknek.dysfx.Either;
import io.teknek.dysfx.Left;
import io.teknek.dysfx.Right;
import io.teknek.dysfx.Try;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Supplier;
import static io.teknek.dysfx.Either.*;
import static org.junit.jupiter.api.Assertions.*;

public class EitherTest {

    @Test
    void rightContains(){
        String input = "40";
        Either<String,Integer> example = null;
        try {
            example = Either.right(Integer.parseInt(input));
        } catch (NumberFormatException ex){
            example = Either.left(input);
        }
        assertTrue(example.isRight());
        assertTrue(example.contains(40));
        assertFalse(example.contains(41));
    }

    @Test
    void nullValueInsideRight(){
        Right<String,Integer> example = Either.right(null);
        assertTrue(example.contains(null));
        Right<String,Integer> r = example;
        Integer i = r.get();
        assertNull(i);
    }

    @Test
    void rightContainsTry(){
        String input = "40";
        Try<Either<String,Integer>> example = Try.of(()-> new Right<>(Integer.parseInt(input)));
        var x = example.getOrElse(new Left<>(input));
        assertTrue(x.isRight());
        assertTrue(x.contains(40));
        assertFalse(x.contains(41));

        Either<String,Integer> eitherMonad = Try.of( (Supplier<Either<String,Integer>>)
                        () -> Right(Integer.parseInt(input)))
                .getOrElse(Left(input));
        assertTrue(eitherMonad.isRight());
        assertTrue(eitherMonad.contains(40));
        assertFalse(eitherMonad.contains(41));
    }

    @Test
    void exists(){
        assertTrue(Right(40).exists((p) -> p == 40));
        assertFalse(Right(40).exists((p) -> p == 41));
        assertFalse(Left(new RuntimeException("")).exists(Objects::isNull));
    }

    @Test
    void valueSemantics(){
        Left<String, Integer> left = new Left<>("error");
        assertEquals(left, new Left<>("error"));
        assertEquals(left.hashCode(), new Left<>("error").hashCode());
        assertEquals("Left{left=error}", left.toString());

        Right<String, Integer> right = new Right<>(40);
        assertEquals(right, new Right<>(40));
        assertEquals(right.hashCode(), new Right<>(40).hashCode());
        assertEquals("Right{right=40}", right.toString());
        assertNotEquals(left, right);
    }

    @Test
    void callbacksRejectNull(){
        Either<String, Integer> left = Left("error");
        Either<String, Integer> right = Right(40);

        assertThrows(NullPointerException.class, () -> left.forEach(null));
        assertThrows(NullPointerException.class, () -> right.forEach(null));
        assertThrows(NullPointerException.class, () -> left.exists(null));
    }

    @Test
    public void typeOfRightProduct(){
        Right<String, Integer> right = Right(40);
        Iterator<Integer> i = right.productIterator();
        assertEquals(40, i.next());
    }
}
