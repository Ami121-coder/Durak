package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class a {
    private final ConstraintLayout a;

    /* renamed from: b, reason: collision with root package name */
    androidx.constraintlayout.widget.b f4148b;

    /* renamed from: c, reason: collision with root package name */
    int f4149c = -1;

    /* renamed from: d, reason: collision with root package name */
    int f4150d = -1;

    /* renamed from: e, reason: collision with root package name */
    private SparseArray f4151e = new SparseArray();

    /* renamed from: f, reason: collision with root package name */
    private SparseArray f4152f = new SparseArray();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0013a {
        int a;

        /* renamed from: b, reason: collision with root package name */
        ArrayList f4153b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        int f4154c;

        /* renamed from: d, reason: collision with root package name */
        androidx.constraintlayout.widget.b f4155d;

        C0013a(Context context, XmlPullParser xmlPullParser) {
            this.f4154c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.Ea);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.Fa) {
                    this.a = obtainStyledAttributes.getResourceId(index, this.a);
                } else if (index == e.Ga) {
                    this.f4154c = obtainStyledAttributes.getResourceId(index, this.f4154c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4154c);
                    context.getResources().getResourceName(this.f4154c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.f4155d = bVar;
                        bVar.n(context, this.f4154c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f4153b.add(bVar);
        }

        public int b(float f4, float f5) {
            for (int i4 = 0; i4 < this.f4153b.size(); i4++) {
                if (((b) this.f4153b.get(i4)).a(f4, f5)) {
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
        float f4156b;

        /* renamed from: c, reason: collision with root package name */
        float f4157c;

        /* renamed from: d, reason: collision with root package name */
        float f4158d;

        /* renamed from: e, reason: collision with root package name */
        int f4159e;

        /* renamed from: f, reason: collision with root package name */
        androidx.constraintlayout.widget.b f4160f;

        b(Context context, XmlPullParser xmlPullParser) {
            this.a = Float.NaN;
            this.f4156b = Float.NaN;
            this.f4157c = Float.NaN;
            this.f4158d = Float.NaN;
            this.f4159e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.jb);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.kb) {
                    this.f4159e = obtainStyledAttributes.getResourceId(index, this.f4159e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4159e);
                    context.getResources().getResourceName(this.f4159e);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.f4160f = bVar;
                        bVar.n(context, this.f4159e);
                    }
                } else if (index == e.lb) {
                    this.f4158d = obtainStyledAttributes.getDimension(index, this.f4158d);
                } else if (index == e.mb) {
                    this.f4156b = obtainStyledAttributes.getDimension(index, this.f4156b);
                } else if (index == e.nb) {
                    this.f4157c = obtainStyledAttributes.getDimension(index, this.f4157c);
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
            if (!Float.isNaN(this.f4156b) && f5 < this.f4156b) {
                return false;
            }
            if (Float.isNaN(this.f4157c) || f4 <= this.f4157c) {
                return Float.isNaN(this.f4158d) || f5 <= this.f4158d;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, ConstraintLayout constraintLayout, int i4) {
        this.a = constraintLayout;
        a(context, i4);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0023. Please report as an issue. */
    private void a(Context context, int i4) {
        XmlResourceParser xml = context.getResources().getXml(i4);
        try {
            int eventType = xml.getEventType();
            C0013a c0013a = null;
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
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c2 = 2;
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
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                c2 = 0;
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
                        C0013a c0013a2 = new C0013a(context, xml);
                        this.f4151e.put(c0013a2.a, c0013a2);
                        c0013a = c0013a2;
                    } else if (c2 == 3) {
                        b bVar = new b(context, xml);
                        if (c0013a != null) {
                            c0013a.a(bVar);
                        }
                    } else if (c2 == 4) {
                        b(context, xml);
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e4) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i4, e4);
        } catch (XmlPullParserException e5) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i4, e5);
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i4 = 0; i4 < attributeCount; i4++) {
            String attributeName = xmlPullParser.getAttributeName(i4);
            String attributeValue = xmlPullParser.getAttributeValue(i4);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                bVar.C(context, xmlPullParser);
                this.f4152f.put(identifier, bVar);
                return;
            }
        }
    }

    public void c(c cVar) {
    }

    public void d(int i4, float f4, float f5) {
        int b2;
        int i5 = this.f4149c;
        if (i5 == i4) {
            C0013a c0013a = i4 == -1 ? (C0013a) this.f4151e.valueAt(0) : (C0013a) this.f4151e.get(i5);
            int i6 = this.f4150d;
            if ((i6 == -1 || !((b) c0013a.f4153b.get(i6)).a(f4, f5)) && this.f4150d != (b2 = c0013a.b(f4, f5))) {
                androidx.constraintlayout.widget.b bVar = b2 == -1 ? this.f4148b : ((b) c0013a.f4153b.get(b2)).f4160f;
                if (b2 != -1) {
                    int i7 = ((b) c0013a.f4153b.get(b2)).f4159e;
                }
                if (bVar == null) {
                    return;
                }
                this.f4150d = b2;
                bVar.i(this.a);
                return;
            }
            return;
        }
        this.f4149c = i4;
        C0013a c0013a2 = (C0013a) this.f4151e.get(i4);
        int b5 = c0013a2.b(f4, f5);
        androidx.constraintlayout.widget.b bVar2 = b5 == -1 ? c0013a2.f4155d : ((b) c0013a2.f4153b.get(b5)).f4160f;
        if (b5 != -1) {
            int i8 = ((b) c0013a2.f4153b.get(b5)).f4159e;
        }
        if (bVar2 != null) {
            this.f4150d = b5;
            bVar2.i(this.a);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i4 + ", dim =" + f4 + ", " + f5);
    }
}
