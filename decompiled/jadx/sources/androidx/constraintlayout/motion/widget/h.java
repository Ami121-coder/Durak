package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.HashMap;

/* loaded from: classes.dex */
public class h extends i {

    /* renamed from: h, reason: collision with root package name */
    String f3706h = null;

    /* renamed from: i, reason: collision with root package name */
    int f3707i = d.f3663f;

    /* renamed from: j, reason: collision with root package name */
    int f3708j = 0;

    /* renamed from: k, reason: collision with root package name */
    float f3709k = Float.NaN;

    /* renamed from: l, reason: collision with root package name */
    float f3710l = Float.NaN;

    /* renamed from: m, reason: collision with root package name */
    float f3711m = Float.NaN;

    /* renamed from: n, reason: collision with root package name */
    float f3712n = Float.NaN;

    /* renamed from: o, reason: collision with root package name */
    float f3713o = Float.NaN;

    /* renamed from: p, reason: collision with root package name */
    float f3714p = Float.NaN;

    /* renamed from: q, reason: collision with root package name */
    int f3715q = 0;

    /* renamed from: r, reason: collision with root package name */
    private float f3716r = Float.NaN;

    /* renamed from: s, reason: collision with root package name */
    private float f3717s = Float.NaN;

    /* loaded from: classes.dex */
    private static class a {
        private static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.J6, 1);
            a.append(androidx.constraintlayout.widget.e.H6, 2);
            a.append(androidx.constraintlayout.widget.e.Q6, 3);
            a.append(androidx.constraintlayout.widget.e.F6, 4);
            a.append(androidx.constraintlayout.widget.e.G6, 5);
            a.append(androidx.constraintlayout.widget.e.N6, 6);
            a.append(androidx.constraintlayout.widget.e.O6, 7);
            a.append(androidx.constraintlayout.widget.e.I6, 9);
            a.append(androidx.constraintlayout.widget.e.P6, 8);
            a.append(androidx.constraintlayout.widget.e.M6, 11);
            a.append(androidx.constraintlayout.widget.e.L6, 12);
            a.append(androidx.constraintlayout.widget.e.K6, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(h hVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = typedArray.getIndex(i4);
                switch (a.get(index)) {
                    case 1:
                        if (MotionLayout.f3581e1) {
                            int resourceId = typedArray.getResourceId(index, hVar.f3664b);
                            hVar.f3664b = resourceId;
                            if (resourceId == -1) {
                                hVar.f3665c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            hVar.f3665c = typedArray.getString(index);
                            break;
                        } else {
                            hVar.f3664b = typedArray.getResourceId(index, hVar.f3664b);
                            break;
                        }
                    case 2:
                        hVar.a = typedArray.getInt(index, hVar.a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            hVar.f3706h = typedArray.getString(index);
                            break;
                        } else {
                            hVar.f3706h = s.c.f13454c[typedArray.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        hVar.f3718g = typedArray.getInteger(index, hVar.f3718g);
                        break;
                    case 5:
                        hVar.f3708j = typedArray.getInt(index, hVar.f3708j);
                        break;
                    case 6:
                        hVar.f3711m = typedArray.getFloat(index, hVar.f3711m);
                        break;
                    case 7:
                        hVar.f3712n = typedArray.getFloat(index, hVar.f3712n);
                        break;
                    case 8:
                        float f4 = typedArray.getFloat(index, hVar.f3710l);
                        hVar.f3709k = f4;
                        hVar.f3710l = f4;
                        break;
                    case 9:
                        hVar.f3715q = typedArray.getInt(index, hVar.f3715q);
                        break;
                    case 10:
                        hVar.f3707i = typedArray.getInt(index, hVar.f3707i);
                        break;
                    case 11:
                        hVar.f3709k = typedArray.getFloat(index, hVar.f3709k);
                        break;
                    case 12:
                        hVar.f3710l = typedArray.getFloat(index, hVar.f3710l);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + a.get(index));
                        break;
                }
            }
            if (hVar.a == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public h() {
        this.f3666d = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap hashMap) {
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* renamed from: b */
    public d clone() {
        return new h().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        h hVar = (h) dVar;
        this.f3706h = hVar.f3706h;
        this.f3707i = hVar.f3707i;
        this.f3708j = hVar.f3708j;
        this.f3709k = hVar.f3709k;
        this.f3710l = Float.NaN;
        this.f3711m = hVar.f3711m;
        this.f3712n = hVar.f3712n;
        this.f3713o = hVar.f3713o;
        this.f3714p = hVar.f3714p;
        this.f3716r = hVar.f3716r;
        this.f3717s = hVar.f3717s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.E6));
    }

    public void m(int i4) {
        this.f3715q = i4;
    }

    public void n(String str, Object obj) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1127236479:
                if (str.equals("percentWidth")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1017587252:
                if (str.equals("percentHeight")) {
                    c2 = 2;
                    break;
                }
                break;
            case -827014263:
                if (str.equals("drawPath")) {
                    c2 = 3;
                    break;
                }
                break;
            case -200259324:
                if (str.equals("sizePercent")) {
                    c2 = 4;
                    break;
                }
                break;
            case 428090547:
                if (str.equals("percentX")) {
                    c2 = 5;
                    break;
                }
                break;
            case 428090548:
                if (str.equals("percentY")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                this.f3706h = obj.toString();
                return;
            case 1:
                this.f3709k = k(obj);
                return;
            case 2:
                this.f3710l = k(obj);
                return;
            case 3:
                this.f3708j = l(obj);
                return;
            case 4:
                float k4 = k(obj);
                this.f3709k = k4;
                this.f3710l = k4;
                return;
            case 5:
                this.f3711m = k(obj);
                return;
            case 6:
                this.f3712n = k(obj);
                return;
            default:
                return;
        }
    }
}
