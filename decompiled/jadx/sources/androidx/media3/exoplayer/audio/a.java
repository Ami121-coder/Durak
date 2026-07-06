package androidx.media3.exoplayer.audio;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.net.Uri;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Ints;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import v0.u;
import y0.n0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f6150c = new a(ImmutableList.of(e.f6154d));

    /* renamed from: d, reason: collision with root package name */
    private static final ImmutableList f6151d = ImmutableList.of(2, 5, 6);

    /* renamed from: e, reason: collision with root package name */
    static final ImmutableMap f6152e = new ImmutableMap.Builder().put(5, 6).put(17, 6).put(7, 6).put(30, 10).put(18, 6).put(6, 8).put(8, 8).put(14, 8).buildOrThrow();
    private final SparseArray a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6153b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {
        private static ImmutableSet<Integer> a() {
            ImmutableSet.Builder add = new ImmutableSet.Builder().add(new Integer[]{8, 7});
            int i4 = n0.a;
            if (i4 >= 31) {
                add.add(new Integer[]{26, 27});
            }
            if (i4 >= 33) {
                add.add(30);
            }
            return add.build();
        }

        public static boolean b(AudioManager audioManager, androidx.media3.exoplayer.audio.c cVar) {
            AudioDeviceInfo[] devices = cVar == null ? ((AudioManager) y0.a.e(audioManager)).getDevices(2) : new AudioDeviceInfo[]{cVar.a};
            ImmutableSet<Integer> a = a();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (a.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {
        public static ImmutableList<Integer> a(v0.b bVar) {
            ImmutableList.Builder builder = ImmutableList.builder();
            UnmodifiableIterator it = a.f6152e.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                if (n0.a >= n0.J(intValue) && f1.e.a(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), bVar.a().a)) {
                    builder.add(num);
                }
            }
            builder.add(2);
            return builder.build();
        }

        public static int b(int i4, int i5, v0.b bVar) {
            for (int i6 = 10; i6 > 0; i6--) {
                int L = n0.L(i6);
                if (L != 0 && f1.e.a(new AudioFormat.Builder().setEncoding(i4).setSampleRate(i5).setChannelMask(L).build(), bVar.a().a)) {
                    return i6;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d {
        public static a a(AudioManager audioManager, v0.b bVar) {
            return new a(a.c(f1.g.a(audioManager, bVar.a().a)));
        }

        public static androidx.media3.exoplayer.audio.c b(AudioManager audioManager, v0.b bVar) {
            try {
                List a = f1.f.a((AudioManager) y0.a.e(audioManager), bVar.a().a);
                if (a.isEmpty()) {
                    return null;
                }
                return new androidx.media3.exoplayer.audio.c((AudioDeviceInfo) a.get(0));
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: d, reason: collision with root package name */
        public static final e f6154d;
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f6155b;

        /* renamed from: c, reason: collision with root package name */
        private final ImmutableSet f6156c;

        static {
            f6154d = n0.a >= 33 ? new e(2, (Set) a(10)) : new e(2, 10);
        }

        public e(int i4, int i5) {
            this.a = i4;
            this.f6155b = i5;
            this.f6156c = null;
        }

        public e(int i4, Set set) {
            this.a = i4;
            ImmutableSet copyOf = ImmutableSet.copyOf(set);
            this.f6156c = copyOf;
            UnmodifiableIterator it = copyOf.iterator();
            int i5 = 0;
            while (it.hasNext()) {
                i5 = Math.max(i5, Integer.bitCount(((Integer) it.next()).intValue()));
            }
            this.f6155b = i5;
        }

        private static ImmutableSet a(int i4) {
            ImmutableSet.Builder builder = new ImmutableSet.Builder();
            for (int i5 = 1; i5 <= i4; i5++) {
                builder.add(Integer.valueOf(n0.L(i5)));
            }
            return builder.build();
        }

        public int b(int i4, v0.b bVar) {
            return this.f6156c != null ? this.f6155b : n0.a >= 29 ? c.b(this.a, i4, bVar) : ((Integer) y0.a.e((Integer) a.f6152e.getOrDefault(Integer.valueOf(this.a), 0))).intValue();
        }

        public boolean c(int i4) {
            if (this.f6156c == null) {
                return i4 <= this.f6155b;
            }
            int L = n0.L(i4);
            if (L == 0) {
                return false;
            }
            return this.f6156c.contains(Integer.valueOf(L));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.a == eVar.a && this.f6155b == eVar.f6155b && n0.c(this.f6156c, eVar.f6156c);
        }

        public int hashCode() {
            int i4 = ((this.a * 31) + this.f6155b) * 31;
            ImmutableSet immutableSet = this.f6156c;
            return i4 + (immutableSet == null ? 0 : immutableSet.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.f6155b + ", channelMasks=" + this.f6156c + "]";
        }
    }

    private a(List list) {
        this.a = new SparseArray();
        for (int i4 = 0; i4 < list.size(); i4++) {
            e eVar = (e) list.get(i4);
            this.a.put(eVar.a, eVar);
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.a.size(); i6++) {
            i5 = Math.max(i5, ((e) this.a.valueAt(i6)).f6155b);
        }
        this.f6153b = i5;
    }

    private static boolean b() {
        String str = n0.c;
        return "Amazon".equals(str) || "Xiaomi".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImmutableList c(List list) {
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(Ints.asList(new int[]{12})));
        for (int i4 = 0; i4 < list.size(); i4++) {
            AudioProfile a = f1.a.a(list.get(i4));
            if (f1.b.a(a) != 1) {
                int a3 = f1.c.a(a);
                if (n0.x0(a3) || f6152e.containsKey(Integer.valueOf(a3))) {
                    if (hashMap.containsKey(Integer.valueOf(a3))) {
                        ((Set) y0.a.e((Set) hashMap.get(Integer.valueOf(a3)))).addAll(Ints.asList(f1.d.a(a)));
                    } else {
                        hashMap.put(Integer.valueOf(a3), new HashSet(Ints.asList(f1.d.a(a))));
                    }
                }
            }
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        for (Map.Entry entry : hashMap.entrySet()) {
            builder.add(new e(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return builder.build();
    }

    private static ImmutableList d(int[] iArr, int i4) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i5 : iArr) {
            builder.add(new e(i5, i4));
        }
        return builder.build();
    }

    public static a e(Context context, v0.b bVar, AudioDeviceInfo audioDeviceInfo) {
        return g(context, bVar, (n0.a < 23 || audioDeviceInfo == null) ? null : new androidx.media3.exoplayer.audio.c(audioDeviceInfo));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a f(Context context, Intent intent, v0.b bVar, androidx.media3.exoplayer.audio.c cVar) {
        AudioManager audioManager = (AudioManager) y0.a.e(context.getSystemService("audio"));
        if (cVar == null) {
            cVar = n0.a >= 33 ? d.b(audioManager, bVar) : null;
        }
        int i4 = n0.a;
        if (i4 >= 33 && (n0.B0(context) || n0.u0(context))) {
            return d.a(audioManager, bVar);
        }
        if (i4 >= 23 && b.b(audioManager, cVar)) {
            return f6150c;
        }
        ImmutableSet.Builder builder = new ImmutableSet.Builder();
        builder.add(2);
        if (i4 >= 29 && (n0.B0(context) || n0.u0(context))) {
            builder.addAll(c.a(bVar));
            return new a(d(Ints.toArray(builder.build()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z4 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z4 || b()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            builder.addAll(f6151d);
        }
        if (intent == null || z4 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new a(d(Ints.toArray(builder.build()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            builder.addAll(Ints.asList(intArrayExtra));
        }
        return new a(d(Ints.toArray(builder.build()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a g(Context context, v0.b bVar, androidx.media3.exoplayer.audio.c cVar) {
        return f(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), bVar, cVar);
    }

    private static int h(int i4) {
        int i5 = n0.a;
        if (i5 <= 28) {
            if (i4 == 7) {
                i4 = 8;
            } else if (i4 == 3 || i4 == 4 || i4 == 5) {
                i4 = 6;
            }
        }
        if (i5 <= 26 && "fugu".equals(n0.b) && i4 == 1) {
            i4 = 2;
        }
        return n0.L(i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Uri j() {
        if (b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n0.s(this.a, aVar.a) && this.f6153b == aVar.f6153b;
    }

    public int hashCode() {
        return this.f6153b + (n0.t(this.a) * 31);
    }

    public Pair i(androidx.media3.common.a aVar, v0.b bVar) {
        int d3 = u.d((String) y0.a.e(aVar.f5726n), aVar.f5722j);
        if (!f6152e.containsKey(Integer.valueOf(d3))) {
            return null;
        }
        if (d3 == 18 && !l(18)) {
            d3 = 6;
        } else if ((d3 == 8 && !l(8)) || (d3 == 30 && !l(30))) {
            d3 = 7;
        }
        if (!l(d3)) {
            return null;
        }
        e eVar = (e) y0.a.e((e) this.a.get(d3));
        int i4 = aVar.B;
        if (i4 == -1 || d3 == 18) {
            int i5 = aVar.C;
            if (i5 == -1) {
                i5 = 48000;
            }
            i4 = eVar.b(i5, bVar);
        } else if (!aVar.f5726n.equals("audio/vnd.dts.uhd;profile=p2") || n0.a >= 33) {
            if (!eVar.c(i4)) {
                return null;
            }
        } else if (i4 > 10) {
            return null;
        }
        int h4 = h(i4);
        if (h4 == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(d3), Integer.valueOf(h4));
    }

    public boolean k(androidx.media3.common.a aVar, v0.b bVar) {
        return i(aVar, bVar) != null;
    }

    public boolean l(int i4) {
        return n0.q(this.a, i4);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f6153b + ", audioProfiles=" + this.a + "]";
    }
}
