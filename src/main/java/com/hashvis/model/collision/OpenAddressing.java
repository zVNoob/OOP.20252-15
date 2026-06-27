package com.hashvis.model.collision;

import java.util.List;
import java.util.ArrayList;

import com.hashvis.model.hashfunc.HashFunction;
import com.hashvis.model.table.Row;
import com.hashvis.model.util.HashAction;
import com.hashvis.model.table.Item;

/**
 * Base class for open addressing collision resolution strategies.
 * All items are stored directly in the table array; collisions are
 * resolved by probing subsequent buckets according to a strategy-specific
 * formula. Subclasses implement {@link #handleBucketSelection} to define
 * the probe sequence.
 */
abstract class OpenAddressing extends CollisionStrategyController {
  private Integer probeCount = 0;
  private Integer hashValue = null;
  private HashFunction hashFunc;
  private ArrayList<Integer> traversal;

  /**
   * Computes the bucket index for the given probe number.
   *
   * @param hashValue  the initial hash value
   * @param probeCount the current probe number (zero-based)
   * @return the bucket index to visit next
   */
  abstract protected int handleBucketSelection(int hashValue, int probeCount);
  /** Returns the pseudocode line describing the bucket index formula. */
  abstract protected String getCurrentResolverType();
  @Override
  public boolean useSeparateChaining() {
    return false;
  }

  @Override
  public void setHashFunctionFields(List<HashFunction> hashFunctions) {
    hashFunc = hashFunctions.get(0);
  }

  @Override
  protected void uniqueInitalize(HashAction action) {
    traversal = new ArrayList<>();
    probeCount = 0;
    hashValue = null;
  }

  @Override
  protected Result firstStep() {
    if (hashValue == null) {
      return handleHashing();
    }
    return null;
  }

  /**
   * Computes the hash value for the key and returns the result.
   *
   * @return the result with the hash value and pseudocode line
   */
  protected Result handleHashing() {
    hashValue = hashFunc.compute(key, table.size());
    return new Result("Hash value: " + hashValue, 0);
  }

  @Override
  protected ArrayList<String> initalizePseudocode() {
    ArrayList<String> pseudocode = new ArrayList<String>();
    pseudocode.add("step = 0 ; i = base =hash(k,n)");
    return pseudocode;
  }

  @Override
  protected ArrayList<String> caseInsert() {
    ArrayList<String> pseudocode = new ArrayList<String>();
    pseudocode.add("if (keycount == size of HT) stop insertion");
    pseudocode.add("while (HT[i] != EMPTY)");
    pseudocode.add(" if (HT[i] == DELETED) mark the suitable space");
    pseudocode.add(" if HT[i] == key stop insertion");
    pseudocode.add(" step++");
    pseudocode.add(" if step == size of HT stop insertion");
    pseudocode.add(getCurrentResolverType());
    pseudocode.add("insert key at suitable space ");
    return pseudocode;
  }

  @Override
  protected ArrayList<String> caseDelete() {
    ArrayList<String> pseudocode = new ArrayList<String>();
    pseudocode.add("while (HT[i] != EMPTY)");
    pseudocode.add(" if (HT[i] == key) HT[i] = DELETED ; break");
    pseudocode.add(" step++");
    pseudocode.add(" if step == size of HT, stop deletion");
    pseudocode.add(getCurrentResolverType());
    return pseudocode;
  }

  @Override
  protected ArrayList<String> caseSearch() {
    ArrayList<String> pseudocode = new ArrayList<String>();
    pseudocode.add("while (HT[i] != EMPTY)");
    pseudocode.add(" if (HT[i] == key) return 'found at index i'");
    pseudocode.add(" step++");
    pseudocode.add(" if step == size of HT, stop searching");
    pseudocode.add(getCurrentResolverType());
    return pseudocode;
  }

  @Override
  protected Item currentBucketValue(Row row) {
    try {
      Item item = row.getItems().get(0);
      return item;
    } catch (Exception e) {
      return null;
    }
  }

  @Override
  protected Row nextProbe(Row currentRow) {
    if (probeCount == table.size()) {
      probeCount = 0;
      return null;
    }
    if(hashValue == null){
      currentRow = table.getRow(handleBucketSelection(0, probeCount));
    }else{
      currentRow = table.getRow(handleBucketSelection(hashValue, probeCount));
    }
    
    probeCount++;
    traversal.add(currentRow.getIndex());
    return currentRow;
  }

  @Override
  protected String collisonTraversal() {
    if (traversal.size() <= 0) {
      return "[]";
    }
    return traversal.toString();
  }
  @Override
  protected Result deleteItem(Row row){
    Item item = row.getItems().get(0);
    item.ghost();
    return new Result("Deleted key " + key + "\nTraversal : " + collisonTraversal(), -1);
  }
}
