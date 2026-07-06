package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.b;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import i2.c;
import java.util.ArrayList;
import java.util.List;
import y0.n0;

/* loaded from: classes.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new a();

    /* renamed from: c, reason: collision with root package name */
    public final String f7548c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7549d;

    /* renamed from: e, reason: collision with root package name */
    public final ImmutableList f7550e;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame[] newArray(int i4) {
            return new TextInformationFrame[i4];
        }
    }

    private TextInformationFrame(Parcel parcel) {
        this((String) y0.a.e(parcel.readString()), parcel.readString(), ImmutableList.copyOf((String[]) y0.a.e(parcel.createStringArray())));
    }

    /* synthetic */ TextInformationFrame(Parcel parcel, a aVar) {
        this(parcel);
    }

    public TextInformationFrame(String str, String str2, List list) {
        super(str);
        y0.a.a(!list.isEmpty());
        this.f7548c = str2;
        ImmutableList copyOf = ImmutableList.copyOf(list);
        this.f7550e = copyOf;
        this.f7549d = (String) copyOf.get(0);
    }

    private static List a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return n0.c(this.f7537b, textInformationFrame.f7537b) && n0.c(this.f7548c, textInformationFrame.f7548c) && this.f7550e.equals(textInformationFrame.f7550e);
    }

    public int hashCode() {
        int hashCode = (527 + this.f7537b.hashCode()) * 31;
        String str = this.f7548c;
        return ((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f7550e.hashCode();
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, androidx.media3.common.Metadata.Entry
    public void s(b.C0047b c0047b) {
        String str = this.f7537b;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c2 = 0;
                    break;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c2 = 1;
                    break;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c2 = 2;
                    break;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c2 = 3;
                    break;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c2 = 4;
                    break;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c2 = 5;
                    break;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c2 = 6;
                    break;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c2 = 7;
                    break;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c2 = 11;
                    break;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c2 = 14;
                    break;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c2 = 15;
                    break;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c2 = 16;
                    break;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c2 = 17;
                    break;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c2 = 18;
                    break;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c2 = 19;
                    break;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c2 = 20;
                    break;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c2 = 21;
                    break;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c2 = 22;
                    break;
                }
                break;
        }
        try {
            switch (c2) {
                case 0:
                case '\n':
                    c0047b.O((CharSequence) this.f7550e.get(0));
                    return;
                case 1:
                case 11:
                    c0047b.T((CharSequence) this.f7550e.get(0));
                    return;
                case 2:
                case '\r':
                    String str2 = (String) this.f7550e.get(0);
                    c0047b.g0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).f0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    return;
                case 3:
                case 18:
                    c0047b.P((CharSequence) this.f7550e.get(0));
                    return;
                case 4:
                case 19:
                    c0047b.N((CharSequence) this.f7550e.get(0));
                    return;
                case 5:
                case 20:
                    c0047b.U((CharSequence) this.f7550e.get(0));
                    return;
                case 6:
                case 21:
                    String[] Z0 = n0.Z0((String) this.f7550e.get(0), "/");
                    c0047b.q0(Integer.valueOf(Integer.parseInt(Z0[0]))).p0(Z0.length > 1 ? Integer.valueOf(Integer.parseInt(Z0[1])) : null);
                    return;
                case 7:
                case 17:
                    c0047b.n0((CharSequence) this.f7550e.get(0));
                    return;
                case '\b':
                case 16:
                    c0047b.r0((CharSequence) this.f7550e.get(0));
                    return;
                case '\t':
                case 22:
                    c0047b.h0(Integer.valueOf(Integer.parseInt((String) this.f7550e.get(0))));
                    return;
                case '\f':
                    Integer tryParse = Ints.tryParse((String) this.f7550e.get(0));
                    if (tryParse == null) {
                        c0047b.b0((CharSequence) this.f7550e.get(0));
                        return;
                    }
                    String a3 = c.a(tryParse.intValue());
                    if (a3 != null) {
                        c0047b.b0(a3);
                        return;
                    }
                    return;
                case 14:
                    List a5 = a((String) this.f7550e.get(0));
                    int size = a5.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size != 3) {
                                return;
                            } else {
                                c0047b.f0((Integer) a5.get(2));
                            }
                        }
                        c0047b.g0((Integer) a5.get(1));
                    }
                    c0047b.h0((Integer) a5.get(0));
                    return;
                case 15:
                    List a6 = a((String) this.f7550e.get(0));
                    int size2 = a6.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 != 3) {
                                return;
                            } else {
                                c0047b.i0((Integer) a6.get(2));
                            }
                        }
                        c0047b.j0((Integer) a6.get(1));
                    }
                    c0047b.k0((Integer) a6.get(0));
                    return;
                default:
                    return;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f7537b + ": description=" + this.f7548c + ": values=" + this.f7550e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f7537b);
        parcel.writeString(this.f7548c);
        parcel.writeStringArray((String[]) this.f7550e.toArray(new String[0]));
    }
}
