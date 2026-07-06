package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class C6 extends ResultReceiver {
    public final B6 a;

    public C6(Handler handler, B6 b6) {
        super(handler);
        this.a = b6;
    }

    public static void a(ResultReceiver resultReceiver, Il il, T3 t32) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putInt(Application.s("\uf70d"), il.a);
            t32.b(bundle);
            resultReceiver.send(2, bundle);
        }
    }

    public static void a(ResultReceiver resultReceiver, T3 t32) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            t32.b(bundle);
            resultReceiver.send(1, bundle);
        }
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i4, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        this.a.a(i4, bundle);
    }
}
