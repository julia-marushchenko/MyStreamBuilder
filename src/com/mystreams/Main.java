/**
 * Java program to create Stream using StreamBuilder.
 */

package com.mystreams;

import java.util.stream.Stream;

/**
 * Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating stream.
        Stream<Integer> myStream = Stream.<Integer>builder().add(2).add(6).add(9).add(0).add(4).build();

        // Printing integers from stream to console.
        myStream.forEach(System.out::println);

    }
}