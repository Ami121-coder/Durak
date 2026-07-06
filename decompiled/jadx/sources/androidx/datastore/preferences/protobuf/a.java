package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i0;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public abstract class a implements i0 {
    protected int memoizedHashCode = 0;

    /* renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0031a implements i0.a {
        protected static void c(Iterable iterable, List list) {
            u.a(iterable);
            if (!(iterable instanceof w)) {
                if (iterable instanceof r0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    d(iterable, list);
                    return;
                }
            }
            List underlyingElements = ((w) iterable).getUnderlyingElements();
            w wVar = (w) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (wVar.size() - size) + " is null.";
                    for (int size2 = wVar.size() - 1; size2 >= size; size2--) {
                        wVar.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof ByteString) {
                    wVar.c((ByteString) obj);
                } else if (obj instanceof byte[]) {
                    wVar.c(ByteString.f((byte[]) obj));
                } else {
                    wVar.add((String) obj);
                }
            }
        }

        private static void d(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public static UninitializedMessageException e(i0 i0Var) {
            return new UninitializedMessageException(i0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void a(Iterable iterable, List list) {
        AbstractC0031a.c(iterable, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int c(w0 w0Var);

    /* JADX INFO: Access modifiers changed from: package-private */
    public UninitializedMessageException d() {
        return new UninitializedMessageException(this);
    }

    public void e(OutputStream outputStream) {
        CodedOutputStream Y = CodedOutputStream.Y(outputStream, CodedOutputStream.C(getSerializedSize()));
        b(Y);
        Y.V();
    }
}
