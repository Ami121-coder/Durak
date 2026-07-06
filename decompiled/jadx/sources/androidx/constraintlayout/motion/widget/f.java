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

/* loaded from: classes.dex */
public class f extends d {

    /* renamed from: g, reason: collision with root package name */
    private String f3685g = null;

    /* renamed from: h, reason: collision with root package name */
    private int f3686h = 0;

    /* renamed from: i, reason: collision with root package name */
    private int f3687i = -1;

    /* renamed from: j, reason: collision with root package name */
    private String f3688j = null;

    /* renamed from: k, reason: collision with root package name */
    private float f3689k = Float.NaN;

    /* renamed from: l, reason: collision with root package name */
    private float f3690l = 0.0f;

    /* renamed from: m, reason: collision with root package name */
    private float f3691m = 0.0f;

    /* renamed from: n, reason: collision with root package name */
    private float f3692n = Float.NaN;

    /* renamed from: o, reason: collision with root package name */
    private int f3693o = -1;

    /* renamed from: p, reason: collision with root package name */
    private float f3694p = Float.NaN;

    /* renamed from: q, reason: collision with root package name */
    private float f3695q = Float.NaN;

    /* renamed from: r, reason: collision with root package name */
    private float f3696r = Float.NaN;

    /* renamed from: s, reason: collision with root package name */
    private float f3697s = Float.NaN;

    /* renamed from: t, reason: collision with root package name */
    private float f3698t = Float.NaN;

    /* renamed from: u, reason: collision with root package name */
    private float f3699u = Float.NaN;

    /* renamed from: v, reason: collision with root package name */
    private float f3700v = Float.NaN;

    /* renamed from: w, reason: collision with root package name */
    private float f3701w = Float.NaN;

    /* renamed from: x, reason: collision with root package name */
    private float f3702x = Float.NaN;

    /* renamed from: y, reason: collision with root package name */
    private float f3703y = Float.NaN;

    /* renamed from: z, reason: collision with root package name */
    private float f3704z = Float.NaN;

    /* loaded from: classes.dex */
    private static class a {
        private static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.f4359t6, 1);
            a.append(androidx.constraintlayout.widget.e.r6, 2);
            a.append(androidx.constraintlayout.widget.e.u6, 3);
            a.append(androidx.constraintlayout.widget.e.q6, 4);
            a.append(androidx.constraintlayout.widget.e.z6, 5);
            a.append(androidx.constraintlayout.widget.e.x6, 6);
            a.append(androidx.constraintlayout.widget.e.w6, 7);
            a.append(androidx.constraintlayout.widget.e.A6, 8);
            a.append(androidx.constraintlayout.widget.e.g6, 9);
            a.append(androidx.constraintlayout.widget.e.p6, 10);
            a.append(androidx.constraintlayout.widget.e.l6, 11);
            a.append(androidx.constraintlayout.widget.e.m6, 12);
            a.append(androidx.constraintlayout.widget.e.n6, 13);
            a.append(androidx.constraintlayout.widget.e.v6, 14);
            a.append(androidx.constraintlayout.widget.e.j6, 15);
            a.append(androidx.constraintlayout.widget.e.k6, 16);
            a.append(androidx.constraintlayout.widget.e.h6, 17);
            a.append(androidx.constraintlayout.widget.e.i6, 18);
            a.append(androidx.constraintlayout.widget.e.o6, 19);
            a.append(androidx.constraintlayout.widget.e.s6, 20);
            a.append(androidx.constraintlayout.widget.e.f4381y6, 21);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(f fVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = typedArray.getIndex(i4);
                switch (a.get(index)) {
                    case 1:
                        if (MotionLayout.f3581e1) {
                            int resourceId = typedArray.getResourceId(index, fVar.f3664b);
                            fVar.f3664b = resourceId;
                            if (resourceId == -1) {
                                fVar.f3665c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            fVar.f3665c = typedArray.getString(index);
                            break;
                        } else {
                            fVar.f3664b = typedArray.getResourceId(index, fVar.f3664b);
                            break;
                        }
                    case 2:
                        fVar.a = typedArray.getInt(index, fVar.a);
                        break;
                    case 3:
                        fVar.f3685g = typedArray.getString(index);
                        break;
                    case 4:
                        fVar.f3686h = typedArray.getInteger(index, fVar.f3686h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            fVar.f3688j = typedArray.getString(index);
                            fVar.f3687i = 7;
                            break;
                        } else {
                            fVar.f3687i = typedArray.getInt(index, fVar.f3687i);
                            break;
                        }
                    case 6:
                        fVar.f3689k = typedArray.getFloat(index, fVar.f3689k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            fVar.f3690l = typedArray.getDimension(index, fVar.f3690l);
                            break;
                        } else {
                            fVar.f3690l = typedArray.getFloat(index, fVar.f3690l);
                            break;
                        }
                    case 8:
                        fVar.f3693o = typedArray.getInt(index, fVar.f3693o);
                        break;
                    case 9:
                        fVar.f3694p = typedArray.getFloat(index, fVar.f3694p);
                        break;
                    case 10:
                        fVar.f3695q = typedArray.getDimension(index, fVar.f3695q);
                        break;
                    case 11:
                        fVar.f3696r = typedArray.getFloat(index, fVar.f3696r);
                        break;
                    case 12:
                        fVar.f3698t = typedArray.getFloat(index, fVar.f3698t);
                        break;
                    case 13:
                        fVar.f3699u = typedArray.getFloat(index, fVar.f3699u);
                        break;
                    case 14:
                        fVar.f3697s = typedArray.getFloat(index, fVar.f3697s);
                        break;
                    case 15:
                        fVar.f3700v = typedArray.getFloat(index, fVar.f3700v);
                        break;
                    case 16:
                        fVar.f3701w = typedArray.getFloat(index, fVar.f3701w);
                        break;
                    case 17:
                        fVar.f3702x = typedArray.getDimension(index, fVar.f3702x);
                        break;
                    case 18:
                        fVar.f3703y = typedArray.getDimension(index, fVar.f3703y);
                        break;
                    case 19:
                        fVar.f3704z = typedArray.getDimension(index, fVar.f3704z);
                        break;
                    case 20:
                        fVar.f3692n = typedArray.getFloat(index, fVar.f3692n);
                        break;
                    case 21:
                        fVar.f3691m = typedArray.getFloat(index, fVar.f3691m) / 360.0f;
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + a.get(index));
                        break;
                }
            }
        }
    }

    public f() {
        this.f3666d = 4;
        this.f3667e = new HashMap();
    }

    public void Y(HashMap hashMap) {
        w.c cVar;
        w.c cVar2;
        for (String str : hashMap.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3667e.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.d() == ConstraintAttribute.AttributeType.FLOAT_TYPE && (cVar = (w.c) hashMap.get(str)) != null) {
                    cVar.e(this.a, this.f3687i, this.f3688j, this.f3693o, this.f3689k, this.f3690l, this.f3691m, constraintAttribute.e(), constraintAttribute);
                }
            } else {
                float Z = Z(str);
                if (!Float.isNaN(Z) && (cVar2 = (w.c) hashMap.get(str)) != null) {
                    cVar2.d(this.a, this.f3687i, this.f3688j, this.f3693o, this.f3689k, this.f3690l, this.f3691m, Z);
                }
            }
        }
    }

    public float Z(String str) {
        str.hashCode();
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
            case 156108012:
                if (str.equals("waveOffset")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 1530034690:
                if (str.equals("wavePhase")) {
                    c2 = '\r';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return this.f3698t;
            case 1:
                return this.f3699u;
            case 2:
                return this.f3702x;
            case 3:
                return this.f3703y;
            case 4:
                return this.f3704z;
            case 5:
                return this.f3692n;
            case 6:
                return this.f3700v;
            case 7:
                return this.f3701w;
            case '\b':
                return this.f3696r;
            case '\t':
                return this.f3695q;
            case '\n':
                return this.f3697s;
            case 11:
                return this.f3694p;
            case '\f':
                return this.f3690l;
            case '\r':
                return this.f3691m;
            default:
                if (str.startsWith("CUSTOM")) {
                    return Float.NaN;
                }
                Log.v("WARNING! KeyCycle", "  UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0045. Please report as an issue. */
    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap hashMap) {
        androidx.constraintlayout.motion.widget.a.g("KeyCycle", "add " + hashMap.size() + " values", 2);
        for (String str : hashMap.keySet()) {
            s.j jVar = (s.j) hashMap.get(str);
            if (jVar != null) {
                str.hashCode();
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
                    case 156108012:
                        if (str.equals("waveOffset")) {
                            c2 = '\f';
                            break;
                        }
                        break;
                    case 1530034690:
                        if (str.equals("wavePhase")) {
                            c2 = '\r';
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                        jVar.c(this.a, this.f3698t);
                        break;
                    case 1:
                        jVar.c(this.a, this.f3699u);
                        break;
                    case 2:
                        jVar.c(this.a, this.f3702x);
                        break;
                    case 3:
                        jVar.c(this.a, this.f3703y);
                        break;
                    case 4:
                        jVar.c(this.a, this.f3704z);
                        break;
                    case 5:
                        jVar.c(this.a, this.f3692n);
                        break;
                    case 6:
                        jVar.c(this.a, this.f3700v);
                        break;
                    case 7:
                        jVar.c(this.a, this.f3701w);
                        break;
                    case '\b':
                        jVar.c(this.a, this.f3696r);
                        break;
                    case '\t':
                        jVar.c(this.a, this.f3695q);
                        break;
                    case '\n':
                        jVar.c(this.a, this.f3697s);
                        break;
                    case 11:
                        jVar.c(this.a, this.f3694p);
                        break;
                    case '\f':
                        jVar.c(this.a, this.f3690l);
                        break;
                    case '\r':
                        jVar.c(this.a, this.f3691m);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            break;
                        } else {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  " + str);
                            break;
                        }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* renamed from: b */
    public d clone() {
        return new f().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        f fVar = (f) dVar;
        this.f3685g = fVar.f3685g;
        this.f3686h = fVar.f3686h;
        this.f3687i = fVar.f3687i;
        this.f3688j = fVar.f3688j;
        this.f3689k = fVar.f3689k;
        this.f3690l = fVar.f3690l;
        this.f3691m = fVar.f3691m;
        this.f3692n = fVar.f3692n;
        this.f3693o = fVar.f3693o;
        this.f3694p = fVar.f3694p;
        this.f3695q = fVar.f3695q;
        this.f3696r = fVar.f3696r;
        this.f3697s = fVar.f3697s;
        this.f3698t = fVar.f3698t;
        this.f3699u = fVar.f3699u;
        this.f3700v = fVar.f3700v;
        this.f3701w = fVar.f3701w;
        this.f3702x = fVar.f3702x;
        this.f3703y = fVar.f3703y;
        this.f3704z = fVar.f3704z;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.f3694p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f3695q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f3696r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f3698t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f3699u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f3700v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f3701w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f3697s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f3702x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f3703y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f3704z)) {
            hashSet.add("translationZ");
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
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.f6));
    }
}
