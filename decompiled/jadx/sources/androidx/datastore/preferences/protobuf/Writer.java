package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.c0;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public interface Writer {

    /* loaded from: classes.dex */
    public enum FieldOrder {
        ASCENDING,
        DESCENDING
    }

    void a(int i4, List list, w0 w0Var);

    void b(int i4, ByteString byteString);

    void c(int i4, Object obj, w0 w0Var);

    void d(int i4, c0.a aVar, Map map);

    void e(int i4, Object obj, w0 w0Var);

    void f(int i4, List list, w0 w0Var);

    FieldOrder fieldOrder();

    void writeBool(int i4, boolean z4);

    void writeBoolList(int i4, List list, boolean z4);

    void writeBytesList(int i4, List list);

    void writeDouble(int i4, double d3);

    void writeDoubleList(int i4, List list, boolean z4);

    void writeEndGroup(int i4);

    void writeEnum(int i4, int i5);

    void writeEnumList(int i4, List list, boolean z4);

    void writeFixed32(int i4, int i5);

    void writeFixed32List(int i4, List list, boolean z4);

    void writeFixed64(int i4, long j2);

    void writeFixed64List(int i4, List list, boolean z4);

    void writeFloat(int i4, float f4);

    void writeFloatList(int i4, List list, boolean z4);

    void writeInt32(int i4, int i5);

    void writeInt32List(int i4, List list, boolean z4);

    void writeInt64(int i4, long j2);

    void writeInt64List(int i4, List list, boolean z4);

    void writeMessageSetItem(int i4, Object obj);

    void writeSFixed32(int i4, int i5);

    void writeSFixed32List(int i4, List list, boolean z4);

    void writeSFixed64(int i4, long j2);

    void writeSFixed64List(int i4, List list, boolean z4);

    void writeSInt32(int i4, int i5);

    void writeSInt32List(int i4, List list, boolean z4);

    void writeSInt64(int i4, long j2);

    void writeSInt64List(int i4, List list, boolean z4);

    void writeStartGroup(int i4);

    void writeString(int i4, String str);

    void writeStringList(int i4, List list);

    void writeUInt32(int i4, int i5);

    void writeUInt32List(int i4, List list, boolean z4);

    void writeUInt64(int i4, long j2);

    void writeUInt64List(int i4, List list, boolean z4);
}
