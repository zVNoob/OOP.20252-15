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

	private int keyCount=0;
	private boolean checkpoint=true;

	abstract protected void 	uniqueInitalize(HashAction action);
	abstract protected Result  	firstStep();
	abstract protected Result   searching();
	abstract protected String   collisonTraversal();
	//// methods decide what is the travelsal of item, next bucket or next item depend what type of Resolver
	abstract protected Item 	currentbucketValue(Row row);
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
	protected ArrayList<String> getAlgorithm(HashAction action) {}
	@Override
  	public Result nextStep() {
		if(keyCount==table.size() && action == HashAction.INSERT && !useSeparateChaining()){return new Result("Error: Table is full", -1);}
    	Result tmp = firstStep();
		if(tmp != null){return tmp;}
		if(checkpoint){
			tmp = searching();
			if(tmp != null){return tmp;}
		}
		checkpoint=false;
		return processInsertion();
  	}
	protected Result processInsertion(){}
	protected int searching_bound(Row row) {}
	protected Result processFoundItem(Row row) {}
}