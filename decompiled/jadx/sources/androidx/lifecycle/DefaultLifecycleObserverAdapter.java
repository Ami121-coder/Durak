package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements j {

    /* renamed from: b, reason: collision with root package name */
    private final d f5528b;

    /* renamed from: c, reason: collision with root package name */
    private final j f5529c;

    /* loaded from: classes.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(d dVar, j jVar) {
        kotlin.jvm.internal.p.i(dVar, "defaultLifecycleObserver");
        this.f5528b = dVar;
        this.f5529c = jVar;
    }

    @Override // androidx.lifecycle.j
    public void onStateChanged(n nVar, Lifecycle.Event event) {
        kotlin.jvm.internal.p.i(nVar, "source");
        kotlin.jvm.internal.p.i(event, "event");
        switch (a.a[event.ordinal()]) {
            case 1:
                this.f5528b.a(nVar);
                break;
            case 2:
                this.f5528b.g(nVar);
                break;
            case 3:
                this.f5528b.c(nVar);
                break;
            case 4:
                this.f5528b.d(nVar);
                break;
            case 5:
                this.f5528b.e(nVar);
                break;
            case 6:
                this.f5528b.f(nVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        j jVar = this.f5529c;
        if (jVar != null) {
            jVar.onStateChanged(nVar, event);
        }
    }
}
