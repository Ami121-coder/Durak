package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class m0 implements w0 {
    private final i0 a;

    /* renamed from: b, reason: collision with root package name */
    private final c1 f5075b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f5076c;

    /* renamed from: d, reason: collision with root package name */
    private final n f5077d;

    private m0(c1 c1Var, n nVar, i0 i0Var) {
        this.f5075b = c1Var;
        this.f5076c = nVar.e(i0Var);
        this.f5077d = nVar;
        this.a = i0Var;
    }

    private int c(c1 c1Var, Object obj) {
        return c1Var.i(c1Var.g(obj));
    }

    private void d(c1 c1Var, n nVar, Object obj, v0 v0Var, m mVar) {
        Object f4 = c1Var.f(obj);
        q d3 = nVar.d(obj);
        do {
            try {
                if (v0Var.getFieldNumber() == Integer.MAX_VALUE) {
                    return;
                }
            } finally {
                c1Var.o(obj, f4);
            }
        } while (f(v0Var, mVar, nVar, d3, c1Var, f4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static m0 e(c1 c1Var, n nVar, i0 i0Var) {
        return new m0(c1Var, nVar, i0Var);
    }

    private boolean f(v0 v0Var, m mVar, n nVar, q qVar, c1 c1Var, Object obj) {
        int tag = v0Var.getTag();
        int i4 = 0;
        if (tag != WireFormat.a) {
            if (WireFormat.b(tag) != 2) {
                return v0Var.skipField();
            }
            Object b2 = nVar.b(mVar, this.a, WireFormat.a(tag));
            if (b2 == null) {
                return c1Var.m(obj, v0Var, 0);
            }
            nVar.h(v0Var, b2, mVar, qVar);
            return true;
        }
        Object obj2 = null;
        ByteString byteString = null;
        while (v0Var.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = v0Var.getTag();
            if (tag2 == WireFormat.f4958c) {
                i4 = v0Var.readUInt32();
                obj2 = nVar.b(mVar, this.a, i4);
            } else if (tag2 == WireFormat.f4959d) {
                if (obj2 != null) {
                    nVar.h(v0Var, obj2, mVar, qVar);
                } else {
                    byteString = v0Var.readBytes();
                }
            } else if (!v0Var.skipField()) {
                break;
            }
        }
        if (v0Var.getTag() != WireFormat.f4957b) {
            throw InvalidProtocolBufferException.b();
        }
        if (byteString != null) {
            if (obj2 != null) {
                nVar.i(byteString, obj2, mVar, qVar);
            } else {
                c1Var.d(obj, i4, byteString);
            }
        }
        return true;
    }

    private void g(c1 c1Var, Object obj, Writer writer) {
        c1Var.s(c1Var.g(obj), writer);
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public void a(Object obj, v0 v0Var, m mVar) {
        d(this.f5075b, this.f5077d, obj, v0Var, mVar);
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public void b(Object obj, Writer writer) {
        Iterator n4 = this.f5077d.c(obj).n();
        if (n4.hasNext()) {
            androidx.appcompat.app.b0.a(((Map.Entry) n4.next()).getKey());
            throw null;
        }
        g(this.f5075b, obj, writer);
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public boolean equals(Object obj, Object obj2) {
        if (!this.f5075b.g(obj).equals(this.f5075b.g(obj2))) {
            return false;
        }
        if (this.f5076c) {
            return this.f5077d.c(obj).equals(this.f5077d.c(obj2));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public int getSerializedSize(Object obj) {
        int c2 = c(this.f5075b, obj);
        return this.f5076c ? c2 + this.f5077d.c(obj).f() : c2;
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public int hashCode(Object obj) {
        int hashCode = this.f5075b.g(obj).hashCode();
        return this.f5076c ? (hashCode * 53) + this.f5077d.c(obj).hashCode() : hashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public final boolean isInitialized(Object obj) {
        return this.f5077d.c(obj).k();
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public void makeImmutable(Object obj) {
        this.f5075b.j(obj);
        this.f5077d.f(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public void mergeFrom(Object obj, Object obj2) {
        y0.F(this.f5075b, obj, obj2);
        if (this.f5076c) {
            y0.D(this.f5077d, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public Object newInstance() {
        i0 i0Var = this.a;
        return i0Var instanceof GeneratedMessageLite ? ((GeneratedMessageLite) i0Var).E() : i0Var.newBuilderForType().buildPartial();
    }
}
