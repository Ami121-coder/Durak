package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.BinaryHeap.Node;
import com.google.android.play.core.common.Application;
import java.util.Arrays;

/* loaded from: classes.dex */
public class BinaryHeap<T extends Node> {
    private final boolean isMaxHeap;
    private Node[] nodes;
    public int size;

    /* loaded from: classes.dex */
    public static class Node {
        int index;
        float value;

        public Node(float f4) {
            this.value = f4;
        }

        public float getValue() {
            return this.value;
        }

        public String toString() {
            return Float.toString(this.value);
        }
    }

    public BinaryHeap() {
        this(16, false);
    }

    public BinaryHeap(int i4, boolean z4) {
        this.isMaxHeap = z4;
        this.nodes = new Node[i4];
    }

    private void down(int i4) {
        Node node;
        float f4;
        Node[] nodeArr = this.nodes;
        int i5 = this.size;
        Node node2 = nodeArr[i4];
        float f5 = node2.value;
        while (true) {
            int i6 = i4 << 1;
            int i7 = i6 + 1;
            if (i7 >= i5) {
                break;
            }
            int i8 = i6 + 2;
            Node node3 = nodeArr[i7];
            float f6 = node3.value;
            if (i8 >= i5) {
                f4 = this.isMaxHeap ? -3.4028235E38f : Float.MAX_VALUE;
                node = null;
            } else {
                node = nodeArr[i8];
                f4 = node.value;
            }
            boolean z4 = f6 < f4;
            boolean z5 = this.isMaxHeap;
            if (z4 ^ z5) {
                if (f6 == f5) {
                    break;
                }
                if ((f6 > f5) ^ z5) {
                    break;
                }
                nodeArr[i4] = node3;
                node3.index = i4;
                i4 = i7;
            } else {
                if (f4 == f5) {
                    break;
                }
                if ((f4 > f5) ^ z5) {
                    break;
                }
                nodeArr[i4] = node;
                if (node != null) {
                    node.index = i4;
                }
                i4 = i8;
            }
        }
        nodeArr[i4] = node2;
        node2.index = i4;
    }

    private void up(int i4) {
        Node[] nodeArr = this.nodes;
        Node node = nodeArr[i4];
        float f4 = node.value;
        while (i4 > 0) {
            int i5 = (i4 - 1) >> 1;
            Node node2 = nodeArr[i5];
            if (!((f4 < node2.value) ^ this.isMaxHeap)) {
                break;
            }
            nodeArr[i4] = node2;
            node2.index = i4;
            i4 = i5;
        }
        nodeArr[i4] = node;
        node.index = i4;
    }

    public T add(T t4) {
        int i4 = this.size;
        Node[] nodeArr = this.nodes;
        if (i4 == nodeArr.length) {
            Node[] nodeArr2 = new Node[i4 << 1];
            System.arraycopy(nodeArr, 0, nodeArr2, 0, i4);
            this.nodes = nodeArr2;
        }
        int i5 = this.size;
        t4.index = i5;
        this.nodes[i5] = t4;
        this.size = i5 + 1;
        up(i5);
        return t4;
    }

    public T add(T t4, float f4) {
        t4.value = f4;
        return add(t4);
    }

    public void clear() {
        Arrays.fill(this.nodes, 0, this.size, (Object) null);
        this.size = 0;
    }

    public boolean contains(T t4, boolean z4) {
        if (t4 == null) {
            throw new IllegalArgumentException(Application.s("ೇ"));
        }
        if (z4) {
            for (Node node : this.nodes) {
                if (node == t4) {
                    return true;
                }
            }
        } else {
            for (Node node2 : this.nodes) {
                if (node2.equals(t4)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BinaryHeap)) {
            return false;
        }
        BinaryHeap binaryHeap = (BinaryHeap) obj;
        int i4 = binaryHeap.size;
        int i5 = this.size;
        if (i4 != i5) {
            return false;
        }
        Node[] nodeArr = this.nodes;
        Node[] nodeArr2 = binaryHeap.nodes;
        for (int i6 = 0; i6 < i5; i6++) {
            if (nodeArr[i6].value != nodeArr2[i6].value) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        Node[] nodeArr = this.nodes;
        int i4 = this.size;
        int i5 = 1;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 = (i5 * 31) + Float.floatToIntBits(nodeArr[i6].value);
        }
        return i5;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public T peek() {
        if (this.size != 0) {
            return (T) this.nodes[0];
        }
        throw new IllegalStateException(Application.s("ೈ"));
    }

    public T pop() {
        Node[] nodeArr = this.nodes;
        T t4 = (T) nodeArr[0];
        int i4 = this.size - 1;
        this.size = i4;
        if (i4 > 0) {
            nodeArr[0] = nodeArr[i4];
            nodeArr[i4] = null;
            down(0);
        } else {
            nodeArr[0] = null;
        }
        return t4;
    }

    public T remove(T t4) {
        int i4 = this.size - 1;
        this.size = i4;
        if (i4 > 0) {
            Node[] nodeArr = this.nodes;
            Node node = nodeArr[i4];
            nodeArr[i4] = null;
            int i5 = t4.index;
            nodeArr[i5] = node;
            if ((node.value < t4.value) ^ this.isMaxHeap) {
                up(i5);
            } else {
                down(i5);
            }
        } else {
            this.nodes[0] = null;
        }
        return t4;
    }

    public void setValue(T t4, float f4) {
        float f5 = t4.value;
        t4.value = f4;
        if ((f4 < f5) ^ this.isMaxHeap) {
            up(t4.index);
        } else {
            down(t4.index);
        }
    }

    public String toString() {
        if (this.size == 0) {
            return Application.s("\u0cc9");
        }
        Node[] nodeArr = this.nodes;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append('[');
        stringBuilder.append(nodeArr[0].value);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(Application.s("ೊ"));
            stringBuilder.append(nodeArr[i4].value);
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }
}
