package androidx.media3.datasource;

import android.net.Uri;
import b1.h;
import b1.n;
import java.util.Map;
import v0.i;

/* loaded from: classes.dex */
public interface a extends i {

    /* renamed from: androidx.media3.datasource.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0050a {
        a createDataSource();
    }

    void addTransferListener(n nVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(h hVar);
}
