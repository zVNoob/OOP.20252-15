package com.hashvis.model.hashfunc;

import java.math.BigInteger;
import java.util.ArrayList;

/**
 * A hash function for string keys. The default expression computes a
 * polynomial hash over the character codes of the string, and uses the key
 * as the array variable {@code s}.
 */
public class HashFunctionString extends HashFunction {
  /**
   * Constructs the hash function with the default polynomial expression and
   * initialises the key argument {@code s} to a single-character array.
   */
  public HashFunctionString() {
    super("sum(map(range(len(s)), {i:s[i] * 256 ** i}))");
    ArrayList<BigInteger> s = new ArrayList<BigInteger>();
    s.add(BigInteger.valueOf('a'));
    codePane.setArgument("s", s);
  }

  @Override
  public int compute(String key, int size) {
    return 0;
  }
}
