package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.x0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class r {
    private static Transition a = new AutoTransition();

    /* renamed from: b, reason: collision with root package name */
    private static ThreadLocal f8238b = new ThreadLocal();

    /* renamed from: c, reason: collision with root package name */
    static ArrayList f8239c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: b, reason: collision with root package name */
        Transition f8240b;

        /* renamed from: c, reason: collision with root package name */
        ViewGroup f8241c;

        /* renamed from: androidx.transition.r$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0075a extends q {
            final /* synthetic */ androidx.collection.a a;

            C0075a(androidx.collection.a aVar) {
                this.a = aVar;
            }

            @Override // androidx.transition.Transition.f
            public void onTransitionEnd(Transition transition) {
                ((ArrayList) this.a.get(a.this.f8241c)).remove(transition);
                transition.removeListener(this);
            }
        }

        a(Transition transition, ViewGroup viewGroup) {
            this.f8240b = transition;
            this.f8241c = viewGroup;
        }

        private void a() {
            this.f8241c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f8241c.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!r.f8239c.remove(this.f8241c)) {
                return true;
            }
            androidx.collection.a d3 = r.d();
            ArrayList arrayList = (ArrayList) d3.get(this.f8241c);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                d3.put(this.f8241c, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f8240b);
            this.f8240b.addListener(new C0075a(d3));
            this.f8240b.captureValues(this.f8241c, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).resume(this.f8241c);
                }
            }
            this.f8240b.playTransition(this.f8241c);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            r.f8239c.remove(this.f8241c);
            ArrayList arrayList = (ArrayList) r.d().get(this.f8241c);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).resume(this.f8241c);
                }
            }
            this.f8240b.clearValues(true);
        }
    }

    public static void a(ViewGroup viewGroup, Transition transition) {
        if (f8239c.contains(viewGroup) || !x0.O(viewGroup)) {
            return;
        }
        f8239c.add(viewGroup);
        if (transition == null) {
            transition = a;
        }
        Transition mo11clone = transition.mo11clone();
        g(viewGroup, mo11clone);
        o.f(viewGroup, null);
        f(viewGroup, mo11clone);
    }

    private static void b(o oVar, Transition transition) {
        ViewGroup d3 = oVar.d();
        if (f8239c.contains(d3)) {
            return;
        }
        o c2 = o.c(d3);
        if (transition == null) {
            if (c2 != null) {
                c2.b();
            }
            oVar.a();
            return;
        }
        f8239c.add(d3);
        Transition mo11clone = transition.mo11clone();
        if (c2 != null && c2.e()) {
            mo11clone.setCanRemoveViews(true);
        }
        g(d3, mo11clone);
        oVar.a();
        f(d3, mo11clone);
    }

    public static void c(ViewGroup viewGroup) {
        f8239c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) d().get(viewGroup);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((Transition) arrayList2.get(size)).forceToEnd(viewGroup);
        }
    }

    static androidx.collection.a d() {
        androidx.collection.a aVar;
        WeakReference weakReference = (WeakReference) f8238b.get();
        if (weakReference != null && (aVar = (androidx.collection.a) weakReference.get()) != null) {
            return aVar;
        }
        androidx.collection.a aVar2 = new androidx.collection.a();
        f8238b.set(new WeakReference(aVar2));
        return aVar2;
    }

    public static void e(o oVar, Transition transition) {
        b(oVar, transition);
    }

    private static void f(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null) {
            return;
        }
        a aVar = new a(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void g(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = (ArrayList) d().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Transition) it.next()).pause(viewGroup);
            }
        }
        if (transition != null) {
            transition.captureValues(viewGroup, true);
        }
        o c2 = o.c(viewGroup);
        if (c2 != null) {
            c2.b();
        }
    }
}
