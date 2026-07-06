package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.b;
import com.google.common.primitives.Ints;
import java.util.Arrays;
import v0.t;
import y0.n0;

/* loaded from: classes.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final String f5902b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f5903c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5904d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5905e;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry createFromParcel(Parcel parcel) {
            return new MdtaMetadataEntry(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry[] newArray(int i4) {
            return new MdtaMetadataEntry[i4];
        }
    }

    private MdtaMetadataEntry(Parcel parcel) {
        this.f5902b = (String) n0.h(parcel.readString());
        this.f5903c = (byte[]) n0.h(parcel.createByteArray());
        this.f5904d = parcel.readInt();
        this.f5905e = parcel.readInt();
    }

    /* synthetic */ MdtaMetadataEntry(Parcel parcel, a aVar) {
        this(parcel);
    }

    public MdtaMetadataEntry(String str, byte[] bArr, int i4, int i5) {
        this.f5902b = str;
        this.f5903c = bArr;
        this.f5904d = i4;
        this.f5905e = i5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MdtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
        return this.f5902b.equals(mdtaMetadataEntry.f5902b) && Arrays.equals(this.f5903c, mdtaMetadataEntry.f5903c) && this.f5904d == mdtaMetadataEntry.f5904d && this.f5905e == mdtaMetadataEntry.f5905e;
    }

    public int hashCode() {
        return ((((((527 + this.f5902b.hashCode()) * 31) + Arrays.hashCode(this.f5903c)) * 31) + this.f5904d) * 31) + this.f5905e;
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ androidx.media3.common.a q() {
        return t.b(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ void s(b.C0047b c0047b) {
        t.c(this, c0047b);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ byte[] t() {
        return t.a(this);
    }

    public String toString() {
        int i4 = this.f5905e;
        return "mdta: key=" + this.f5902b + ", value=" + (i4 != 1 ? i4 != 23 ? i4 != 67 ? n0.f1(this.f5903c) : String.valueOf(Ints.fromByteArray(this.f5903c)) : String.valueOf(Float.intBitsToFloat(Ints.fromByteArray(this.f5903c))) : n0.G(this.f5903c));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f5902b);
        parcel.writeByteArray(this.f5903c);
        parcel.writeInt(this.f5904d);
        parcel.writeInt(this.f5905e);
    }
}
