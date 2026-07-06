package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;

/* loaded from: classes.dex */
public class Bresenham2 {
    private final Array<GridPoint2> points = new Array<>();
    private final Pool<GridPoint2> pool = new Pool<GridPoint2>() { // from class: com.badlogic.gdx.math.Bresenham2.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.badlogic.gdx.utils.Pool
        public GridPoint2 newObject() {
            return new GridPoint2();
        }
    };

    public Array<GridPoint2> line(int i4, int i5, int i6, int i7) {
        this.pool.freeAll(this.points);
        this.points.clear();
        return line(i4, i5, i6, i7, this.pool, this.points);
    }

    public Array<GridPoint2> line(int i4, int i5, int i6, int i7, Pool<GridPoint2> pool, Array<GridPoint2> array) {
        int i8;
        int i9 = i6 - i4;
        int i10 = i7 - i5;
        int i11 = i9 < 0 ? -1 : i9 > 0 ? 1 : 0;
        int i12 = i11;
        int i13 = i10 < 0 ? -1 : i10 > 0 ? 1 : 0;
        int abs = Math.abs(i9);
        int abs2 = Math.abs(i10);
        if (abs < abs2) {
            abs = Math.abs(i10);
            abs2 = Math.abs(i9);
            i8 = i10 >= 0 ? i10 > 0 ? 1 : 0 : -1;
            i12 = 0;
        } else {
            i8 = 0;
        }
        int i14 = abs2 << 1;
        int i15 = abs << 1;
        int i16 = 0;
        for (int i17 = 0; i17 <= abs; i17++) {
            GridPoint2 obtain = pool.obtain();
            obtain.set(i4, i5);
            array.add(obtain);
            i16 += i14;
            if (i16 > abs) {
                i16 -= i15;
                i4 += i11;
                i5 += i13;
            } else {
                i4 += i12;
                i5 += i8;
            }
        }
        return array;
    }

    public Array<GridPoint2> line(GridPoint2 gridPoint2, GridPoint2 gridPoint22) {
        return line(gridPoint2.f8815x, gridPoint2.f8816y, gridPoint22.f8815x, gridPoint22.f8816y);
    }
}
