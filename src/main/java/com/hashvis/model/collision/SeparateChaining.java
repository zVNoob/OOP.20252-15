package com.hashvis.model.collision;

import java.util.List;

import com.hashvis.model.hashfunc.HashFunction;
import com.hashvis.model.table.Item;
import com.hashvis.model.table.Row;
import java.util.ArrayList;
public class SeparateChaining extends CollisionStrategyController {
  @Override
  public boolean useSeparateChaining() {
    return true;
  }
  @Override 
  protected ArrayList<String> initalizePseudocode(){
    ArrayList<String> pseudocode = new ArrayList<String>();
    pseudocode.add("i=hash(k,n), chain = HT_SC[i]");
    return pseudocode;
  }
  @Override
  protected String getcurrent_ResolverType(){
    return "chain = chain.next";
  }
  @Override
  protected ArrayList<String> caseInsert(){
    ArrayList<String> pseudocode = new ArrayList<String>();
    pseudocode.add("while(chain != null)");
    pseudocode.add("if chain.value == key, stop insertion");
    pseudocode.add(getcurrent_ResolverType());
    pseudocode.add("insert key at the end of chain");
    return pseudocode;
  }
  @Override
  protected ArrayList<String> caseDelete(){
    ArrayList<String> pseudocode = new ArrayList<String>();
    pseudocode.add("while(chain != null)");
    pseudocode.add("if chain.value == key, delete key");
    pseudocode.add(getcurrent_ResolverType());
    pseudocode.add("can't find key");
    return pseudocode; 
  }
  @Override
  protected ArrayList<String> caseSearch(){
    ArrayList<String> pseudocode = new ArrayList<String>();
    pseudocode.add("while(chain != null)");
    pseudocode.add("if chain.value == key, return searching");
    pseudocode.add(getcurrent_ResolverType());
    pseudocode.add("can't find key");
    return pseudocode;
  }

}
