package androidx.room;

import android.content.Context;
import androidx.room.RoomDatabase;
import j3.c;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class a {
    public final c.InterfaceC0106c a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f7998b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7999c;

    /* renamed from: d, reason: collision with root package name */
    public final RoomDatabase.c f8000d;

    /* renamed from: e, reason: collision with root package name */
    public final List f8001e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8002f;

    /* renamed from: g, reason: collision with root package name */
    public final RoomDatabase.JournalMode f8003g;

    /* renamed from: h, reason: collision with root package name */
    public final Executor f8004h;

    /* renamed from: i, reason: collision with root package name */
    public final Executor f8005i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f8006j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f8007k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f8008l;

    /* renamed from: m, reason: collision with root package name */
    private final Set f8009m;

    /* renamed from: n, reason: collision with root package name */
    public final String f8010n;

    /* renamed from: o, reason: collision with root package name */
    public final File f8011o;

    public a(Context context, String str, c.InterfaceC0106c interfaceC0106c, RoomDatabase.c cVar, List list, boolean z4, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z5, boolean z6, boolean z7, Set set, String str2, File file) {
        this.a = interfaceC0106c;
        this.f7998b = context;
        this.f7999c = str;
        this.f8000d = cVar;
        this.f8001e = list;
        this.f8002f = z4;
        this.f8003g = journalMode;
        this.f8004h = executor;
        this.f8005i = executor2;
        this.f8006j = z5;
        this.f8007k = z6;
        this.f8008l = z7;
        this.f8009m = set;
        this.f8010n = str2;
        this.f8011o = file;
    }

    public boolean a(int i4, int i5) {
        if ((i4 > i5 && this.f8008l) || !this.f8007k) {
            return false;
        }
        Set set = this.f8009m;
        return set == null || !set.contains(Integer.valueOf(i4));
    }
}
