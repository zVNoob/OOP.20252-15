package com.hashvis.model.collision;

import java.util.ArrayList;
import java.util.List;

import com.hashvis.model.table.Item;
import com.hashvis.model.table.Row;
import com.hashvis.model.table.Table;
abstract class CollisionStrategyController implements CollisionResolver{
	/// Atribute of the current
  	protected String key;
  	protected Table table;
	protected  HashAction action;

	
	//// methods used for return pseudo code
	abstract protected String 	getcurrent_ResolverType();
	abstract protected ArrayList<String> caseInsert();
	abstract protected ArrayList<String> caseDelete();
	abstract protected ArrayList<String> caseSearch();
	abstract protected ArrayList<String> initalizePseudocode();

  	protected ArrayList<String> getPseudocode(HashAction action) {
    	ArrayList<String> pseudocode = new ArrayList<String>();
		pseudocode.addAll(initalizePseudocode());
        switch (action) {
            case (HashAction.INSERT) -> {pseudocode.addAll(caseInsert());}
            case (HashAction.DELETE) -> {pseudocode.addAll(caseDelete());}
            case (HashAction.SEARCH) -> {pseudocode.addAll(caseSearch());}
            default  -> {return new ArrayList<String>();}
        }
    	return pseudocode;
  	}
	@Override
	public List<String> getAlgorithmAndInitalize(HashAction action, String key, Table table) {
		this.key = key;
		this.table = table;
		this.action=action;
		return getAlgorithm(action);
	}
	protected ArrayList<String> getAlgorithm(HashAction action) {
	    return getPseudocode(action);
	}
	
  }
}