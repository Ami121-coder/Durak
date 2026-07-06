package com.badlogic.gdx.utils;

/* loaded from: classes.dex */
public class PooledLinkedList<T> {
    private Item<T> curr;
    private Item<T> head;
    private Item<T> iter;
    private final Pool<Item<T>> pool;
    private int size = 0;
    private Item<T> tail;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Item<T> {
        public Item<T> next;
        public T payload;
        public Item<T> prev;

        Item() {
        }
    }

    public PooledLinkedList(int i4) {
        this.pool = new Pool<Item<T>>(16, i4) { // from class: com.badlogic.gdx.utils.PooledLinkedList.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.badlogic.gdx.utils.Pool
            public Item<T> newObject() {
                return new Item<>();
            }
        };
    }

    public void add(T t4) {
        Item<T> obtain = this.pool.obtain();
        obtain.payload = t4;
        obtain.next = null;
        obtain.prev = null;
        if (this.head == null) {
            this.head = obtain;
            this.tail = obtain;
            this.size++;
        } else {
            Item<T> item = this.tail;
            obtain.prev = item;
            item.next = obtain;
            this.tail = obtain;
            this.size++;
        }
    }

    public void addFirst(T t4) {
        Item<T> obtain = this.pool.obtain();
        obtain.payload = t4;
        Item<T> item = this.head;
        obtain.next = item;
        obtain.prev = null;
        if (item != null) {
            item.prev = obtain;
        } else {
            this.tail = obtain;
        }
        this.head = obtain;
        this.size++;
    }

    public void clear() {
        iter();
        while (next() != null) {
            remove();
        }
    }

    public void iter() {
        this.iter = this.head;
    }

    public void iterReverse() {
        this.iter = this.tail;
    }

    @Null
    public T next() {
        Item<T> item = this.iter;
        if (item == null) {
            return null;
        }
        T t4 = item.payload;
        this.curr = item;
        this.iter = item.next;
        return t4;
    }

    @Null
    public T previous() {
        Item<T> item = this.iter;
        if (item == null) {
            return null;
        }
        T t4 = item.payload;
        this.curr = item;
        this.iter = item.prev;
        return t4;
    }

    public void remove() {
        Item<T> item = this.curr;
        if (item == null) {
            return;
        }
        this.size--;
        Item<T> item2 = item.next;
        Item<T> item3 = item.prev;
        this.pool.free(item);
        this.curr = null;
        if (this.size == 0) {
            this.head = null;
            this.tail = null;
        } else if (item == this.head) {
            item2.prev = null;
            this.head = item2;
        } else if (item == this.tail) {
            item3.next = null;
            this.tail = item3;
        } else {
            item3.next = item2;
            item2.prev = item3;
        }
    }

    @Null
    public T removeLast() {
        Item<T> item = this.tail;
        if (item == null) {
            return null;
        }
        T t4 = item.payload;
        this.size--;
        Item<T> item2 = item.prev;
        this.pool.free(item);
        if (this.size == 0) {
            this.head = null;
            this.tail = null;
        } else {
            this.tail = item2;
            item2.next = null;
        }
        return t4;
    }

    public int size() {
        return this.size;
    }
}
