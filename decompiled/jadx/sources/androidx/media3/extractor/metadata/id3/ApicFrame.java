package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.b;
import java.util.Arrays;
import y0.n0;

/* loaded from: classes.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new a();

    /* renamed from: c, reason: collision with root package name */
    public final String f7514c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7515d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7516e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f7517f;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApicFrame[] newArray(int i4) {
            return new ApicFrame[i4];
        }
    }

    ApicFrame(Parcel parcel) {
        super("APIC");
        this.f7514c = (String) n0.h(parcel.readString());
        this.f7515d = parcel.readString();
        this.f7516e = parcel.readInt();
        this.f7517f = (byte[]) n0.h(parcel.createByteArray());
    }

    public ApicFrame(String str, String str2, int i4, byte[] bArr) {
        super("APIC");
        this.f7514c = str;
        this.f7515d = str2;
        this.f7516e = i4;
        this.f7517f = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f7516e == apicFrame.f7516e && n0.c(this.f7514c, apicFrame.f7514c) && n0.c(this.f7515d, apicFrame.f7515d) && Arrays.equals(this.f7517f, apicFrame.f7517f);
    }

    public int hashCode() {
        int i4 = (527 + this.f7516e) * 31;
        String str = this.f7514c;
        int hashCode = (i4 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f7515d;
        return ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f7517f);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, androidx.media3.common.Metadata.Entry
    public void s(b.C0047b c0047b) {
        c0047b.J(this.f7517f, this.f7516e);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f7537b + ": mimeType=" + this.f7514c + ", description=" + this.f7515d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f7514c);
        parcel.writeString(this.f7515d);
        parcel.writeInt(this.f7516e);
        parcel.writeByteArray(this.f7517f);
    }
}
