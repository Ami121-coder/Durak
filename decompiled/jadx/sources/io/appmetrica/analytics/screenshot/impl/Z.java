package io.appmetrica.analytics.screenshot.impl;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes4.dex */
public final class Z extends ContentObserver {

    /* renamed from: d, reason: collision with root package name */
    public static final String f12459d = MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString();
    public final ClientContext a;

    /* renamed from: b, reason: collision with root package name */
    public final l7.a f12460b;

    /* renamed from: c, reason: collision with root package name */
    public volatile C0824k f12461c;

    public Z(ClientContext clientContext, C0831s c0831s) {
        super(clientContext.getClientExecutorProvider().getDefaultExecutor().getHandler());
        this.a = clientContext;
        this.f12460b = c0831s;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z4, Uri uri) {
        C0824k c0824k;
        super.onChange(z4, uri);
        if (!kotlin.text.g.N(String.valueOf(uri), f12459d, false, 2, (Object) null) || (c0824k = this.f12461c) == null) {
            return;
        }
        try {
            String[] strArr = (String[]) a7.j.p(new String[]{Application.s("ﾉ")}, c0824k.f12474b);
            Cursor query = this.a.getContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, Application.s("ﾊ"), new String[]{String.valueOf(new SystemTimeProvider().currentTimeSeconds() - c0824k.f12475c)}, Application.s("ﾋ"));
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        for (String str : strArr) {
                        }
                        Iterator it = c0824k.f12474b.iterator();
                        while (it.hasNext()) {
                            if (kotlin.text.g.T(query.getString(query.getColumnIndexOrThrow((String) it.next())).toLowerCase(Locale.ROOT), Application.s("ﾌ"), false, 2, (Object) null)) {
                                this.f12460b.invoke();
                            }
                        }
                    }
                } finally {
                }
            }
            z6.q qVar = z6.q.a;
            j7.b.a(query, (Throwable) null);
        } catch (Exception unused) {
        }
    }
}
