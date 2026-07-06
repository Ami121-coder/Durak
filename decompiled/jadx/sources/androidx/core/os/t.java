package androidx.core.os;

import android.os.OutcomeReceiver;

/* loaded from: classes.dex */
public abstract class t {
    public static final OutcomeReceiver a(e7.c cVar) {
        return s.a(new ContinuationOutcomeReceiver(cVar));
    }
}
