package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* loaded from: classes.dex */
public class k extends d {
    private boolean A;

    /* renamed from: g, reason: collision with root package name */
    float f3737g = 0.1f;

    /* renamed from: h, reason: collision with root package name */
    int f3738h;

    /* renamed from: i, reason: collision with root package name */
    int f3739i;

    /* renamed from: j, reason: collision with root package name */
    int f3740j;

    /* renamed from: k, reason: collision with root package name */
    RectF f3741k;

    /* renamed from: l, reason: collision with root package name */
    RectF f3742l;

    /* renamed from: m, reason: collision with root package name */
    HashMap f3743m;

    /* renamed from: n, reason: collision with root package name */
    private int f3744n;

    /* renamed from: o, reason: collision with root package name */
    private String f3745o;

    /* renamed from: p, reason: collision with root package name */
    private int f3746p;

    /* renamed from: q, reason: collision with root package name */
    private String f3747q;

    /* renamed from: r, reason: collision with root package name */
    private String f3748r;

    /* renamed from: s, reason: collision with root package name */
    private int f3749s;

    /* renamed from: t, reason: collision with root package name */
    private int f3750t;

    /* renamed from: u, reason: collision with root package name */
    private View f3751u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f3752v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f3753w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f3754x;

    /* renamed from: y, reason: collision with root package name */
    private float f3755y;

    /* renamed from: z, reason: collision with root package name */
    private float f3756z;

    /* loaded from: classes.dex */
    private static class a {
        private static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.m7, 8);
            a.append(androidx.constraintlayout.widget.e.q7, 4);
            a.append(androidx.constraintlayout.widget.e.r7, 1);
            a.append(androidx.constraintlayout.widget.e.s7, 2);
            a.append(androidx.constraintlayout.widget.e.n7, 7);
            a.append(androidx.constraintlayout.widget.e.t7, 6);
            a.append(androidx.constraintlayout.widget.e.v7, 5);
            a.append(androidx.constraintlayout.widget.e.p7, 9);
            a.append(androidx.constraintlayout.widget.e.o7, 10);
            a.append(androidx.constraintlayout.widget.e.u7, 11);
            a.append(androidx.constraintlayout.widget.e.w7, 12);
            a.append(androidx.constraintlayout.widget.e.x7, 13);
            a.append(androidx.constraintlayout.widget.e.y7, 14);
        }

        public static void a(k kVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = typedArray.getIndex(i4);
                switch (a.get(index)) {
                    case 1:
                        kVar.f3747q = typedArray.getString(index);
                        break;
                    case 2:
                        kVar.f3748r = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + a.get(index));
                        break;
                    case 4:
                        kVar.f3745o = typedArray.getString(index);
                        break;
                    case 5:
                        kVar.f3737g = typedArray.getFloat(index, kVar.f3737g);
                        break;
                    case 6:
                        kVar.f3749s = typedArray.getResourceId(index, kVar.f3749s);
                        break;
                    case 7:
                        if (MotionLayout.f3581e1) {
                            int resourceId = typedArray.getResourceId(index, kVar.f3664b);
                            kVar.f3664b = resourceId;
                            if (resourceId == -1) {
                                kVar.f3665c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            kVar.f3665c = typedArray.getString(index);
                            break;
                        } else {
                            kVar.f3664b = typedArray.getResourceId(index, kVar.f3664b);
                            break;
                        }
                    case 8:
                        int integer = typedArray.getInteger(index, kVar.a);
                        kVar.a = integer;
                        kVar.f3755y = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        kVar.f3750t = typedArray.getResourceId(index, kVar.f3750t);
                        break;
                    case 10:
                        kVar.A = typedArray.getBoolean(index, kVar.A);
                        break;
                    case 11:
                        kVar.f3746p = typedArray.getResourceId(index, kVar.f3746p);
                        break;
                    case 12:
                        kVar.f3740j = typedArray.getResourceId(index, kVar.f3740j);
                        break;
                    case 13:
                        kVar.f3738h = typedArray.getResourceId(index, kVar.f3738h);
                        break;
                    case 14:
                        kVar.f3739i = typedArray.getResourceId(index, kVar.f3739i);
                        break;
                }
            }
        }
    }

    public k() {
        int i4 = d.f3663f;
        this.f3738h = i4;
        this.f3739i = i4;
        this.f3740j = i4;
        this.f3741k = new RectF();
        this.f3742l = new RectF();
        this.f3743m = new HashMap();
        this.f3744n = -1;
        this.f3745o = null;
        int i5 = d.f3663f;
        this.f3746p = i5;
        this.f3747q = null;
        this.f3748r = null;
        this.f3749s = i5;
        this.f3750t = i5;
        this.f3751u = null;
        this.f3752v = true;
        this.f3753w = true;
        this.f3754x = true;
        this.f3755y = Float.NaN;
        this.A = false;
        this.f3666d = 5;
        this.f3667e = new HashMap();
    }

    private void A(String str, View view) {
        boolean z4 = str.length() == 1;
        if (!z4) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f3667e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z4 || lowerCase.matches(str)) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3667e.get(str2);
                if (constraintAttribute != null) {
                    constraintAttribute.a(view);
                }
            }
        }
    }

    private void B(RectF rectF, View view, boolean z4) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z4) {
            view.getMatrix().mapRect(rectF);
        }
    }

    private void z(String str, View view) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(".")) {
            A(str, view);
            return;
        }
        if (this.f3743m.containsKey(str)) {
            method = (Method) this.f3743m.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, new Class[0]);
                this.f3743m.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.f3743m.put(str, null);
                Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + " " + androidx.constraintlayout.motion.widget.a.d(view));
                return;
            }
        }
        try {
            method.invoke(view, new Object[0]);
        } catch (Exception unused2) {
            Log.e("KeyTrigger", "Exception in call \"" + this.f3745o + "\"on class " + view.getClass().getSimpleName() + " " + androidx.constraintlayout.motion.widget.a.d(view));
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap hashMap) {
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d clone() {
        return new k().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        k kVar = (k) dVar;
        this.f3744n = kVar.f3744n;
        this.f3745o = kVar.f3745o;
        this.f3746p = kVar.f3746p;
        this.f3747q = kVar.f3747q;
        this.f3748r = kVar.f3748r;
        this.f3749s = kVar.f3749s;
        this.f3750t = kVar.f3750t;
        this.f3751u = kVar.f3751u;
        this.f3737g = kVar.f3737g;
        this.f3752v = kVar.f3752v;
        this.f3753w = kVar.f3753w;
        this.f3754x = kVar.f3754x;
        this.f3755y = kVar.f3755y;
        this.f3756z = kVar.f3756z;
        this.A = kVar.A;
        this.f3741k = kVar.f3741k;
        this.f3742l = kVar.f3742l;
        this.f3743m = kVar.f3743m;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.l7), context);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void y(float r10, android.view.View r11) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.k.y(float, android.view.View):void");
    }
}
