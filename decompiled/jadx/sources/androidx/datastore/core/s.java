package androidx.datastore.core;

import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public interface s {
    Object getDefaultValue();

    Object readFrom(InputStream inputStream, e7.c cVar);

    Object writeTo(Object obj, OutputStream outputStream, e7.c cVar);
}
