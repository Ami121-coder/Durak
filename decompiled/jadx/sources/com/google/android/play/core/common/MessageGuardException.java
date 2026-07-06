package com.google.android.play.core.common;

/* loaded from: classes.dex */
public class MessageGuardException extends RuntimeException {
    private String msg;

    public MessageGuardException(String str) {
        this.msg = str;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + "_" + this.msg;
    }
}
