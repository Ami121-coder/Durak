package w3;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
import androidx.work.k;
import z3.p;

/* loaded from: classes.dex */
public class e extends c {

    /* renamed from: e, reason: collision with root package name */
    private static final String f14364e = k.f("NetworkMeteredCtrlr");

    public e(Context context, b4.a aVar) {
        super(x3.h.c(context, aVar).d());
    }

    @Override // w3.c
    boolean b(p pVar) {
        return pVar.f15034j.b() == NetworkType.METERED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // w3.c
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(v3.b bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            return (bVar.a() && bVar.b()) ? false : true;
        }
        k.c().a(f14364e, "Metered network constraint is not supported before API 26, only checking for connected state.", new Throwable[0]);
        return !bVar.a();
    }
}
