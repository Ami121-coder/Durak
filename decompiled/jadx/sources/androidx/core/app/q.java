package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.appcompat.app.b0;
import androidx.core.app.p;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class q implements o {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final Notification.Builder f4500b;

    /* renamed from: c, reason: collision with root package name */
    private final p.e f4501c;

    /* renamed from: d, reason: collision with root package name */
    private RemoteViews f4502d;

    /* renamed from: e, reason: collision with root package name */
    private RemoteViews f4503e;

    /* renamed from: f, reason: collision with root package name */
    private final List f4504f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f4505g = new Bundle();

    /* renamed from: h, reason: collision with root package name */
    private int f4506h;

    /* renamed from: i, reason: collision with root package name */
    private RemoteViews f4507i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        static Notification.Action.Builder e(int i4, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i4, charSequence, pendingIntent);
        }

        static String f(Notification notification) {
            return notification.getGroup();
        }

        static Notification.Builder g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        static Notification.Builder h(Notification.Builder builder, boolean z4) {
            return builder.setGroupSummary(z4);
        }

        static Notification.Builder i(Notification.Builder builder, boolean z4) {
            return builder.setLocalOnly(z4);
        }

        static Notification.Builder j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* loaded from: classes.dex */
    static class b {
        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        static Notification.Builder c(Notification.Builder builder, int i4) {
            return builder.setColor(i4);
        }

        static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        static Notification.Builder f(Notification.Builder builder, int i4) {
            return builder.setVisibility(i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z4) {
            return builder.setAllowGeneratedReplies(z4);
        }

        static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* loaded from: classes.dex */
    static class e {
        static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder b(Notification.Builder builder, int i4) {
            return builder.setBadgeIconType(i4);
        }

        static Notification.Builder c(Notification.Builder builder, boolean z4) {
            return builder.setColorized(z4);
        }

        static Notification.Builder d(Notification.Builder builder, int i4) {
            return builder.setGroupAlertBehavior(i4);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder g(Notification.Builder builder, long j2) {
            return builder.setTimeoutAfter(j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class f {
        static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, int i4) {
            return builder.setSemanticAction(i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class g {
        static Notification.Builder a(Notification.Builder builder, boolean z4) {
            return builder.setAllowSystemGeneratedContextualActions(z4);
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z4) {
            return builder.setContextual(z4);
        }

        static Notification.Builder d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z4) {
            return builder.setAuthenticationRequired(z4);
        }

        static Notification.Builder b(Notification.Builder builder, int i4) {
            return builder.setForegroundServiceBehavior(i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(p.e eVar) {
        int i4;
        this.f4501c = eVar;
        Context context = eVar.a;
        this.a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4500b = e.a(context, eVar.K);
        } else {
            this.f4500b = new Notification.Builder(eVar.a);
        }
        Notification notification = eVar.R;
        this.f4500b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f4479i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f4475e).setContentText(eVar.f4476f).setContentInfo(eVar.f4481k).setContentIntent(eVar.f4477g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f4478h, (notification.flags & 128) != 0).setNumber(eVar.f4482l).setProgress(eVar.f4490t, eVar.f4491u, eVar.f4492v);
        Notification.Builder builder = this.f4500b;
        IconCompat iconCompat = eVar.f4480j;
        c.b(builder, iconCompat == null ? null : iconCompat.m(context));
        this.f4500b.setSubText(eVar.f4487q).setUsesChronometer(eVar.f4485o).setPriority(eVar.f4483m);
        Iterator it = eVar.f4472b.iterator();
        while (it.hasNext()) {
            b((p.a) it.next());
        }
        Bundle bundle = eVar.D;
        if (bundle != null) {
            this.f4505g.putAll(bundle);
        }
        int i5 = Build.VERSION.SDK_INT;
        this.f4502d = eVar.H;
        this.f4503e = eVar.I;
        this.f4500b.setShowWhen(eVar.f4484n);
        a.i(this.f4500b, eVar.f4496z);
        a.g(this.f4500b, eVar.f4493w);
        a.j(this.f4500b, eVar.f4495y);
        a.h(this.f4500b, eVar.f4494x);
        this.f4506h = eVar.O;
        b.b(this.f4500b, eVar.C);
        b.c(this.f4500b, eVar.E);
        b.f(this.f4500b, eVar.F);
        b.d(this.f4500b, eVar.G);
        b.e(this.f4500b, notification.sound, notification.audioAttributes);
        List e4 = i5 < 28 ? e(g(eVar.f4473c), eVar.U) : eVar.U;
        if (e4 != null && !e4.isEmpty()) {
            Iterator it2 = e4.iterator();
            while (it2.hasNext()) {
                b.a(this.f4500b, (String) it2.next());
            }
        }
        this.f4507i = eVar.J;
        if (eVar.f4474d.size() > 0) {
            Bundle bundle2 = eVar.d().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i6 = 0; i6 < eVar.f4474d.size(); i6++) {
                bundle4.putBundle(Integer.toString(i6), r.a((p.a) eVar.f4474d.get(i6)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.d().putBundle("android.car.EXTENSIONS", bundle2);
            this.f4505g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i7 = Build.VERSION.SDK_INT;
        Object obj = eVar.T;
        if (obj != null) {
            c.c(this.f4500b, obj);
        }
        if (i7 >= 24) {
            this.f4500b.setExtras(eVar.D);
            d.e(this.f4500b, eVar.f4489s);
            RemoteViews remoteViews = eVar.H;
            if (remoteViews != null) {
                d.c(this.f4500b, remoteViews);
            }
            RemoteViews remoteViews2 = eVar.I;
            if (remoteViews2 != null) {
                d.b(this.f4500b, remoteViews2);
            }
            RemoteViews remoteViews3 = eVar.J;
            if (remoteViews3 != null) {
                d.d(this.f4500b, remoteViews3);
            }
        }
        if (i7 >= 26) {
            e.b(this.f4500b, eVar.L);
            e.e(this.f4500b, eVar.f4488r);
            e.f(this.f4500b, eVar.M);
            e.g(this.f4500b, eVar.N);
            e.d(this.f4500b, eVar.O);
            if (eVar.B) {
                e.c(this.f4500b, eVar.A);
            }
            if (!TextUtils.isEmpty(eVar.K)) {
                this.f4500b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i7 >= 28) {
            Iterator it3 = eVar.f4473c.iterator();
            if (it3.hasNext()) {
                b0.a(it3.next());
                throw null;
            }
        }
        if (i7 >= 29) {
            g.a(this.f4500b, eVar.Q);
            g.b(this.f4500b, p.d.a(null));
        }
        if (i7 >= 31 && (i4 = eVar.P) != 0) {
            h.b(this.f4500b, i4);
        }
        if (eVar.S) {
            if (this.f4501c.f4494x) {
                this.f4506h = 2;
            } else {
                this.f4506h = 1;
            }
            this.f4500b.setVibrate(null);
            this.f4500b.setSound(null);
            int i8 = notification.defaults & (-4);
            notification.defaults = i8;
            this.f4500b.setDefaults(i8);
            if (i7 >= 26) {
                if (TextUtils.isEmpty(this.f4501c.f4493w)) {
                    a.g(this.f4500b, "silent");
                }
                e.d(this.f4500b, this.f4506h);
            }
        }
    }

    private void b(p.a aVar) {
        IconCompat d3 = aVar.d();
        Notification.Action.Builder a3 = c.a(d3 != null ? d3.l() : null, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : x.b(aVar.e())) {
                a.c(a3, remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 24) {
            d.a(a3, aVar.b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i4 >= 28) {
            f.b(a3, aVar.f());
        }
        if (i4 >= 29) {
            g.c(a3, aVar.j());
        }
        if (i4 >= 31) {
            h.a(a3, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        a.b(a3, bundle);
        a.a(this.f4500b, a.d(a3));
    }

    private static List e(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        androidx.collection.b bVar = new androidx.collection.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    private static List g(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        b0.a(it.next());
        throw null;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.o
    public Notification.Builder a() {
        return this.f4500b;
    }

    public Notification c() {
        Bundle a3;
        RemoteViews f4;
        RemoteViews d3;
        p.f fVar = this.f4501c.f4486p;
        if (fVar != null) {
            fVar.b(this);
        }
        RemoteViews e4 = fVar != null ? fVar.e(this) : null;
        Notification d4 = d();
        if (e4 != null) {
            d4.contentView = e4;
        } else {
            RemoteViews remoteViews = this.f4501c.H;
            if (remoteViews != null) {
                d4.contentView = remoteViews;
            }
        }
        if (fVar != null && (d3 = fVar.d(this)) != null) {
            d4.bigContentView = d3;
        }
        if (fVar != null && (f4 = this.f4501c.f4486p.f(this)) != null) {
            d4.headsUpContentView = f4;
        }
        if (fVar != null && (a3 = p.a(d4)) != null) {
            fVar.a(a3);
        }
        return d4;
    }

    protected Notification d() {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            return this.f4500b.build();
        }
        if (i4 >= 24) {
            Notification build = this.f4500b.build();
            if (this.f4506h != 0) {
                if (a.f(build) != null && (build.flags & 512) != 0 && this.f4506h == 2) {
                    h(build);
                }
                if (a.f(build) != null && (build.flags & 512) == 0 && this.f4506h == 1) {
                    h(build);
                }
            }
            return build;
        }
        this.f4500b.setExtras(this.f4505g);
        Notification build2 = this.f4500b.build();
        RemoteViews remoteViews = this.f4502d;
        if (remoteViews != null) {
            build2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f4503e;
        if (remoteViews2 != null) {
            build2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f4507i;
        if (remoteViews3 != null) {
            build2.headsUpContentView = remoteViews3;
        }
        if (this.f4506h != 0) {
            if (a.f(build2) != null && (build2.flags & 512) != 0 && this.f4506h == 2) {
                h(build2);
            }
            if (a.f(build2) != null && (build2.flags & 512) == 0 && this.f4506h == 1) {
                h(build2);
            }
        }
        return build2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context f() {
        return this.a;
    }
}
