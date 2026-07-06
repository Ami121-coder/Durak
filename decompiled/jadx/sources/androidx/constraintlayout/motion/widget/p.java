package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.badlogic.gdx.net.HttpStatus;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class p {
    private final MotionLayout a;

    /* renamed from: m, reason: collision with root package name */
    private MotionEvent f3838m;

    /* renamed from: p, reason: collision with root package name */
    private MotionLayout.f f3841p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f3842q;

    /* renamed from: r, reason: collision with root package name */
    final t f3843r;

    /* renamed from: s, reason: collision with root package name */
    float f3844s;

    /* renamed from: t, reason: collision with root package name */
    float f3845t;

    /* renamed from: b, reason: collision with root package name */
    androidx.constraintlayout.widget.g f3827b = null;

    /* renamed from: c, reason: collision with root package name */
    b f3828c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3829d = false;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f3830e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private b f3831f = null;

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f3832g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private SparseArray f3833h = new SparseArray();

    /* renamed from: i, reason: collision with root package name */
    private HashMap f3834i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private SparseIntArray f3835j = new SparseIntArray();

    /* renamed from: k, reason: collision with root package name */
    private int f3836k = HttpStatus.SC_BAD_REQUEST;

    /* renamed from: l, reason: collision with root package name */
    private int f3837l = 0;

    /* renamed from: n, reason: collision with root package name */
    private boolean f3839n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f3840o = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Interpolator {
        final /* synthetic */ s.c a;

        a(s.c cVar) {
            this.a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f4) {
            return (float) this.a.a(f4);
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        private int a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f3847b;

        /* renamed from: c, reason: collision with root package name */
        private int f3848c;

        /* renamed from: d, reason: collision with root package name */
        private int f3849d;

        /* renamed from: e, reason: collision with root package name */
        private int f3850e;

        /* renamed from: f, reason: collision with root package name */
        private String f3851f;

        /* renamed from: g, reason: collision with root package name */
        private int f3852g;

        /* renamed from: h, reason: collision with root package name */
        private int f3853h;

        /* renamed from: i, reason: collision with root package name */
        private float f3854i;

        /* renamed from: j, reason: collision with root package name */
        private final p f3855j;

        /* renamed from: k, reason: collision with root package name */
        private ArrayList f3856k;

        /* renamed from: l, reason: collision with root package name */
        private q f3857l;

        /* renamed from: m, reason: collision with root package name */
        private ArrayList f3858m;

        /* renamed from: n, reason: collision with root package name */
        private int f3859n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f3860o;

        /* renamed from: p, reason: collision with root package name */
        private int f3861p;

        /* renamed from: q, reason: collision with root package name */
        private int f3862q;

        /* renamed from: r, reason: collision with root package name */
        private int f3863r;

        /* loaded from: classes.dex */
        public static class a implements View.OnClickListener {

            /* renamed from: b, reason: collision with root package name */
            private final b f3864b;

            /* renamed from: c, reason: collision with root package name */
            int f3865c;

            /* renamed from: d, reason: collision with root package name */
            int f3866d;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f3865c = -1;
                this.f3866d = 17;
                this.f3864b = bVar;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.e.ca);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i4 = 0; i4 < indexCount; i4++) {
                    int index = obtainStyledAttributes.getIndex(i4);
                    if (index == androidx.constraintlayout.widget.e.ea) {
                        this.f3865c = obtainStyledAttributes.getResourceId(index, this.f3865c);
                    } else if (index == androidx.constraintlayout.widget.e.da) {
                        this.f3866d = obtainStyledAttributes.getInt(index, this.f3866d);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View] */
            public void a(MotionLayout motionLayout, int i4, b bVar) {
                int i5 = this.f3865c;
                MotionLayout motionLayout2 = motionLayout;
                if (i5 != -1) {
                    motionLayout2 = motionLayout.findViewById(i5);
                }
                if (motionLayout2 == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f3865c);
                    return;
                }
                int i6 = bVar.f3849d;
                int i7 = bVar.f3848c;
                if (i6 == -1) {
                    motionLayout2.setOnClickListener(this);
                    return;
                }
                int i8 = this.f3866d;
                boolean z4 = false;
                boolean z5 = ((i8 & 1) != 0 && i4 == i6) | ((i8 & 1) != 0 && i4 == i6) | ((i8 & 256) != 0 && i4 == i6) | ((i8 & 16) != 0 && i4 == i7);
                if ((i8 & 4096) != 0 && i4 == i7) {
                    z4 = true;
                }
                if (z5 || z4) {
                    motionLayout2.setOnClickListener(this);
                }
            }

            boolean b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.f3864b;
                if (bVar2 == bVar) {
                    return true;
                }
                int i4 = bVar2.f3848c;
                int i5 = this.f3864b.f3849d;
                if (i5 == -1) {
                    return motionLayout.F != i4;
                }
                int i6 = motionLayout.F;
                return i6 == i5 || i6 == i4;
            }

            public void c(MotionLayout motionLayout) {
                int i4 = this.f3865c;
                if (i4 == -1) {
                    return;
                }
                View findViewById = motionLayout.findViewById(i4);
                if (findViewById != null) {
                    findViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + this.f3865c);
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
            /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onClick(android.view.View r8) {
                /*
                    Method dump skipped, instructions count: 228
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.p.b.a.onClick(android.view.View):void");
            }
        }

        public b(int i4, p pVar, int i5, int i6) {
            this.a = -1;
            this.f3847b = false;
            this.f3848c = -1;
            this.f3849d = -1;
            this.f3850e = 0;
            this.f3851f = null;
            this.f3852g = -1;
            this.f3853h = HttpStatus.SC_BAD_REQUEST;
            this.f3854i = 0.0f;
            this.f3856k = new ArrayList();
            this.f3857l = null;
            this.f3858m = new ArrayList();
            this.f3859n = 0;
            this.f3860o = false;
            this.f3861p = -1;
            this.f3862q = 0;
            this.f3863r = 0;
            this.a = i4;
            this.f3855j = pVar;
            this.f3849d = i5;
            this.f3848c = i6;
            this.f3853h = pVar.f3836k;
            this.f3862q = pVar.f3837l;
        }

        b(p pVar, Context context, XmlPullParser xmlPullParser) {
            this.a = -1;
            this.f3847b = false;
            this.f3848c = -1;
            this.f3849d = -1;
            this.f3850e = 0;
            this.f3851f = null;
            this.f3852g = -1;
            this.f3853h = HttpStatus.SC_BAD_REQUEST;
            this.f3854i = 0.0f;
            this.f3856k = new ArrayList();
            this.f3857l = null;
            this.f3858m = new ArrayList();
            this.f3859n = 0;
            this.f3860o = false;
            this.f3861p = -1;
            this.f3862q = 0;
            this.f3863r = 0;
            this.f3853h = pVar.f3836k;
            this.f3862q = pVar.f3837l;
            this.f3855j = pVar;
            w(pVar, context, Xml.asAttributeSet(xmlPullParser));
        }

        b(p pVar, b bVar) {
            this.a = -1;
            this.f3847b = false;
            this.f3848c = -1;
            this.f3849d = -1;
            this.f3850e = 0;
            this.f3851f = null;
            this.f3852g = -1;
            this.f3853h = HttpStatus.SC_BAD_REQUEST;
            this.f3854i = 0.0f;
            this.f3856k = new ArrayList();
            this.f3857l = null;
            this.f3858m = new ArrayList();
            this.f3859n = 0;
            this.f3860o = false;
            this.f3861p = -1;
            this.f3862q = 0;
            this.f3863r = 0;
            this.f3855j = pVar;
            this.f3853h = pVar.f3836k;
            if (bVar != null) {
                this.f3861p = bVar.f3861p;
                this.f3850e = bVar.f3850e;
                this.f3851f = bVar.f3851f;
                this.f3852g = bVar.f3852g;
                this.f3853h = bVar.f3853h;
                this.f3856k = bVar.f3856k;
                this.f3854i = bVar.f3854i;
                this.f3862q = bVar.f3862q;
            }
        }

        private void v(p pVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = typedArray.getIndex(i4);
                if (index == androidx.constraintlayout.widget.e.ab) {
                    this.f3848c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3848c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        bVar.B(context, this.f3848c);
                        pVar.f3833h.append(this.f3848c, bVar);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f3848c = pVar.M(context, this.f3848c);
                    }
                } else if (index == androidx.constraintlayout.widget.e.bb) {
                    this.f3849d = typedArray.getResourceId(index, this.f3849d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f3849d);
                    if ("layout".equals(resourceTypeName2)) {
                        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
                        bVar2.B(context, this.f3849d);
                        pVar.f3833h.append(this.f3849d, bVar2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f3849d = pVar.M(context, this.f3849d);
                    }
                } else if (index == androidx.constraintlayout.widget.e.eb) {
                    int i5 = typedArray.peekValue(index).type;
                    if (i5 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f3852g = resourceId;
                        if (resourceId != -1) {
                            this.f3850e = -2;
                        }
                    } else if (i5 == 3) {
                        String string = typedArray.getString(index);
                        this.f3851f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f3852g = typedArray.getResourceId(index, -1);
                                this.f3850e = -2;
                            } else {
                                this.f3850e = -1;
                            }
                        }
                    } else {
                        this.f3850e = typedArray.getInteger(index, this.f3850e);
                    }
                } else if (index == androidx.constraintlayout.widget.e.cb) {
                    int i6 = typedArray.getInt(index, this.f3853h);
                    this.f3853h = i6;
                    if (i6 < 8) {
                        this.f3853h = 8;
                    }
                } else if (index == androidx.constraintlayout.widget.e.gb) {
                    this.f3854i = typedArray.getFloat(index, this.f3854i);
                } else if (index == androidx.constraintlayout.widget.e.Za) {
                    this.f3859n = typedArray.getInteger(index, this.f3859n);
                } else if (index == androidx.constraintlayout.widget.e.Ya) {
                    this.a = typedArray.getResourceId(index, this.a);
                } else if (index == androidx.constraintlayout.widget.e.hb) {
                    this.f3860o = typedArray.getBoolean(index, this.f3860o);
                } else if (index == androidx.constraintlayout.widget.e.fb) {
                    this.f3861p = typedArray.getInteger(index, -1);
                } else if (index == androidx.constraintlayout.widget.e.db) {
                    this.f3862q = typedArray.getInteger(index, 0);
                } else if (index == androidx.constraintlayout.widget.e.ib) {
                    this.f3863r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f3849d == -1) {
                this.f3847b = true;
            }
        }

        private void w(p pVar, Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.Xa);
            v(pVar, context, obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }

        public int A() {
            return this.f3849d;
        }

        public q B() {
            return this.f3857l;
        }

        public boolean C() {
            return !this.f3860o;
        }

        public boolean D(int i4) {
            return (i4 & this.f3863r) != 0;
        }

        public void E(int i4) {
            this.f3853h = Math.max(i4, 8);
        }

        public void F(int i4, String str, int i5) {
            this.f3850e = i4;
            this.f3851f = str;
            this.f3852g = i5;
        }

        public void G(int i4) {
            q B = B();
            if (B != null) {
                B.y(i4);
            }
        }

        public void H(int i4) {
            this.f3861p = i4;
        }

        public void t(g gVar) {
            this.f3856k.add(gVar);
        }

        public void u(Context context, XmlPullParser xmlPullParser) {
            this.f3858m.add(new a(context, this, xmlPullParser));
        }

        public int x() {
            return this.f3859n;
        }

        public int y() {
            return this.f3848c;
        }

        public int z() {
            return this.f3862q;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Context context, MotionLayout motionLayout, int i4) {
        this.a = motionLayout;
        this.f3843r = new t(motionLayout);
        K(context, i4);
        SparseArray sparseArray = this.f3833h;
        int i5 = androidx.constraintlayout.widget.d.a;
        sparseArray.put(i5, new androidx.constraintlayout.widget.b());
        this.f3834i.put("motion_base", Integer.valueOf(i5));
    }

    private boolean I(int i4) {
        int i5 = this.f3835j.get(i4);
        int size = this.f3835j.size();
        while (i5 > 0) {
            if (i5 == i4) {
                return true;
            }
            int i6 = size - 1;
            if (size < 0) {
                return true;
            }
            i5 = this.f3835j.get(i5);
            size = i6;
        }
        return false;
    }

    private boolean J() {
        return this.f3841p != null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0022. Please report as an issue. */
    private void K(Context context, int i4) {
        XmlResourceParser xml = context.getResources().getXml(i4);
        try {
            int eventType = xml.getEventType();
            b bVar = null;
            while (true) {
                char c2 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c2 = 5;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                c2 = '\b';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -687739768:
                            if (name.equals("Include")) {
                                c2 = 7;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                c2 = '\t';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 312750793:
                            if (name.equals("OnClick")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1942574248:
                            if (name.equals("include")) {
                                c2 = 6;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            O(context, xml);
                            break;
                        case 1:
                            ArrayList arrayList = this.f3830e;
                            bVar = new b(this, context, xml);
                            arrayList.add(bVar);
                            if (this.f3828c == null && !bVar.f3847b) {
                                this.f3828c = bVar;
                                if (bVar.f3857l != null) {
                                    this.f3828c.f3857l.x(this.f3842q);
                                }
                            }
                            if (!bVar.f3847b) {
                                break;
                            } else {
                                if (bVar.f3848c == -1) {
                                    this.f3831f = bVar;
                                } else {
                                    this.f3832g.add(bVar);
                                }
                                this.f3830e.remove(bVar);
                                break;
                            }
                        case 2:
                            if (bVar == null) {
                                Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i4) + ".xml:" + xml.getLineNumber() + ")");
                            }
                            if (bVar == null) {
                                break;
                            } else {
                                bVar.f3857l = new q(context, this.a, xml);
                                break;
                            }
                        case 3:
                            if (bVar != null && !this.a.isInEditMode()) {
                                bVar.u(context, xml);
                                break;
                            }
                            break;
                        case 4:
                            this.f3827b = new androidx.constraintlayout.widget.g(context, xml);
                            break;
                        case 5:
                            L(context, xml);
                            break;
                        case 6:
                        case 7:
                            N(context, xml);
                            break;
                        case '\b':
                            g gVar = new g(context, xml);
                            if (bVar == null) {
                                break;
                            } else {
                                bVar.f3856k.add(gVar);
                                break;
                            }
                        case '\t':
                            this.f3843r.a(new s(context, xml));
                            break;
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e4) {
            Log.e("MotionScene", "Error parsing resource: " + i4, e4);
        } catch (XmlPullParserException e5) {
            Log.e("MotionScene", "Error parsing resource: " + i4, e5);
        }
    }

    private int L(Context context, XmlPullParser xmlPullParser) {
        char c2;
        char c4;
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.P(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int i4 = -1;
        int i5 = -1;
        for (int i6 = 0; i6 < attributeCount; i6++) {
            String attributeName = xmlPullParser.getAttributeName(i6);
            String attributeValue = xmlPullParser.getAttributeValue(i6);
            attributeName.hashCode();
            switch (attributeName.hashCode()) {
                case -1496482599:
                    if (attributeName.equals("deriveConstraintsFrom")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1153153640:
                    if (attributeName.equals("constraintRotate")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 973381616:
                    if (attributeName.equals("stateLabels")) {
                        c2 = 3;
                        break;
                    }
                    break;
            }
            c2 = 65535;
            switch (c2) {
                case 0:
                    i5 = r(context, attributeValue);
                    break;
                case 1:
                    try {
                        bVar.f4167e = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.hashCode();
                        switch (attributeValue.hashCode()) {
                            case -768416914:
                                if (attributeValue.equals("x_left")) {
                                    c4 = 0;
                                    break;
                                }
                                break;
                            case 3317767:
                                if (attributeValue.equals("left")) {
                                    c4 = 1;
                                    break;
                                }
                                break;
                            case 3387192:
                                if (attributeValue.equals("none")) {
                                    c4 = 2;
                                    break;
                                }
                                break;
                            case 108511772:
                                if (attributeValue.equals("right")) {
                                    c4 = 3;
                                    break;
                                }
                                break;
                            case 1954540437:
                                if (attributeValue.equals("x_right")) {
                                    c4 = 4;
                                    break;
                                }
                                break;
                        }
                        c4 = 65535;
                        switch (c4) {
                            case 0:
                                bVar.f4167e = 4;
                                break;
                            case 1:
                                bVar.f4167e = 2;
                                break;
                            case 2:
                                bVar.f4167e = 0;
                                break;
                            case 3:
                                bVar.f4167e = 1;
                                break;
                            case 4:
                                bVar.f4167e = 3;
                                break;
                        }
                    }
                    break;
                case 2:
                    i4 = r(context, attributeValue);
                    this.f3834i.put(a0(attributeValue), Integer.valueOf(i4));
                    bVar.f4164b = androidx.constraintlayout.motion.widget.a.c(context, i4);
                    break;
                case 3:
                    bVar.Q(attributeValue);
                    break;
            }
        }
        if (i4 != -1) {
            if (this.a.f3582a0 != 0) {
                bVar.R(true);
            }
            bVar.C(context, xmlPullParser);
            if (i5 != -1) {
                this.f3835j.put(i4, i5);
            }
            this.f3833h.put(i4, bVar);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int M(Context context, int i4) {
        XmlResourceParser xml = context.getResources().getXml(i4);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return L(context, xml);
                }
            }
            return -1;
        } catch (IOException e4) {
            Log.e("MotionScene", "Error parsing resource: " + i4, e4);
            return -1;
        } catch (XmlPullParserException e5) {
            Log.e("MotionScene", "Error parsing resource: " + i4, e5);
            return -1;
        }
    }

    private void N(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.e.Fb);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = obtainStyledAttributes.getIndex(i4);
            if (index == androidx.constraintlayout.widget.e.Gb) {
                M(context, obtainStyledAttributes.getResourceId(index, -1));
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void O(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.e.V9);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = obtainStyledAttributes.getIndex(i4);
            if (index == androidx.constraintlayout.widget.e.W9) {
                int i5 = obtainStyledAttributes.getInt(index, this.f3836k);
                this.f3836k = i5;
                if (i5 < 8) {
                    this.f3836k = 8;
                }
            } else if (index == androidx.constraintlayout.widget.e.X9) {
                this.f3837l = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void S(int i4, MotionLayout motionLayout) {
        androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) this.f3833h.get(i4);
        bVar.f4165c = bVar.f4164b;
        int i5 = this.f3835j.get(i4);
        if (i5 > 0) {
            S(i5, motionLayout);
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) this.f3833h.get(i5);
            if (bVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + androidx.constraintlayout.motion.widget.a.c(this.a.getContext(), i5));
                return;
            }
            bVar.f4165c += "/" + bVar2.f4165c;
            bVar.K(bVar2);
        } else {
            bVar.f4165c += "  layout";
            bVar.J(motionLayout);
        }
        bVar.h(bVar);
    }

    public static String a0(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        return indexOf < 0 ? str : str.substring(indexOf + 1);
    }

    private int r(Context context, String str) {
        int i4;
        if (str.contains("/")) {
            i4 = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            i4 = -1;
        }
        if (i4 != -1) {
            return i4;
        }
        if (str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e("MotionScene", "error in parsing id");
        return i4;
    }

    private int y(int i4) {
        int c2;
        androidx.constraintlayout.widget.g gVar = this.f3827b;
        return (gVar == null || (c2 = gVar.c(i4, -1, -1)) == -1) ? i4 : c2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float A() {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return 0.0f;
        }
        return this.f3828c.f3857l.l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float B() {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return 0.0f;
        }
        return this.f3828c.f3857l.m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float C() {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return 0.0f;
        }
        return this.f3828c.f3857l.n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float D() {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return 0.0f;
        }
        return this.f3828c.f3857l.o();
    }

    public float E() {
        b bVar = this.f3828c;
        if (bVar != null) {
            return bVar.f3854i;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int F() {
        b bVar = this.f3828c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f3849d;
    }

    public b G(int i4) {
        Iterator it = this.f3830e.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.a == i4) {
                return bVar;
            }
        }
        return null;
    }

    public List H(int i4) {
        int y4 = y(i4);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f3830e.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f3849d == y4 || bVar.f3848c == y4) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void P(float f4, float f5) {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return;
        }
        this.f3828c.f3857l.u(f4, f5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q(float f4, float f5) {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return;
        }
        this.f3828c.f3857l.v(f4, f5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(MotionEvent motionEvent, int i4, MotionLayout motionLayout) {
        MotionLayout.f fVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f3841p == null) {
            this.f3841p = this.a.v0();
        }
        this.f3841p.a(motionEvent);
        if (i4 != -1) {
            int action = motionEvent.getAction();
            boolean z4 = false;
            if (action == 0) {
                this.f3844s = motionEvent.getRawX();
                this.f3845t = motionEvent.getRawY();
                this.f3838m = motionEvent;
                this.f3839n = false;
                if (this.f3828c.f3857l != null) {
                    RectF f4 = this.f3828c.f3857l.f(this.a, rectF);
                    if (f4 != null && !f4.contains(this.f3838m.getX(), this.f3838m.getY())) {
                        this.f3838m = null;
                        this.f3839n = true;
                        return;
                    }
                    RectF p4 = this.f3828c.f3857l.p(this.a, rectF);
                    if (p4 == null || p4.contains(this.f3838m.getX(), this.f3838m.getY())) {
                        this.f3840o = false;
                    } else {
                        this.f3840o = true;
                    }
                    this.f3828c.f3857l.w(this.f3844s, this.f3845t);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f3839n) {
                float rawY = motionEvent.getRawY() - this.f3845t;
                float rawX = motionEvent.getRawX() - this.f3844s;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f3838m) == null) {
                    return;
                }
                b i5 = i(i4, rawX, rawY, motionEvent2);
                if (i5 != null) {
                    motionLayout.setTransition(i5);
                    RectF p5 = this.f3828c.f3857l.p(this.a, rectF);
                    if (p5 != null && !p5.contains(this.f3838m.getX(), this.f3838m.getY())) {
                        z4 = true;
                    }
                    this.f3840o = z4;
                    this.f3828c.f3857l.z(this.f3844s, this.f3845t);
                }
            }
        }
        if (this.f3839n) {
            return;
        }
        b bVar = this.f3828c;
        if (bVar != null && bVar.f3857l != null && !this.f3840o) {
            this.f3828c.f3857l.s(motionEvent, this.f3841p, i4, this);
        }
        this.f3844s = motionEvent.getRawX();
        this.f3845t = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (fVar = this.f3841p) == null) {
            return;
        }
        fVar.d();
        this.f3841p = null;
        int i6 = motionLayout.F;
        if (i6 != -1) {
            h(motionLayout, i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(MotionLayout motionLayout) {
        for (int i4 = 0; i4 < this.f3833h.size(); i4++) {
            int keyAt = this.f3833h.keyAt(i4);
            if (I(keyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            S(keyAt, motionLayout);
        }
    }

    public void U(int i4, androidx.constraintlayout.widget.b bVar) {
        this.f3833h.put(i4, bVar);
    }

    public void V(int i4) {
        b bVar = this.f3828c;
        if (bVar != null) {
            bVar.E(i4);
        } else {
            this.f3836k = i4;
        }
    }

    public void W(boolean z4) {
        this.f3842q = z4;
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return;
        }
        this.f3828c.f3857l.x(this.f3842q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r2 != (-1)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void X(int r7, int r8) {
        /*
            r6 = this;
            androidx.constraintlayout.widget.g r0 = r6.f3827b
            r1 = -1
            if (r0 == 0) goto L18
            int r0 = r0.c(r7, r1, r1)
            if (r0 == r1) goto Lc
            goto Ld
        Lc:
            r0 = r7
        Ld:
            androidx.constraintlayout.widget.g r2 = r6.f3827b
            int r2 = r2.c(r8, r1, r1)
            if (r2 == r1) goto L16
            goto L1a
        L16:
            r2 = r8
            goto L1a
        L18:
            r0 = r7
            goto L16
        L1a:
            androidx.constraintlayout.motion.widget.p$b r3 = r6.f3828c
            if (r3 == 0) goto L2d
            int r3 = androidx.constraintlayout.motion.widget.p.b.a(r3)
            if (r3 != r8) goto L2d
            androidx.constraintlayout.motion.widget.p$b r3 = r6.f3828c
            int r3 = androidx.constraintlayout.motion.widget.p.b.c(r3)
            if (r3 != r7) goto L2d
            return
        L2d:
            java.util.ArrayList r3 = r6.f3830e
            java.util.Iterator r3 = r3.iterator()
        L33:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L6d
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.p$b r4 = (androidx.constraintlayout.motion.widget.p.b) r4
            int r5 = androidx.constraintlayout.motion.widget.p.b.a(r4)
            if (r5 != r2) goto L4b
            int r5 = androidx.constraintlayout.motion.widget.p.b.c(r4)
            if (r5 == r0) goto L57
        L4b:
            int r5 = androidx.constraintlayout.motion.widget.p.b.a(r4)
            if (r5 != r8) goto L33
            int r5 = androidx.constraintlayout.motion.widget.p.b.c(r4)
            if (r5 != r7) goto L33
        L57:
            r6.f3828c = r4
            if (r4 == 0) goto L6c
            androidx.constraintlayout.motion.widget.q r7 = androidx.constraintlayout.motion.widget.p.b.l(r4)
            if (r7 == 0) goto L6c
            androidx.constraintlayout.motion.widget.p$b r7 = r6.f3828c
            androidx.constraintlayout.motion.widget.q r7 = androidx.constraintlayout.motion.widget.p.b.l(r7)
            boolean r8 = r6.f3842q
            r7.x(r8)
        L6c:
            return
        L6d:
            androidx.constraintlayout.motion.widget.p$b r7 = r6.f3831f
            java.util.ArrayList r3 = r6.f3832g
            java.util.Iterator r3 = r3.iterator()
        L75:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L89
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.p$b r4 = (androidx.constraintlayout.motion.widget.p.b) r4
            int r5 = androidx.constraintlayout.motion.widget.p.b.a(r4)
            if (r5 != r8) goto L75
            r7 = r4
            goto L75
        L89:
            androidx.constraintlayout.motion.widget.p$b r8 = new androidx.constraintlayout.motion.widget.p$b
            r8.<init>(r6, r7)
            androidx.constraintlayout.motion.widget.p.b.d(r8, r0)
            androidx.constraintlayout.motion.widget.p.b.b(r8, r2)
            if (r0 == r1) goto L9b
            java.util.ArrayList r7 = r6.f3830e
            r7.add(r8)
        L9b:
            r6.f3828c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.p.X(int, int):void");
    }

    public void Y(b bVar) {
        this.f3828c = bVar;
        if (bVar == null || bVar.f3857l == null) {
            return;
        }
        this.f3828c.f3857l.x(this.f3842q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z() {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return;
        }
        this.f3828c.f3857l.A();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b0() {
        Iterator it = this.f3830e.iterator();
        while (it.hasNext()) {
            if (((b) it.next()).f3857l != null) {
                return true;
            }
        }
        b bVar = this.f3828c;
        return (bVar == null || bVar.f3857l == null) ? false : true;
    }

    public void c0(int i4, View... viewArr) {
        this.f3843r.i(i4, viewArr);
    }

    public void f(MotionLayout motionLayout, int i4) {
        Iterator it = this.f3830e.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f3858m.size() > 0) {
                Iterator it2 = bVar.f3858m.iterator();
                while (it2.hasNext()) {
                    ((b.a) it2.next()).c(motionLayout);
                }
            }
        }
        Iterator it3 = this.f3832g.iterator();
        while (it3.hasNext()) {
            b bVar2 = (b) it3.next();
            if (bVar2.f3858m.size() > 0) {
                Iterator it4 = bVar2.f3858m.iterator();
                while (it4.hasNext()) {
                    ((b.a) it4.next()).c(motionLayout);
                }
            }
        }
        Iterator it5 = this.f3830e.iterator();
        while (it5.hasNext()) {
            b bVar3 = (b) it5.next();
            if (bVar3.f3858m.size() > 0) {
                Iterator it6 = bVar3.f3858m.iterator();
                while (it6.hasNext()) {
                    ((b.a) it6.next()).a(motionLayout, i4, bVar3);
                }
            }
        }
        Iterator it7 = this.f3832g.iterator();
        while (it7.hasNext()) {
            b bVar4 = (b) it7.next();
            if (bVar4.f3858m.size() > 0) {
                Iterator it8 = bVar4.f3858m.iterator();
                while (it8.hasNext()) {
                    ((b.a) it8.next()).a(motionLayout, i4, bVar4);
                }
            }
        }
    }

    public boolean g(int i4, m mVar) {
        return this.f3843r.d(i4, mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(MotionLayout motionLayout, int i4) {
        b bVar;
        if (J() || this.f3829d) {
            return false;
        }
        Iterator it = this.f3830e.iterator();
        while (it.hasNext()) {
            b bVar2 = (b) it.next();
            if (bVar2.f3859n != 0 && ((bVar = this.f3828c) != bVar2 || !bVar.D(2))) {
                if (i4 == bVar2.f3849d && (bVar2.f3859n == 4 || bVar2.f3859n == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f3859n == 4) {
                        motionLayout.F0();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.h0(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState);
                        motionLayout.w0();
                    }
                    return true;
                }
                if (i4 == bVar2.f3848c && (bVar2.f3859n == 3 || bVar2.f3859n == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f3859n == 3) {
                        motionLayout.H0();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.h0(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState2);
                        motionLayout.w0();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public b i(int i4, float f4, float f5, MotionEvent motionEvent) {
        if (i4 == -1) {
            return this.f3828c;
        }
        List<b> H = H(i4);
        RectF rectF = new RectF();
        float f6 = 0.0f;
        b bVar = null;
        for (b bVar2 : H) {
            if (!bVar2.f3860o && bVar2.f3857l != null) {
                bVar2.f3857l.x(this.f3842q);
                RectF p4 = bVar2.f3857l.p(this.a, rectF);
                if (p4 == null || motionEvent == null || p4.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF f7 = bVar2.f3857l.f(this.a, rectF);
                    if (f7 == null || motionEvent == null || f7.contains(motionEvent.getX(), motionEvent.getY())) {
                        float a3 = bVar2.f3857l.a(f4, f5);
                        if (bVar2.f3857l.f3877l && motionEvent != null) {
                            a3 = ((float) (Math.atan2(f5 + r10, f4 + r9) - Math.atan2(motionEvent.getX() - bVar2.f3857l.f3874i, motionEvent.getY() - bVar2.f3857l.f3875j))) * 10.0f;
                        }
                        float f8 = a3 * (bVar2.f3848c == i4 ? -1.0f : 1.1f);
                        if (f8 > f6) {
                            bVar = bVar2;
                            f6 = f8;
                        }
                    }
                }
            }
        }
        return bVar;
    }

    public int j() {
        b bVar = this.f3828c;
        if (bVar != null) {
            return bVar.f3861p;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return 0;
        }
        return this.f3828c.f3857l.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.constraintlayout.widget.b l(int i4) {
        return m(i4, -1, -1);
    }

    androidx.constraintlayout.widget.b m(int i4, int i5, int i6) {
        int c2;
        androidx.constraintlayout.widget.g gVar = this.f3827b;
        if (gVar != null && (c2 = gVar.c(i4, i5, i6)) != -1) {
            i4 = c2;
        }
        if (this.f3833h.get(i4) != null) {
            return (androidx.constraintlayout.widget.b) this.f3833h.get(i4);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + androidx.constraintlayout.motion.widget.a.c(this.a.getContext(), i4) + " In MotionScene");
        SparseArray sparseArray = this.f3833h;
        return (androidx.constraintlayout.widget.b) sparseArray.get(sparseArray.keyAt(0));
    }

    public int[] n() {
        int size = this.f3833h.size();
        int[] iArr = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr[i4] = this.f3833h.keyAt(i4);
        }
        return iArr;
    }

    public ArrayList o() {
        return this.f3830e;
    }

    public int p() {
        b bVar = this.f3828c;
        return bVar != null ? bVar.f3853h : this.f3836k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int q() {
        b bVar = this.f3828c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f3848c;
    }

    public Interpolator s() {
        int i4 = this.f3828c.f3850e;
        if (i4 == -2) {
            return AnimationUtils.loadInterpolator(this.a.getContext(), this.f3828c.f3852g);
        }
        if (i4 == -1) {
            return new a(s.c.c(this.f3828c.f3851f));
        }
        if (i4 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i4 == 1) {
            return new AccelerateInterpolator();
        }
        if (i4 == 2) {
            return new DecelerateInterpolator();
        }
        if (i4 == 4) {
            return new BounceInterpolator();
        }
        if (i4 == 5) {
            return new OvershootInterpolator();
        }
        if (i4 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public void t(m mVar) {
        b bVar = this.f3828c;
        if (bVar != null) {
            Iterator it = bVar.f3856k.iterator();
            while (it.hasNext()) {
                ((g) it.next()).b(mVar);
            }
        } else {
            b bVar2 = this.f3831f;
            if (bVar2 != null) {
                Iterator it2 = bVar2.f3856k.iterator();
                while (it2.hasNext()) {
                    ((g) it2.next()).b(mVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float u() {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return 0.0f;
        }
        return this.f3828c.f3857l.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float v() {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return 0.0f;
        }
        return this.f3828c.f3857l.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean w() {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return false;
        }
        return this.f3828c.f3857l.i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float x(float f4, float f5) {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return 0.0f;
        }
        return this.f3828c.f3857l.j(f4, f5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int z() {
        b bVar = this.f3828c;
        if (bVar == null || bVar.f3857l == null) {
            return 0;
        }
        return this.f3828c.f3857l.k();
    }
}
