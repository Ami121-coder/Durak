package androidx.core.app;

import android.os.Bundle;
import androidx.core.app.p;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class r {
    private static final Object a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f4508b = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bundle a(p.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat d3 = aVar.d();
        bundle.putInt("icon", d3 != null ? d3.e() : 0);
        bundle.putCharSequence("title", aVar.h());
        bundle.putParcelable("actionIntent", aVar.a());
        Bundle bundle2 = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", c(aVar.e()));
        bundle.putBoolean("showsUserInterface", aVar.g());
        bundle.putInt("semanticAction", aVar.f());
        return bundle;
    }

    private static Bundle b(x xVar) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", xVar.i());
        bundle.putCharSequence("label", xVar.h());
        bundle.putCharSequenceArray("choices", xVar.e());
        bundle.putBoolean("allowFreeFormInput", xVar.c());
        bundle.putBundle("extras", xVar.g());
        Set d3 = xVar.d();
        if (d3 != null && !d3.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(d3.size());
            Iterator it = d3.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    private static Bundle[] c(x[] xVarArr) {
        if (xVarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[xVarArr.length];
        for (int i4 = 0; i4 < xVarArr.length; i4++) {
            bundleArr[i4] = b(xVarArr[i4]);
        }
        return bundleArr;
    }
}
