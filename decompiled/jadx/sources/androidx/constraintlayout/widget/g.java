package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class g {
    int a = -1;

    /* renamed from: b, reason: collision with root package name */
    int f4387b = -1;

    /* renamed from: c, reason: collision with root package name */
    int f4388c = -1;

    /* renamed from: d, reason: collision with root package name */
    private SparseArray f4389d = new SparseArray();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        int a;

        /* renamed from: b, reason: collision with root package name */
        ArrayList f4390b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        int f4391c;

        /* renamed from: d, reason: collision with root package name */
        boolean f4392d;

        a(Context context, XmlPullParser xmlPullParser) {
            this.f4391c = -1;
            this.f4392d = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.Ea);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.Fa) {
                    this.a = obtainStyledAttributes.getResourceId(index, this.a);
                } else if (index == e.Ga) {
                    this.f4391c = obtainStyledAttributes.getResourceId(index, this.f4391c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4391c);
                    context.getResources().getResourceName(this.f4391c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f4392d = true;
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f4390b.add(bVar);
        }

        public int b(float f4, float f5) {
            for (int i4 = 0; i4 < this.f4390b.size(); i4++) {
                if (((b) this.f4390b.get(i4)).a(f4, f5)) {
                    return i4;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        float a;

        /* renamed from: b, reason: collision with root package name */
        float f4393b;

        /* renamed from: c, reason: collision with root package name */
        float f4394c;

        /* renamed from: d, reason: collision with root package name */
        float f4395d;

        /* renamed from: e, reason: collision with root package name */
        int f4396e;

        /* renamed from: f, reason: collision with root package name */
        boolean f4397f;

        b(Context context, XmlPullParser xmlPullParser) {
            this.a = Float.NaN;
            this.f4393b = Float.NaN;
            this.f4394c = Float.NaN;
            this.f4395d = Float.NaN;
            this.f4396e = -1;
            this.f4397f = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.jb);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.kb) {
                    this.f4396e = obtainStyledAttributes.getResourceId(index, this.f4396e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4396e);
                    context.getResources().getResourceName(this.f4396e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f4397f = true;
                    }
                } else if (index == e.lb) {
                    this.f4395d = obtainStyledAttributes.getDimension(index, this.f4395d);
                } else if (index == e.mb) {
                    this.f4393b = obtainStyledAttributes.getDimension(index, this.f4393b);
                } else if (index == e.nb) {
                    this.f4394c = obtainStyledAttributes.getDimension(index, this.f4394c);
                } else if (index == e.ob) {
                    this.a = obtainStyledAttributes.getDimension(index, this.a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        boolean a(float f4, float f5) {
            if (!Float.isNaN(this.a) && f4 < this.a) {
                return false;
            }
            if (!Float.isNaN(this.f4393b) && f5 < this.f4393b) {
                return false;
            }
            if (Float.isNaN(this.f4394c) || f4 <= this.f4394c) {
                return Float.isNaN(this.f4395d) || f5 <= this.f4395d;
            }
            return false;
        }
    }

    public g(Context context, XmlPullParser xmlPullParser) {
        b(context, xmlPullParser);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0055. Please report as an issue. */
    private void b(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.Ha);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = obtainStyledAttributes.getIndex(i4);
            if (index == e.Ia) {
                this.a = obtainStyledAttributes.getResourceId(index, this.a);
            }
        }
        obtainStyledAttributes.recycle();
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (true) {
                char c2 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    if (c2 == 2) {
                        aVar = new a(context, xmlPullParser);
                        this.f4389d.put(aVar.a, aVar);
                    } else if (c2 == 3) {
                        b bVar = new b(context, xmlPullParser);
                        if (aVar != null) {
                            aVar.a(bVar);
                        }
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("StateSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e4) {
            Log.e("ConstraintLayoutStates", "Error parsing XML resource", e4);
        } catch (XmlPullParserException e5) {
            Log.e("ConstraintLayoutStates", "Error parsing XML resource", e5);
        }
    }

    public int a(int i4, int i5, float f4, float f5) {
        a aVar = (a) this.f4389d.get(i5);
        if (aVar == null) {
            return i5;
        }
        if (f4 == -1.0f || f5 == -1.0f) {
            if (aVar.f4391c == i4) {
                return i4;
            }
            Iterator it = aVar.f4390b.iterator();
            while (it.hasNext()) {
                if (i4 == ((b) it.next()).f4396e) {
                    return i4;
                }
            }
            return aVar.f4391c;
        }
        Iterator it2 = aVar.f4390b.iterator();
        b bVar = null;
        while (it2.hasNext()) {
            b bVar2 = (b) it2.next();
            if (bVar2.a(f4, f5)) {
                if (i4 == bVar2.f4396e) {
                    return i4;
                }
                bVar = bVar2;
            }
        }
        return bVar != null ? bVar.f4396e : aVar.f4391c;
    }

    public int c(int i4, int i5, int i6) {
        return d(-1, i4, i5, i6);
    }

    public int d(int i4, int i5, float f4, float f5) {
        int b2;
        if (i4 == i5) {
            a aVar = i5 == -1 ? (a) this.f4389d.valueAt(0) : (a) this.f4389d.get(this.f4387b);
            if (aVar == null) {
                return -1;
            }
            return ((this.f4388c == -1 || !((b) aVar.f4390b.get(i4)).a(f4, f5)) && i4 != (b2 = aVar.b(f4, f5))) ? b2 == -1 ? aVar.f4391c : ((b) aVar.f4390b.get(b2)).f4396e : i4;
        }
        a aVar2 = (a) this.f4389d.get(i5);
        if (aVar2 == null) {
            return -1;
        }
        int b5 = aVar2.b(f4, f5);
        return b5 == -1 ? aVar2.f4391c : ((b) aVar2.f4390b.get(b5)).f4396e;
    }
}
