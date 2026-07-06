package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.a;
import java.util.Map;

/* loaded from: classes.dex */
public final class SavedStateHandlesProvider implements a.c {
    private final androidx.savedstate.a a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5575b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f5576c;

    /* renamed from: d, reason: collision with root package name */
    private final z6.f f5577d;

    public SavedStateHandlesProvider(androidx.savedstate.a aVar, final k0 k0Var) {
        kotlin.jvm.internal.p.i(aVar, "savedStateRegistry");
        kotlin.jvm.internal.p.i(k0Var, "viewModelStoreOwner");
        this.a = aVar;
        this.f5577d = kotlin.d.b(new l7.a() { // from class: androidx.lifecycle.SavedStateHandlesProvider$viewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final b0 invoke() {
                return SavedStateHandleSupport.e(k0.this);
            }
        });
    }

    private final b0 c() {
        return (b0) this.f5577d.getValue();
    }

    @Override // androidx.savedstate.a.c
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f5576c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : c().f().entrySet()) {
            String str = (String) entry.getKey();
            Bundle a = ((a0) entry.getValue()).c().a();
            if (!kotlin.jvm.internal.p.e(a, Bundle.EMPTY)) {
                bundle.putBundle(str, a);
            }
        }
        this.f5575b = false;
        return bundle;
    }

    public final Bundle b(String str) {
        kotlin.jvm.internal.p.i(str, "key");
        d();
        Bundle bundle = this.f5576c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f5576c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f5576c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.f5576c = null;
        }
        return bundle2;
    }

    public final void d() {
        if (this.f5575b) {
            return;
        }
        Bundle b2 = this.a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f5576c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (b2 != null) {
            bundle.putAll(b2);
        }
        this.f5576c = bundle;
        this.f5575b = true;
        c();
    }
}
