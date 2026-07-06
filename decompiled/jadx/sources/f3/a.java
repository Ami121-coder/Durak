package f3;

import androidx.room.RoomDatabase;
import j3.f;

/* loaded from: classes.dex */
public abstract class a extends d {
    public a(RoomDatabase roomDatabase) {
        super(roomDatabase);
    }

    protected abstract void g(f fVar, Object obj);

    public final void h(Object obj) {
        f a = a();
        try {
            g(a, obj);
            a.D();
        } finally {
            f(a);
        }
    }
}
