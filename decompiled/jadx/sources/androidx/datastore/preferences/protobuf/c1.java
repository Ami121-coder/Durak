package androidx.datastore.preferences.protobuf;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class c1 {
    private static volatile int a = 100;

    private final void l(Object obj, v0 v0Var, int i4) {
        while (v0Var.getFieldNumber() != Integer.MAX_VALUE && m(obj, v0Var, i4)) {
        }
    }

    abstract void a(Object obj, int i4, int i5);

    abstract void b(Object obj, int i4, long j2);

    abstract void c(Object obj, int i4, Object obj2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void d(Object obj, int i4, ByteString byteString);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void e(Object obj, int i4, long j2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Object f(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Object g(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int h(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int i(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void j(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Object k(Object obj, Object obj2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean m(Object obj, v0 v0Var, int i4) {
        int tag = v0Var.getTag();
        int a3 = WireFormat.a(tag);
        int b2 = WireFormat.b(tag);
        if (b2 == 0) {
            e(obj, a3, v0Var.readInt64());
            return true;
        }
        if (b2 == 1) {
            b(obj, a3, v0Var.readFixed64());
            return true;
        }
        if (b2 == 2) {
            d(obj, a3, v0Var.readBytes());
            return true;
        }
        if (b2 != 3) {
            if (b2 == 4) {
                return false;
            }
            if (b2 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a(obj, a3, v0Var.readFixed32());
            return true;
        }
        Object n4 = n();
        int c2 = WireFormat.c(a3, 4);
        int i5 = i4 + 1;
        if (i5 >= a) {
            throw InvalidProtocolBufferException.i();
        }
        l(n4, v0Var, i5);
        if (c2 != v0Var.getTag()) {
            throw InvalidProtocolBufferException.b();
        }
        c(obj, a3, r(n4));
        return true;
    }

    abstract Object n();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void o(Object obj, Object obj2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void p(Object obj, Object obj2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean q(v0 v0Var);

    abstract Object r(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void s(Object obj, Writer writer);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void t(Object obj, Writer writer);
}
