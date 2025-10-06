package com.udea.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AsientoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Asiento getAsientoSample1() {
        return new Asiento().id(1L).clase("clase1").numero("numero1");
    }

    public static Asiento getAsientoSample2() {
        return new Asiento().id(2L).clase("clase2").numero("numero2");
    }

    public static Asiento getAsientoRandomSampleGenerator() {
        return new Asiento().id(longCount.incrementAndGet()).clase(UUID.randomUUID().toString()).numero(UUID.randomUUID().toString());
    }
}
