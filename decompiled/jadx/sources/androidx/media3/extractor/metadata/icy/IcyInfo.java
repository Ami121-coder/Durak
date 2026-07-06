package androidx.media3.extractor.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.b;
import java.util.Arrays;
import v0.t;

/* loaded from: classes.dex */
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f7511b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7512c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7513d;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IcyInfo createFromParcel(Parcel parcel) {
            return new IcyInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IcyInfo[] newArray(int i4) {
            return new IcyInfo[i4];
        }
    }

    IcyInfo(Parcel parcel) {
        this.f7511b = (byte[]) y0.a.e(parcel.createByteArray());
        this.f7512c = parcel.readString();
        this.f7513d = parcel.readString();
    }

    public IcyInfo(byte[] bArr, String str, String str2) {
        this.f7511b = bArr;
        this.f7512c = str;
        this.f7513d = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f7511b, ((IcyInfo) obj).f7511b);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f7511b);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ androidx.media3.common.a q() {
        return t.b(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public void s(b.C0047b c0047b) {
        String str = this.f7512c;
        if (str != null) {
            c0047b.n0(str);
        }
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ byte[] t() {
        return t.a(this);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f7512c, this.f7513d, Integer.valueOf(this.f7511b.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeByteArray(this.f7511b);
        parcel.writeString(this.f7512c);
        parcel.writeString(this.f7513d);
    }
}
