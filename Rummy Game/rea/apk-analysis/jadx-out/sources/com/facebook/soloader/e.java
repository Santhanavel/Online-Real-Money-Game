package com.facebook.soloader;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: ExoSoSource.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends m {

    /* JADX INFO: compiled from: ExoSoSource.java */
    private final class b extends m.f {
        private final c[] a;

        /* JADX INFO: compiled from: ExoSoSource.java */
        private final class a extends m.e {
            private int a;

            private a() {
            }

            @Override // com.facebook.soloader.m.e
            public boolean a() {
                return this.a < b.this.a.length;
            }

            @Override // com.facebook.soloader.m.e
            public m.d b() throws IOException {
                c[] cVarArr = b.this.a;
                int i = this.a;
                this.a = i + 1;
                c cVar = cVarArr[i];
                FileInputStream fileInputStream = new FileInputStream(cVar.c);
                try {
                    return new m.d(cVar, fileInputStream);
                } catch (Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            }
        }

        b(e eVar, m mVar) throws IOException {
            boolean z;
            File file = new File("/data/local/tmp/exopackage/" + eVar.c.getPackageName() + "/native-libs/");
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (String str : SysUtil.h()) {
                File file2 = new File(file, str);
                if (file2.isDirectory()) {
                    linkedHashSet.add(str);
                    File file3 = new File(file2, "metadata.txt");
                    if (file3.isFile()) {
                        FileReader fileReader = new FileReader(file3);
                        try {
                            BufferedReader bufferedReader = new BufferedReader(fileReader);
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        bufferedReader.close();
                                        fileReader.close();
                                        break;
                                    }
                                    if (line.length() != 0) {
                                        int iIndexOf = line.indexOf(32);
                                        if (iIndexOf == -1) {
                                            throw new RuntimeException("illegal line in exopackage metadata: [" + line + "]");
                                        }
                                        String str2 = line.substring(0, iIndexOf) + ".so";
                                        int size = arrayList.size();
                                        int i = 0;
                                        while (true) {
                                            if (i >= size) {
                                                z = false;
                                                break;
                                            } else {
                                                if (((c) arrayList.get(i)).a.equals(str2)) {
                                                    z = true;
                                                    break;
                                                }
                                                i++;
                                            }
                                        }
                                        if (!z) {
                                            String strSubstring = line.substring(iIndexOf + 1);
                                            arrayList.add(new c(str2, strSubstring, new File(file2, strSubstring)));
                                        }
                                    }
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        try {
                                            bufferedReader.close();
                                            throw th2;
                                        } catch (Throwable th3) {
                                            th.addSuppressed(th3);
                                            throw th2;
                                        }
                                    }
                                }
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    try {
                                        fileReader.close();
                                        throw th4;
                                    } catch (Throwable th5) {
                                        th.addSuppressed(th5);
                                        throw th4;
                                    }
                                }
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    continue;
                }
            }
            mVar.r((String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
            this.a = (c[]) arrayList.toArray(new c[arrayList.size()]);
        }

        @Override // com.facebook.soloader.m.f
        protected m.c a() throws IOException {
            return new m.c(this.a);
        }

        @Override // com.facebook.soloader.m.f
        protected m.e b() throws IOException {
            return new a();
        }
    }

    /* JADX INFO: compiled from: ExoSoSource.java */
    private static final class c extends m.b {
        final File c;

        c(String str, String str2, File file) {
            super(str, str2);
            this.c = file;
        }
    }

    public e(Context context, String str) {
        super(context, str);
    }

    @Override // com.facebook.soloader.m
    protected m.f n() throws IOException {
        return new b(this, this);
    }
}
