package com.hashvis.model.collision;

import java.util.List;
import java.util.ArrayList;

import com.hashvis.model.hashfunc.HashFunction;
import com.hashvis.model.table.Row;
import com.hashvis.model.table.Item;
abstract class OpenAddressing extends CollisionStrategyController {

  @Override
  public boolean useSeparateChaining() {return false;}
  
  @Override
  protected ArrayList<String> initalizePseudocode(){	
    ArrayList<String> pseudocode = new ArrayList<String>();
    pseudocode.add("step = 0 ; i = base =hash(k,n)");
    return pseudocode;
  }
  @Override
	protected ArrayList<String> caseInsert(){
		ArrayList<String> pseudocode = new ArrayList<String>();
		pseudocode.add("if (keycount == size of HT) stop insertion");
		pseudocode.add("while (HT[i] != EMPTY)");
		pseudocode.add(" if (HT[i] == DELETED) mark the suitable space");
    pseudocode.add(" if HT[i] == key stop insertion");
    pseudocode.add(" step++");
    pseudocode.add(" if step == size of HT stop insertion");
		pseudocode.add(getcurrent_ResolverType());
		pseudocode.add("insert key at suitable space ");
		return pseudocode;
	}
  @Override
	protected ArrayList<String> caseDelete(){
		ArrayList<String> pseudocode = new ArrayList<String>();
		pseudocode.add("while (HT[i] != EMPTY)");
		pseudocode.add(" if (HT[i] == key) HT[i] = DELETED ; break");
		pseudocode.add(" step++");
    pseudocode.add(" if step == size of HT, stop deletion");
		pseudocode.add(getcurrent_ResolverType());
		return pseudocode;
	}
  @Override
	protected ArrayList<String> caseSearch(){
		ArrayList<String> pseudocode = new ArrayList<String>();
		pseudocode.add("while (HT[i] != EMPTY)");
		pseudocode.add(" if (HT[i] == key) return 'found at index i'");
		pseudocode.add(" step++");
    pseudocode.add(" if step == size of HT, stop searching");
		pseudocode.add(getcurrent_ResolverType());
		return pseudocode;
	}
  
}