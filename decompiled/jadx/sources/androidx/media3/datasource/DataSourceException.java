package androidx.media3.datasource;

import java.io.IOException;

/* loaded from: classes.dex */
public class DataSourceException extends IOException {
    public final int reason;

    public DataSourceException(int i4) {
        this.reason = i4;
    }

    public DataSourceException(String str, int i4) {
        super(str);
        this.reason = i4;
    }

    public DataSourceException(String str, Throwable th, int i4) {
        super(str, th);
        this.reason = i4;
    }

    public DataSourceException(Throwable th, int i4) {
        super(th);
        this.reason = i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
    
        r2 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(java.io.IOException r2) {
        /*
        L0:
            if (r2 == 0) goto L16
            boolean r0 = r2 instanceof androidx.media3.datasource.DataSourceException
            if (r0 == 0) goto L11
            r0 = r2
            androidx.media3.datasource.DataSourceException r0 = (androidx.media3.datasource.DataSourceException) r0
            int r0 = r0.reason
            r1 = 2008(0x7d8, float:2.814E-42)
            if (r0 != r1) goto L11
            r2 = 1
            return r2
        L11:
            java.lang.Throwable r2 = r2.getCause()
            goto L0
        L16:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.datasource.DataSourceException.a(java.io.IOException):boolean");
    }
}
