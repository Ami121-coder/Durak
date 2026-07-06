package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes.dex */
public class Explode extends Visibility {

    /* renamed from: c, reason: collision with root package name */
    private static final TimeInterpolator f8143c = new DecelerateInterpolator();

    /* renamed from: d, reason: collision with root package name */
    private static final TimeInterpolator f8144d = new AccelerateInterpolator();

    /* renamed from: b, reason: collision with root package name */
    private int[] f8145b;

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8145b = new int[2];
        setPropagation(new n3.c());
    }

    private void p(t tVar) {
        View view = tVar.f8247b;
        view.getLocationOnScreen(this.f8145b);
        int[] iArr = this.f8145b;
        int i4 = iArr[0];
        int i5 = iArr[1];
        tVar.a.put("android:explode:screenBounds", new Rect(i4, i5, view.getWidth() + i4, view.getHeight() + i5));
    }

    private static float r(float f4, float f5) {
        return (float) Math.sqrt((f4 * f4) + (f5 * f5));
    }

    private static float s(View view, int i4, int i5) {
        return r(Math.max(i4, view.getWidth() - i4), Math.max(i5, view.getHeight() - i5));
    }

    private void t(View view, Rect rect, int[] iArr) {
        int centerY;
        int i4;
        view.getLocationOnScreen(this.f8145b);
        int[] iArr2 = this.f8145b;
        int i5 = iArr2[0];
        int i6 = iArr2[1];
        Rect epicenter = getEpicenter();
        if (epicenter == null) {
            i4 = (view.getWidth() / 2) + i5 + Math.round(view.getTranslationX());
            centerY = (view.getHeight() / 2) + i6 + Math.round(view.getTranslationY());
        } else {
            int centerX = epicenter.centerX();
            centerY = epicenter.centerY();
            i4 = centerX;
        }
        float centerX2 = rect.centerX() - i4;
        float centerY2 = rect.centerY() - centerY;
        if (centerX2 == 0.0f && centerY2 == 0.0f) {
            centerX2 = ((float) (Math.random() * 2.0d)) - 1.0f;
            centerY2 = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float r4 = r(centerX2, centerY2);
        float s4 = s(view, i4 - i5, centerY - i6);
        iArr[0] = Math.round((centerX2 / r4) * s4);
        iArr[1] = Math.round(s4 * (centerY2 / r4));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureEndValues(t tVar) {
        super.captureEndValues(tVar);
        p(tVar);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(t tVar) {
        super.captureStartValues(tVar);
        p(tVar);
    }

    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, t tVar, t tVar2) {
        if (tVar2 == null) {
            return null;
        }
        Rect rect = (Rect) tVar2.a.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        t(viewGroup, rect, this.f8145b);
        int[] iArr = this.f8145b;
        return v.a(view, tVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, f8143c, this);
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, t tVar, t tVar2) {
        float f4;
        float f5;
        if (tVar == null) {
            return null;
        }
        Rect rect = (Rect) tVar.a.get("android:explode:screenBounds");
        int i4 = rect.left;
        int i5 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) tVar.f8247b.getTag(n3.e.f12913f);
        if (iArr != null) {
            f4 = (r7 - rect.left) + translationX;
            f5 = (r0 - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f4 = translationX;
            f5 = translationY;
        }
        t(viewGroup, rect, this.f8145b);
        int[] iArr2 = this.f8145b;
        return v.a(view, tVar, i4, i5, translationX, translationY, f4 + iArr2[0], f5 + iArr2[1], f8144d, this);
    }
}
