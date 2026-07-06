package io.appmetrica.analytics.networktasks.internal;

import android.net.Uri;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public class NetworkTaskForSendingDataParamsAppender {
    private final RequestBodyEncrypter a;

    public NetworkTaskForSendingDataParamsAppender(RequestBodyEncrypter requestBodyEncrypter) {
        this.a = requestBodyEncrypter;
    }

    public void appendEncryptedData(Uri.Builder builder) {
        if (this.a.getEncryptionMode() == RequestBodyEncryptionMode.AES_RSA) {
            builder.appendQueryParameter(Application.s("＃"), Application.s("＄"));
        }
    }
}
