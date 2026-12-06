package com.google.firebase.crashlytics.h.l;

import com.google.firebase.crashlytics.h.j.i;
import com.google.firebase.crashlytics.internal.common.s;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.a0;
import com.google.firebase.crashlytics.internal.model.c0.g;
import com.google.firebase.crashlytics.internal.settings.h;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CrashlyticsReportPersistence.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static final Charset d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f4498e = 15;
    private static final g f = new g();
    private static final Comparator<? super File> g = new Comparator() { // from class: com.google.firebase.crashlytics.h.l.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };
    private static final FilenameFilter h = new FilenameFilter() { // from class: com.google.firebase.crashlytics.h.l.d
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("event");
        }
    };
    private final AtomicInteger a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f4499b;
    private final h c;

    public e(f fVar, h hVar) {
        this.f4499b = fVar;
        this.c = hVar;
    }

    private void A(String str, long j) {
        boolean z;
        List<File> listP = this.f4499b.p(str, h);
        if (listP.isEmpty()) {
            com.google.firebase.crashlytics.h.f.f().i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listP);
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = listP.iterator();
        loop0: while (true) {
            z = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                File next = it.next();
                try {
                    arrayList.add(f.a(y(next)));
                    if (z || o(next.getName())) {
                        z = true;
                    }
                } catch (IOException e2) {
                    com.google.firebase.crashlytics.h.f.f().l("Could not add event to report for " + next, e2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            B(this.f4499b.o(str, "report"), arrayList, j, z, i.i(str, this.f4499b));
            return;
        }
        com.google.firebase.crashlytics.h.f.f().k("Could not parse event files for session " + str);
    }

    private void B(File file, List<CrashlyticsReport.e.d> list, long j, boolean z, String str) {
        try {
            CrashlyticsReport crashlyticsReportL = f.D(y(file)).n(j, z, str).l(a0.a(list));
            CrashlyticsReport.e eVarJ = crashlyticsReportL.j();
            if (eVarJ == null) {
                return;
            }
            D(z ? this.f4499b.j(eVarJ.h()) : this.f4499b.l(eVarJ.h()), f.E(crashlyticsReportL));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.h.f.f().l("Could not synthesize final report file for " + file, e2);
        }
    }

    private int C(String str, int i) {
        List<File> listP = this.f4499b.p(str, new FilenameFilter() { // from class: com.google.firebase.crashlytics.h.l.b
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return e.p(file, str2);
            }
        });
        Collections.sort(listP, new Comparator() { // from class: com.google.firebase.crashlytics.h.l.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e.v((File) obj, (File) obj2);
            }
        });
        return b(listP, i);
    }

    private static void D(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), d);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void E(File file, String str, long j) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), d);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(d(j));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private SortedSet<String> a(String str) {
        this.f4499b.b();
        SortedSet<String> sortedSetL = l();
        if (str != null) {
            sortedSetL.remove(str);
        }
        if (sortedSetL.size() <= 8) {
            return sortedSetL;
        }
        while (sortedSetL.size() > 8) {
            String strLast = sortedSetL.last();
            com.google.firebase.crashlytics.h.f.f().b("Removing session over cap: " + strLast);
            this.f4499b.c(strLast);
            sortedSetL.remove(strLast);
        }
        return sortedSetL;
    }

    private static int b(List<File> list, int i) {
        int size = list.size();
        for (File file : list) {
            if (size <= i) {
                return size;
            }
            f.s(file);
            size--;
        }
        return size;
    }

    private void c() {
        int i = this.c.b().a.f4652b;
        List<File> listJ = j();
        int size = listJ.size();
        if (size <= i) {
            return;
        }
        Iterator<File> it = listJ.subList(i, size).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    private static long d(long j) {
        return j * 1000;
    }

    private void f(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    private static String i(int i, boolean z) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i)) + (z ? "_" : "");
    }

    private List<File> j() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f4499b.k());
        arrayList.addAll(this.f4499b.h());
        Collections.sort(arrayList, g);
        List<File> listM = this.f4499b.m();
        Collections.sort(listM, g);
        arrayList.addAll(listM);
        return arrayList;
    }

    private static String k(String str) {
        return str.substring(0, f4498e);
    }

    private static boolean o(String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean p(File file, String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int v(File file, File file2) {
        return k(file.getName()).compareTo(k(file2.getName()));
    }

    private static String y(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), d);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private void z(File file, CrashlyticsReport.d dVar, String str) {
        try {
            D(this.f4499b.g(str), f.E(f.D(y(file)).m(dVar)));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.h.f.f().l("Could not synthesize final native report file for " + file, e2);
        }
    }

    public void e() {
        f(this.f4499b.m());
        f(this.f4499b.k());
        f(this.f4499b.h());
    }

    public void g(String str, long j) {
        for (String str2 : a(str)) {
            com.google.firebase.crashlytics.h.f.f().i("Finalizing report for session " + str2);
            A(str2, j);
            this.f4499b.c(str2);
        }
        c();
    }

    public void h(String str, CrashlyticsReport.d dVar) {
        File fileO = this.f4499b.o(str, "report");
        com.google.firebase.crashlytics.h.f.f().b("Writing native session report for " + str + " to file: " + fileO);
        z(fileO, dVar, str);
    }

    public SortedSet<String> l() {
        return new TreeSet(this.f4499b.d()).descendingSet();
    }

    public long m(String str) {
        return this.f4499b.o(str, "start-time").lastModified();
    }

    public boolean n() {
        return (this.f4499b.m().isEmpty() && this.f4499b.k().isEmpty() && this.f4499b.h().isEmpty()) ? false : true;
    }

    public List<s> u() {
        List<File> listJ = j();
        ArrayList arrayList = new ArrayList();
        for (File file : listJ) {
            try {
                arrayList.add(s.a(f.D(y(file)), file.getName(), file));
            } catch (IOException e2) {
                com.google.firebase.crashlytics.h.f.f().l("Could not load report file " + file + "; deleting", e2);
                file.delete();
            }
        }
        return arrayList;
    }

    public void w(CrashlyticsReport.e.d dVar, String str, boolean z) {
        int i = this.c.b().a.a;
        try {
            D(this.f4499b.o(str, i(this.a.getAndIncrement(), z)), f.b(dVar));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.h.f.f().l("Could not persist event for session " + str, e2);
        }
        C(str, i);
    }

    public void x(CrashlyticsReport crashlyticsReport) {
        CrashlyticsReport.e eVarJ = crashlyticsReport.j();
        if (eVarJ == null) {
            com.google.firebase.crashlytics.h.f.f().b("Could not get session for report");
            return;
        }
        String strH = eVarJ.h();
        try {
            D(this.f4499b.o(strH, "report"), f.E(crashlyticsReport));
            E(this.f4499b.o(strH, "start-time"), "", eVarJ.k());
        } catch (IOException e2) {
            com.google.firebase.crashlytics.h.f.f().c("Could not persist report for session " + strH, e2);
        }
    }
}
