package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class g extends t {

    /* renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f7844s;

    /* renamed from: h, reason: collision with root package name */
    private ArrayList f7845h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f7846i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f7847j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private ArrayList f7848k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    ArrayList f7849l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    ArrayList f7850m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    ArrayList f7851n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    ArrayList f7852o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    ArrayList f7853p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    ArrayList f7854q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    ArrayList f7855r = new ArrayList();

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f7856b;

        a(ArrayList arrayList) {
            this.f7856b = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f7856b.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                g.this.S(jVar.a, jVar.f7884b, jVar.f7885c, jVar.f7886d, jVar.f7887e);
            }
            this.f7856b.clear();
            g.this.f7850m.remove(this.f7856b);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f7858b;

        b(ArrayList arrayList) {
            this.f7858b = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f7858b.iterator();
            while (it.hasNext()) {
                g.this.R((i) it.next());
            }
            this.f7858b.clear();
            g.this.f7851n.remove(this.f7858b);
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f7860b;

        c(ArrayList arrayList) {
            this.f7860b = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f7860b.iterator();
            while (it.hasNext()) {
                g.this.Q((RecyclerView.b0) it.next());
            }
            this.f7860b.clear();
            g.this.f7849l.remove(this.f7860b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {
        final /* synthetic */ RecyclerView.b0 a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f7862b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f7863c;

        d(RecyclerView.b0 b0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.a = b0Var;
            this.f7862b = viewPropertyAnimator;
            this.f7863c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7862b.setListener(null);
            this.f7863c.setAlpha(1.0f);
            g.this.G(this.a);
            g.this.f7854q.remove(this.a);
            g.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.H(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e extends AnimatorListenerAdapter {
        final /* synthetic */ RecyclerView.b0 a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f7865b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f7866c;

        e(RecyclerView.b0 b0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.a = b0Var;
            this.f7865b = view;
            this.f7866c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7865b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7866c.setListener(null);
            g.this.A(this.a);
            g.this.f7852o.remove(this.a);
            g.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.B(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends AnimatorListenerAdapter {
        final /* synthetic */ RecyclerView.b0 a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7868b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f7869c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f7870d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f7871e;

        f(RecyclerView.b0 b0Var, int i4, View view, int i5, ViewPropertyAnimator viewPropertyAnimator) {
            this.a = b0Var;
            this.f7868b = i4;
            this.f7869c = view;
            this.f7870d = i5;
            this.f7871e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f7868b != 0) {
                this.f7869c.setTranslationX(0.0f);
            }
            if (this.f7870d != 0) {
                this.f7869c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7871e.setListener(null);
            g.this.E(this.a);
            g.this.f7853p.remove(this.a);
            g.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.F(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0067g extends AnimatorListenerAdapter {
        final /* synthetic */ i a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f7873b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f7874c;

        C0067g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.a = iVar;
            this.f7873b = viewPropertyAnimator;
            this.f7874c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7873b.setListener(null);
            this.f7874c.setAlpha(1.0f);
            this.f7874c.setTranslationX(0.0f);
            this.f7874c.setTranslationY(0.0f);
            g.this.C(this.a.a, true);
            g.this.f7855r.remove(this.a.a);
            g.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.D(this.a.a, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h extends AnimatorListenerAdapter {
        final /* synthetic */ i a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f7876b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f7877c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.a = iVar;
            this.f7876b = viewPropertyAnimator;
            this.f7877c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7876b.setListener(null);
            this.f7877c.setAlpha(1.0f);
            this.f7877c.setTranslationX(0.0f);
            this.f7877c.setTranslationY(0.0f);
            g.this.C(this.a.f7879b, false);
            g.this.f7855r.remove(this.a.f7879b);
            g.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.D(this.a.f7879b, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class i {
        public RecyclerView.b0 a;

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView.b0 f7879b;

        /* renamed from: c, reason: collision with root package name */
        public int f7880c;

        /* renamed from: d, reason: collision with root package name */
        public int f7881d;

        /* renamed from: e, reason: collision with root package name */
        public int f7882e;

        /* renamed from: f, reason: collision with root package name */
        public int f7883f;

        private i(RecyclerView.b0 b0Var, RecyclerView.b0 b0Var2) {
            this.a = b0Var;
            this.f7879b = b0Var2;
        }

        i(RecyclerView.b0 b0Var, RecyclerView.b0 b0Var2, int i4, int i5, int i6, int i7) {
            this(b0Var, b0Var2);
            this.f7880c = i4;
            this.f7881d = i5;
            this.f7882e = i6;
            this.f7883f = i7;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.a + ", newHolder=" + this.f7879b + ", fromX=" + this.f7880c + ", fromY=" + this.f7881d + ", toX=" + this.f7882e + ", toY=" + this.f7883f + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class j {
        public RecyclerView.b0 a;

        /* renamed from: b, reason: collision with root package name */
        public int f7884b;

        /* renamed from: c, reason: collision with root package name */
        public int f7885c;

        /* renamed from: d, reason: collision with root package name */
        public int f7886d;

        /* renamed from: e, reason: collision with root package name */
        public int f7887e;

        j(RecyclerView.b0 b0Var, int i4, int i5, int i6, int i7) {
            this.a = b0Var;
            this.f7884b = i4;
            this.f7885c = i5;
            this.f7886d = i6;
            this.f7887e = i7;
        }
    }

    private void T(RecyclerView.b0 b0Var) {
        View view = b0Var.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.f7854q.add(b0Var);
        animate.setDuration(o()).alpha(0.0f).setListener(new d(b0Var, animate, view)).start();
    }

    private void W(List list, RecyclerView.b0 b0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (Y(iVar, b0Var) && iVar.a == null && iVar.f7879b == null) {
                list.remove(iVar);
            }
        }
    }

    private void X(i iVar) {
        RecyclerView.b0 b0Var = iVar.a;
        if (b0Var != null) {
            Y(iVar, b0Var);
        }
        RecyclerView.b0 b0Var2 = iVar.f7879b;
        if (b0Var2 != null) {
            Y(iVar, b0Var2);
        }
    }

    private boolean Y(i iVar, RecyclerView.b0 b0Var) {
        boolean z4 = false;
        if (iVar.f7879b == b0Var) {
            iVar.f7879b = null;
        } else {
            if (iVar.a != b0Var) {
                return false;
            }
            iVar.a = null;
            z4 = true;
        }
        b0Var.itemView.setAlpha(1.0f);
        b0Var.itemView.setTranslationX(0.0f);
        b0Var.itemView.setTranslationY(0.0f);
        C(b0Var, z4);
        return true;
    }

    private void Z(RecyclerView.b0 b0Var) {
        if (f7844s == null) {
            f7844s = new ValueAnimator().getInterpolator();
        }
        b0Var.itemView.animate().setInterpolator(f7844s);
        j(b0Var);
    }

    void Q(RecyclerView.b0 b0Var) {
        View view = b0Var.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.f7852o.add(b0Var);
        animate.alpha(1.0f).setDuration(l()).setListener(new e(b0Var, view, animate)).start();
    }

    void R(i iVar) {
        RecyclerView.b0 b0Var = iVar.a;
        View view = b0Var == null ? null : b0Var.itemView;
        RecyclerView.b0 b0Var2 = iVar.f7879b;
        View view2 = b0Var2 != null ? b0Var2.itemView : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f7855r.add(iVar.a);
            duration.translationX(iVar.f7882e - iVar.f7880c);
            duration.translationY(iVar.f7883f - iVar.f7881d);
            duration.alpha(0.0f).setListener(new C0067g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            this.f7855r.add(iVar.f7879b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, animate, view2)).start();
        }
    }

    void S(RecyclerView.b0 b0Var, int i4, int i5, int i6, int i7) {
        View view = b0Var.itemView;
        int i8 = i6 - i4;
        int i9 = i7 - i5;
        if (i8 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i9 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.f7853p.add(b0Var);
        animate.setDuration(n()).setListener(new f(b0Var, i8, view, i9, animate)).start();
    }

    void U(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.b0) list.get(size)).itemView.animate().cancel();
        }
    }

    void V() {
        if (p()) {
            return;
        }
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean g(RecyclerView.b0 b0Var, List list) {
        return !list.isEmpty() || super.g(b0Var, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void j(RecyclerView.b0 b0Var) {
        View view = b0Var.itemView;
        view.animate().cancel();
        int size = this.f7847j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) this.f7847j.get(size)).a == b0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(b0Var);
                this.f7847j.remove(size);
            }
        }
        W(this.f7848k, b0Var);
        if (this.f7845h.remove(b0Var)) {
            view.setAlpha(1.0f);
            G(b0Var);
        }
        if (this.f7846i.remove(b0Var)) {
            view.setAlpha(1.0f);
            A(b0Var);
        }
        for (int size2 = this.f7851n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f7851n.get(size2);
            W(arrayList, b0Var);
            if (arrayList.isEmpty()) {
                this.f7851n.remove(size2);
            }
        }
        for (int size3 = this.f7850m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f7850m.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((j) arrayList2.get(size4)).a == b0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(b0Var);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f7850m.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f7849l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f7849l.get(size5);
            if (arrayList3.remove(b0Var)) {
                view.setAlpha(1.0f);
                A(b0Var);
                if (arrayList3.isEmpty()) {
                    this.f7849l.remove(size5);
                }
            }
        }
        this.f7854q.remove(b0Var);
        this.f7852o.remove(b0Var);
        this.f7855r.remove(b0Var);
        this.f7853p.remove(b0Var);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void k() {
        int size = this.f7847j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) this.f7847j.get(size);
            View view = jVar.a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.a);
            this.f7847j.remove(size);
        }
        for (int size2 = this.f7845h.size() - 1; size2 >= 0; size2--) {
            G((RecyclerView.b0) this.f7845h.get(size2));
            this.f7845h.remove(size2);
        }
        int size3 = this.f7846i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.b0 b0Var = (RecyclerView.b0) this.f7846i.get(size3);
            b0Var.itemView.setAlpha(1.0f);
            A(b0Var);
            this.f7846i.remove(size3);
        }
        for (int size4 = this.f7848k.size() - 1; size4 >= 0; size4--) {
            X((i) this.f7848k.get(size4));
        }
        this.f7848k.clear();
        if (p()) {
            for (int size5 = this.f7850m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f7850m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f7850m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f7849l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f7849l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.b0 b0Var2 = (RecyclerView.b0) arrayList2.get(size8);
                    b0Var2.itemView.setAlpha(1.0f);
                    A(b0Var2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f7849l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f7851n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f7851n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    X((i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f7851n.remove(arrayList3);
                    }
                }
            }
            U(this.f7854q);
            U(this.f7853p);
            U(this.f7852o);
            U(this.f7855r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean p() {
        return (this.f7846i.isEmpty() && this.f7848k.isEmpty() && this.f7847j.isEmpty() && this.f7845h.isEmpty() && this.f7853p.isEmpty() && this.f7854q.isEmpty() && this.f7852o.isEmpty() && this.f7855r.isEmpty() && this.f7850m.isEmpty() && this.f7849l.isEmpty() && this.f7851n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void u() {
        boolean isEmpty = this.f7845h.isEmpty();
        boolean isEmpty2 = this.f7847j.isEmpty();
        boolean isEmpty3 = this.f7848k.isEmpty();
        boolean isEmpty4 = this.f7846i.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        Iterator it = this.f7845h.iterator();
        while (it.hasNext()) {
            T((RecyclerView.b0) it.next());
        }
        this.f7845h.clear();
        if (!isEmpty2) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f7847j);
            this.f7850m.add(arrayList);
            this.f7847j.clear();
            a aVar = new a(arrayList);
            if (isEmpty) {
                aVar.run();
            } else {
                x0.b0(((j) arrayList.get(0)).a.itemView, aVar, o());
            }
        }
        if (!isEmpty3) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f7848k);
            this.f7851n.add(arrayList2);
            this.f7848k.clear();
            b bVar = new b(arrayList2);
            if (isEmpty) {
                bVar.run();
            } else {
                x0.b0(((i) arrayList2.get(0)).a.itemView, bVar, o());
            }
        }
        if (isEmpty4) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.f7846i);
        this.f7849l.add(arrayList3);
        this.f7846i.clear();
        c cVar = new c(arrayList3);
        if (isEmpty && isEmpty2 && isEmpty3) {
            cVar.run();
        } else {
            x0.b0(((RecyclerView.b0) arrayList3.get(0)).itemView, cVar, (!isEmpty ? o() : 0L) + Math.max(!isEmpty2 ? n() : 0L, isEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.t
    public boolean w(RecyclerView.b0 b0Var) {
        Z(b0Var);
        b0Var.itemView.setAlpha(0.0f);
        this.f7846i.add(b0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.t
    public boolean x(RecyclerView.b0 b0Var, RecyclerView.b0 b0Var2, int i4, int i5, int i6, int i7) {
        if (b0Var == b0Var2) {
            return y(b0Var, i4, i5, i6, i7);
        }
        float translationX = b0Var.itemView.getTranslationX();
        float translationY = b0Var.itemView.getTranslationY();
        float alpha = b0Var.itemView.getAlpha();
        Z(b0Var);
        int i8 = (int) ((i6 - i4) - translationX);
        int i9 = (int) ((i7 - i5) - translationY);
        b0Var.itemView.setTranslationX(translationX);
        b0Var.itemView.setTranslationY(translationY);
        b0Var.itemView.setAlpha(alpha);
        if (b0Var2 != null) {
            Z(b0Var2);
            b0Var2.itemView.setTranslationX(-i8);
            b0Var2.itemView.setTranslationY(-i9);
            b0Var2.itemView.setAlpha(0.0f);
        }
        this.f7848k.add(new i(b0Var, b0Var2, i4, i5, i6, i7));
        return true;
    }

    @Override // androidx.recyclerview.widget.t
    public boolean y(RecyclerView.b0 b0Var, int i4, int i5, int i6, int i7) {
        View view = b0Var.itemView;
        int translationX = i4 + ((int) view.getTranslationX());
        int translationY = i5 + ((int) b0Var.itemView.getTranslationY());
        Z(b0Var);
        int i8 = i6 - translationX;
        int i9 = i7 - translationY;
        if (i8 == 0 && i9 == 0) {
            E(b0Var);
            return false;
        }
        if (i8 != 0) {
            view.setTranslationX(-i8);
        }
        if (i9 != 0) {
            view.setTranslationY(-i9);
        }
        this.f7847j.add(new j(b0Var, translationX, translationY, i6, i7));
        return true;
    }

    @Override // androidx.recyclerview.widget.t
    public boolean z(RecyclerView.b0 b0Var) {
        Z(b0Var);
        this.f7845h.add(b0Var);
        return true;
    }
}
