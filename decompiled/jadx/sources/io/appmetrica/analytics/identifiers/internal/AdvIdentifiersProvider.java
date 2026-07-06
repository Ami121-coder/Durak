package io.appmetrica.analytics.identifiers.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.identifiers.impl.a;
import io.appmetrica.analytics.identifiers.impl.b;
import io.appmetrica.analytics.identifiers.impl.c;
import io.appmetrica.analytics.identifiers.impl.d;

@Keep
/* loaded from: classes4.dex */
public class AdvIdentifiersProvider {
    public static final /* synthetic */ int a = 0;
    private static final d retriever = new d();

    public static Bundle requestIdentifiers(Context context, Bundle bundle) {
        c a3;
        String s4 = Application.s("\uf65f");
        b bVar = (b) retriever.a.get(bundle.getString(s4));
        if (bVar == null || (a3 = bVar.a(context)) == null) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        a aVar = a3.f9827b;
        if (aVar != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putString(s4, aVar.a);
            bundle3.putString(Application.s("\uf660"), aVar.f9825b);
            Boolean bool = aVar.f9826c;
            if (bool != null) {
                bundle3.putBoolean(Application.s("\uf661"), bool.booleanValue());
            }
            bundle2.putBundle(Application.s("\uf662"), bundle3);
        }
        bundle2.putString(Application.s("\uf663"), a3.a.getValue());
        bundle2.putString(Application.s("\uf664"), a3.f9828c);
        return bundle2;
    }
}
