import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;

public class MyHashMap<K, V> implements MyMap<K, V> {

  private LinkedList<Entry<K, V>>[] table;
  private int size = 0;
  private static final int CAPACITY = 16;

  public MyHashMap() {
    table = new LinkedList[CAPACITY];
  }

  private int hash(K key) {
    return Math.abs(key.hashCode() % table.length);
  }

  @Override
  public V put(K key, V value) {
    int index = hash(key);

    if (table[index] == null) {
      table[index] = new LinkedList<>();
    }

    for (Entry<K, V> entry : table[index]) {
      if (entry.getKey().equals(key)) {
        V oldValue = entry.getValue();
        entry.setValue(value);
        return oldValue;
      }
    }

    table[index].add(new Entry<>(key, value));
    size++;
    return value;
  }

  @Override
  public V get(K key) {
    int index = hash(key);

    if (table[index] != null) {
      for (Entry<K, V> entry : table[index]) {
        if (entry.getKey().equals(key)) {
          return entry.getValue();
        }
      }
    }
    return null;
  }

  @Override
  public boolean containsKey(K key) {
    return get(key) != null;
  }

  @Override
  public boolean containsValue(V value) {
    for (LinkedList<Entry<K, V>> bucket : table) {
      if (bucket != null) {
        for (Entry<K, V> entry : bucket) {
          if (entry.getValue().equals(value)) {
            return true;
          }
        }
      }
    }
    return false;
  }

  @Override
  public void remove(K key) {
    int index = hash(key);

    if (table[index] != null) {
      table[index].removeIf(e -> e.getKey().equals(key));
      size--;
    }
  }

  @Override
  public Collection<K> keySet() {
    ArrayList<K> keys = new ArrayList<>();

    for (LinkedList<Entry<K, V>> bucket : table) {
      if (bucket != null) {
        for (Entry<K, V> entry : bucket) {
          keys.add(entry.getKey());
        }
      }
    }
    return keys;
  }

  @Override
  public Collection<V> values() {
    ArrayList<V> values = new ArrayList<>();

    for (LinkedList<Entry<K, V>> bucket : table) {
      if (bucket != null) {
        for (Entry<K, V> entry : bucket) {
          values.add(entry.getValue());
        }
      }
    }
    return values;
  }

  @Override
  public Collection<Entry<K, V>> entrySet() {
    ArrayList<Entry<K, V>> set = new ArrayList<>();

    for (LinkedList<Entry<K, V>> bucket : table) {
      if (bucket != null) {
        set.addAll(bucket);
      }
    }
    return set;
  }

  @Override
  public void clear() {
    table = new LinkedList[CAPACITY];
    size = 0;
  }

  @Override
  public boolean isEmpty() {
    return size == 0;
  }

  @Override
  public int size() {
    return size;
  }
}