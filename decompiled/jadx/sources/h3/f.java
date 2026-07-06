package h3;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class f {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f9396b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f9397c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f9398d;

    /* loaded from: classes.dex */
    public static class a {
        public final String a;

        /* renamed from: b, reason: collision with root package name */
        public final String f9399b;

        /* renamed from: c, reason: collision with root package name */
        public final int f9400c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f9401d;

        /* renamed from: e, reason: collision with root package name */
        public final int f9402e;

        /* renamed from: f, reason: collision with root package name */
        public final String f9403f;

        /* renamed from: g, reason: collision with root package name */
        private final int f9404g;

        public a(String str, String str2, boolean z4, int i4, String str3, int i5) {
            this.a = str;
            this.f9399b = str2;
            this.f9401d = z4;
            this.f9402e = i4;
            this.f9400c = a(str2);
            this.f9403f = str3;
            this.f9404g = i5;
        }

        private static int a(String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                return 3;
            }
            if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                return 2;
            }
            if (upperCase.contains("BLOB")) {
                return 5;
            }
            return (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f9402e != aVar.f9402e || !this.a.equals(aVar.a) || this.f9401d != aVar.f9401d) {
                return false;
            }
            if (this.f9404g == 1 && aVar.f9404g == 2 && (str3 = this.f9403f) != null && !str3.equals(aVar.f9403f)) {
                return false;
            }
            if (this.f9404g == 2 && aVar.f9404g == 1 && (str2 = aVar.f9403f) != null && !str2.equals(this.f9403f)) {
                return false;
            }
            int i4 = this.f9404g;
            return (i4 == 0 || i4 != aVar.f9404g || ((str = this.f9403f) == null ? aVar.f9403f == null : str.equals(aVar.f9403f))) && this.f9400c == aVar.f9400c;
        }

        public int hashCode() {
            return (((((this.a.hashCode() * 31) + this.f9400c) * 31) + (this.f9401d ? 1231 : 1237)) * 31) + this.f9402e;
        }

        public String toString() {
            return "Column{name='" + this.a + "', type='" + this.f9399b + "', affinity='" + this.f9400c + "', notNull=" + this.f9401d + ", primaryKeyPosition=" + this.f9402e + ", defaultValue='" + this.f9403f + "'}";
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public final String a;

        /* renamed from: b, reason: collision with root package name */
        public final String f9405b;

        /* renamed from: c, reason: collision with root package name */
        public final String f9406c;

        /* renamed from: d, reason: collision with root package name */
        public final List f9407d;

        /* renamed from: e, reason: collision with root package name */
        public final List f9408e;

        public b(String str, String str2, String str3, List list, List list2) {
            this.a = str;
            this.f9405b = str2;
            this.f9406c = str3;
            this.f9407d = Collections.unmodifiableList(list);
            this.f9408e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.a.equals(bVar.a) && this.f9405b.equals(bVar.f9405b) && this.f9406c.equals(bVar.f9406c) && this.f9407d.equals(bVar.f9407d)) {
                return this.f9408e.equals(bVar.f9408e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.f9405b.hashCode()) * 31) + this.f9406c.hashCode()) * 31) + this.f9407d.hashCode()) * 31) + this.f9408e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.f9405b + "', onUpdate='" + this.f9406c + "', columnNames=" + this.f9407d + ", referenceColumnNames=" + this.f9408e + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c implements Comparable {

        /* renamed from: b, reason: collision with root package name */
        final int f9409b;

        /* renamed from: c, reason: collision with root package name */
        final int f9410c;

        /* renamed from: d, reason: collision with root package name */
        final String f9411d;

        /* renamed from: e, reason: collision with root package name */
        final String f9412e;

        c(int i4, int i5, String str, String str2) {
            this.f9409b = i4;
            this.f9410c = i5;
            this.f9411d = str;
            this.f9412e = str2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i4 = this.f9409b - cVar.f9409b;
            return i4 == 0 ? this.f9410c - cVar.f9410c : i4;
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        public final String a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f9413b;

        /* renamed from: c, reason: collision with root package name */
        public final List f9414c;

        public d(String str, boolean z4, List list) {
            this.a = str;
            this.f9413b = z4;
            this.f9414c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f9413b == dVar.f9413b && this.f9414c.equals(dVar.f9414c)) {
                return this.a.startsWith("index_") ? dVar.a.startsWith("index_") : this.a.equals(dVar.a);
            }
            return false;
        }

        public int hashCode() {
            return ((((this.a.startsWith("index_") ? -1184239155 : this.a.hashCode()) * 31) + (this.f9413b ? 1 : 0)) * 31) + this.f9414c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.a + "', unique=" + this.f9413b + ", columns=" + this.f9414c + '}';
        }
    }

    public f(String str, Map map, Set set, Set set2) {
        this.a = str;
        this.f9396b = Collections.unmodifiableMap(map);
        this.f9397c = Collections.unmodifiableSet(set);
        this.f9398d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static f a(j3.b bVar, String str) {
        return new f(str, b(bVar, str), d(bVar, str), f(bVar, str));
    }

    private static Map b(j3.b bVar, String str) {
        Cursor O = bVar.O("PRAGMA table_info(`" + str + "`)");
        HashMap hashMap = new HashMap();
        try {
            if (O.getColumnCount() > 0) {
                int columnIndex = O.getColumnIndex("name");
                int columnIndex2 = O.getColumnIndex("type");
                int columnIndex3 = O.getColumnIndex("notnull");
                int columnIndex4 = O.getColumnIndex("pk");
                int columnIndex5 = O.getColumnIndex("dflt_value");
                while (O.moveToNext()) {
                    String string = O.getString(columnIndex);
                    hashMap.put(string, new a(string, O.getString(columnIndex2), O.getInt(columnIndex3) != 0, O.getInt(columnIndex4), O.getString(columnIndex5), 2));
                }
            }
            return hashMap;
        } finally {
            O.close();
        }
    }

    private static List c(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < count; i4++) {
            cursor.moveToPosition(i4);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static Set d(j3.b bVar, String str) {
        HashSet hashSet = new HashSet();
        Cursor O = bVar.O("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = O.getColumnIndex("id");
            int columnIndex2 = O.getColumnIndex("seq");
            int columnIndex3 = O.getColumnIndex("table");
            int columnIndex4 = O.getColumnIndex("on_delete");
            int columnIndex5 = O.getColumnIndex("on_update");
            List<c> c2 = c(O);
            int count = O.getCount();
            for (int i4 = 0; i4 < count; i4++) {
                O.moveToPosition(i4);
                if (O.getInt(columnIndex2) == 0) {
                    int i5 = O.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (c cVar : c2) {
                        if (cVar.f9409b == i5) {
                            arrayList.add(cVar.f9411d);
                            arrayList2.add(cVar.f9412e);
                        }
                    }
                    hashSet.add(new b(O.getString(columnIndex3), O.getString(columnIndex4), O.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            O.close();
            return hashSet;
        } catch (Throwable th) {
            O.close();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static d e(j3.b bVar, String str, boolean z4) {
        Cursor O = bVar.O("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = O.getColumnIndex("seqno");
            int columnIndex2 = O.getColumnIndex("cid");
            int columnIndex3 = O.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (O.moveToNext()) {
                    if (O.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(O.getInt(columnIndex)), O.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                d dVar = new d(str, z4, arrayList);
                O.close();
                return dVar;
            }
            O.close();
            return null;
        } catch (Throwable th) {
            O.close();
            throw th;
        }
    }

    private static Set f(j3.b bVar, String str) {
        Cursor O = bVar.O("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = O.getColumnIndex("name");
            int columnIndex2 = O.getColumnIndex("origin");
            int columnIndex3 = O.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (O.moveToNext()) {
                    if ("c".equals(O.getString(columnIndex2))) {
                        String string = O.getString(columnIndex);
                        boolean z4 = true;
                        if (O.getInt(columnIndex3) != 1) {
                            z4 = false;
                        }
                        d e4 = e(bVar, string, z4);
                        if (e4 == null) {
                            return null;
                        }
                        hashSet.add(e4);
                    }
                }
                return hashSet;
            }
            return null;
        } finally {
            O.close();
        }
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.a;
        if (str == null ? fVar.a != null : !str.equals(fVar.a)) {
            return false;
        }
        Map map = this.f9396b;
        if (map == null ? fVar.f9396b != null : !map.equals(fVar.f9396b)) {
            return false;
        }
        Set set2 = this.f9397c;
        if (set2 == null ? fVar.f9397c != null : !set2.equals(fVar.f9397c)) {
            return false;
        }
        Set set3 = this.f9398d;
        if (set3 == null || (set = fVar.f9398d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.f9396b;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set set = this.f9397c;
        return hashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.f9396b + ", foreignKeys=" + this.f9397c + ", indices=" + this.f9398d + '}';
    }
}
