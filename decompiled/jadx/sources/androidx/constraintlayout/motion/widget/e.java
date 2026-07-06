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
import w.d;

/* loaded from: classes.dex */
public class e extends d {

    /* renamed from: g, reason: collision with root package name */
    private String f3668g;

    /* renamed from: h, reason: collision with root package name */
    private int f3669h = -1;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3670i = false;

    /* renamed from: j, reason: collision with root package name */
    private float f3671j = Float.NaN;

    /* renamed from: k, reason: collision with root package name */
    private float f3672k = Float.NaN;

    /* renamed from: l, reason: collision with root package name */
    private float f3673l = Float.NaN;

    /* renamed from: m, reason: collision with root package name */
    private float f3674m = Float.NaN;

    /* renamed from: n, reason: collision with root package name */
    private float f3675n = Float.NaN;

    /* renamed from: o, reason: collision with root package name */
    private float f3676o = Float.NaN;

    /* renamed from: p, reason: collision with root package name */
    private float f3677p = Float.NaN;

    /* renamed from: q, reason: collision with root package name */
    private float f3678q = Float.NaN;

    /* renamed from: r, reason: collision with root package name */
    private float f3679r = Float.NaN;

    /* renamed from: s, reason: collision with root package name */
    private float f3680s = Float.NaN;

    /* renamed from: t, reason: collision with root package name */
    private float f3681t = Float.NaN;

    /* renamed from: u, reason: collision with root package name */
    private float f3682u = Float.NaN;

    /* renamed from: v, reason: collision with root package name */
    private float f3683v = Float.NaN;

    /* renamed from: w, reason: collision with root package name */
    private float f3684w = Float.NaN;

    /* loaded from: classes.dex */
    private static class a {
        private static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.N5, 1);
            a.append(androidx.constraintlayout.widget.e.Y5, 2);
            a.append(androidx.constraintlayout.widget.e.U5, 4);
            a.append(androidx.constraintlayout.widget.e.V5, 5);
            a.append(androidx.constraintlayout.widget.e.W5, 6);
            a.append(androidx.constraintlayout.widget.e.O5, 19);
            a.append(androidx.constraintlayout.widget.e.P5, 20);
            a.append(androidx.constraintlayout.widget.e.S5, 7);
            a.append(androidx.constraintlayout.widget.e.e6, 8);
            a.append(androidx.constraintlayout.widget.e.d6, 9);
            a.append(androidx.constraintlayout.widget.e.c6, 10);
            a.append(androidx.constraintlayout.widget.e.a6, 12);
            a.append(androidx.constraintlayout.widget.e.Z5, 13);
            a.append(androidx.constraintlayout.widget.e.T5, 14);
            a.append(androidx.constraintlayout.widget.e.Q5, 15);
            a.append(androidx.constraintlayout.widget.e.R5, 16);
            a.append(androidx.constraintlayout.widget.e.X5, 17);
            a.append(androidx.constraintlayout.widget.e.b6, 18);
        }

        public static void a(e eVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = typedArray.getIndex(i4);
                switch (a.get(index)) {
                    case 1:
                        eVar.f3671j = typedArray.getFloat(index, eVar.f3671j);
                        break;
                    case 2:
                        eVar.f3672k = typedArray.getDimension(index, eVar.f3672k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + a.get(index));
                        break;
                    case 4:
                        eVar.f3673l = typedArray.getFloat(index, eVar.f3673l);
                        break;
                    case 5:
                        eVar.f3674m = typedArray.getFloat(index, eVar.f3674m);
                        break;
                    case 6:
                        eVar.f3675n = typedArray.getFloat(index, eVar.f3675n);
                        break;
                    case 7:
                        eVar.f3679r = typedArray.getFloat(index, eVar.f3679r);
                        break;
                    case 8:
                        eVar.f3678q = typedArray.getFloat(index, eVar.f3678q);
                        break;
                    case 9:
                        eVar.f3668g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f3581e1) {
                            int resourceId = typedArray.getResourceId(index, eVar.f3664b);
                            eVar.f3664b = resourceId;
                            if (resourceId == -1) {
                                eVar.f3665c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            eVar.f3665c = typedArray.getString(index);
                            break;
                        } else {
                            eVar.f3664b = typedArray.getResourceId(index, eVar.f3664b);
                            break;
                        }
                    case 12:
                        eVar.a = typedArray.getInt(index, eVar.a);
                        break;
                    case 13:
                        eVar.f3669h = typedArray.getInteger(index, eVar.f3669h);
                        break;
                    case 14:
                        eVar.f3680s = typedArray.getFloat(index, eVar.f3680s);
                        break;
                    case 15:
                        eVar.f3681t = typedArray.getDimension(index, eVar.f3681t);
                        break;
                    case 16:
                        eVar.f3682u = typedArray.getDimension(index, eVar.f3682u);
                        break;
                    case 17:
                        eVar.f3683v = typedArray.getDimension(index, eVar.f3683v);
                        break;
                    case 18:
                        eVar.f3684w = typedArray.getFloat(index, eVar.f3684w);
                        break;
                    case 19:
                        eVar.f3676o = typedArray.getDimension(index, eVar.f3676o);
                        break;
                    case 20:
                        eVar.f3677p = typedArray.getDimension(index, eVar.f3677p);
                        break;
                }
            }
        }
    }

    public e() {
        this.f3666d = 1;
        this.f3667e = new HashMap();
    }

    public void R(String str, Object obj) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals("motionProgress")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c2 = 4;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c2 = 5;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c2 = 6;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c2 = 7;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c2 = '\b';
                    break;
                }
                break;
            case -760884510:
                if (str.equals("transformPivotX")) {
                    c2 = '\t';
                    break;
                }
                break;
            case -760884509:
                if (str.equals("transformPivotY")) {
                    c2 = '\n';
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c2 = 11;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c2 = 14;
                    break;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    c2 = 15;
                    break;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    c2 = 16;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                this.f3684w = k(obj);
                return;
            case 1:
                this.f3668g = obj.toString();
                return;
            case 2:
                this.f3674m = k(obj);
                return;
            case 3:
                this.f3675n = k(obj);
                return;
            case 4:
                this.f3681t = k(obj);
                return;
            case 5:
                this.f3682u = k(obj);
                return;
            case 6:
                this.f3683v = k(obj);
                return;
            case 7:
                this.f3679r = k(obj);
                return;
            case '\b':
                this.f3680s = k(obj);
                return;
            case '\t':
                this.f3676o = k(obj);
                return;
            case '\n':
                this.f3677p = k(obj);
                return;
            case 11:
                this.f3673l = k(obj);
                return;
            case '\f':
                this.f3672k = k(obj);
                return;
            case '\r':
                this.f3678q = k(obj);
                return;
            case 14:
                this.f3671j = k(obj);
                return;
            case 15:
                this.f3669h = l(obj);
                return;
            case 16:
                this.f3670i = j(obj);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0041. Please report as an issue. */
    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap hashMap) {
        for (String str : hashMap.keySet()) {
            s.j jVar = (s.j) hashMap.get(str);
            if (jVar != null) {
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
                        case -760884510:
                            if (str.equals("transformPivotX")) {
                                c2 = '\b';
                                break;
                            }
                            break;
                        case -760884509:
                            if (str.equals("transformPivotY")) {
                                c2 = '\t';
                                break;
                            }
                            break;
                        case -40300674:
                            if (str.equals("rotation")) {
                                c2 = '\n';
                                break;
                            }
                            break;
                        case -4379043:
                            if (str.equals("elevation")) {
                                c2 = 11;
                                break;
                            }
                            break;
                        case 37232917:
                            if (str.equals("transitionPathRotate")) {
                                c2 = '\f';
                                break;
                            }
                            break;
                        case 92909918:
                            if (str.equals("alpha")) {
                                c2 = '\r';
                                break;
                            }
                            break;
                    }
                    switch (c2) {
                        case 0:
                            if (Float.isNaN(this.f3674m)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3674m);
                                break;
                            }
                        case 1:
                            if (Float.isNaN(this.f3675n)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3675n);
                                break;
                            }
                        case 2:
                            if (Float.isNaN(this.f3681t)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3681t);
                                break;
                            }
                        case 3:
                            if (Float.isNaN(this.f3682u)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3682u);
                                break;
                            }
                        case 4:
                            if (Float.isNaN(this.f3683v)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3683v);
                                break;
                            }
                        case 5:
                            if (Float.isNaN(this.f3684w)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3684w);
                                break;
                            }
                        case 6:
                            if (Float.isNaN(this.f3679r)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3679r);
                                break;
                            }
                        case 7:
                            if (Float.isNaN(this.f3680s)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3680s);
                                break;
                            }
                        case '\b':
                            if (Float.isNaN(this.f3674m)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3676o);
                                break;
                            }
                        case '\t':
                            if (Float.isNaN(this.f3675n)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3677p);
                                break;
                            }
                        case '\n':
                            if (Float.isNaN(this.f3673l)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3673l);
                                break;
                            }
                        case 11:
                            if (Float.isNaN(this.f3672k)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3672k);
                                break;
                            }
                        case '\f':
                            if (Float.isNaN(this.f3678q)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3678q);
                                break;
                            }
                        case '\r':
                            if (Float.isNaN(this.f3671j)) {
                                break;
                            } else {
                                jVar.c(this.a, this.f3671j);
                                break;
                            }
                    }
                } else {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3667e.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((d.b) jVar).i(this.a, constraintAttribute);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* renamed from: b */
    public d clone() {
        return new e().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        e eVar = (e) dVar;
        this.f3669h = eVar.f3669h;
        this.f3670i = eVar.f3670i;
        this.f3671j = eVar.f3671j;
        this.f3672k = eVar.f3672k;
        this.f3673l = eVar.f3673l;
        this.f3674m = eVar.f3674m;
        this.f3675n = eVar.f3675n;
        this.f3676o = eVar.f3676o;
        this.f3677p = eVar.f3677p;
        this.f3678q = eVar.f3678q;
        this.f3679r = eVar.f3679r;
        this.f3680s = eVar.f3680s;
        this.f3681t = eVar.f3681t;
        this.f3682u = eVar.f3682u;
        this.f3683v = eVar.f3683v;
        this.f3684w = eVar.f3684w;
        this.f3668g = eVar.f3668g;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.f3671j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f3672k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f3673l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f3674m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f3675n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f3676o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f3677p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f3681t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f3682u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f3683v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f3678q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f3679r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f3680s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f3684w)) {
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
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.M5));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void h(HashMap hashMap) {
        if (this.f3669h == -1) {
            return;
        }
        if (!Float.isNaN(this.f3671j)) {
            hashMap.put("alpha", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3672k)) {
            hashMap.put("elevation", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3673l)) {
            hashMap.put("rotation", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3674m)) {
            hashMap.put("rotationX", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3675n)) {
            hashMap.put("rotationY", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3676o)) {
            hashMap.put("transformPivotX", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3677p)) {
            hashMap.put("transformPivotY", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3681t)) {
            hashMap.put("translationX", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3682u)) {
            hashMap.put("translationY", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3683v)) {
            hashMap.put("translationZ", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3678q)) {
            hashMap.put("transitionPathRotate", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3679r)) {
            hashMap.put("scaleX", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3680s)) {
            hashMap.put("scaleY", Integer.valueOf(this.f3669h));
        }
        if (!Float.isNaN(this.f3684w)) {
            hashMap.put("progress", Integer.valueOf(this.f3669h));
        }
        if (this.f3667e.size() > 0) {
            Iterator it = this.f3667e.keySet().iterator();
            while (it.hasNext()) {
                hashMap.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f3669h));
            }
        }
    }
}
