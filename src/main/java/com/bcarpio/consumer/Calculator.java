package com.bcarpio.consumer;

import com.bcarpio.shared.MathUtils;

/** A second consumer class so the package has 2+ files (ADR-009 discovery)
 *  and to add more cross-repo edges to java-shared. */
public class Calculator {
    public int total(int a, int b) {
        return MathUtils.add(a, b);
    }
}
