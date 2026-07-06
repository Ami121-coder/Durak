package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class IdentityMap<K, V> extends ObjectMap<K, V> {
    public IdentityMap() {
    }

    public IdentityMap(int i4) {
        super(i4);
    }

    public IdentityMap(int i4, float f4) {
        super(i4, f4);
    }

    public IdentityMap(IdentityMap<K, V> identityMap) {
        super(identityMap);
    }

    @Override // com.badlogic.gdx.utils.ObjectMap
    public int hashCode() {
        int i4 = this.size;
        K[] kArr = this.keyTable;
        V[] vArr = this.valueTable;
        int length = kArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            K k4 = kArr[i5];
            if (k4 != null) {
                i4 += System.identityHashCode(k4);
                V v4 = vArr[i5];
                if (v4 != null) {
                    i4 += v4.hashCode();
                }
            }
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.badlogic.gdx.utils.ObjectMap
    public int locateKey(K k4) {
        if (k4 == null) {
            throw new IllegalArgumentException(Application.s("ഢ"));
        }
        K[] kArr = this.keyTable;
        int place = place(k4);
        while (true) {
            K k5 = kArr[place];
            if (k5 == null) {
                return -(place + 1);
            }
            if (k5 == k4) {
                return place;
            }
            place = (place + 1) & this.mask;
        }
    }

    @Override // com.badlogic.gdx.utils.ObjectMap
    protected int place(K k4) {
        return (int) ((System.identityHashCode(k4) * (-7046029254386353131L)) >>> this.shift);
    }
}
