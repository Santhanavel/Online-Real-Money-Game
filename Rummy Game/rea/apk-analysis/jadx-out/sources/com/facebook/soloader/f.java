package com.facebook.soloader;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: ExtractFromZipSoSource.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends m {
    protected final File f;
    protected final String g;

    /* JADX INFO: compiled from: ExtractFromZipSoSource.java */
    private static final class b extends m.b implements Comparable {
        final ZipEntry c;
        final int d;

        b(String str, ZipEntry zipEntry, int i) {
            super(str, a(zipEntry));
            this.c = zipEntry;
            this.d = i;
        }

        private static String a(ZipEntry zipEntry) {
            return String.format("pseudo-zip-hash-1-%s-%s-%s-%s", zipEntry.getName(), Long.valueOf(zipEntry.getSize()), Long.valueOf(zipEntry.getCompressedSize()), Long.valueOf(zipEntry.getCrc()));
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.a.compareTo(((b) obj).a);
        }
    }

    /* JADX INFO: compiled from: ExtractFromZipSoSource.java */
    protected class c extends m.f {
        private b[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ZipFile f3225b;
        private final m c;

        /* JADX INFO: compiled from: ExtractFromZipSoSource.java */
        private final class a extends m.e {
            private int a;

            private a() {
            }

            @Override // com.facebook.soloader.m.e
            public boolean a() {
                c.this.g();
                return this.a < c.this.a.length;
            }

            @Override // com.facebook.soloader.m.e
            public m.d b() throws IOException {
                c.this.g();
                b[] bVarArr = c.this.a;
                int i = this.a;
                this.a = i + 1;
                b bVar = bVarArr[i];
                InputStream inputStream = c.this.f3225b.getInputStream(bVar.c);
                try {
                    return new m.d(bVar, inputStream);
                } catch (Throwable th) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            }
        }

        c(m mVar) throws IOException {
            this.f3225b = new ZipFile(f.this.f);
            this.c = mVar;
        }

        @Override // com.facebook.soloader.m.f
        protected final m.c a() throws IOException {
            return new m.c(g());
        }

        @Override // com.facebook.soloader.m.f
        protected final m.e b() throws IOException {
            return new a();
        }

        @Override // com.facebook.soloader.m.f, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f3225b.close();
        }

        final b[] g() {
            if (this.a == null) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                HashMap map = new HashMap();
                Pattern patternCompile = Pattern.compile(f.this.g);
                String[] strArrH = SysUtil.h();
                Enumeration<? extends ZipEntry> enumerationEntries = this.f3225b.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Matcher matcher = patternCompile.matcher(zipEntryNextElement.getName());
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(2);
                        int iE = SysUtil.e(strArrH, strGroup);
                        if (iE >= 0) {
                            linkedHashSet.add(strGroup);
                            b bVar = (b) map.get(strGroup2);
                            if (bVar == null || iE < bVar.d) {
                                map.put(strGroup2, new b(strGroup2, zipEntryNextElement, iE));
                            }
                        }
                    }
                }
                this.c.r((String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
                b[] bVarArr = (b[]) map.values().toArray(new b[map.size()]);
                Arrays.sort(bVarArr);
                int i = 0;
                for (int i2 = 0; i2 < bVarArr.length; i2++) {
                    b bVar2 = bVarArr[i2];
                    if (l(bVar2.c, bVar2.a)) {
                        i++;
                    } else {
                        bVarArr[i2] = null;
                    }
                }
                b[] bVarArr2 = new b[i];
                int i3 = 0;
                for (b bVar3 : bVarArr) {
                    if (bVar3 != null) {
                        bVarArr2[i3] = bVar3;
                        i3++;
                    }
                }
                this.a = bVarArr2;
            }
            return this.a;
        }

        protected abstract boolean l(ZipEntry zipEntry, String str);
    }

    public f(Context context, String str, File file, String str2) {
        super(context, str);
        this.f = file;
        this.g = str2;
    }
}
