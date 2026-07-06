package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.e;
import java.util.Arrays;

/* loaded from: classes.dex */
public class CircularFlow extends VirtualLayout {

    /* renamed from: w, reason: collision with root package name */
    private static int f3525w;

    /* renamed from: x, reason: collision with root package name */
    private static float f3526x;

    /* renamed from: m, reason: collision with root package name */
    ConstraintLayout f3527m;

    /* renamed from: n, reason: collision with root package name */
    int f3528n;

    /* renamed from: o, reason: collision with root package name */
    private float[] f3529o;

    /* renamed from: p, reason: collision with root package name */
    private int[] f3530p;

    /* renamed from: q, reason: collision with root package name */
    private int f3531q;

    /* renamed from: r, reason: collision with root package name */
    private int f3532r;

    /* renamed from: s, reason: collision with root package name */
    private String f3533s;

    /* renamed from: t, reason: collision with root package name */
    private String f3534t;

    /* renamed from: u, reason: collision with root package name */
    private Float f3535u;

    /* renamed from: v, reason: collision with root package name */
    private Integer f3536v;

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
    }

    private void A() {
        this.f3527m = (ConstraintLayout) getParent();
        for (int i4 = 0; i4 < this.f4047c; i4++) {
            View p4 = this.f3527m.p(this.f4046b[i4]);
            if (p4 != null) {
                int i5 = f3525w;
                float f4 = f3526x;
                int[] iArr = this.f3530p;
                if (iArr == null || i4 >= iArr.length) {
                    Integer num = this.f3536v;
                    if (num == null || num.intValue() == -1) {
                        Log.e("CircularFlow", "Added radius to view with id: " + ((String) this.f4054j.get(Integer.valueOf(p4.getId()))));
                    } else {
                        this.f3531q++;
                        if (this.f3530p == null) {
                            this.f3530p = new int[1];
                        }
                        int[] radius = getRadius();
                        this.f3530p = radius;
                        radius[this.f3531q - 1] = i5;
                    }
                } else {
                    i5 = iArr[i4];
                }
                float[] fArr = this.f3529o;
                if (fArr == null || i4 >= fArr.length) {
                    Float f5 = this.f3535u;
                    if (f5 == null || f5.floatValue() == -1.0f) {
                        Log.e("CircularFlow", "Added angle to view with id: " + ((String) this.f4054j.get(Integer.valueOf(p4.getId()))));
                    } else {
                        this.f3532r++;
                        if (this.f3529o == null) {
                            this.f3529o = new float[1];
                        }
                        float[] angles = getAngles();
                        this.f3529o = angles;
                        angles[this.f3532r - 1] = f4;
                    }
                } else {
                    f4 = fArr[i4];
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) p4.getLayoutParams();
                layoutParams.f4113r = f4;
                layoutParams.f4109p = this.f3528n;
                layoutParams.f4111q = i5;
                p4.setLayoutParams(layoutParams);
            }
        }
        h();
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i4 = 0;
        this.f3532r = 0;
        while (true) {
            int indexOf = str.indexOf(44, i4);
            if (indexOf == -1) {
                y(str.substring(i4).trim());
                return;
            } else {
                y(str.substring(i4, indexOf).trim());
                i4 = indexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i4 = 0;
        this.f3531q = 0;
        while (true) {
            int indexOf = str.indexOf(44, i4);
            if (indexOf == -1) {
                z(str.substring(i4).trim());
                return;
            } else {
                z(str.substring(i4, indexOf).trim());
                i4 = indexOf + 1;
            }
        }
    }

    private void y(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.f4048d == null || (fArr = this.f3529o) == null) {
            return;
        }
        if (this.f3532r + 1 > fArr.length) {
            this.f3529o = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.f3529o[this.f3532r] = Integer.parseInt(str);
        this.f3532r++;
    }

    private void z(String str) {
        int[] iArr;
        if (str == null || str.length() == 0 || this.f4048d == null || (iArr = this.f3530p) == null) {
            return;
        }
        if (this.f3531q + 1 > iArr.length) {
            this.f3530p = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.f3530p[this.f3531q] = (int) (Integer.parseInt(str) * this.f4048d.getResources().getDisplayMetrics().density);
        this.f3531q++;
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.f3529o, this.f3532r);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.f3530p, this.f3531q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f4288f1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.B1) {
                    this.f3528n = obtainStyledAttributes.getResourceId(index, 0);
                } else if (index == e.f4374x1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f3533s = string;
                    setAngles(string);
                } else if (index == e.A1) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f3534t = string2;
                    setRadius(string2);
                } else if (index == e.y1) {
                    Float valueOf = Float.valueOf(obtainStyledAttributes.getFloat(index, f3526x));
                    this.f3535u = valueOf;
                    setDefaultAngle(valueOf.floatValue());
                } else if (index == e.z1) {
                    Integer valueOf2 = Integer.valueOf(obtainStyledAttributes.getDimensionPixelSize(index, f3525w));
                    this.f3536v = valueOf2;
                    setDefaultRadius(valueOf2.intValue());
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f3533s;
        if (str != null) {
            this.f3529o = new float[1];
            setAngles(str);
        }
        String str2 = this.f3534t;
        if (str2 != null) {
            this.f3530p = new int[1];
            setRadius(str2);
        }
        Float f4 = this.f3535u;
        if (f4 != null) {
            setDefaultAngle(f4.floatValue());
        }
        Integer num = this.f3536v;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        A();
    }

    public void setDefaultAngle(float f4) {
        f3526x = f4;
    }

    public void setDefaultRadius(int i4) {
        f3525w = i4;
    }
}
