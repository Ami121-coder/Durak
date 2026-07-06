package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class y {
    private final k a;

    /* renamed from: b, reason: collision with root package name */
    private final ClassLoader f5500b;

    /* renamed from: d, reason: collision with root package name */
    int f5502d;

    /* renamed from: e, reason: collision with root package name */
    int f5503e;

    /* renamed from: f, reason: collision with root package name */
    int f5504f;

    /* renamed from: g, reason: collision with root package name */
    int f5505g;

    /* renamed from: h, reason: collision with root package name */
    int f5506h;

    /* renamed from: i, reason: collision with root package name */
    boolean f5507i;

    /* renamed from: k, reason: collision with root package name */
    String f5509k;

    /* renamed from: l, reason: collision with root package name */
    int f5510l;

    /* renamed from: m, reason: collision with root package name */
    CharSequence f5511m;

    /* renamed from: n, reason: collision with root package name */
    int f5512n;

    /* renamed from: o, reason: collision with root package name */
    CharSequence f5513o;

    /* renamed from: p, reason: collision with root package name */
    ArrayList f5514p;

    /* renamed from: q, reason: collision with root package name */
    ArrayList f5515q;

    /* renamed from: s, reason: collision with root package name */
    ArrayList f5517s;

    /* renamed from: c, reason: collision with root package name */
    ArrayList f5501c = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    boolean f5508j = true;

    /* renamed from: r, reason: collision with root package name */
    boolean f5516r = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a {
        int a;

        /* renamed from: b, reason: collision with root package name */
        Fragment f5518b;

        /* renamed from: c, reason: collision with root package name */
        boolean f5519c;

        /* renamed from: d, reason: collision with root package name */
        int f5520d;

        /* renamed from: e, reason: collision with root package name */
        int f5521e;

        /* renamed from: f, reason: collision with root package name */
        int f5522f;

        /* renamed from: g, reason: collision with root package name */
        int f5523g;

        /* renamed from: h, reason: collision with root package name */
        Lifecycle.State f5524h;

        /* renamed from: i, reason: collision with root package name */
        Lifecycle.State f5525i;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i4, Fragment fragment) {
            this.a = i4;
            this.f5518b = fragment;
            this.f5519c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f5524h = state;
            this.f5525i = state;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i4, Fragment fragment, boolean z4) {
            this.a = i4;
            this.f5518b = fragment;
            this.f5519c = z4;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f5524h = state;
            this.f5525i = state;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(k kVar, ClassLoader classLoader) {
        this.a = kVar;
        this.f5500b = classLoader;
    }

    public y b(int i4, Fragment fragment, String str) {
        k(i4, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y c(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return b(viewGroup.getId(), fragment, str);
    }

    public y d(Fragment fragment, String str) {
        k(0, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(a aVar) {
        this.f5501c.add(aVar);
        aVar.f5520d = this.f5502d;
        aVar.f5521e = this.f5503e;
        aVar.f5522f = this.f5504f;
        aVar.f5523g = this.f5505g;
    }

    public abstract int f();

    public abstract int g();

    public abstract void h();

    public abstract void i();

    public y j() {
        if (this.f5507i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f5508j = false;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(int i4, Fragment fragment, String str, int i5) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            FragmentStrictMode.f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i4 != 0) {
            if (i4 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i6 = fragment.mFragmentId;
            if (i6 != 0 && i6 != i4) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i4);
            }
            fragment.mFragmentId = i4;
            fragment.mContainerId = i4;
        }
        e(new a(i5, fragment));
    }

    public y l(Fragment fragment) {
        e(new a(3, fragment));
        return this;
    }

    public y m(boolean z4) {
        this.f5516r = z4;
        return this;
    }
}
