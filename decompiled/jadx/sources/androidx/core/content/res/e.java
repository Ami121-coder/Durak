package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import com.badlogic.gdx.net.HttpStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static int a(TypedArray typedArray, int i4) {
            return typedArray.getType(i4);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    /* loaded from: classes.dex */
    public static final class c implements b {
        private final d[] a;

        public c(d[] dVarArr) {
            this.a = dVarArr;
        }

        public d[] a() {
            return this.a;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
        private final String a;

        /* renamed from: b, reason: collision with root package name */
        private final int f4544b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f4545c;

        /* renamed from: d, reason: collision with root package name */
        private final String f4546d;

        /* renamed from: e, reason: collision with root package name */
        private final int f4547e;

        /* renamed from: f, reason: collision with root package name */
        private final int f4548f;

        public d(String str, int i4, boolean z4, String str2, int i5, int i6) {
            this.a = str;
            this.f4544b = i4;
            this.f4545c = z4;
            this.f4546d = str2;
            this.f4547e = i5;
            this.f4548f = i6;
        }

        public String a() {
            return this.a;
        }

        public int b() {
            return this.f4548f;
        }

        public int c() {
            return this.f4547e;
        }

        public String d() {
            return this.f4546d;
        }

        public int e() {
            return this.f4544b;
        }

        public boolean f() {
            return this.f4545c;
        }
    }

    /* renamed from: androidx.core.content.res.e$e, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0021e implements b {
        private final c0.f a;

        /* renamed from: b, reason: collision with root package name */
        private final int f4549b;

        /* renamed from: c, reason: collision with root package name */
        private final int f4550c;

        /* renamed from: d, reason: collision with root package name */
        private final String f4551d;

        public C0021e(c0.f fVar, int i4, int i5, String str) {
            this.a = fVar;
            this.f4550c = i4;
            this.f4549b = i5;
            this.f4551d = str;
        }

        public int a() {
            return this.f4550c;
        }

        public c0.f b() {
            return this.a;
        }

        public String c() {
            return this.f4551d;
        }

        public int d() {
            return this.f4549b;
        }
    }

    private static int a(TypedArray typedArray, int i4) {
        return a.a(typedArray, i4);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List c(Resources resources, int i4) {
        if (i4 == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i4);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (a(obtainTypedArray, 0) == 1) {
                for (int i5 = 0; i5 < obtainTypedArray.length(); i5++) {
                    int resourceId = obtainTypedArray.getResourceId(i5, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i4)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), x.d.f14400h);
        String string = obtainAttributes.getString(x.d.f14401i);
        String string2 = obtainAttributes.getString(x.d.f14405m);
        String string3 = obtainAttributes.getString(x.d.f14406n);
        int resourceId = obtainAttributes.getResourceId(x.d.f14402j, 0);
        int integer = obtainAttributes.getInteger(x.d.f14403k, 1);
        int integer2 = obtainAttributes.getInteger(x.d.f14404l, HttpStatus.SC_INTERNAL_SERVER_ERROR);
        String string4 = obtainAttributes.getString(x.d.f14407o);
        obtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            return new C0021e(new c0.f(string, string2, string3, c(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    private static d f(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), x.d.f14408p);
        int i4 = x.d.f14417y;
        if (!obtainAttributes.hasValue(i4)) {
            i4 = x.d.f14410r;
        }
        int i5 = obtainAttributes.getInt(i4, HttpStatus.SC_BAD_REQUEST);
        int i6 = x.d.f14415w;
        if (!obtainAttributes.hasValue(i6)) {
            i6 = x.d.f14411s;
        }
        boolean z4 = 1 == obtainAttributes.getInt(i6, 0);
        int i7 = x.d.f14418z;
        if (!obtainAttributes.hasValue(i7)) {
            i7 = x.d.f14412t;
        }
        int i8 = x.d.f14416x;
        if (!obtainAttributes.hasValue(i8)) {
            i8 = x.d.f14413u;
        }
        String string = obtainAttributes.getString(i8);
        int i9 = obtainAttributes.getInt(i7, 0);
        int i10 = x.d.f14414v;
        if (!obtainAttributes.hasValue(i10)) {
            i10 = x.d.f14409q;
        }
        int resourceId = obtainAttributes.getResourceId(i10, 0);
        String string2 = obtainAttributes.getString(i10);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new d(string2, i5, z4, string, i9, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) {
        int i4 = 1;
        while (i4 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i4++;
            } else if (next == 3) {
                i4--;
            }
        }
    }

    private static List h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
