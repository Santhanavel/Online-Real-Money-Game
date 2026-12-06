package androidx.room.b1;

import android.database.Cursor;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: TableInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, a> f1574b;
    public final Set<b> c;
    public final Set<d> d;

    /* JADX INFO: compiled from: TableInfo.java */
    public static final class a {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1575b;
        public final int c;
        public final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1576e;
        public final String f;
        private final int g;

        public a(String str, String str2, boolean z, int i, String str3, int i2) {
            this.a = str;
            this.f1575b = str2;
            this.d = z;
            this.f1576e = i;
            this.c = a(str2);
            this.f = str3;
            this.g = i2;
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

        public boolean b() {
            return this.f1576e > 0;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Build.VERSION.SDK_INT >= 20) {
                if (this.f1576e != aVar.f1576e) {
                    return false;
                }
            } else if (b() != aVar.b()) {
                return false;
            }
            if (!this.a.equals(aVar.a) || this.d != aVar.d) {
                return false;
            }
            if (this.g == 1 && aVar.g == 2 && (str3 = this.f) != null && !str3.equals(aVar.f)) {
                return false;
            }
            if (this.g == 2 && aVar.g == 1 && (str2 = aVar.f) != null && !str2.equals(this.f)) {
                return false;
            }
            int i = this.g;
            return (i == 0 || i != aVar.g || ((str = this.f) == null ? aVar.f == null : str.equals(aVar.f))) && this.c == aVar.c;
        }

        public int hashCode() {
            return (((((this.a.hashCode() * 31) + this.c) * 31) + (this.d ? 1231 : 1237)) * 31) + this.f1576e;
        }

        public String toString() {
            return "Column{name='" + this.a + "', type='" + this.f1575b + "', affinity='" + this.c + "', notNull=" + this.d + ", primaryKeyPosition=" + this.f1576e + ", defaultValue='" + this.f + "'}";
        }
    }

    /* JADX INFO: compiled from: TableInfo.java */
    public static final class b {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1577b;
        public final String c;
        public final List<String> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<String> f1578e;

        public b(String str, String str2, String str3, List<String> list, List<String> list2) {
            this.a = str;
            this.f1577b = str2;
            this.c = str3;
            this.d = Collections.unmodifiableList(list);
            this.f1578e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.a.equals(bVar.a) && this.f1577b.equals(bVar.f1577b) && this.c.equals(bVar.c) && this.d.equals(bVar.d)) {
                return this.f1578e.equals(bVar.f1578e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.f1577b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.f1578e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.f1577b + "', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.f1578e + '}';
        }
    }

    /* JADX INFO: compiled from: TableInfo.java */
    static class c implements Comparable<c> {
        final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f1579b;
        final String c;
        final String d;

        c(int i, int i2, String str, String str2) {
            this.a = i;
            this.f1579b = i2;
            this.c = str;
            this.d = str2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i = this.a - cVar.a;
            return i == 0 ? this.f1579b - cVar.f1579b : i;
        }
    }

    /* JADX INFO: compiled from: TableInfo.java */
    public static final class d {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1580b;
        public final List<String> c;

        public d(String str, boolean z, List<String> list) {
            this.a = str;
            this.f1580b = z;
            this.c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f1580b == dVar.f1580b && this.c.equals(dVar.c)) {
                return this.a.startsWith("index_") ? dVar.a.startsWith("index_") : this.a.equals(dVar.a);
            }
            return false;
        }

        public int hashCode() {
            return ((((this.a.startsWith("index_") ? -1184239155 : this.a.hashCode()) * 31) + (this.f1580b ? 1 : 0)) * 31) + this.c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.a + "', unique=" + this.f1580b + ", columns=" + this.c + '}';
        }
    }

    public g(String str, Map<String, a> map, Set<b> set, Set<d> set2) {
        this.a = str;
        this.f1574b = Collections.unmodifiableMap(map);
        this.c = Collections.unmodifiableSet(set);
        this.d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static g a(u.g.a.b bVar, String str) {
        return new g(str, b(bVar, str), d(bVar, str), f(bVar, str));
    }

    private static Map<String, a> b(u.g.a.b bVar, String str) {
        Cursor cursorB0 = bVar.b0("PRAGMA table_info(`" + str + "`)");
        HashMap map = new HashMap();
        try {
            if (cursorB0.getColumnCount() > 0) {
                int columnIndex = cursorB0.getColumnIndex("name");
                int columnIndex2 = cursorB0.getColumnIndex("type");
                int columnIndex3 = cursorB0.getColumnIndex("notnull");
                int columnIndex4 = cursorB0.getColumnIndex("pk");
                int columnIndex5 = cursorB0.getColumnIndex("dflt_value");
                while (cursorB0.moveToNext()) {
                    String string = cursorB0.getString(columnIndex);
                    map.put(string, new a(string, cursorB0.getString(columnIndex2), cursorB0.getInt(columnIndex3) != 0, cursorB0.getInt(columnIndex4), cursorB0.getString(columnIndex5), 2));
                }
            }
            return map;
        } finally {
            cursorB0.close();
        }
    }

    private static List<c> c(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static Set<b> d(u.g.a.b bVar, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorB0 = bVar.b0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorB0.getColumnIndex("id");
            int columnIndex2 = cursorB0.getColumnIndex("seq");
            int columnIndex3 = cursorB0.getColumnIndex("table");
            int columnIndex4 = cursorB0.getColumnIndex("on_delete");
            int columnIndex5 = cursorB0.getColumnIndex("on_update");
            List<c> listC = c(cursorB0);
            int count = cursorB0.getCount();
            for (int i = 0; i < count; i++) {
                cursorB0.moveToPosition(i);
                if (cursorB0.getInt(columnIndex2) == 0) {
                    int i2 = cursorB0.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (c cVar : listC) {
                        if (cVar.a == i2) {
                            arrayList.add(cVar.c);
                            arrayList2.add(cVar.d);
                        }
                    }
                    hashSet.add(new b(cursorB0.getString(columnIndex3), cursorB0.getString(columnIndex4), cursorB0.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            cursorB0.close();
        }
    }

    private static d e(u.g.a.b bVar, String str, boolean z) {
        Cursor cursorB0 = bVar.b0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorB0.getColumnIndex("seqno");
            int columnIndex2 = cursorB0.getColumnIndex("cid");
            int columnIndex3 = cursorB0.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (cursorB0.moveToNext()) {
                    if (cursorB0.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(cursorB0.getInt(columnIndex)), cursorB0.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new d(str, z, arrayList);
            }
            return null;
        } finally {
            cursorB0.close();
        }
    }

    private static Set<d> f(u.g.a.b bVar, String str) {
        Cursor cursorB0 = bVar.b0("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorB0.getColumnIndex("name");
            int columnIndex2 = cursorB0.getColumnIndex("origin");
            int columnIndex3 = cursorB0.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (cursorB0.moveToNext()) {
                    if ("c".equals(cursorB0.getString(columnIndex2))) {
                        String string = cursorB0.getString(columnIndex);
                        boolean z = true;
                        if (cursorB0.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        d dVarE = e(bVar, string, z);
                        if (dVarE == null) {
                            cursorB0.close();
                            return null;
                        }
                        hashSet.add(dVarE);
                    }
                }
                cursorB0.close();
                return hashSet;
            }
            cursorB0.close();
            return null;
        } catch (Throwable th) {
            cursorB0.close();
            throw th;
        }
    }

    public boolean equals(Object obj) {
        Set<d> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        String str = this.a;
        if (str == null ? gVar.a != null : !str.equals(gVar.a)) {
            return false;
        }
        Map<String, a> map = this.f1574b;
        if (map == null ? gVar.f1574b != null : !map.equals(gVar.f1574b)) {
            return false;
        }
        Set<b> set2 = this.c;
        if (set2 == null ? gVar.c != null : !set2.equals(gVar.c)) {
            return false;
        }
        Set<d> set3 = this.d;
        if (set3 == null || (set = gVar.d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, a> map = this.f1574b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<b> set = this.c;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.f1574b + ", foreignKeys=" + this.c + ", indices=" + this.d + '}';
    }
}
