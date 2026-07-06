package androidx.activity;

/* loaded from: classes.dex */
public abstract class w {

    /* loaded from: classes.dex */
    public static final class a extends u {
        final /* synthetic */ l7.l a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z4, l7.l lVar) {
            super(z4);
            this.a = lVar;
        }

        @Override // androidx.activity.u
        public void handleOnBackPressed() {
            this.a.invoke(this);
        }
    }

    public static final u a(OnBackPressedDispatcher onBackPressedDispatcher, androidx.lifecycle.n nVar, boolean z4, l7.l lVar) {
        kotlin.jvm.internal.p.i(onBackPressedDispatcher, "<this>");
        kotlin.jvm.internal.p.i(lVar, "onBackPressed");
        a aVar = new a(z4, lVar);
        if (nVar != null) {
            onBackPressedDispatcher.i(nVar, aVar);
        } else {
            onBackPressedDispatcher.h(aVar);
        }
        return aVar;
    }

    public static /* synthetic */ u b(OnBackPressedDispatcher onBackPressedDispatcher, androidx.lifecycle.n nVar, boolean z4, l7.l lVar, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            nVar = null;
        }
        if ((i4 & 2) != 0) {
            z4 = true;
        }
        return a(onBackPressedDispatcher, nVar, z4, lVar);
    }
}
