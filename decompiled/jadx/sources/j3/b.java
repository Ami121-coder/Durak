package j3;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* loaded from: classes.dex */
public interface b extends Closeable {
    Cursor L(e eVar);

    Cursor O(String str);

    boolean V();

    void beginTransaction();

    f compileStatement(String str);

    void endTransaction();

    void execSQL(String str);

    List h();

    boolean isOpen();

    Cursor o(e eVar, CancellationSignal cancellationSignal);

    void p(String str, Object[] objArr);

    void setTransactionSuccessful();

    String y();
}
