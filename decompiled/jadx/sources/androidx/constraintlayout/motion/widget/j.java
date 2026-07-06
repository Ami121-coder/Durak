package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import w.f;

/* loaded from: classes.dex */
public class j extends d {

    /* renamed from: g, reason: collision with root package name */
    private String f3719g;

    /* renamed from: h, reason: collision with root package name */
    private int f3720h = -1;

    /* renamed from: i, reason: collision with root package name */
    private float f3721i = Float.NaN;

    /* renamed from: j, reason: collision with root package name */
    private float f3722j = Float.NaN;

    /* renamed from: k, reason: collision with root package name */
    private float f3723k = Float.NaN;

    /* renamed from: l, reason: collision with root package name */
    private float f3724l = Float.NaN;

    /* renamed from: m, reason: collision with root package name */
    private float f3725m = Float.NaN;

    /* renamed from: n, reason: collision with root package name */
    private float f3726n = Float.NaN;

    /* renamed from: o, reason: collision with root package name */
    private float f3727o = Float.NaN;

    /* renamed from: p, reason: collision with root package name */
    private float f3728p = Float.NaN;

    /* renamed from: q, reason: collision with root package name */
    private float f3729q = Float.NaN;

    /* renamed from: r, reason: collision with root package name */
    private float f3730r = Float.NaN;

    /* renamed from: s, reason: collision with root package name */
    private float f3731s = Float.NaN;

    /* renamed from: t, reason: collision with root package name */
    private float f3732t = Float.NaN;

    /* renamed from: u, reason: collision with root package name */
    private int f3733u = 0;

    /* renamed from: v, reason: collision with root package name */
    private String f3734v = null;

    /* renamed from: w, reason: collision with root package name */
    private float f3735w = Float.NaN;

    /* renamed from: x, reason: collision with root package name */
    private float f3736x = 0.0f;

    /* loaded from: classes.dex */
    private static class a {
        private static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.S6, 1);
            a.append(androidx.constraintlayout.widget.e.b7, 2);
            a.append(androidx.constraintlayout.widget.e.X6, 4);
            a.append(androidx.constraintlayout.widget.e.Y6, 5);
            a.append(androidx.constraintlayout.widget.e.Z6, 6);
            a.append(androidx.constraintlayout.widget.e.V6, 7);
            a.append(androidx.constraintlayout.widget.e.h7, 8);
            a.append(androidx.constraintlayout.widget.e.g7, 9);
            a.append(androidx.constraintlayout.widget.e.f7, 10);
            a.append(androidx.constraintlayout.widget.e.d7, 12);
            a.append(androidx.constraintlayout.widget.e.c7, 13);
            a.append(androidx.constraintlayout.widget.e.W6, 14);
            a.append(androidx.constraintlayout.widget.e.T6, 15);
            a.append(androidx.constraintlayout.widget.e.U6, 16);
            a.append(androidx.constraintlayout.widget.e.a7, 17);
            a.append(androidx.constraintlayout.widget.e.e7, 18);
            a.append(androidx.constraintlayout.widget.e.j7, 20);
            a.append(androidx.constraintlayout.widget.e.i7, 21);
            a.append(androidx.constraintlayout.widget.e.k7, 19);
        }

        public static void a(j jVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = typedArray.getIndex(i4);
                switch (a.get(index)) {
                    case 1:
                        jVar.f3721i = typedArray.getFloat(index, jVar.f3721i);
                        break;
                    case 2:
                        jVar.f3722j = typedArray.getDimension(index, jVar.f3722j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + a.get(index));
                        break;
                    case 4:
                        jVar.f3723k = typedArray.getFloat(index, jVar.f3723k);
                        break;
                    case 5:
                        jVar.f3724l = typedArray.getFloat(index, jVar.f3724l);
                        break;
                    case 6:
                        jVar.f3725m = typedArray.getFloat(index, jVar.f3725m);
                        break;
                    case 7:
                        jVar.f3727o = typedArray.getFloat(index, jVar.f3727o);
                        break;
                    case 8:
                        jVar.f3726n = typedArray.getFloat(index, jVar.f3726n);
                        break;
                    case 9:
                        jVar.f3719g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f3581e1) {
                            int resourceId = typedArray.getResourceId(index, jVar.f3664b);
                            jVar.f3664b = resourceId;
                            if (resourceId == -1) {
                                jVar.f3665c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            jVar.f3665c = typedArray.getString(index);
                            break;
                        } else {
                            jVar.f3664b = typedArray.getResourceId(index, jVar.f3664b);
                            break;
                        }
                    case 12:
                        jVar.a = typedArray.getInt(index, jVar.a);
                        break;
                    case 13:
                        jVar.f3720h = typedArray.getInteger(index, jVar.f3720h);
                        break;
                    case 14:
                        jVar.f3728p = typedArray.getFloat(index, jVar.f3728p);
                        break;
                    case 15:
                        jVar.f3729q = typedArray.getDimension(index, jVar.f3729q);
                        break;
                    case 16:
                        jVar.f3730r = typedArray.getDimension(index, jVar.f3730r);
                        break;
                    case 17:
                        jVar.f3731s = typedArray.getDimension(index, jVar.f3731s);
                        break;
                    case 18:
                        jVar.f3732t = typedArray.getFloat(index, jVar.f3732t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            jVar.f3734v = typedArray.getString(index);
                            jVar.f3733u = 7;
                            break;
                        } else {
                            jVar.f3733u = typedArray.getInt(index, jVar.f3733u);
                            break;
                        }
                    case 20:
                        jVar.f3735w = typedArray.getFloat(index, jVar.f3735w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            jVar.f3736x = typedArray.getDimension(index, jVar.f3736x);
                            break;
                        } else {
                            jVar.f3736x = typedArray.getFloat(index, jVar.f3736x);
                            break;
                        }
                }
            }
        }
    }

    public j() {
        this.f3666d = 3;
        this.f3667e = new HashMap();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x004a. Please report as an issue. */
    public void U(HashMap hashMap) {
        for (String str : hashMap.keySet()) {
            w.f fVar = (w.f) hashMap.get(str);
            if (fVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    char c2 = 65535;
                    switch (str.hashCode()) {
                        case -1249320806:
                            if (str.equals("rotationX")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case -1249320805:
                            if (str.equals("rotationY")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case -1225497657:
                            if (str.equals("translationX")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case -1225497656:
                            if (str.equals("translationY")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case -1225497655:
                            if (str.equals("translationZ")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case -1001078227:
                            if (str.equals("progress")) {
                                c2 = 5;
                                break;
                            }
                            break;
                        case -908189618:
                            if (str.equals("scaleX")) {
                                c2 = 6;
                                break;
                            }
                            break;
                        case -908189617:
                            if (str.equals("scaleY")) {
                                c2 = 7;
                                break;
                            }
                            break;
                        case -40300674:
                            if (str.equals("rotation")) {
                                c2 = '\b';
                                break;
                            }
                            break;
                        case -4379043:
                            if (str.equals("elevation")) {
                                c2 = '\t';
                                break;
                            }
                            break;
                        case 37232917:
                            if (str.equals("transitionPathRotate")) {
                                c2 = '\n';
                                break;
                            }
                            break;
                        case 92909918:
                            if (str.equals("alpha")) {
                                c2 = 11;
                                break;
                            }
                            break;
                    }
                    switch (c2) {
                        case 0:
                            if (Float.isNaN(this.f3724l)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3724l, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        case 1:
                            if (Float.isNaN(this.f3725m)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3725m, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        case 2:
                            if (Float.isNaN(this.f3729q)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3729q, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        case 3:
                            if (Float.isNaN(this.f3730r)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3730r, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        case 4:
                            if (Float.isNaN(this.f3731s)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3731s, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        case 5:
                            if (Float.isNaN(this.f3732t)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3732t, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        case 6:
                            if (Float.isNaN(this.f3727o)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3727o, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        case 7:
                            if (Float.isNaN(this.f3728p)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3728p, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        case '\b':
                            if (Float.isNaN(this.f3723k)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3723k, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        case '\t':
                            if (Float.isNaN(this.f3722j)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3722j, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        case '\n':
                            if (Float.isNaN(this.f3726n)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3726n, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        case 11:
                            if (Float.isNaN(this.f3721i)) {
                                break;
                            } else {
                                fVar.b(this.a, this.f3721i, this.f3735w, this.f3733u, this.f3736x);
                                break;
                            }
                        default:
                            Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3667e.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((f.b) fVar).j(this.a, constraintAttribute, this.f3735w, this.f3733u, this.f3736x);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap hashMap) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* renamed from: b */
    public d clone() {
        return new j().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        j jVar = (j) dVar;
        this.f3719g = jVar.f3719g;
        this.f3720h = jVar.f3720h;
        this.f3733u = jVar.f3733u;
        this.f3735w = jVar.f3735w;
        this.f3736x = jVar.f3736x;
        this.f3732t = jVar.f3732t;
        this.f3721i = jVar.f3721i;
        this.f3722j = jVar.f3722j;
        this.f3723k = jVar.f3723k;
        this.f3726n = jVar.f3726n;
        this.f3724l = jVar.f3724l;
        this.f3725m = jVar.f3725m;
        this.f3727o = jVar.f3727o;
        this.f3728p = jVar.f3728p;
        this.f3729q = jVar.f3729q;
        this.f3730r = jVar.f3730r;
        this.f3731s = jVar.f3731s;
        this.f3734v = jVar.f3734v;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.f3721i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f3722j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f3723k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f3724l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f3725m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f3729q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f3730r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f3731s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f3726n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f3727o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f3728p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f3732t)) {
            hashSet.add("progress");
        }
        if (this.f3667e.size() > 0) {
            Iterator it = this.f3667e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.R6));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void h(HashMap hashMap) {
        if (this.f3720h == -1) {
            return;
        }
        if (!Float.isNaN(this.f3721i)) {
            hashMap.put("alpha", Integer.valueOf(this.f3720h));
        }
        if (!Float.isNaN(this.f3722j)) {
            hashMap.put("elevation", Integer.valueOf(this.f3720h));
        }
        if (!Float.isNaN(this.f3723k)) {
            hashMap.put("rotation", Integer.valueOf(this.f3720h));
        }
        if (!Float.isNaN(this.f3724l)) {
            hashMap.put("rotationX", Integer.valueOf(this.f3720h));
        }
        if (!Float.isNaN(this.f3725m)) {
            hashMap.put("rotationY", Integer.valueOf(this.f3720h));
        }
        if (!Float.isNaN(this.f3729q)) {
            hashMap.put("translationX", Integer.valueOf(this.f3720h));
        }
        if (!Float.isNaN(this.f3730r)) {
            hashMap.put("translationY", Integer.valueOf(this.f3720h));
        }
        if (!Float.isNaN(this.f3731s)) {
            hashMap.put("translationZ", Integer.valueOf(this.f3720h));
        }
        if (!Float.isNaN(this.f3726n)) {
            hashMap.put("transitionPathRotate", Integer.valueOf(this.f3720h));
        }
        if (!Float.isNaN(this.f3727o)) {
            hashMap.put("scaleX", Integer.valueOf(this.f3720h));
        }
        if (!Float.isNaN(this.f3727o)) {
            hashMap.put("scaleY", Integer.valueOf(this.f3720h));
        }
        if (!Float.isNaN(this.f3732t)) {
            hashMap.put("progress", Integer.valueOf(this.f3720h));
        }
        if (this.f3667e.size() > 0) {
            Iterator it = this.f3667e.keySet().iterator();
            while (it.hasNext()) {
                hashMap.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f3720h));
            }
        }
    }
}
