package androidx.work;

import android.net.Network;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class WorkerParameters {
    private UUID a;

    /* renamed from: b, reason: collision with root package name */
    private d f8492b;

    /* renamed from: c, reason: collision with root package name */
    private Set f8493c;

    /* renamed from: d, reason: collision with root package name */
    private a f8494d;

    /* renamed from: e, reason: collision with root package name */
    private int f8495e;

    /* renamed from: f, reason: collision with root package name */
    private Executor f8496f;

    /* renamed from: g, reason: collision with root package name */
    private b4.a f8497g;

    /* renamed from: h, reason: collision with root package name */
    private t f8498h;

    /* renamed from: i, reason: collision with root package name */
    private n f8499i;

    /* renamed from: j, reason: collision with root package name */
    private f f8500j;

    /* loaded from: classes.dex */
    public static class a {
        public List a = Collections.emptyList();

        /* renamed from: b, reason: collision with root package name */
        public List f8501b = Collections.emptyList();

        /* renamed from: c, reason: collision with root package name */
        public Network f8502c;
    }

    public WorkerParameters(UUID uuid, d dVar, Collection collection, a aVar, int i4, Executor executor, b4.a aVar2, t tVar, n nVar, f fVar) {
        this.a = uuid;
        this.f8492b = dVar;
        this.f8493c = new HashSet(collection);
        this.f8494d = aVar;
        this.f8495e = i4;
        this.f8496f = executor;
        this.f8497g = aVar2;
        this.f8498h = tVar;
        this.f8499i = nVar;
        this.f8500j = fVar;
    }

    public Executor a() {
        return this.f8496f;
    }

    public f b() {
        return this.f8500j;
    }

    public UUID c() {
        return this.a;
    }

    public d d() {
        return this.f8492b;
    }

    public Network e() {
        return this.f8494d.f8502c;
    }

    public n f() {
        return this.f8499i;
    }

    public int g() {
        return this.f8495e;
    }

    public Set h() {
        return this.f8493c;
    }

    public b4.a i() {
        return this.f8497g;
    }

    public List j() {
        return this.f8494d.a;
    }

    public List k() {
        return this.f8494d.f8501b;
    }

    public t l() {
        return this.f8498h;
    }
}
