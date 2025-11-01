package com.aston.m1;

import java.util.Objects;

public class CustomHashMap <K,V> {

    private static class Node<K, V> {
        final K _key;
        V _value;
        Node<K, V> _next;

        Node(K key, V value) {
            this._key = key;
            this._value = value;
        }

        @Override
        public final String toString() {
            return "[" + this._key + "=" + this._value + "]";
        }

        @Override
        public final int hashCode() {
            return Objects.hashCode(this._key) ^ Objects.hashCode(this._value);
        }

        @Override
        public final boolean equals(Object o) {
            if (o == this)
                return true;

            return o instanceof CustomHashMap.Node<?, ?> e
                    && Objects.equals(this._key, e._key)
                    && Objects.equals(this._value, e._value);
        }
    }

    private static final int CAPACITY = 16; // количество бакетов
    private final Node<K, V>[] buckets;

    public CustomHashMap(){
        buckets = new Node[CAPACITY];
    }

    private int getBucketIndex(K key) {
        return (key == null ? 0 : Math.abs(key.hashCode() % CAPACITY));
    }

    public void put(K key, V value) {
        int index = getBucketIndex(key);
        Node<K, V> node = buckets[index];

        if (node == null) {
            buckets[index] = new Node<>(key, value);
            return;
        }
        while (true) {
            if (Objects.equals(key, node._key)) {
                node._value = value;
                return;
            }
            if (node._next == null) {
                node._next = new Node<>(key, value);
                return;
            }
            node = node._next;
        }
    }

    public V get(K key) {
        int index = getBucketIndex(key);
        Node<K, V> node = buckets[index];

        while (node != null) {
            if (Objects.equals(key, node._key)) {
                return node._value;
            }
            node = node._next;
        }
        return null;
    }

    public void remove(K key) {
        int index = getBucketIndex(key);
        Node<K, V> node = buckets[index];
        Node<K, V> prevNode = null;

        while (node != null) {
            if (Objects.equals(key, node._key)) {
                if (prevNode == null)
                    buckets[index] = node._next;
                else prevNode._next = node._next;
                return;
            }
            prevNode = node;
            node = node._next;
        }
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (Node<K,V> entry : buckets) {
            Node<K,V> node = entry;
            while(node != null){
                sb.append(node).append(node._next != null ? ", " : "");
                node = node._next;
            }
            sb.append("; ");
        }

        sb.append("]");
        return sb.toString();
    }

}