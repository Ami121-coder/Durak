package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.core.content.res.e;
import c0.h;
import com.badlogic.gdx.net.HttpStatus;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class k {
    private ConcurrentHashMap a = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements b {
        a() {
        }

        @Override // androidx.core.graphics.k.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int b(h.b bVar) {
            return bVar.e();
        }

        @Override // androidx.core.graphics.k.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(h.b bVar) {
            return bVar.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface b {
        boolean a(Object obj);

        int b(Object obj);
    }

    private static Object e(Object[] objArr, int i4, b bVar) {
        return f(objArr, (i4 & 1) == 0 ? HttpStatus.SC_BAD_REQUEST : 700, (i4 & 2) != 0, bVar);
    }

    private static Object f(Object[] objArr, int i4, boolean z4, b bVar) {
        Object obj = null;
        int i5 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int abs = (Math.abs(bVar.b(obj2) - i4) * 2) + (bVar.a(obj2) == z4 ? 0 : 1);
            if (obj == null || i5 > abs) {
                obj = obj2;
                i5 = abs;
            }
        }
        return obj;
    }

    public abstract Typeface a(Context context, e.c cVar, Resources resources, int i4);

    public abstract Typeface b(Context context, CancellationSignal cancellationSignal, h.b[] bVarArr, int i4);

    /* JADX INFO: Access modifiers changed from: protected */
    public Typeface c(Context context, InputStream inputStream) {
        File e4 = l.e(context);
        if (e4 == null) {
            return null;
        }
        try {
            if (l.d(e4, inputStream)) {
                return Typeface.createFromFile(e4.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e4.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i4, String str, int i5) {
        File e4 = l.e(context);
        if (e4 == null) {
            return null;
        }
        try {
            if (l.c(e4, resources, i4)) {
                return Typeface.createFromFile(e4.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e4.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public h.b g(h.b[] bVarArr, int i4) {
        return (h.b) e(bVarArr, i4, new a());
    }
}
