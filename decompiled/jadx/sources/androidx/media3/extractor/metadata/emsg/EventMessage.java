package androidx.media3.extractor.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.a;
import androidx.media3.common.b;
import java.util.Arrays;
import v0.t;
import y0.n0;

/* loaded from: classes.dex */
public final class EventMessage implements Metadata.Entry {

    /* renamed from: b, reason: collision with root package name */
    public final String f7489b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7490c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7491d;

    /* renamed from: e, reason: collision with root package name */
    public final long f7492e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f7493f;

    /* renamed from: g, reason: collision with root package name */
    private int f7494g;

    /* renamed from: h, reason: collision with root package name */
    private static final androidx.media3.common.a f7487h = new a.b().o0("application/id3").K();

    /* renamed from: i, reason: collision with root package name */
    private static final androidx.media3.common.a f7488i = new a.b().o0("application/x-scte35").K();
    public static final Parcelable.Creator<EventMessage> CREATOR = new a();

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventMessage[] newArray(int i4) {
            return new EventMessage[i4];
        }
    }

    EventMessage(Parcel parcel) {
        this.f7489b = (String) n0.h(parcel.readString());
        this.f7490c = (String) n0.h(parcel.readString());
        this.f7491d = parcel.readLong();
        this.f7492e = parcel.readLong();
        this.f7493f = (byte[]) n0.h(parcel.createByteArray());
    }

    public EventMessage(String str, String str2, long j2, long j4, byte[] bArr) {
        this.f7489b = str;
        this.f7490c = str2;
        this.f7491d = j2;
        this.f7492e = j4;
        this.f7493f = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EventMessage.class != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f7491d == eventMessage.f7491d && this.f7492e == eventMessage.f7492e && n0.c(this.f7489b, eventMessage.f7489b) && n0.c(this.f7490c, eventMessage.f7490c) && Arrays.equals(this.f7493f, eventMessage.f7493f);
    }

    public int hashCode() {
        if (this.f7494g == 0) {
            String str = this.f7489b;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f7490c;
            int hashCode2 = str2 != null ? str2.hashCode() : 0;
            long j2 = this.f7491d;
            int i4 = (((hashCode + hashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j4 = this.f7492e;
            this.f7494g = ((i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + Arrays.hashCode(this.f7493f);
        }
        return this.f7494g;
    }

    @Override // androidx.media3.common.Metadata.Entry
    public androidx.media3.common.a q() {
        String str = this.f7489b;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1468477611:
                if (str.equals("urn:scte:scte35:2014:bin")) {
                    c2 = 0;
                    break;
                }
                break;
            case -795945609:
                if (str.equals("https://aomedia.org/emsg/ID3")) {
                    c2 = 1;
                    break;
                }
                break;
            case 1303648457:
                if (str.equals("https://developer.apple.com/streaming/emsg-id3")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return f7488i;
            case 1:
            case 2:
                return f7487h;
            default:
                return null;
        }
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ void s(b.C0047b c0047b) {
        t.c(this, c0047b);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public byte[] t() {
        if (q() != null) {
            return this.f7493f;
        }
        return null;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f7489b + ", id=" + this.f7492e + ", durationMs=" + this.f7491d + ", value=" + this.f7490c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f7489b);
        parcel.writeString(this.f7490c);
        parcel.writeLong(this.f7491d);
        parcel.writeLong(this.f7492e);
        parcel.writeByteArray(this.f7493f);
    }
}
