package androidx.transition;

import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class TransitionSet extends Transition {

    /* renamed from: b, reason: collision with root package name */
    private ArrayList f8165b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8166c;

    /* renamed from: d, reason: collision with root package name */
    int f8167d;

    /* renamed from: e, reason: collision with root package name */
    boolean f8168e;

    /* renamed from: f, reason: collision with root package name */
    private int f8169f;

    /* loaded from: classes.dex */
    class a extends q {
        final /* synthetic */ Transition a;

        a(Transition transition) {
            this.a = transition;
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionEnd(Transition transition) {
            this.a.runAnimators();
            transition.removeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends q {
        TransitionSet a;

        b(TransitionSet transitionSet) {
            this.a = transitionSet;
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionEnd(Transition transition) {
            TransitionSet transitionSet = this.a;
            int i4 = transitionSet.f8167d - 1;
            transitionSet.f8167d = i4;
            if (i4 == 0) {
                transitionSet.f8168e = false;
                transitionSet.end();
            }
            transition.removeListener(this);
        }

        @Override // androidx.transition.q, androidx.transition.Transition.f
        public void onTransitionStart(Transition transition) {
            TransitionSet transitionSet = this.a;
            if (transitionSet.f8168e) {
                return;
            }
            transitionSet.start();
            this.a.f8168e = true;
        }
    }

    public TransitionSet() {
        this.f8165b = new ArrayList();
        this.f8166c = true;
        this.f8168e = false;
        this.f8169f = 0;
    }

    @SuppressLint({"RestrictedApi"})
    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8165b = new ArrayList();
        this.f8166c = true;
        this.f8168e = false;
        this.f8169f = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.f8235i);
        A(androidx.core.content.res.k.g(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }

    private void C() {
        b bVar = new b(this);
        Iterator it = this.f8165b.iterator();
        while (it.hasNext()) {
            ((Transition) it.next()).addListener(bVar);
        }
        this.f8167d = this.f8165b.size();
    }

    private void t(Transition transition) {
        this.f8165b.add(transition);
        transition.mParent = this;
    }

    public TransitionSet A(int i4) {
        if (i4 == 0) {
            this.f8166c = true;
        } else {
            if (i4 != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i4);
            }
            this.f8166c = false;
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public TransitionSet setStartDelay(long j2) {
        return (TransitionSet) super.setStartDelay(j2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    public void cancel() {
        super.cancel();
        int size = this.f8165b.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((Transition) this.f8165b.get(i4)).cancel();
        }
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(t tVar) {
        if (isValidTarget(tVar.f8247b)) {
            Iterator it = this.f8165b.iterator();
            while (it.hasNext()) {
                Transition transition = (Transition) it.next();
                if (transition.isValidTarget(tVar.f8247b)) {
                    transition.captureEndValues(tVar);
                    tVar.f8248c.add(transition);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    public void capturePropagationValues(t tVar) {
        super.capturePropagationValues(tVar);
        int size = this.f8165b.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((Transition) this.f8165b.get(i4)).capturePropagationValues(tVar);
        }
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(t tVar) {
        if (isValidTarget(tVar.f8247b)) {
            Iterator it = this.f8165b.iterator();
            while (it.hasNext()) {
                Transition transition = (Transition) it.next();
                if (transition.isValidTarget(tVar.f8247b)) {
                    transition.captureStartValues(tVar);
                    tVar.f8248c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: clone */
    public Transition mo11clone() {
        TransitionSet transitionSet = (TransitionSet) super.mo11clone();
        transitionSet.f8165b = new ArrayList();
        int size = this.f8165b.size();
        for (int i4 = 0; i4 < size; i4++) {
            transitionSet.t(((Transition) this.f8165b.get(i4)).mo11clone());
        }
        return transitionSet;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    public void createAnimators(ViewGroup viewGroup, u uVar, u uVar2, ArrayList arrayList, ArrayList arrayList2) {
        long startDelay = getStartDelay();
        int size = this.f8165b.size();
        for (int i4 = 0; i4 < size; i4++) {
            Transition transition = (Transition) this.f8165b.get(i4);
            if (startDelay > 0 && (this.f8166c || i4 == 0)) {
                long startDelay2 = transition.getStartDelay();
                if (startDelay2 > 0) {
                    transition.setStartDelay(startDelay2 + startDelay);
                } else {
                    transition.setStartDelay(startDelay);
                }
            }
            transition.createAnimators(viewGroup, uVar, uVar2, arrayList, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    public void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.f8165b.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((Transition) this.f8165b.get(i4)).forceToEnd(viewGroup);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public TransitionSet addListener(Transition.f fVar) {
        return (TransitionSet) super.addListener(fVar);
    }

    @Override // androidx.transition.Transition
    public void pause(View view) {
        super.pause(view);
        int size = this.f8165b.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((Transition) this.f8165b.get(i4)).pause(view);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public TransitionSet addTarget(int i4) {
        for (int i5 = 0; i5 < this.f8165b.size(); i5++) {
            ((Transition) this.f8165b.get(i5)).addTarget(i4);
        }
        return (TransitionSet) super.addTarget(i4);
    }

    @Override // androidx.transition.Transition
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public TransitionSet addTarget(View view) {
        for (int i4 = 0; i4 < this.f8165b.size(); i4++) {
            ((Transition) this.f8165b.get(i4)).addTarget(view);
        }
        return (TransitionSet) super.addTarget(view);
    }

    @Override // androidx.transition.Transition
    public void resume(View view) {
        super.resume(view);
        int size = this.f8165b.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((Transition) this.f8165b.get(i4)).resume(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    public void runAnimators() {
        if (this.f8165b.isEmpty()) {
            start();
            end();
            return;
        }
        C();
        if (this.f8166c) {
            Iterator it = this.f8165b.iterator();
            while (it.hasNext()) {
                ((Transition) it.next()).runAnimators();
            }
            return;
        }
        for (int i4 = 1; i4 < this.f8165b.size(); i4++) {
            ((Transition) this.f8165b.get(i4 - 1)).addListener(new a((Transition) this.f8165b.get(i4)));
        }
        Transition transition = (Transition) this.f8165b.get(0);
        if (transition != null) {
            transition.runAnimators();
        }
    }

    public TransitionSet s(Transition transition) {
        t(transition);
        long j2 = this.mDuration;
        if (j2 >= 0) {
            transition.setDuration(j2);
        }
        if ((this.f8169f & 1) != 0) {
            transition.setInterpolator(getInterpolator());
        }
        if ((this.f8169f & 2) != 0) {
            transition.setPropagation(getPropagation());
        }
        if ((this.f8169f & 4) != 0) {
            transition.setPathMotion(getPathMotion());
        }
        if ((this.f8169f & 8) != 0) {
            transition.setEpicenterCallback(getEpicenterCallback());
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    public void setCanRemoveViews(boolean z4) {
        super.setCanRemoveViews(z4);
        int size = this.f8165b.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((Transition) this.f8165b.get(i4)).setCanRemoveViews(z4);
        }
    }

    @Override // androidx.transition.Transition
    public void setEpicenterCallback(Transition.e eVar) {
        super.setEpicenterCallback(eVar);
        this.f8169f |= 8;
        int size = this.f8165b.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((Transition) this.f8165b.get(i4)).setEpicenterCallback(eVar);
        }
    }

    @Override // androidx.transition.Transition
    public void setPathMotion(PathMotion pathMotion) {
        super.setPathMotion(pathMotion);
        this.f8169f |= 4;
        if (this.f8165b != null) {
            for (int i4 = 0; i4 < this.f8165b.size(); i4++) {
                ((Transition) this.f8165b.get(i4)).setPathMotion(pathMotion);
            }
        }
    }

    @Override // androidx.transition.Transition
    public void setPropagation(n3.g gVar) {
        super.setPropagation(gVar);
        this.f8169f |= 2;
        int size = this.f8165b.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((Transition) this.f8165b.get(i4)).setPropagation(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    public String toString(String str) {
        String transition = super.toString(str);
        for (int i4 = 0; i4 < this.f8165b.size(); i4++) {
            StringBuilder sb = new StringBuilder();
            sb.append(transition);
            sb.append("\n");
            sb.append(((Transition) this.f8165b.get(i4)).toString(str + "  "));
            transition = sb.toString();
        }
        return transition;
    }

    public Transition u(int i4) {
        if (i4 < 0 || i4 >= this.f8165b.size()) {
            return null;
        }
        return (Transition) this.f8165b.get(i4);
    }

    public int v() {
        return this.f8165b.size();
    }

    @Override // androidx.transition.Transition
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public TransitionSet removeListener(Transition.f fVar) {
        return (TransitionSet) super.removeListener(fVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public TransitionSet removeTarget(View view) {
        for (int i4 = 0; i4 < this.f8165b.size(); i4++) {
            ((Transition) this.f8165b.get(i4)).removeTarget(view);
        }
        return (TransitionSet) super.removeTarget(view);
    }

    @Override // androidx.transition.Transition
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public TransitionSet setDuration(long j2) {
        ArrayList arrayList;
        super.setDuration(j2);
        if (this.mDuration >= 0 && (arrayList = this.f8165b) != null) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((Transition) this.f8165b.get(i4)).setDuration(j2);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public TransitionSet setInterpolator(TimeInterpolator timeInterpolator) {
        this.f8169f |= 1;
        ArrayList arrayList = this.f8165b;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((Transition) this.f8165b.get(i4)).setInterpolator(timeInterpolator);
            }
        }
        return (TransitionSet) super.setInterpolator(timeInterpolator);
    }
}
