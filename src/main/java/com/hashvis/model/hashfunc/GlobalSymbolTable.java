package com.hashvis.model.hashfunc;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

import com.codepane.SymbolTable;
import com.codepane.parser.func.*;

/**
 * Provides the global symbol table for the interpreter. The table contains
 * built-in functions (sum, map, filter, reduce, len, range, etc.) and
 * default hash functions (mixerHash, knuthHash) used by the code pane.
 */
public class GlobalSymbolTable {
  /** Private constructor to prevent instantiation. */
  private GlobalSymbolTable() {
  };

  /** The singleton global symbol table, lazily built at class initialisation. */
  private static SymbolTable symbolTable = buildGlobalSymbolTable();

  /**
   * Returns the global symbol table containing all built-in functions.
   *
   * @return the global {@link SymbolTable} instance
   */
  public static SymbolTable getGlobalSymbolTable() {
    return symbolTable;
  }

  /**
   * Asserts that the argument list has at least the given number of elements.
   *
   * @param args the argument list to check
   * @param size the minimum required number of arguments
   * @throws RuntimeException if the list is too short
   */
  private static void assertSize(List<Object> args, int size) {
    if (args.size() < size)
      throw new RuntimeException("Not enough arguments");
  }

  /**
   * Casts an object to {@link BigInteger}, throwing a descriptive exception if
   * it is not an integer.
   *
   * @param obj   the object to cast
   * @param index the argument index for error messages, or {@code -1} for
   *              generic input
   * @return the object as a {@code BigInteger}
   * @throws RuntimeException if the object is not a {@code BigInteger}
   */
  private static BigInteger toInteger(Object obj, int index) {
    if (!(obj instanceof BigInteger)) {
      if (index == -1)
        throw new RuntimeException("Input must be an integer");
      else
        throw new RuntimeException("Argument " + index + " must be an integer");
    }
    return (BigInteger) obj;
  }

  /**
   * Casts an object to an {@link ArrayList}, throwing a descriptive exception
   * if it is not an array.
   *
   * @param obj   the object to cast
   * @param index the argument index for error messages, or {@code -1} for
   *              generic input
   * @return the object as an {@code ArrayList}
   * @throws RuntimeException if the object is not an {@code ArrayList}
   */
  private static ArrayList<?> toList(Object obj, int index) {
    if (!(obj instanceof ArrayList)) {
      if (index == -1)
        throw new RuntimeException("Input must be an array");
      else
        throw new RuntimeException("Argument " + index + " must be an array");
    }
    return (ArrayList<?>) obj;
  }

  /**
   * Casts an object to a {@link Callable}, throwing a descriptive exception
   * if it is not a function.
   *
   * @param obj   the object to cast
   * @param index the argument index for error messages, or {@code -1} for
   *              generic input
   * @return the object as a {@code Callable}
   * @throws RuntimeException if the object is not a {@code Callable}
   */
  private static Callable toFunction(Object obj, int index) {
    if (!(obj instanceof Callable)) {
      if (index == -1)
        throw new RuntimeException("Input must be a function");
      else
        throw new RuntimeException("Argument " + index + " must be a function");
    }
    return (Callable) obj;
  }

  private static SymbolTable buildGlobalSymbolTable() {
    SymbolTable symbolTable = new SymbolTable();
    return symbolTable;
  }

}
