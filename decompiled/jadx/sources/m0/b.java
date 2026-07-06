package m0;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.d;
import e7.c;
import kotlin.jvm.internal.p;
import l7.l;

/* loaded from: classes.dex */
public final class b implements d {
    private final l a;

    public b(l lVar) {
        p.i(lVar, "produceNewData");
        this.a = lVar;
    }

    @Override // androidx.datastore.core.d
    public Object a(CorruptionException corruptionException, c cVar) {
        return this.a.invoke(corruptionException);
    }
}
