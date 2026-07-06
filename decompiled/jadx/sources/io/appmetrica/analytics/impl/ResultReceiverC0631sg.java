package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.sg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ResultReceiverC0631sg extends ResultReceiver {
    public final InterfaceC0278eg a;

    public ResultReceiverC0631sg(Handler handler, InterfaceC0278eg interfaceC0278eg) {
        super(handler);
        this.a = interfaceC0278eg;
    }

    public static void a(ResultReceiver resultReceiver, C0482mg c0482mg) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putByteArray(Application.s("ﴌ"), c0482mg == null ? null : c0482mg.a());
            resultReceiver.send(1, bundle);
        }
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i4, Bundle bundle) {
        if (i4 == 1) {
            C0482mg c0482mg = null;
            try {
                byte[] byteArray = bundle.getByteArray(Application.s("ﴌ"));
                if (byteArray != null && byteArray.length != 0) {
                    c0482mg = new C0482mg(byteArray);
                }
            } catch (Throwable unused) {
            }
            this.a.a(c0482mg);
        }
    }
}
