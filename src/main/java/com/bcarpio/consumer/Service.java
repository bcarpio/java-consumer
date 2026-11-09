package com.bcarpio.consumer;

import com.bcarpio.shared.MathUtils;

/** Consumes java-shared across the repo boundary. */
public class Service {
    public int compute(int x, int y, int z) {
        return MathUtils.add(MathUtils.multiply(x, y), z);
    }
}
