package io.appmetrica.analytics.protobuf.nano;

import com.google.android.play.core.common.Application;
import java.io.IOException;

/* loaded from: classes4.dex */
public class InvalidProtocolBufferNanoException extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    public InvalidProtocolBufferNanoException(String str) {
        super(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static InvalidProtocolBufferNanoException invalidEndTag() {
        return new InvalidProtocolBufferNanoException(Application.s("ｇ"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static InvalidProtocolBufferNanoException invalidTag() {
        return new InvalidProtocolBufferNanoException(Application.s("ｈ"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static InvalidProtocolBufferNanoException invalidWireType() {
        return new InvalidProtocolBufferNanoException(Application.s("ｉ"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static InvalidProtocolBufferNanoException malformedVarint() {
        return new InvalidProtocolBufferNanoException(Application.s("ｊ"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static InvalidProtocolBufferNanoException negativeSize() {
        return new InvalidProtocolBufferNanoException(Application.s("ｋ"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static InvalidProtocolBufferNanoException recursionLimitExceeded() {
        return new InvalidProtocolBufferNanoException(Application.s("ｌ"));
    }

    static InvalidProtocolBufferNanoException sizeLimitExceeded() {
        return new InvalidProtocolBufferNanoException(Application.s("ｍ"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static InvalidProtocolBufferNanoException truncatedMessage() {
        return new InvalidProtocolBufferNanoException(Application.s("ｎ"));
    }
}
