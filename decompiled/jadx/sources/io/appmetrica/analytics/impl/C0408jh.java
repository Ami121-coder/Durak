package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.jh, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0408jh extends O5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f11502d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f11503e;

    /* renamed from: f, reason: collision with root package name */
    public int f11504f;

    /* renamed from: g, reason: collision with root package name */
    public int f11505g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f11506h;

    /* renamed from: i, reason: collision with root package name */
    public int f11507i;

    /* renamed from: j, reason: collision with root package name */
    public Boolean f11508j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC0331gh f11509k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC0382ih f11510l;

    /* renamed from: m, reason: collision with root package name */
    public String f11511m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f11512n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11513o;

    /* renamed from: p, reason: collision with root package name */
    public String f11514p;

    /* renamed from: q, reason: collision with root package name */
    public List f11515q;

    /* renamed from: r, reason: collision with root package name */
    public int f11516r;

    /* renamed from: s, reason: collision with root package name */
    public long f11517s;

    /* renamed from: t, reason: collision with root package name */
    public long f11518t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f11519u;

    /* renamed from: v, reason: collision with root package name */
    public long f11520v;

    /* renamed from: w, reason: collision with root package name */
    public List f11521w;

    /* renamed from: x, reason: collision with root package name */
    public Set f11522x = new HashSet();

    public C0408jh(Y4 y4) {
        this.f11510l = y4;
    }

    public final void a(int i4) {
        this.f11516r = i4;
    }

    public final void a(long j2) {
        this.f11520v = j2;
    }

    public final void a(Boolean bool, InterfaceC0331gh interfaceC0331gh) {
        this.f11508j = bool;
        this.f11509k = interfaceC0331gh;
    }

    public final void a(List<String> list) {
        this.f11521w = list;
    }

    public final void a(Set<String> set) {
        this.f11522x = set;
    }

    public final void a(boolean z4) {
        this.f11519u = z4;
    }

    public final void b(int i4) {
        this.f11505g = i4;
    }

    public final void b(long j2) {
        this.f11517s = j2;
    }

    public final void b(List<String> list) {
        this.f11515q = list;
    }

    public final void b(boolean z4) {
        this.f11513o = z4;
    }

    public final String c() {
        return this.f11511m;
    }

    public final void c(int i4) {
        this.f11507i = i4;
    }

    public final void c(long j2) {
        this.f11518t = j2;
    }

    public final void c(boolean z4) {
        this.f11503e = z4;
    }

    public final int d() {
        return this.f11516r;
    }

    public final void d(int i4) {
        this.f11504f = i4;
    }

    public final void d(boolean z4) {
        this.f11502d = z4;
    }

    public final Set<String> e() {
        return this.f11522x;
    }

    public final void e(boolean z4) {
        this.f11506h = z4;
    }

    public final List<String> f() {
        return this.f11521w;
    }

    public final void f(boolean z4) {
        this.f11512n = z4;
    }

    public final boolean g() {
        return this.f11519u;
    }

    public final String h() {
        return (String) WrapUtils.getOrDefault(this.f11514p, "");
    }

    public final boolean i() {
        return this.f11509k.a(this.f11508j);
    }

    public final int j() {
        return this.f11505g;
    }

    public final long k() {
        return this.f11520v;
    }

    public final int l() {
        return this.f11507i;
    }

    public final long m() {
        return this.f11517s;
    }

    public final long n() {
        return this.f11518t;
    }

    public final List<String> o() {
        return this.f11515q;
    }

    public final int p() {
        return this.f11504f;
    }

    public final boolean q() {
        return this.f11513o;
    }

    public final boolean r() {
        return this.f11503e;
    }

    public final boolean s() {
        return this.f11502d;
    }

    public final boolean t() {
        return this.f11512n;
    }

    @Override // io.appmetrica.analytics.impl.O5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig
    public final String toString() {
        return Application.s("ﰞ") + this.f11502d + Application.s("ﰟ") + this.f11503e + Application.s("ﰠ") + this.f11504f + Application.s("ﰡ") + this.f11505g + Application.s("ﰢ") + this.f11506h + Application.s("ﰣ") + this.f11507i + Application.s("ﰤ") + this.f11508j + Application.s("ﰥ") + this.f11509k + Application.s("ﰦ") + this.f11510l + Application.s("ﰧ") + this.f11511m + Application.s("ﰨ") + this.f11512n + Application.s("ﰩ") + this.f11513o + Application.s("ﰪ") + this.f11514p + Application.s("ﰫ") + this.f11515q + Application.s("ﰬ") + this.f11516r + Application.s("ﰭ") + this.f11517s + Application.s("ﰮ") + this.f11518t + Application.s("ﰯ") + this.f11519u + Application.s("ﰰ") + this.f11520v + Application.s("ﰱ") + this.f11521w + Application.s("ﰲ") + super.toString();
    }

    public final boolean u() {
        return isIdentifiersValid() && !ko.a((Collection) this.f11515q) && this.f11519u;
    }

    public final boolean v() {
        return ((Y4) this.f11510l).B();
    }
}
