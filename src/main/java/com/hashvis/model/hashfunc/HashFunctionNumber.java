package com.hashvis.model.hashfunc;

import java.math.BigInteger;

/**
 * A hash function for numeric keys. The default expression computes
 * {@code k % n} and uses the key as the integer variable {@code k}.
 */
public class HashFunctionNumber extends HashFunction {
  /**
   * Constructs the hash function with the default expression {@code k % n} and
   * initialises the key argument {@code k} to zero.
   */
  public HashFunctionNumber() {
    super("k % n");
    codePane.setArgument("k", BigInteger.ZERO);
  }

  @Override
  public int compute(String key, int size) {
    return 0;
  }
}
