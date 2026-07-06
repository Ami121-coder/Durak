package io.appmetrica.analytics.network.impl;

import com.badlogic.gdx.graphics.GL31;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import z6.q;

/* loaded from: classes4.dex */
public abstract class e {
    public static final Map a(Map map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static byte[] a(int i4, l7.a aVar) {
        try {
            InputStream inputStream = (InputStream) aVar.invoke();
            if (inputStream != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            byte[] bArr = new byte[GL31.GL_SHADER_STORAGE_BARRIER_BIT];
                            int i5 = 0;
                            while (true) {
                                int read = inputStream.read(bArr);
                                if (-1 == read || i5 > i4) {
                                    break;
                                }
                                if (read > 0) {
                                    byteArrayOutputStream.write(bArr, 0, read);
                                    i5 += read;
                                }
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            j7.b.a(byteArrayOutputStream, (Throwable) null);
                            j7.b.a(inputStream, (Throwable) null);
                            return byteArray;
                        } catch (Throwable unused) {
                            q qVar = q.a;
                            j7.b.a(byteArrayOutputStream, (Throwable) null);
                            j7.b.a(inputStream, (Throwable) null);
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        j7.b.a(inputStream, th);
                        throw th2;
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return new byte[0];
    }
}
