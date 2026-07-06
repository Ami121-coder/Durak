package com.badlogic.gdx.utils;

/* loaded from: classes.dex */
public class SortedIntList<E> implements Iterable<Node<E>> {
    Node<E> first;
    private transient SortedIntList<E>.Iterator iterator;
    private NodePool<E> nodePool = new NodePool<>();
    int size = 0;

    /* loaded from: classes.dex */
    public class Iterator implements java.util.Iterator<Node<E>> {
        private Node<E> position;
        private Node<E> previousPosition;

        public Iterator() {
            reset();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.position != null;
        }

        @Override // java.util.Iterator
        public Node<E> next() {
            Node<E> node = this.position;
            this.previousPosition = node;
            this.position = node.f8852n;
            return node;
        }

        @Override // java.util.Iterator
        public void remove() {
            Node<E> node = this.previousPosition;
            if (node != null) {
                SortedIntList sortedIntList = SortedIntList.this;
                if (node == sortedIntList.first) {
                    sortedIntList.first = this.position;
                } else {
                    Node<E> node2 = node.f8853p;
                    Node<E> node3 = this.position;
                    node2.f8852n = node3;
                    if (node3 != null) {
                        node3.f8853p = node2;
                    }
                }
                sortedIntList.size--;
            }
        }

        public SortedIntList<E>.Iterator reset() {
            this.position = SortedIntList.this.first;
            this.previousPosition = null;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class Node<E> {
        public int index;

        /* renamed from: n, reason: collision with root package name */
        protected Node<E> f8852n;

        /* renamed from: p, reason: collision with root package name */
        protected Node<E> f8853p;
        public E value;
    }

    /* loaded from: classes.dex */
    static class NodePool<E> extends Pool<Node<E>> {
        NodePool() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.badlogic.gdx.utils.Pool
        public Node<E> newObject() {
            return new Node<>();
        }

        public Node<E> obtain(Node<E> node, Node<E> node2, E e4, int i4) {
            Node<E> node3 = (Node) super.obtain();
            node3.f8853p = node;
            node3.f8852n = node2;
            node3.value = e4;
            node3.index = i4;
            return node3;
        }
    }

    public void clear() {
        while (true) {
            Node<E> node = this.first;
            if (node == null) {
                this.size = 0;
                return;
            } else {
                this.nodePool.free(node);
                this.first = this.first.f8852n;
            }
        }
    }

    public E get(int i4) {
        Node<E> node = this.first;
        if (node != null) {
            while (true) {
                Node<E> node2 = node.f8852n;
                if (node2 == null || node.index >= i4) {
                    break;
                }
                node = node2;
            }
            if (node.index == i4) {
                return node.value;
            }
        }
        return null;
    }

    @Null
    public E insert(int i4, E e4) {
        Node<E> node;
        Node<E> node2 = this.first;
        if (node2 != null) {
            while (true) {
                node = node2.f8852n;
                if (node == null || node.index > i4) {
                    break;
                }
                node2 = node;
            }
            int i5 = node2.index;
            if (i4 > i5) {
                Node<E> obtain = this.nodePool.obtain(node2, node, e4, i4);
                node2.f8852n = obtain;
                Node<E> node3 = obtain.f8852n;
                if (node3 != null) {
                    node3.f8853p = obtain;
                }
                this.size++;
            } else if (i4 < i5) {
                Node<E> obtain2 = this.nodePool.obtain(null, this.first, e4, i4);
                this.first.f8853p = obtain2;
                this.first = obtain2;
                this.size++;
            } else {
                node2.value = e4;
            }
        } else {
            this.first = this.nodePool.obtain(null, null, e4, i4);
            this.size++;
        }
        return null;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<Node<E>> iterator() {
        if (Collections.allocateIterators) {
            return new Iterator();
        }
        SortedIntList<E>.Iterator iterator = this.iterator;
        if (iterator != null) {
            return iterator.reset();
        }
        SortedIntList<E>.Iterator iterator2 = new Iterator();
        this.iterator = iterator2;
        return iterator2;
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public int size() {
        return this.size;
    }
}
