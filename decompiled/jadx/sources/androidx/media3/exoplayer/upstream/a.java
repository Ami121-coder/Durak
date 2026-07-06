package androidx.media3.exoplayer.upstream;

import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.io.FileNotFoundException;
import java.io.IOException;
import r1.k;

/* loaded from: classes.dex */
public class a implements b {
    private final int a;

    public a() {
        this(-1);
    }

    public a(int i4) {
        this.a = i4;
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public long a(b.c cVar) {
        IOException iOException = cVar.f7137c;
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.a(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.f7138d - 1) * AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT, 5000);
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public int b(int i4) {
        int i5 = this.a;
        return i5 == -1 ? i4 == 7 ? 6 : 3 : i5;
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public /* synthetic */ void c(long j2) {
        k.a(this, j2);
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public b.C0060b d(b.a aVar, b.c cVar) {
        if (!e(cVar.f7137c)) {
            return null;
        }
        if (aVar.a(1)) {
            return new b.C0060b(1, 300000L);
        }
        if (aVar.a(2)) {
            return new b.C0060b(2, 60000L);
        }
        return null;
    }

    protected boolean e(IOException iOException) {
        if (!(iOException instanceof HttpDataSource$InvalidResponseCodeException)) {
            return false;
        }
        int i4 = ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode;
        return i4 == 403 || i4 == 404 || i4 == 410 || i4 == 416 || i4 == 500 || i4 == 503;
    }
}
