package com.google.android.play.core.splitcompat;

import android.os.Build;
import android.util.Log;
import com.google.android.play.core.internal.b1;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f4411b = Pattern.compile("lib/([^/]+)/(.*\\.so)$");
    public static final /* synthetic */ int c = 0;
    private final d a;

    l(d dVar) throws IOException {
        this.a = dVar;
    }

    static /* synthetic */ Set d(l lVar, Set set, r rVar, ZipFile zipFile) throws IOException {
        HashSet hashSet = new HashSet();
        lVar.f(rVar, set, new h(hashSet, rVar, zipFile));
        return hashSet;
    }

    private static void e(r rVar, i iVar) throws IOException {
        ZipFile zipFile;
        String str;
        try {
            zipFile = new ZipFile(rVar.a());
            try {
                String strB = rVar.b();
                HashMap map = new HashMap();
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Matcher matcher = f4411b.matcher(zipEntryNextElement.getName());
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(2);
                        Log.d("SplitCompat", String.format("NativeLibraryExtractor: split '%s' has native library '%s' for ABI '%s'", strB, strGroup2, strGroup));
                        Set hashSet = (Set) map.get(strGroup);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(strGroup, hashSet);
                        }
                        hashSet.add(new k(zipEntryNextElement, strGroup2));
                    }
                }
                HashMap map2 = new HashMap();
                for (String str2 : Build.SUPPORTED_ABIS) {
                    if (map.containsKey(str2)) {
                        Log.d("SplitCompat", String.format("NativeLibraryExtractor: there are native libraries for supported ABI %s; will use this ABI", str2));
                        for (k kVar : (Set) map.get(str2)) {
                            if (map2.containsKey(kVar.a)) {
                                str = String.format("NativeLibraryExtractor: skipping library %s for ABI %s; already present for a better ABI", kVar.a, str2);
                            } else {
                                map2.put(kVar.a, kVar);
                                str = String.format("NativeLibraryExtractor: using library %s for ABI %s", kVar.a, str2);
                            }
                            Log.d("SplitCompat", str);
                        }
                    } else {
                        Log.d("SplitCompat", String.format("NativeLibraryExtractor: there are no native libraries for supported ABI %s", str2));
                    }
                }
                iVar.a(zipFile, new HashSet(map2.values()));
                zipFile.close();
            } catch (IOException e2) {
                e = e2;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException e3) {
                        b1.a(e, e3);
                    }
                }
                throw e;
            }
        } catch (IOException e4) {
            e = e4;
            zipFile = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(r rVar, Set<k> set, j jVar) throws IOException {
        for (k kVar : set) {
            File fileE = this.a.e(rVar.b(), kVar.a);
            boolean z = false;
            if (fileE.exists() && fileE.length() == kVar.f4410b.getSize()) {
                z = true;
            }
            jVar.a(kVar, fileE, z);
        }
    }

    final Set<File> a() throws IOException {
        Log.d("SplitCompat", "NativeLibraryExtractor: synchronizing native libraries");
        Set<r> setI = this.a.i();
        for (String str : this.a.j()) {
            Iterator<r> it = setI.iterator();
            do {
                if (!it.hasNext()) {
                    Log.i("SplitCompat", String.format("NativeLibraryExtractor: extracted split '%s' has no corresponding split; deleting", str));
                    this.a.k(str);
                    break;
                }
            } while (!it.next().b().equals(str));
        }
        HashSet hashSet = new HashSet();
        for (r rVar : setI) {
            HashSet hashSet2 = new HashSet();
            e(rVar, new g(this, hashSet2, rVar));
            for (File file : this.a.m(rVar.b())) {
                if (!hashSet2.contains(file)) {
                    Log.i("SplitCompat", String.format("NativeLibraryExtractor: file '%s' found in split '%s' that is not in the split file '%s'; removing", file.getAbsolutePath(), rVar.b(), rVar.a().getAbsolutePath()));
                    this.a.l(file);
                }
            }
            hashSet.addAll(hashSet2);
        }
        return hashSet;
    }

    final Set<File> b(r rVar) throws IOException {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        HashSet hashSet = new HashSet();
        e(rVar, new f(this, rVar, hashSet, atomicBoolean));
        if (atomicBoolean.get()) {
            return hashSet;
        }
        return null;
    }
}
