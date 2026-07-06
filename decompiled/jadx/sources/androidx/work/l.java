package androidx.work;

import androidx.work.s;

/* loaded from: classes.dex */
public final class l extends s {

    /* loaded from: classes.dex */
    public static final class a extends s.a {
        public a(Class cls) {
            super(cls);
            this.f8669c.f15028d = OverwritingInputMerger.class.getName();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.s.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public l c() {
            if (this.a && this.f8669c.f15034j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new l(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.s.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a d() {
            return this;
        }
    }

    l(a aVar) {
        super(aVar.f8668b, aVar.f8669c, aVar.f8670d);
    }

    public static l d(Class cls) {
        return (l) new a(cls).b();
    }
}
