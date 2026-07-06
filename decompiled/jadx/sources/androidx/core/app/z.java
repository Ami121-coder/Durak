package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class z implements Iterable {

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f4526b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final Context f4527c;

    /* loaded from: classes.dex */
    public interface a {
        Intent a();
    }

    private z(Context context) {
        this.f4527c = context;
    }

    public static z e(Context context) {
        return new z(context);
    }

    public z a(Intent intent) {
        this.f4526b.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z b(Activity activity) {
        Intent a3 = activity instanceof a ? ((a) activity).a() : null;
        if (a3 == null) {
            a3 = n.a(activity);
        }
        if (a3 != null) {
            ComponentName component = a3.getComponent();
            if (component == null) {
                component = a3.resolveActivity(this.f4527c.getPackageManager());
            }
            d(component);
            a(a3);
        }
        return this;
    }

    public z d(ComponentName componentName) {
        int size = this.f4526b.size();
        try {
            Intent b2 = n.b(this.f4527c, componentName);
            while (b2 != null) {
                this.f4526b.add(size, b2);
                b2 = n.b(this.f4527c, b2.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e4) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e4);
        }
    }

    public void f() {
        g(null);
    }

    public void g(Bundle bundle) {
        if (this.f4526b.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f4526b.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.a.startActivities(this.f4527c, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f4527c.startActivity(intent);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f4526b.iterator();
    }
}
