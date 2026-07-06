package androidx.media3.datasource;

import b1.h;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {
    public final Map<String, List<String>> headerFields;
    public final byte[] responseBody;
    public final int responseCode;
    public final String responseMessage;

    public HttpDataSource$InvalidResponseCodeException(int i4, String str, IOException iOException, Map map, h hVar, byte[] bArr) {
        super("Response code: " + i4, iOException, hVar, 2004, 1);
        this.responseCode = i4;
        this.responseMessage = str;
        this.headerFields = map;
        this.responseBody = bArr;
    }
}
