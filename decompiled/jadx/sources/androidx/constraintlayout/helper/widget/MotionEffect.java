package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.widget.e;

/* loaded from: classes.dex */
public class MotionEffect extends MotionHelper {

    /* renamed from: o, reason: collision with root package name */
    private float f3568o;

    /* renamed from: p, reason: collision with root package name */
    private int f3569p;

    /* renamed from: q, reason: collision with root package name */
    private int f3570q;

    /* renamed from: r, reason: collision with root package name */
    private int f3571r;

    /* renamed from: s, reason: collision with root package name */
    private int f3572s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f3573t;

    /* renamed from: u, reason: collision with root package name */
    private int f3574u;

    /* renamed from: v, reason: collision with root package name */
    private int f3575v;

    public MotionEffect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3568o = 0.1f;
        this.f3569p = 49;
        this.f3570q = 50;
        this.f3571r = 0;
        this.f3572s = 0;
        this.f3573t = true;
        this.f3574u = -1;
        this.f3575v = -1;
        F(context, attributeSet);
    }

    public MotionEffect(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3568o = 0.1f;
        this.f3569p = 49;
        this.f3570q = 50;
        this.f3571r = 0;
        this.f3572s = 0;
        this.f3573t = true;
        this.f3574u = -1;
        this.f3575v = -1;
        F(context, attributeSet);
    }

    private void F(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.e9);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.i9) {
                    int i5 = obtainStyledAttributes.getInt(index, this.f3569p);
                    this.f3569p = i5;
                    this.f3569p = Math.max(Math.min(i5, 99), 0);
                } else if (index == e.g9) {
                    int i6 = obtainStyledAttributes.getInt(index, this.f3570q);
                    this.f3570q = i6;
                    this.f3570q = Math.max(Math.min(i6, 99), 0);
                } else if (index == e.k9) {
                    this.f3571r = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3571r);
                } else if (index == e.l9) {
                    this.f3572s = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3572s);
                } else if (index == e.f9) {
                    this.f3568o = obtainStyledAttributes.getFloat(index, this.f3568o);
                } else if (index == e.h9) {
                    this.f3575v = obtainStyledAttributes.getInt(index, this.f3575v);
                } else if (index == e.j9) {
                    this.f3573t = obtainStyledAttributes.getBoolean(index, this.f3573t);
                } else if (index == e.m9) {
                    this.f3574u = obtainStyledAttributes.getResourceId(index, this.f3574u);
                }
            }
            int i7 = this.f3569p;
            int i8 = this.f3570q;
            if (i7 == i8) {
                if (i7 > 0) {
                    this.f3569p = i7 - 1;
                } else {
                    this.f3570q = i8 + 1;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0185, code lost:
    
        if (r14 == 0.0f) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0199, code lost:
    
        if (r14 == 0.0f) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a9, code lost:
    
        if (r15 == 0.0f) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b9, code lost:
    
        if (r15 == 0.0f) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e4  */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void D(androidx.constraintlayout.motion.widget.MotionLayout r23, java.util.HashMap r24) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.D(androidx.constraintlayout.motion.widget.MotionLayout, java.util.HashMap):void");
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    public boolean x() {
        return true;
    }
}
