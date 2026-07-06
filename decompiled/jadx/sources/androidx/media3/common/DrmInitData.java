package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import v0.g;
import v0.u;
import y0.n0;

/* loaded from: classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    private final SchemeData[] f5672b;

    /* renamed from: c, reason: collision with root package name */
    private int f5673c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5674d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5675e;

    /* loaded from: classes.dex */
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        private int f5676b;

        /* renamed from: c, reason: collision with root package name */
        public final UUID f5677c;

        /* renamed from: d, reason: collision with root package name */
        public final String f5678d;

        /* renamed from: e, reason: collision with root package name */
        public final String f5679e;

        /* renamed from: f, reason: collision with root package name */
        public final byte[] f5680f;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SchemeData[] newArray(int i4) {
                return new SchemeData[i4];
            }
        }

        SchemeData(Parcel parcel) {
            this.f5677c = new UUID(parcel.readLong(), parcel.readLong());
            this.f5678d = parcel.readString();
            this.f5679e = (String) n0.h(parcel.readString());
            this.f5680f = parcel.createByteArray();
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            this.f5677c = (UUID) y0.a.e(uuid);
            this.f5678d = str;
            this.f5679e = u.r((String) y0.a.e(str2));
            this.f5680f = bArr;
        }

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public boolean a(SchemeData schemeData) {
            return c() && !schemeData.c() && d(schemeData.f5677c);
        }

        public SchemeData b(byte[] bArr) {
            return new SchemeData(this.f5677c, this.f5678d, this.f5679e, bArr);
        }

        public boolean c() {
            return this.f5680f != null;
        }

        public boolean d(UUID uuid) {
            return g.a.equals(this.f5677c) || uuid.equals(this.f5677c);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return n0.c(this.f5678d, schemeData.f5678d) && n0.c(this.f5679e, schemeData.f5679e) && n0.c(this.f5677c, schemeData.f5677c) && Arrays.equals(this.f5680f, schemeData.f5680f);
        }

        public int hashCode() {
            if (this.f5676b == 0) {
                int hashCode = this.f5677c.hashCode() * 31;
                String str = this.f5678d;
                this.f5676b = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f5679e.hashCode()) * 31) + Arrays.hashCode(this.f5680f);
            }
            return this.f5676b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            parcel.writeLong(this.f5677c.getMostSignificantBits());
            parcel.writeLong(this.f5677c.getLeastSignificantBits());
            parcel.writeString(this.f5678d);
            parcel.writeString(this.f5679e);
            parcel.writeByteArray(this.f5680f);
        }
    }

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DrmInitData[] newArray(int i4) {
            return new DrmInitData[i4];
        }
    }

    DrmInitData(Parcel parcel) {
        this.f5674d = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) n0.h((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f5672b = schemeDataArr;
        this.f5675e = schemeDataArr.length;
    }

    public DrmInitData(String str, List list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    private DrmInitData(String str, boolean z4, SchemeData... schemeDataArr) {
        this.f5674d = str;
        schemeDataArr = z4 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f5672b = schemeDataArr;
        this.f5675e = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    public DrmInitData(String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    public DrmInitData(List list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this((String) null, schemeDataArr);
    }

    private static boolean b(ArrayList arrayList, int i4, UUID uuid) {
        for (int i5 = 0; i5 < i4; i5++) {
            if (((SchemeData) arrayList.get(i5)).f5677c.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    public static DrmInitData d(DrmInitData drmInitData, DrmInitData drmInitData2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f5674d;
            for (SchemeData schemeData : drmInitData.f5672b) {
                if (schemeData.c()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f5674d;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f5672b) {
                if (schemeData2.c() && !b(arrayList, size, schemeData2.f5677c)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = g.a;
        return uuid.equals(schemeData.f5677c) ? uuid.equals(schemeData2.f5677c) ? 0 : 1 : schemeData.f5677c.compareTo(schemeData2.f5677c);
    }

    public DrmInitData c(String str) {
        return n0.c(this.f5674d, str) ? this : new DrmInitData(str, false, this.f5672b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SchemeData e(int i4) {
        return this.f5672b[i4];
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DrmInitData.class != obj.getClass()) {
            return false;
        }
        DrmInitData drmInitData = (DrmInitData) obj;
        return n0.c(this.f5674d, drmInitData.f5674d) && Arrays.equals(this.f5672b, drmInitData.f5672b);
    }

    public int hashCode() {
        if (this.f5673c == 0) {
            String str = this.f5674d;
            this.f5673c = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f5672b);
        }
        return this.f5673c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f5674d);
        parcel.writeTypedArray(this.f5672b, 0);
    }
}
