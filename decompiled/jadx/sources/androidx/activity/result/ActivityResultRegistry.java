package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResultRegistry;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.x;
import kotlin.random.Random;
import kotlin.sequences.l;

/* loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* renamed from: h, reason: collision with root package name */
    private static final b f2022h = new b(null);
    private final Map a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f2023b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Map f2024c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    private final List f2025d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final transient Map f2026e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    private final Map f2027f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f2028g = new Bundle();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        private final e.a a;

        /* renamed from: b, reason: collision with root package name */
        private final f.a f2029b;

        public a(e.a aVar, f.a aVar2) {
            p.i(aVar, "callback");
            p.i(aVar2, "contract");
            this.a = aVar;
            this.f2029b = aVar2;
        }

        public final e.a a() {
            return this.a;
        }

        public final f.a b() {
            return this.f2029b;
        }
    }

    /* loaded from: classes.dex */
    private static final class b {
        private b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {
        private final Lifecycle a;

        /* renamed from: b, reason: collision with root package name */
        private final List f2030b;

        public c(Lifecycle lifecycle) {
            p.i(lifecycle, "lifecycle");
            this.a = lifecycle;
            this.f2030b = new ArrayList();
        }

        public final void a(j jVar) {
            p.i(jVar, "observer");
            this.a.addObserver(jVar);
            this.f2030b.add(jVar);
        }

        public final void b() {
            Iterator it = this.f2030b.iterator();
            while (it.hasNext()) {
                this.a.removeObserver((j) it.next());
            }
            this.f2030b.clear();
        }
    }

    /* loaded from: classes.dex */
    public static final class d extends e.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2031b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ f.a f2032c;

        d(String str, f.a aVar) {
            this.f2031b = str;
            this.f2032c = aVar;
        }

        @Override // e.b
        public void b(Object obj, androidx.core.app.c cVar) {
            Object obj2 = ActivityResultRegistry.this.f2023b.get(this.f2031b);
            f.a aVar = this.f2032c;
            if (obj2 != null) {
                int intValue = ((Number) obj2).intValue();
                ActivityResultRegistry.this.f2025d.add(this.f2031b);
                try {
                    ActivityResultRegistry.this.i(intValue, this.f2032c, obj, cVar);
                    return;
                } catch (Exception e4) {
                    ActivityResultRegistry.this.f2025d.remove(this.f2031b);
                    throw e4;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // e.b
        public void c() {
            ActivityResultRegistry.this.p(this.f2031b);
        }
    }

    /* loaded from: classes.dex */
    public static final class e extends e.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2033b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ f.a f2034c;

        e(String str, f.a aVar) {
            this.f2033b = str;
            this.f2034c = aVar;
        }

        @Override // e.b
        public void b(Object obj, androidx.core.app.c cVar) {
            Object obj2 = ActivityResultRegistry.this.f2023b.get(this.f2033b);
            f.a aVar = this.f2034c;
            if (obj2 != null) {
                int intValue = ((Number) obj2).intValue();
                ActivityResultRegistry.this.f2025d.add(this.f2033b);
                try {
                    ActivityResultRegistry.this.i(intValue, this.f2034c, obj, cVar);
                    return;
                } catch (Exception e4) {
                    ActivityResultRegistry.this.f2025d.remove(this.f2033b);
                    throw e4;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // e.b
        public void c() {
            ActivityResultRegistry.this.p(this.f2033b);
        }
    }

    private final void d(int i4, String str) {
        this.a.put(Integer.valueOf(i4), str);
        this.f2023b.put(str, Integer.valueOf(i4));
    }

    private final void g(String str, int i4, Intent intent, a aVar) {
        if ((aVar != null ? aVar.a() : null) == null || !this.f2025d.contains(str)) {
            this.f2027f.remove(str);
            this.f2028g.putParcelable(str, new ActivityResult(i4, intent));
        } else {
            aVar.a().onActivityResult(aVar.b().c(i4, intent));
            this.f2025d.remove(str);
        }
    }

    private final int h() {
        for (Number number : l.o(new l7.a() { // from class: androidx.activity.result.ActivityResultRegistry$generateRandomNumber$1
            /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m4invoke() {
                return Integer.valueOf(Random.b.d(2147418112) + MeshBuilder.MAX_VERTICES);
            }
        })) {
            if (!this.a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(ActivityResultRegistry activityResultRegistry, String str, e.a aVar, f.a aVar2, n nVar, Lifecycle.Event event) {
        p.i(activityResultRegistry, "this$0");
        p.i(str, "$key");
        p.i(aVar, "$callback");
        p.i(aVar2, "$contract");
        p.i(nVar, "<anonymous parameter 0>");
        p.i(event, "event");
        if (Lifecycle.Event.ON_START != event) {
            if (Lifecycle.Event.ON_STOP == event) {
                activityResultRegistry.f2026e.remove(str);
                return;
            } else {
                if (Lifecycle.Event.ON_DESTROY == event) {
                    activityResultRegistry.p(str);
                    return;
                }
                return;
            }
        }
        activityResultRegistry.f2026e.put(str, new a(aVar, aVar2));
        if (activityResultRegistry.f2027f.containsKey(str)) {
            Object obj = activityResultRegistry.f2027f.get(str);
            activityResultRegistry.f2027f.remove(str);
            aVar.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) androidx.core.os.c.a(activityResultRegistry.f2028g, str, ActivityResult.class);
        if (activityResult != null) {
            activityResultRegistry.f2028g.remove(str);
            aVar.onActivityResult(aVar2.c(activityResult.d(), activityResult.c()));
        }
    }

    private final void o(String str) {
        if (((Integer) this.f2023b.get(str)) != null) {
            return;
        }
        d(h(), str);
    }

    public final boolean e(int i4, int i5, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i4));
        if (str == null) {
            return false;
        }
        g(str, i5, intent, (a) this.f2026e.get(str));
        return true;
    }

    public final boolean f(int i4, Object obj) {
        String str = (String) this.a.get(Integer.valueOf(i4));
        if (str == null) {
            return false;
        }
        a aVar = (a) this.f2026e.get(str);
        if ((aVar != null ? aVar.a() : null) == null) {
            this.f2028g.remove(str);
            this.f2027f.put(str, obj);
            return true;
        }
        e.a a3 = aVar.a();
        p.g(a3, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.f2025d.remove(str)) {
            return true;
        }
        a3.onActivityResult(obj);
        return true;
    }

    public abstract void i(int i4, f.a aVar, Object obj, androidx.core.app.c cVar);

    public final void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f2025d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f2028g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            String str = stringArrayList.get(i4);
            if (this.f2023b.containsKey(str)) {
                Integer num = (Integer) this.f2023b.remove(str);
                if (!this.f2028g.containsKey(str)) {
                    x.c(this.a).remove(num);
                }
            }
            Integer num2 = integerArrayList.get(i4);
            p.h(num2, "rcs[i]");
            int intValue = num2.intValue();
            String str2 = stringArrayList.get(i4);
            p.h(str2, "keys[i]");
            d(intValue, str2);
        }
    }

    public final void k(Bundle bundle) {
        p.i(bundle, "outState");
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f2023b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f2023b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f2025d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f2028g));
    }

    public final e.b l(final String str, n nVar, final f.a aVar, final e.a aVar2) {
        p.i(str, "key");
        p.i(nVar, "lifecycleOwner");
        p.i(aVar, "contract");
        p.i(aVar2, "callback");
        Lifecycle lifecycle = nVar.getLifecycle();
        if (lifecycle.getCurrentState().b(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + nVar + " is attempting to register while current state is " + lifecycle.getCurrentState() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        o(str);
        c cVar = (c) this.f2024c.get(str);
        if (cVar == null) {
            cVar = new c(lifecycle);
        }
        cVar.a(new j() { // from class: e.c
            @Override // androidx.lifecycle.j
            public final void onStateChanged(n nVar2, Lifecycle.Event event) {
                ActivityResultRegistry.n(ActivityResultRegistry.this, str, aVar2, aVar, nVar2, event);
            }
        });
        this.f2024c.put(str, cVar);
        return new d(str, aVar);
    }

    public final e.b m(String str, f.a aVar, e.a aVar2) {
        p.i(str, "key");
        p.i(aVar, "contract");
        p.i(aVar2, "callback");
        o(str);
        this.f2026e.put(str, new a(aVar2, aVar));
        if (this.f2027f.containsKey(str)) {
            Object obj = this.f2027f.get(str);
            this.f2027f.remove(str);
            aVar2.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) androidx.core.os.c.a(this.f2028g, str, ActivityResult.class);
        if (activityResult != null) {
            this.f2028g.remove(str);
            aVar2.onActivityResult(aVar.c(activityResult.d(), activityResult.c()));
        }
        return new e(str, aVar);
    }

    public final void p(String str) {
        Integer num;
        p.i(str, "key");
        if (!this.f2025d.contains(str) && (num = (Integer) this.f2023b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.f2026e.remove(str);
        if (this.f2027f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f2027f.get(str));
            this.f2027f.remove(str);
        }
        if (this.f2028g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((ActivityResult) androidx.core.os.c.a(this.f2028g, str, ActivityResult.class)));
            this.f2028g.remove(str);
        }
        c cVar = (c) this.f2024c.get(str);
        if (cVar != null) {
            cVar.b();
            this.f2024c.remove(str);
        }
    }
}
