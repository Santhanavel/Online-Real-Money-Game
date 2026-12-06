package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.play.core.common.LocalTestingException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
final class s1 implements j3 {
    private static final com.google.android.play.core.internal.g g = new com.google.android.play.core.internal.g("FakeAssetPackService");
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f4354b;
    private final Context c;
    private final f2 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.play.core.internal.c1<Executor> f4355e;
    private final Handler f = new Handler(Looper.getMainLooper());

    static {
        new AtomicInteger(1);
    }

    s1(File file, u uVar, w0 w0Var, Context context, f2 f2Var, com.google.android.play.core.internal.c1<Executor> c1Var) {
        this.a = file.getAbsolutePath();
        this.f4354b = uVar;
        this.c = context;
        this.d = f2Var;
        this.f4355e = c1Var;
    }

    static long h(int i, long j) {
        if (i == 2) {
            return j / 2;
        }
        if (i == 3 || i == 4) {
            return j;
        }
        return 0L;
    }

    private final File[] k(final String str) throws LocalTestingException {
        File file = new File(this.a);
        if (!file.isDirectory()) {
            throw new LocalTestingException(String.format("Local testing directory '%s' not found.", file));
        }
        File[] fileArrListFiles = file.listFiles(new FilenameFilter(str) { // from class: com.google.android.play.core.assetpacks.q1
            private final String a;

            {
                this.a = str;
            }

            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                return str2.startsWith(String.valueOf(this.a).concat(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) && str2.endsWith(".apk");
            }
        });
        if (fileArrListFiles == null) {
            throw new LocalTestingException(String.format("Failed fetching APKs for pack '%s'.", str));
        }
        if (fileArrListFiles.length == 0) {
            throw new LocalTestingException(String.format("No APKs available for pack '%s'.", str));
        }
        for (File file2 : fileArrListFiles) {
            if (com.google.android.play.core.internal.v.b(file2).equals(str)) {
                return fileArrListFiles;
            }
        }
        throw new LocalTestingException(String.format("No master slice available for pack '%s'.", str));
    }

    private static String l(File file) throws LocalTestingException {
        try {
            return u1.a(Arrays.asList(file));
        } catch (IOException e2) {
            throw new LocalTestingException(String.format("Could not digest file: %s.", file), e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new LocalTestingException("SHA256 algorithm not supported.", e3);
        }
    }

    private final void m(int i, String str, int i2) throws LocalTestingException {
        Bundle bundle = new Bundle();
        bundle.putInt(Constants.EXTRA_KEY_APP_VERSION_CODE, this.d.a());
        bundle.putInt("session_id", i);
        File[] fileArrK = k(str);
        ArrayList<String> arrayList = new ArrayList<>();
        long length = 0;
        for (File file : fileArrK) {
            length += file.length();
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            arrayList2.add(i2 == 3 ? new Intent().setData(Uri.EMPTY) : null);
            String strB = com.google.android.play.core.internal.v.b(file);
            bundle.putParcelableArrayList(com.google.android.play.core.internal.k1.f("chunk_intents", str, strB), arrayList2);
            bundle.putString(com.google.android.play.core.internal.k1.f("uncompressed_hash_sha256", str, strB), l(file));
            bundle.putLong(com.google.android.play.core.internal.k1.f("uncompressed_size", str, strB), file.length());
            arrayList.add(strB);
        }
        bundle.putStringArrayList(com.google.android.play.core.internal.k1.e("slice_ids", str), arrayList);
        bundle.putLong(com.google.android.play.core.internal.k1.e("pack_version", str), this.d.a());
        bundle.putInt(com.google.android.play.core.internal.k1.e("status", str), i2);
        bundle.putInt(com.google.android.play.core.internal.k1.e("error_code", str), 0);
        bundle.putLong(com.google.android.play.core.internal.k1.e("bytes_downloaded", str), h(i2, length));
        bundle.putLong(com.google.android.play.core.internal.k1.e("total_bytes_to_download", str), length);
        bundle.putStringArrayList("pack_names", new ArrayList<>(Arrays.asList(str)));
        bundle.putLong("bytes_downloaded", h(i2, length));
        bundle.putLong("total_bytes_to_download", length);
        final Intent intentPutExtra = new Intent("com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE").putExtra("com.google.android.play.core.assetpacks.receiver.EXTRA_SESSION_STATE", bundle);
        this.f.post(new Runnable(this, intentPutExtra) { // from class: com.google.android.play.core.assetpacks.r1
            private final s1 a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Intent f4350b;

            {
                this.a = this;
                this.f4350b = intentPutExtra;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.i(this.f4350b);
            }
        });
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final void a() {
        g.d("keepAlive", new Object[0]);
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final void b(int i) {
        g.d("notifySessionFailed", new Object[0]);
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final void c(int i, String str, String str2, int i2) {
        g.d("notifyChunkTransferred", new Object[0]);
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final void d(final int i, final String str) {
        g.d("notifyModuleCompleted", new Object[0]);
        this.f4355e.a().execute(new Runnable(this, i, str) { // from class: com.google.android.play.core.assetpacks.p1
            private final s1 a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f4343b;
            private final String c;

            {
                this.a = this;
                this.f4343b = i;
                this.c = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.j(this.f4343b, this.c);
            }
        });
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final com.google.android.play.core.tasks.d<ParcelFileDescriptor> e(int i, String str, String str2, int i2) {
        g.d("getChunkFileDescriptor(session=%d, %s, %s, %d)", Integer.valueOf(i), str, str2, Integer.valueOf(i2));
        com.google.android.play.core.tasks.p pVar = new com.google.android.play.core.tasks.p();
        try {
            for (File file : k(str)) {
                if (com.google.android.play.core.internal.v.b(file).equals(str2)) {
                    pVar.a(ParcelFileDescriptor.open(file, 268435456));
                    return pVar.c();
                }
            }
            throw new LocalTestingException(String.format("Local testing slice for '%s' not found.", str2));
        } catch (LocalTestingException e2) {
            g.e("getChunkFileDescriptor failed", e2);
            pVar.b(e2);
        } catch (FileNotFoundException e3) {
            g.e("getChunkFileDescriptor failed", e3);
            pVar.b(new LocalTestingException("Asset Slice file not found.", e3));
        }
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final com.google.android.play.core.tasks.d<List<String>> f(Map<String, Long> map) {
        g.d("syncPacks()", new Object[0]);
        return com.google.android.play.core.tasks.f.a(new ArrayList());
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final void g(List<String> list) {
        g.d("cancelDownload(%s)", list);
    }

    final /* synthetic */ void i(Intent intent) {
        this.f4354b.a(this.c, intent);
    }

    final /* synthetic */ void j(int i, String str) {
        try {
            m(i, str, 4);
        } catch (LocalTestingException e2) {
            g.e("notifyModuleCompleted failed", e2);
        }
    }
}
