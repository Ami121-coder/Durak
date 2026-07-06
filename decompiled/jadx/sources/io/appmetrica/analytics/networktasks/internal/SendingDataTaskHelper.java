package io.appmetrica.analytics.networktasks.internal;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.io.Compressor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseParser;
import java.io.IOException;

/* loaded from: classes4.dex */
public class SendingDataTaskHelper {
    private final RequestBodyEncrypter a;

    /* renamed from: b, reason: collision with root package name */
    private final Compressor f12396b;

    /* renamed from: c, reason: collision with root package name */
    private final TimeProvider f12397c;

    /* renamed from: d, reason: collision with root package name */
    private final RequestDataHolder f12398d;

    /* renamed from: e, reason: collision with root package name */
    private final ResponseDataHolder f12399e;

    /* renamed from: f, reason: collision with root package name */
    private final NetworkResponseHandler f12400f;

    public SendingDataTaskHelper(RequestBodyEncrypter requestBodyEncrypter, Compressor compressor, TimeProvider timeProvider, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, NetworkResponseHandler<DefaultResponseParser.Response> networkResponseHandler) {
        this.a = requestBodyEncrypter;
        this.f12396b = compressor;
        this.f12397c = timeProvider;
        this.f12398d = requestDataHolder;
        this.f12399e = responseDataHolder;
        this.f12400f = networkResponseHandler;
    }

    public SendingDataTaskHelper(RequestBodyEncrypter requestBodyEncrypter, Compressor compressor, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, NetworkResponseHandler<DefaultResponseParser.Response> networkResponseHandler) {
        this(requestBodyEncrypter, compressor, new SystemTimeProvider(), requestDataHolder, responseDataHolder, networkResponseHandler);
    }

    public boolean isResponseValid() {
        DefaultResponseParser.Response response = (DefaultResponseParser.Response) this.f12400f.handle(this.f12399e);
        if (response != null) {
            if (Application.s("）").equals(response.mStatus)) {
                return true;
            }
        }
        return false;
    }

    public void onPerformRequest() {
        this.f12398d.applySendTime(this.f12397c.currentTimeMillis());
    }

    public boolean prepareAndSetPostData(byte[] bArr) {
        byte[] encrypt;
        try {
            byte[] compress = this.f12396b.compress(bArr);
            if (compress == null || (encrypt = this.a.encrypt(compress)) == null) {
                return false;
            }
            this.f12398d.setPostData(encrypt);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
