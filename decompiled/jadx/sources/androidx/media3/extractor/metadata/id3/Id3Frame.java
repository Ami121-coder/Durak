package androidx.media3.extractor.metadata.id3;

import androidx.media3.common.Metadata;
import androidx.media3.common.a;
import androidx.media3.common.b;
import v0.t;

/* loaded from: classes.dex */
public abstract class Id3Frame implements Metadata.Entry {

    /* renamed from: b, reason: collision with root package name */
    public final String f7537b;

    public Id3Frame(String str) {
        this.f7537b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ a q() {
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
        return this.f7537b;
    }
}
