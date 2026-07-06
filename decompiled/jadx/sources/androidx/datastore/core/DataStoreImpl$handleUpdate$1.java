package androidx.datastore.core;

import androidx.recyclerview.widget.RecyclerView;
import com.badlogic.gdx.Input;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.coroutines.jvm.internal.d(c = "9", f = "-", l = {237, Input.Keys.COLON, 246}, m = "<")
/* loaded from: classes.dex */
public final class DataStoreImpl$handleUpdate$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$handleUpdate$1(DataStoreImpl dataStoreImpl, e7.c cVar) {
        super(cVar);
        this.this$0 = dataStoreImpl;
    }

    public final Object invokeSuspend(Object obj) {
        Object t4;
        this.result = obj;
        this.label |= RecyclerView.UNDEFINED_DURATION;
        t4 = this.this$0.t(null, this);
        return t4;
    }
}
