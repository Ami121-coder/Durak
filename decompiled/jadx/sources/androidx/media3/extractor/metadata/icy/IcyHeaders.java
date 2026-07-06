package androidx.media3.extractor.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.b;
import v0.t;
import y0.n0;

/* loaded from: classes.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final int f7505b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7506c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7507d;

    /* renamed from: e, reason: collision with root package name */
    public final String f7508e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f7509f;

    /* renamed from: g, reason: collision with root package name */
    public final int f7510g;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IcyHeaders createFromParcel(Parcel parcel) {
            return new IcyHeaders(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IcyHeaders[] newArray(int i4) {
            return new IcyHeaders[i4];
        }
    }

    public IcyHeaders(int i4, String str, String str2, String str3, boolean z4, int i5) {
        y0.a.a(i5 == -1 || i5 > 0);
        this.f7505b = i4;
        this.f7506c = str;
        this.f7507d = str2;
        this.f7508e = str3;
        this.f7509f = z4;
        this.f7510g = i5;
    }

    IcyHeaders(Parcel parcel) {
        this.f7505b = parcel.readInt();
        this.f7506c = parcel.readString();
        this.f7507d = parcel.readString();
        this.f7508e = parcel.readString();
        this.f7509f = n0.P0(parcel);
        this.f7510g = parcel.readInt();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.media3.extractor.metadata.icy.IcyHeaders a(java.util.Map r13) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.metadata.icy.IcyHeaders.a(java.util.Map):androidx.media3.extractor.metadata.icy.IcyHeaders");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyHeaders.class != obj.getClass()) {
            return false;
        }
        IcyHeaders icyHeaders = (IcyHeaders) obj;
        return this.f7505b == icyHeaders.f7505b && n0.c(this.f7506c, icyHeaders.f7506c) && n0.c(this.f7507d, icyHeaders.f7507d) && n0.c(this.f7508e, icyHeaders.f7508e) && this.f7509f == icyHeaders.f7509f && this.f7510g == icyHeaders.f7510g;
    }

    public int hashCode() {
        int i4 = (527 + this.f7505b) * 31;
        String str = this.f7506c;
        int hashCode = (i4 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f7507d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f7508e;
        return ((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f7509f ? 1 : 0)) * 31) + this.f7510g;
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ androidx.media3.common.a q() {
        return t.b(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public void s(b.C0047b c0047b) {
        String str = this.f7507d;
        if (str != null) {
            c0047b.l0(str);
        }
        String str2 = this.f7506c;
        if (str2 != null) {
            c0047b.b0(str2);
        }
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ byte[] t() {
        return t.a(this);
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f7507d + "\", genre=\"" + this.f7506c + "\", bitrate=" + this.f7505b + ", metadataInterval=" + this.f7510g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f7505b);
        parcel.writeString(this.f7506c);
        parcel.writeString(this.f7507d);
        parcel.writeString(this.f7508e);
        n0.k1(parcel, this.f7509f);
        parcel.writeInt(this.f7510g);
    }
}
