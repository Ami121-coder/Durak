package androidx.media3.datasource;

import b1.h;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public class HttpDataSource$HttpDataSourceException extends DataSourceException {
    public final h dataSpec;
    public final int type;

    public HttpDataSource$HttpDataSourceException(h hVar, int i4, int i5) {
        super(b(i4, i5));
        this.dataSpec = hVar;
        this.type = i5;
    }

    public HttpDataSource$HttpDataSourceException(IOException iOException, h hVar, int i4, int i5) {
        super(iOException, b(i4, i5));
        this.dataSpec = hVar;
        this.type = i5;
    }

    public HttpDataSource$HttpDataSourceException(String str, h hVar, int i4, int i5) {
        super(str, b(i4, i5));
        this.dataSpec = hVar;
        this.type = i5;
    }

    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, h hVar, int i4, int i5) {
        super(str, iOException, b(i4, i5));
        this.dataSpec = hVar;
        this.type = i5;
    }

    private static int b(int i4, int i5) {
        if (i4 == 2000 && i5 == 1) {
            return 2001;
        }
        return i4;
    }

    public static HttpDataSource$HttpDataSourceException c(final IOException iOException, final h hVar, int i4) {
        String message = iOException.getMessage();
        int i5 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !Ascii.toLowerCase(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i5 == 2007 ? new HttpDataSource$HttpDataSourceException(iOException, hVar) { // from class: androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException
        } : new HttpDataSource$HttpDataSourceException(iOException, hVar, i5, i4);
    }
}
