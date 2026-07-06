package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;

/* loaded from: classes.dex */
public class c0 {
    private final a a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f4994b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f4995c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        public final WireFormat.FieldType a;

        /* renamed from: b, reason: collision with root package name */
        public final Object f4996b;

        /* renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f4997c;

        /* renamed from: d, reason: collision with root package name */
        public final Object f4998d;

        public a(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.a = fieldType;
            this.f4996b = obj;
            this.f4997c = fieldType2;
            this.f4998d = obj2;
        }
    }

    private c0(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.a = new a(fieldType, obj, fieldType2, obj2);
        this.f4994b = obj;
        this.f4995c = obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(a aVar, Object obj, Object obj2) {
        return q.b(aVar.a, 1, obj) + q.b(aVar.f4997c, 2, obj2);
    }

    public static c0 d(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        return new c0(fieldType, obj, fieldType2, obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(CodedOutputStream codedOutputStream, a aVar, Object obj, Object obj2) {
        q.u(codedOutputStream, aVar.a, 1, obj);
        q.u(codedOutputStream, aVar.f4997c, 2, obj2);
    }

    public int a(int i4, Object obj, Object obj2) {
        return CodedOutputStream.O(i4) + CodedOutputStream.y(b(this.a, obj, obj2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a c() {
        return this.a;
    }
}
