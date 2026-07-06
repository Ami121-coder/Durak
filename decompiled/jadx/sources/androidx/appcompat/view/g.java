package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.p0;
import androidx.appcompat.widget.z;
import androidx.core.view.a0;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import g.j;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class g extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    static final Class[] f2274e;

    /* renamed from: f, reason: collision with root package name */
    static final Class[] f2275f;
    final Object[] a;

    /* renamed from: b, reason: collision with root package name */
    final Object[] f2276b;

    /* renamed from: c, reason: collision with root package name */
    Context f2277c;

    /* renamed from: d, reason: collision with root package name */
    private Object f2278d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c, reason: collision with root package name */
        private static final Class[] f2279c = {MenuItem.class};
        private Object a;

        /* renamed from: b, reason: collision with root package name */
        private Method f2280b;

        public a(Object obj, String str) {
            this.a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f2280b = cls.getMethod(str, f2279c);
            } catch (Exception e4) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e4);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f2280b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f2280b.invoke(this.a, menuItem)).booleanValue();
                }
                this.f2280b.invoke(this.a, menuItem);
                return true;
            } catch (Exception e4) {
                throw new RuntimeException(e4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b {
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;
        private Menu a;

        /* renamed from: b, reason: collision with root package name */
        private int f2281b;

        /* renamed from: c, reason: collision with root package name */
        private int f2282c;

        /* renamed from: d, reason: collision with root package name */
        private int f2283d;

        /* renamed from: e, reason: collision with root package name */
        private int f2284e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f2285f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f2286g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f2287h;

        /* renamed from: i, reason: collision with root package name */
        private int f2288i;

        /* renamed from: j, reason: collision with root package name */
        private int f2289j;

        /* renamed from: k, reason: collision with root package name */
        private CharSequence f2290k;

        /* renamed from: l, reason: collision with root package name */
        private CharSequence f2291l;

        /* renamed from: m, reason: collision with root package name */
        private int f2292m;

        /* renamed from: n, reason: collision with root package name */
        private char f2293n;

        /* renamed from: o, reason: collision with root package name */
        private int f2294o;

        /* renamed from: p, reason: collision with root package name */
        private char f2295p;

        /* renamed from: q, reason: collision with root package name */
        private int f2296q;

        /* renamed from: r, reason: collision with root package name */
        private int f2297r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f2298s;

        /* renamed from: t, reason: collision with root package name */
        private boolean f2299t;

        /* renamed from: u, reason: collision with root package name */
        private boolean f2300u;

        /* renamed from: v, reason: collision with root package name */
        private int f2301v;

        /* renamed from: w, reason: collision with root package name */
        private int f2302w;

        /* renamed from: x, reason: collision with root package name */
        private String f2303x;

        /* renamed from: y, reason: collision with root package name */
        private String f2304y;

        /* renamed from: z, reason: collision with root package name */
        private String f2305z;

        public b(Menu menu) {
            this.a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private Object e(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f2277c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e4) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e4);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z4 = false;
            menuItem.setChecked(this.f2298s).setVisible(this.f2299t).setEnabled(this.f2300u).setCheckable(this.f2297r >= 1).setTitleCondensed(this.f2291l).setIcon(this.f2292m);
            int i4 = this.f2301v;
            if (i4 >= 0) {
                menuItem.setShowAsAction(i4);
            }
            if (this.f2305z != null) {
                if (g.this.f2277c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f2305z));
            }
            if (this.f2297r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof l.c) {
                    ((l.c) menuItem).h(true);
                }
            }
            String str = this.f2303x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f2274e, g.this.a));
                z4 = true;
            }
            int i5 = this.f2302w;
            if (i5 > 0) {
                if (z4) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i5);
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                a0.a(menuItem, bVar);
            }
            a0.c(menuItem, this.B);
            a0.g(menuItem, this.C);
            a0.b(menuItem, this.f2293n, this.f2294o);
            a0.f(menuItem, this.f2295p, this.f2296q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                a0.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                a0.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f2287h = true;
            i(this.a.add(this.f2281b, this.f2288i, this.f2289j, this.f2290k));
        }

        public SubMenu b() {
            this.f2287h = true;
            SubMenu addSubMenu = this.a.addSubMenu(this.f2281b, this.f2288i, this.f2289j, this.f2290k);
            i(addSubMenu.getItem());
            return addSubMenu;
        }

        public boolean d() {
            return this.f2287h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = g.this.f2277c.obtainStyledAttributes(attributeSet, j.f9256q1);
            this.f2281b = obtainStyledAttributes.getResourceId(j.f9265s1, 0);
            this.f2282c = obtainStyledAttributes.getInt(j.f9275u1, 0);
            this.f2283d = obtainStyledAttributes.getInt(j.f9279v1, 0);
            this.f2284e = obtainStyledAttributes.getInt(j.w1, 0);
            this.f2285f = obtainStyledAttributes.getBoolean(j.f9270t1, true);
            this.f2286g = obtainStyledAttributes.getBoolean(j.f9260r1, true);
            obtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            p0 t4 = p0.t(g.this.f2277c, attributeSet, j.f9287x1);
            this.f2288i = t4.m(j.A1, 0);
            this.f2289j = (t4.j(j.D1, this.f2282c) & (-65536)) | (t4.j(j.E1, this.f2283d) & MeshBuilder.MAX_INDEX);
            this.f2290k = t4.o(j.F1);
            this.f2291l = t4.o(j.G1);
            this.f2292m = t4.m(j.y1, 0);
            this.f2293n = c(t4.n(j.H1));
            this.f2294o = t4.j(j.O1, 4096);
            this.f2295p = c(t4.n(j.I1));
            this.f2296q = t4.j(j.S1, 4096);
            int i4 = j.J1;
            if (t4.r(i4)) {
                this.f2297r = t4.a(i4, false) ? 1 : 0;
            } else {
                this.f2297r = this.f2284e;
            }
            this.f2298s = t4.a(j.B1, false);
            this.f2299t = t4.a(j.C1, this.f2285f);
            this.f2300u = t4.a(j.z1, this.f2286g);
            this.f2301v = t4.j(j.T1, -1);
            this.f2305z = t4.n(j.K1);
            this.f2302w = t4.m(j.L1, 0);
            this.f2303x = t4.n(j.N1);
            String n4 = t4.n(j.M1);
            this.f2304y = n4;
            boolean z4 = n4 != null;
            if (z4 && this.f2302w == 0 && this.f2303x == null) {
                this.A = (androidx.core.view.b) e(n4, g.f2275f, g.this.f2276b);
            } else {
                if (z4) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = t4.o(j.P1);
            this.C = t4.o(j.U1);
            int i5 = j.R1;
            if (t4.r(i5)) {
                this.E = z.d(t4.j(i5, -1), this.E);
            } else {
                this.E = null;
            }
            int i6 = j.Q1;
            if (t4.r(i6)) {
                this.D = t4.c(i6);
            } else {
                this.D = null;
            }
            t4.w();
            this.f2287h = false;
        }

        public void h() {
            this.f2281b = 0;
            this.f2282c = 0;
            this.f2283d = 0;
            this.f2284e = 0;
            this.f2285f = true;
            this.f2286g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f2274e = clsArr;
        f2275f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f2277c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.f2276b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        if (r15 == 2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        if (r15 == 3) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r15.equals(r8) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        r7 = false;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b9, code lost:
    
        r15 = r13.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r15.equals("group") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        r0.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r15.equals("item") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r0.d() != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        r15 = r0.A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r15 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r15.a() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        r0.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        if (r15.equals("menu") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
    
        if (r7 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
    
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (r15.equals("group") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        r0.f(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
    
        if (r15.equals("item") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a5, code lost:
    
        r0.g(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ad, code lost:
    
        if (r15.equals("menu") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00af, code lost:
    
        c(r13, r14, r0.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b7, code lost:
    
        r8 = r15;
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c5, code lost:
    
        throw new java.lang.RuntimeException("Unexpected end of document");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003b, code lost:
    
        r6 = false;
        r7 = false;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0040, code lost:
    
        if (r6 != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
    
        if (r15 == 1) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c(org.xmlpull.v1.XmlPullParser r13, android.util.AttributeSet r14, android.view.Menu r15) {
        /*
            r12 = this;
            androidx.appcompat.view.g$b r0 = new androidx.appcompat.view.g$b
            r0.<init>(r15)
            int r15 = r13.getEventType()
        L9:
            r1 = 2
            java.lang.String r2 = "menu"
            r3 = 1
            if (r15 != r1) goto L35
            java.lang.String r15 = r13.getName()
            boolean r4 = r15.equals(r2)
            if (r4 == 0) goto L1e
            int r15 = r13.next()
            goto L3b
        L1e:
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "Expecting menu, got "
            r14.append(r0)
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        L35:
            int r15 = r13.next()
            if (r15 != r3) goto L9
        L3b:
            r4 = 0
            r5 = 0
            r6 = r4
            r7 = r6
            r8 = r5
        L40:
            if (r6 != 0) goto Lc6
            if (r15 == r3) goto Lbe
            java.lang.String r9 = "item"
            java.lang.String r10 = "group"
            if (r15 == r1) goto L8e
            r11 = 3
            if (r15 == r11) goto L4f
            goto Lb9
        L4f:
            java.lang.String r15 = r13.getName()
            if (r7 == 0) goto L5e
            boolean r11 = r15.equals(r8)
            if (r11 == 0) goto L5e
            r7 = r4
            r8 = r5
            goto Lb9
        L5e:
            boolean r10 = r15.equals(r10)
            if (r10 == 0) goto L68
            r0.h()
            goto Lb9
        L68:
            boolean r9 = r15.equals(r9)
            if (r9 == 0) goto L86
            boolean r15 = r0.d()
            if (r15 != 0) goto Lb9
            androidx.core.view.b r15 = r0.A
            if (r15 == 0) goto L82
            boolean r15 = r15.a()
            if (r15 == 0) goto L82
            r0.b()
            goto Lb9
        L82:
            r0.a()
            goto Lb9
        L86:
            boolean r15 = r15.equals(r2)
            if (r15 == 0) goto Lb9
            r6 = r3
            goto Lb9
        L8e:
            if (r7 == 0) goto L91
            goto Lb9
        L91:
            java.lang.String r15 = r13.getName()
            boolean r10 = r15.equals(r10)
            if (r10 == 0) goto L9f
            r0.f(r14)
            goto Lb9
        L9f:
            boolean r9 = r15.equals(r9)
            if (r9 == 0) goto La9
            r0.g(r14)
            goto Lb9
        La9:
            boolean r9 = r15.equals(r2)
            if (r9 == 0) goto Lb7
            android.view.SubMenu r15 = r0.b()
            r12.c(r13, r14, r15)
            goto Lb9
        Lb7:
            r8 = r15
            r7 = r3
        Lb9:
            int r15 = r13.next()
            goto L40
        Lbe:
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.String r14 = "Unexpected end of document"
            r13.<init>(r14)
            throw r13
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.g.c(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.Menu):void");
    }

    Object b() {
        if (this.f2278d == null) {
            this.f2278d = a(this.f2277c);
        }
        return this.f2278d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i4, Menu menu) {
        if (!(menu instanceof z.a)) {
            super.inflate(i4, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z4 = false;
        try {
            try {
                xmlResourceParser = this.f2277c.getResources().getLayout(i4);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                if (menu instanceof androidx.appcompat.view.menu.e) {
                    androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) menu;
                    if (eVar.F()) {
                        eVar.e0();
                        z4 = true;
                    }
                }
                c(xmlResourceParser, asAttributeSet, menu);
                if (z4) {
                    ((androidx.appcompat.view.menu.e) menu).d0();
                }
                if (xmlResourceParser != null) {
                    xmlResourceParser.close();
                }
            } catch (IOException e4) {
                throw new InflateException("Error inflating menu XML", e4);
            } catch (XmlPullParserException e5) {
                throw new InflateException("Error inflating menu XML", e5);
            }
        } catch (Throwable th) {
            if (z4) {
                ((androidx.appcompat.view.menu.e) menu).d0();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
