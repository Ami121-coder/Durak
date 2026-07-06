package h3;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class c {
    public static void a(j3.b bVar) {
        ArrayList<String> arrayList = new ArrayList();
        Cursor O = bVar.O("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (O.moveToNext()) {
            try {
                arrayList.add(O.getString(0));
            } catch (Throwable th) {
                O.close();
                throw th;
            }
        }
        O.close();
        for (String str : arrayList) {
            if (str.startsWith("room_fts_content_sync_")) {
                bVar.execSQL("DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    public static Cursor b(RoomDatabase roomDatabase, j3.e eVar, boolean z4, CancellationSignal cancellationSignal) {
        Cursor q4 = roomDatabase.q(eVar, cancellationSignal);
        if (!z4 || !(q4 instanceof AbstractWindowedCursor)) {
            return q4;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) q4;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? b.a(abstractWindowedCursor) : q4;
    }

    public static int c(File file) {
        AbstractInterruptibleChannel abstractInterruptibleChannel = null;
        try {
            ByteBuffer allocate = ByteBuffer.allocate(4);
            FileChannel channel = new FileInputStream(file).getChannel();
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(allocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            allocate.rewind();
            int i4 = allocate.getInt();
            channel.close();
            return i4;
        } catch (Throwable th) {
            if (0 != 0) {
                abstractInterruptibleChannel.close();
            }
            throw th;
        }
    }
}
