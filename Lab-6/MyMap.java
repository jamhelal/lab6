import java.util.Collection;

public interface MyMap<K, V> {

  void clear();

  boolean containsKey(K key);

  boolean containsValue(V value);

  Collection<Entry<K, V>> entrySet();

  V get(K key);

  boolean isEmpty();

  Collection<K> keySet();

  V put(K key, V value);

  void remove(K key);

  int size();

  Collection<V> values();

  class Entry<K, V> {
    K key;
    V value;

    public Entry(K key, V value) {
      this.key = key;
      this.value = value;
    }

    public K getKey() {
      return key;
    }

    public V getValue() {
      return value;
    }

    public void setValue(V value) {
      this.value = value;
    }
  }
}