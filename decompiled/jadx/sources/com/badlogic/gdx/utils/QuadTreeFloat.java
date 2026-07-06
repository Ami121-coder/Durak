package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Pool;
import java.util.Arrays;

/* loaded from: classes.dex */
public class QuadTreeFloat implements Pool.Poolable {
    public static final int DISTSQR = 3;
    public static final int VALUE = 0;
    public static final int X = 1;
    public static final int Y = 2;
    private static final Pool<QuadTreeFloat> pool = new Pool(128, 4096) { // from class: com.badlogic.gdx.utils.QuadTreeFloat.1
        @Override // com.badlogic.gdx.utils.Pool
        protected Object newObject() {
            return new QuadTreeFloat();
        }
    };
    public int count;
    public int depth;
    public float height;
    public final int maxDepth;
    public final int maxValues;

    @Null
    public QuadTreeFloat ne;

    @Null
    public QuadTreeFloat nw;

    @Null
    public QuadTreeFloat se;

    @Null
    public QuadTreeFloat sw;
    public float[] values;
    public float width;

    /* renamed from: x, reason: collision with root package name */
    public float f8850x;

    /* renamed from: y, reason: collision with root package name */
    public float f8851y;

    public QuadTreeFloat() {
        this(16, 8);
    }

    public QuadTreeFloat(int i4, int i5) {
        int i6 = i4 * 3;
        this.maxValues = i6;
        this.maxDepth = i5;
        this.values = new float[i6];
    }

    private void addToChild(float f4, float f5, float f6) {
        QuadTreeFloat quadTreeFloat;
        float f7 = this.width / 2.0f;
        float f8 = this.height / 2.0f;
        float f9 = this.f8850x;
        if (f5 < f9 + f7) {
            float f10 = this.f8851y;
            if (f6 < f10 + f8) {
                quadTreeFloat = this.sw;
                if (quadTreeFloat == null) {
                    quadTreeFloat = obtainChild(f9, f10, f7, f8, this.depth + 1);
                    this.sw = quadTreeFloat;
                }
            } else {
                quadTreeFloat = this.nw;
                if (quadTreeFloat == null) {
                    quadTreeFloat = obtainChild(f9, f10 + f8, f7, f8, this.depth + 1);
                    this.nw = quadTreeFloat;
                }
            }
        } else {
            float f11 = this.f8851y;
            if (f6 < f11 + f8) {
                quadTreeFloat = this.se;
                if (quadTreeFloat == null) {
                    quadTreeFloat = obtainChild(f9 + f7, f11, f7, f8, this.depth + 1);
                    this.se = quadTreeFloat;
                }
            } else {
                quadTreeFloat = this.ne;
                if (quadTreeFloat == null) {
                    quadTreeFloat = obtainChild(f9 + f7, f11 + f8, f7, f8, this.depth + 1);
                    this.ne = quadTreeFloat;
                }
            }
        }
        quadTreeFloat.add(f4, f5, f6);
    }

    private void findNearestInternal(float f4, float f5, FloatArray floatArray) {
        float f6 = this.f8850x;
        if (f6 >= f4 || f6 + this.width <= f4) {
            return;
        }
        float f7 = this.f8851y;
        if (f7 >= f5 || f7 + this.height <= f5) {
            return;
        }
        int i4 = this.count;
        if (i4 == -1) {
            QuadTreeFloat quadTreeFloat = this.nw;
            if (quadTreeFloat != null) {
                quadTreeFloat.findNearestInternal(f4, f5, floatArray);
            }
            QuadTreeFloat quadTreeFloat2 = this.sw;
            if (quadTreeFloat2 != null) {
                quadTreeFloat2.findNearestInternal(f4, f5, floatArray);
            }
            QuadTreeFloat quadTreeFloat3 = this.ne;
            if (quadTreeFloat3 != null) {
                quadTreeFloat3.findNearestInternal(f4, f5, floatArray);
            }
            QuadTreeFloat quadTreeFloat4 = this.se;
            if (quadTreeFloat4 != null) {
                quadTreeFloat4.findNearestInternal(f4, f5, floatArray);
                return;
            }
            return;
        }
        float first = floatArray.first();
        float f8 = floatArray.get(1);
        float f9 = floatArray.get(2);
        float f10 = floatArray.get(3);
        float[] fArr = this.values;
        for (int i5 = 1; i5 < i4; i5 += 3) {
            float f11 = fArr[i5];
            float f12 = fArr[i5 + 1];
            float f13 = f11 - f4;
            float f14 = f12 - f5;
            float f15 = (f13 * f13) + (f14 * f14);
            if (f15 < f10) {
                first = fArr[i5 - 1];
                f8 = f11;
                f9 = f12;
                f10 = f15;
            }
        }
        floatArray.set(0, first);
        floatArray.set(1, f8);
        floatArray.set(2, f9);
        floatArray.set(3, f10);
    }

    private QuadTreeFloat obtainChild(float f4, float f5, float f6, float f7, int i4) {
        QuadTreeFloat obtain = pool.obtain();
        obtain.f8850x = f4;
        obtain.f8851y = f5;
        obtain.width = f6;
        obtain.height = f7;
        obtain.depth = i4;
        return obtain;
    }

    private void query(float f4, float f5, float f6, float f7, float f8, float f9, FloatArray floatArray) {
        float f10 = this.f8850x;
        if (f10 >= f7 + f9 || f10 + this.width <= f7) {
            return;
        }
        float f11 = this.f8851y;
        if (f11 >= f8 + f9 || f11 + this.height <= f8) {
            return;
        }
        int i4 = this.count;
        if (i4 == -1) {
            QuadTreeFloat quadTreeFloat = this.nw;
            if (quadTreeFloat != null) {
                quadTreeFloat.query(f4, f5, f6, f7, f8, f9, floatArray);
            }
            QuadTreeFloat quadTreeFloat2 = this.sw;
            if (quadTreeFloat2 != null) {
                quadTreeFloat2.query(f4, f5, f6, f7, f8, f9, floatArray);
            }
            QuadTreeFloat quadTreeFloat3 = this.ne;
            if (quadTreeFloat3 != null) {
                quadTreeFloat3.query(f4, f5, f6, f7, f8, f9, floatArray);
            }
            QuadTreeFloat quadTreeFloat4 = this.se;
            if (quadTreeFloat4 != null) {
                quadTreeFloat4.query(f4, f5, f6, f7, f8, f9, floatArray);
                return;
            }
            return;
        }
        float[] fArr = this.values;
        for (int i5 = 1; i5 < i4; i5 += 3) {
            float f12 = fArr[i5];
            float f13 = fArr[i5 + 1];
            float f14 = f12 - f4;
            float f15 = f13 - f5;
            float f16 = (f14 * f14) + (f15 * f15);
            if (f16 <= f6) {
                floatArray.add(fArr[i5 - 1]);
                floatArray.add(f12);
                floatArray.add(f13);
                floatArray.add(f16);
            }
        }
    }

    private void split(float f4, float f5, float f6) {
        float[] fArr = this.values;
        for (int i4 = 0; i4 < this.maxValues; i4 += 3) {
            addToChild(fArr[i4], fArr[i4 + 1], fArr[i4 + 2]);
        }
        this.count = -1;
        addToChild(f4, f5, f6);
    }

    public void add(float f4, float f5, float f6) {
        int i4 = this.count;
        if (i4 == -1) {
            addToChild(f4, f5, f6);
            return;
        }
        if (this.depth >= this.maxDepth) {
            float[] fArr = this.values;
            if (i4 == fArr.length) {
                this.values = Arrays.copyOf(fArr, growValues());
            }
        } else if (i4 == this.maxValues) {
            split(f4, f5, f6);
            return;
        }
        float[] fArr2 = this.values;
        fArr2[i4] = f4;
        fArr2[i4 + 1] = f5;
        fArr2[i4 + 2] = f6;
        this.count += 3;
    }

    protected int growValues() {
        return this.count + 30;
    }

    public boolean nearest(float f4, float f5, FloatArray floatArray) {
        floatArray.clear();
        floatArray.add(0.0f);
        floatArray.add(0.0f);
        floatArray.add(0.0f);
        floatArray.add(Float.POSITIVE_INFINITY);
        findNearestInternal(f4, f5, floatArray);
        float first = floatArray.first();
        float f6 = floatArray.get(1);
        float f7 = floatArray.get(2);
        float f8 = floatArray.get(3);
        boolean z4 = f8 != Float.POSITIVE_INFINITY;
        if (!z4) {
            float max = Math.max(this.width, this.height);
            f8 = max * max;
        }
        floatArray.clear();
        query(f4, f5, (float) Math.sqrt(f8), floatArray);
        int i4 = floatArray.size;
        for (int i5 = 3; i5 < i4; i5 += 4) {
            float f9 = floatArray.get(i5);
            if (f9 < f8) {
                first = floatArray.get(i5 - 3);
                f6 = floatArray.get(i5 - 2);
                f7 = floatArray.get(i5 - 1);
                f8 = f9;
            }
        }
        if (!z4 && floatArray.isEmpty()) {
            return false;
        }
        floatArray.clear();
        floatArray.add(first);
        floatArray.add(f6);
        floatArray.add(f7);
        floatArray.add(f8);
        return true;
    }

    public void query(float f4, float f5, float f6, FloatArray floatArray) {
        query(f4, f5, f6 * f6, f4 - f6, f5 - f6, f6 * 2.0f, floatArray);
    }

    public void query(Rectangle rectangle, FloatArray floatArray) {
        float f4 = this.f8850x;
        float f5 = rectangle.f8836x;
        if (f4 >= rectangle.width + f5 || f4 + this.width <= f5) {
            return;
        }
        float f6 = this.f8851y;
        float f7 = rectangle.f8837y;
        if (f6 >= rectangle.height + f7 || f6 + this.height <= f7) {
            return;
        }
        int i4 = this.count;
        if (i4 != -1) {
            float[] fArr = this.values;
            for (int i5 = 1; i5 < i4; i5 += 3) {
                float f8 = fArr[i5];
                float f9 = fArr[i5 + 1];
                if (rectangle.contains(f8, f9)) {
                    floatArray.add(fArr[i5 - 1]);
                    floatArray.add(f8);
                    floatArray.add(f9);
                }
            }
            return;
        }
        QuadTreeFloat quadTreeFloat = this.nw;
        if (quadTreeFloat != null) {
            quadTreeFloat.query(rectangle, floatArray);
        }
        QuadTreeFloat quadTreeFloat2 = this.sw;
        if (quadTreeFloat2 != null) {
            quadTreeFloat2.query(rectangle, floatArray);
        }
        QuadTreeFloat quadTreeFloat3 = this.ne;
        if (quadTreeFloat3 != null) {
            quadTreeFloat3.query(rectangle, floatArray);
        }
        QuadTreeFloat quadTreeFloat4 = this.se;
        if (quadTreeFloat4 != null) {
            quadTreeFloat4.query(rectangle, floatArray);
        }
    }

    @Override // com.badlogic.gdx.utils.Pool.Poolable
    public void reset() {
        if (this.count == -1) {
            QuadTreeFloat quadTreeFloat = this.nw;
            if (quadTreeFloat != null) {
                pool.free(quadTreeFloat);
                this.nw = null;
            }
            QuadTreeFloat quadTreeFloat2 = this.sw;
            if (quadTreeFloat2 != null) {
                pool.free(quadTreeFloat2);
                this.sw = null;
            }
            QuadTreeFloat quadTreeFloat3 = this.ne;
            if (quadTreeFloat3 != null) {
                pool.free(quadTreeFloat3);
                this.ne = null;
            }
            QuadTreeFloat quadTreeFloat4 = this.se;
            if (quadTreeFloat4 != null) {
                pool.free(quadTreeFloat4);
                this.se = null;
            }
        }
        this.count = 0;
        int length = this.values.length;
        int i4 = this.maxValues;
        if (length > i4) {
            this.values = new float[i4];
        }
    }

    public void setBounds(float f4, float f5, float f6, float f7) {
        this.f8850x = f4;
        this.f8851y = f5;
        this.width = f6;
        this.height = f7;
    }
}
