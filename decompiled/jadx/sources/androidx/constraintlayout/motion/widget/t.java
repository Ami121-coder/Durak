package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class t {
    private final MotionLayout a;

    /* renamed from: c, reason: collision with root package name */
    private HashSet f3932c;

    /* renamed from: e, reason: collision with root package name */
    ArrayList f3934e;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList f3931b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private String f3933d = "ViewTransitionController";

    /* renamed from: f, reason: collision with root package name */
    ArrayList f3935f = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements f.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ s f3936b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3937c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f3938d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f3939e;

        a(s sVar, int i4, boolean z4, int i5) {
            this.f3936b = sVar;
            this.f3937c = i4;
            this.f3938d = z4;
            this.f3939e = i5;
        }
    }

    public t(MotionLayout motionLayout) {
        this.a = motionLayout;
    }

    private void f(s sVar, boolean z4) {
        ConstraintLayout.getSharedValues().a(sVar.h(), new a(sVar, sVar.h(), z4, sVar.g()));
    }

    private void j(s sVar, View... viewArr) {
        int currentState = this.a.getCurrentState();
        if (sVar.f3898e == 2) {
            sVar.c(this, this.a, currentState, null, viewArr);
            return;
        }
        if (currentState != -1) {
            androidx.constraintlayout.widget.b o02 = this.a.o0(currentState);
            if (o02 == null) {
                return;
            }
            sVar.c(this, this.a, currentState, o02, viewArr);
            return;
        }
        Log.w(this.f3933d, "No support for ViewTransition within transition yet. Currently: " + this.a.toString());
    }

    public void a(s sVar) {
        this.f3931b.add(sVar);
        this.f3932c = null;
        if (sVar.i() == 4) {
            f(sVar, true);
        } else if (sVar.i() == 5) {
            f(sVar, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(s.b bVar) {
        if (this.f3934e == null) {
            this.f3934e = new ArrayList();
        }
        this.f3934e.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        ArrayList arrayList = this.f3934e;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((s.b) it.next()).a();
        }
        this.f3934e.removeAll(this.f3935f);
        this.f3935f.clear();
        if (this.f3934e.isEmpty()) {
            this.f3934e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(int i4, m mVar) {
        Iterator it = this.f3931b.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            if (sVar.e() == i4) {
                sVar.f3899f.a(mVar);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        this.a.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(s.b bVar) {
        this.f3935f.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(MotionEvent motionEvent) {
        s sVar;
        int currentState = this.a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.f3932c == null) {
            this.f3932c = new HashSet();
            Iterator it = this.f3931b.iterator();
            while (it.hasNext()) {
                s sVar2 = (s) it.next();
                int childCount = this.a.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (sVar2.k(childAt)) {
                        childAt.getId();
                        this.f3932c.add(childAt);
                    }
                }
            }
        }
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f3934e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = this.f3934e.iterator();
            while (it2.hasNext()) {
                ((s.b) it2.next()).d(action, x4, y4);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.b o02 = this.a.o0(currentState);
            Iterator it3 = this.f3931b.iterator();
            while (it3.hasNext()) {
                s sVar3 = (s) it3.next();
                if (sVar3.m(action)) {
                    Iterator it4 = this.f3932c.iterator();
                    while (it4.hasNext()) {
                        View view = (View) it4.next();
                        if (sVar3.k(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x4, (int) y4)) {
                                sVar = sVar3;
                                sVar3.c(this, this.a, currentState, o02, view);
                            } else {
                                sVar = sVar3;
                            }
                            sVar3 = sVar;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(int i4, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f3931b.iterator();
        s sVar = null;
        while (it.hasNext()) {
            s sVar2 = (s) it.next();
            if (sVar2.e() == i4) {
                for (View view : viewArr) {
                    if (sVar2.d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    j(sVar2, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
                sVar = sVar2;
            }
        }
        if (sVar == null) {
            Log.e(this.f3933d, " Could not find ViewTransition");
        }
    }
}
