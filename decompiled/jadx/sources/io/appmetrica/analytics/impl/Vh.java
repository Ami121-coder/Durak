package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Vh implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f10714b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10715c;

    public Vh(C0306fi c0306fi, String str, byte[] bArr) {
        this.f10715c = c0306fi;
        this.a = str;
        this.f10714b = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10715c;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).setSessionExtra(this.a, this.f10714b);
    }
}
