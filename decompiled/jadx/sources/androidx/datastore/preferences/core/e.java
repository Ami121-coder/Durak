package androidx.datastore.preferences.core;

import a7.r;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.s;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.core.c;
import androidx.datastore.preferences.d;
import androidx.datastore.preferences.e;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.p;
import z6.q;

/* loaded from: classes.dex */
public final class e implements s {
    public static final e a = new e();

    /* loaded from: classes.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PreferencesProto$Value.ValueCase.values().length];
            try {
                iArr[PreferencesProto$Value.ValueCase.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    private e() {
    }

    private final void a(String str, PreferencesProto$Value preferencesProto$Value, MutablePreferences mutablePreferences) {
        PreferencesProto$Value.ValueCase c02 = preferencesProto$Value.c0();
        switch (c02 == null ? -1 : a.a[c02.ordinal()]) {
            case -1:
                throw new CorruptionException("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                mutablePreferences.j(f.a(str), Boolean.valueOf(preferencesProto$Value.T()));
                return;
            case 2:
                mutablePreferences.j(f.d(str), Float.valueOf(preferencesProto$Value.X()));
                return;
            case 3:
                mutablePreferences.j(f.c(str), Double.valueOf(preferencesProto$Value.W()));
                return;
            case 4:
                mutablePreferences.j(f.e(str), Integer.valueOf(preferencesProto$Value.Y()));
                return;
            case 5:
                mutablePreferences.j(f.f(str), Long.valueOf(preferencesProto$Value.Z()));
                return;
            case 6:
                c.a g4 = f.g(str);
                String a02 = preferencesProto$Value.a0();
                p.h(a02, "value.string");
                mutablePreferences.j(g4, a02);
                return;
            case 7:
                c.a h4 = f.h(str);
                List P = preferencesProto$Value.b0().P();
                p.h(P, "value.stringSet.stringsList");
                mutablePreferences.j(h4, r.J0(P));
                return;
            case 8:
                c.a b2 = f.b(str);
                byte[] o2 = preferencesProto$Value.U().o();
                p.h(o2, "value.bytes.toByteArray()");
                mutablePreferences.j(b2, o2);
                return;
            case 9:
                throw new CorruptionException("Value not set.", null, 2, null);
        }
    }

    private final PreferencesProto$Value c(Object obj) {
        if (obj instanceof Boolean) {
            GeneratedMessageLite f4 = PreferencesProto$Value.d0().n(((Boolean) obj).booleanValue()).f();
            p.h(f4, "newBuilder().setBoolean(value).build()");
            return (PreferencesProto$Value) f4;
        }
        if (obj instanceof Float) {
            GeneratedMessageLite f5 = PreferencesProto$Value.d0().q(((Number) obj).floatValue()).f();
            p.h(f5, "newBuilder().setFloat(value).build()");
            return (PreferencesProto$Value) f5;
        }
        if (obj instanceof Double) {
            GeneratedMessageLite f6 = PreferencesProto$Value.d0().p(((Number) obj).doubleValue()).f();
            p.h(f6, "newBuilder().setDouble(value).build()");
            return (PreferencesProto$Value) f6;
        }
        if (obj instanceof Integer) {
            GeneratedMessageLite f7 = PreferencesProto$Value.d0().r(((Number) obj).intValue()).f();
            p.h(f7, "newBuilder().setInteger(value).build()");
            return (PreferencesProto$Value) f7;
        }
        if (obj instanceof Long) {
            GeneratedMessageLite f8 = PreferencesProto$Value.d0().s(((Number) obj).longValue()).f();
            p.h(f8, "newBuilder().setLong(value).build()");
            return (PreferencesProto$Value) f8;
        }
        if (obj instanceof String) {
            GeneratedMessageLite f9 = PreferencesProto$Value.d0().t((String) obj).f();
            p.h(f9, "newBuilder().setString(value).build()");
            return (PreferencesProto$Value) f9;
        }
        if (obj instanceof Set) {
            PreferencesProto$Value.a d02 = PreferencesProto$Value.d0();
            e.a Q = androidx.datastore.preferences.e.Q();
            p.g(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            GeneratedMessageLite f10 = d02.u(Q.n((Set) obj)).f();
            p.h(f10, "newBuilder()\n           …                 .build()");
            return (PreferencesProto$Value) f10;
        }
        if (obj instanceof byte[]) {
            GeneratedMessageLite f11 = PreferencesProto$Value.d0().o(ByteString.f((byte[]) obj)).f();
            p.h(f11, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return (PreferencesProto$Value) f11;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    @Override // androidx.datastore.core.s
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c getDefaultValue() {
        return d.a();
    }

    @Override // androidx.datastore.core.s
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object writeTo(c cVar, OutputStream outputStream, e7.c cVar2) {
        Map a3 = cVar.a();
        d.a Q = androidx.datastore.preferences.d.Q();
        for (Map.Entry entry : a3.entrySet()) {
            Q.n(((c.a) entry.getKey()).a(), c(entry.getValue()));
        }
        ((androidx.datastore.preferences.d) Q.f()).e(outputStream);
        return q.a;
    }

    @Override // androidx.datastore.core.s
    public Object readFrom(InputStream inputStream, e7.c cVar) {
        androidx.datastore.preferences.d a3 = androidx.datastore.preferences.b.a.a(inputStream);
        MutablePreferences b2 = d.b(new c.b[0]);
        Map N = a3.N();
        p.h(N, "preferencesProto.preferencesMap");
        for (Map.Entry entry : N.entrySet()) {
            String str = (String) entry.getKey();
            PreferencesProto$Value preferencesProto$Value = (PreferencesProto$Value) entry.getValue();
            e eVar = a;
            p.h(str, "name");
            p.h(preferencesProto$Value, "value");
            eVar.a(str, preferencesProto$Value, b2);
        }
        return b2.e();
    }
}
