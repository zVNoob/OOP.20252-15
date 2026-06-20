package com.hashvis.model.util;

public enum DataType {
  STRING {
    @Override
    public boolean validate(String value) {
      return value != null && !value.isEmpty();
    }
    @Override
    public String parse(String value) {
      return value;
    }
  },
  INTEGER {
    @Override
    public boolean validate(String value) {
      try {
        Integer.parseInt(value);
        return true;
      } catch (Exception e) {
        return false;
      }
    }
    @Override
    public String parse(String value) {
      return Integer.parseInt(value) + "";
    }
  };

  public abstract boolean validate(String value);
  public abstract String parse(String value);
}
