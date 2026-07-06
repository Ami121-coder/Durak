package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.res.e;
import c0.h;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
class g extends k {

    /* renamed from: b, reason: collision with root package name */
    private static final Class f4596b;

    /* renamed from: c, reason: collision with root package name */
    private static final Constructor f4597c;

    /* renamed from: d, reason: collision with root package name */
    private static final Method f4598d;

    /* renamed from: e, reason: collision with root package name */
    private static final Method f4599e;

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi24Impl", e4.getClass().getName(), e4);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f4597c = constructor;
        f4596b = cls;
        f4598d = method2;
        f4599e = method;
    }

    private static boolean h(Object obj, ByteBuffer byteBuffer, int i4, int i5, boolean z4) {
        try {
            return ((Boolean) f4598d.invoke(obj, byteBuffer, Integer.valueOf(i4), null, Integer.valueOf(i5), Boolean.valueOf(z4))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface i(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) f4596b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f4599e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean j() {
        Method method = f4598d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    private static Object k() {
        try {
            return f4597c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.k
    public Typeface a(Context context, e.c cVar, Resources resources, int i4) {
        Object k4 = k();
        if (k4 == null) {
            return null;
        }
        for (e.d dVar : cVar.a()) {
            ByteBuffer b2 = l.b(context, resources, dVar.b());
            if (b2 == null || !h(k4, b2, dVar.c(), dVar.e(), dVar.f())) {
                return null;
            }
        }
        return i(k4);
    }

    @Override // androidx.core.graphics.k
    public Typeface b(Context context, CancellationSignal cancellationSignal, h.b[] bVarArr, int i4) {
        Object k4 = k();
        if (k4 == null) {
            return null;
        }
        androidx.collection.h hVar = new androidx.collection.h();
        for (h.b bVar : bVarArr) {
            Uri d3 = bVar.d();
            ByteBuffer byteBuffer = (ByteBuffer) hVar.get(d3);
            if (byteBuffer == null) {
                byteBuffer = l.f(context, cancellationSignal, d3);
                hVar.put(d3, byteBuffer);
            }
            if (byteBuffer == null || !h(k4, byteBuffer, bVar.c(), bVar.e(), bVar.f())) {
                return null;
            }
        }
        Typeface i5 = i(k4);
        if (i5 == null) {
            return null;
        }
        return Typeface.create(i5, i4);
    }
}
