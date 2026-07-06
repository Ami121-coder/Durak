package a1;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.database.DatabaseIOException;
import v0.s;
import y0.n0;

/* loaded from: classes.dex */
public abstract class d {
    static {
        s.a("media3.database");
    }

    private static String[] a(int i4, String str) {
        return new String[]{Integer.toString(i4), str};
    }

    public static int b(SQLiteDatabase sQLiteDatabase, int i4, String str) {
        try {
            if (!n0.e1(sQLiteDatabase, "ExoPlayerVersions")) {
                return -1;
            }
            Cursor query = sQLiteDatabase.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", a(i4, str), null, null, null);
            try {
                if (query.getCount() == 0) {
                    query.close();
                    return -1;
                }
                query.moveToNext();
                int i5 = query.getInt(0);
                query.close();
                return i5;
            } finally {
            }
        } catch (SQLException e4) {
            throw new DatabaseIOException(e4);
        }
    }

    public static void c(SQLiteDatabase sQLiteDatabase, int i4, String str) {
        try {
            if (n0.e1(sQLiteDatabase, "ExoPlayerVersions")) {
                sQLiteDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", a(i4, str));
            }
        } catch (SQLException e4) {
            throw new DatabaseIOException(e4);
        }
    }

    public static void d(SQLiteDatabase sQLiteDatabase, int i4, String str, int i5) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i4));
            contentValues.put("instance_uid", str);
            contentValues.put("version", Integer.valueOf(i5));
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e4) {
            throw new DatabaseIOException(e4);
        }
    }
}
