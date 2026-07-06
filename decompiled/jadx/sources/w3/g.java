package w3;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
import z3.p;

/* loaded from: classes.dex */
public class g extends c {
    public g(Context context, b4.a aVar) {
        super(x3.h.c(context, aVar).d());
    }

    @Override // w3.c
    boolean b(p pVar) {
        return pVar.f15034j.b() == NetworkType.UNMETERED || (Build.VERSION.SDK_INT >= 30 && pVar.f15034j.b() == NetworkType.TEMPORARILY_UNMETERED);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // w3.c
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(v3.b bVar) {
        return !bVar.a() || bVar.b();
    }
}
