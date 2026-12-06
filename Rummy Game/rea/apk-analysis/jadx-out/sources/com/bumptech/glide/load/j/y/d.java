package com.bumptech.glide.load.j.y;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.n;
import com.bumptech.glide.load.j.o;
import com.bumptech.glide.load.j.r;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: compiled from: QMediaStoreUriLoader.java */
/* JADX INFO: loaded from: classes.dex */
public final class d<DataT> implements n<Uri, DataT> {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n<File, DataT> f2337b;
    private final n<Uri, DataT> c;
    private final Class<DataT> d;

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static abstract class a<DataT> implements o<Uri, DataT> {
        private final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<DataT> f2338b;

        a(Context context, Class<DataT> cls) {
            this.a = context;
            this.f2338b = cls;
        }

        @Override // com.bumptech.glide.load.j.o
        public final void a() {
        }

        @Override // com.bumptech.glide.load.j.o
        public final n<Uri, DataT> c(r rVar) {
            return new d(this.a, rVar.d(File.class, this.f2338b), rVar.d(Uri.class, this.f2338b), this.f2338b);
        }
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.j.y.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static final class C0131d<DataT> implements com.bumptech.glide.load.data.d<DataT> {
        private static final String[] k = {"_data"};
        private final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n<File, DataT> f2339b;
        private final n<Uri, DataT> c;
        private final Uri d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f2340e;
        private final int f;
        private final f g;
        private final Class<DataT> h;
        private volatile boolean i;
        private volatile com.bumptech.glide.load.data.d<DataT> j;

        C0131d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Uri uri, int i, int i2, f fVar, Class<DataT> cls) {
            this.a = context.getApplicationContext();
            this.f2339b = nVar;
            this.c = nVar2;
            this.d = uri;
            this.f2340e = i;
            this.f = i2;
            this.g = fVar;
            this.h = cls;
        }

        private n.a<DataT> c() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f2339b.b(h(this.d), this.f2340e, this.f, this.g);
            }
            return this.c.b(g() ? MediaStore.setRequireOriginal(this.d) : this.d, this.f2340e, this.f, this.g);
        }

        private com.bumptech.glide.load.data.d<DataT> d() throws FileNotFoundException {
            n.a<DataT> aVarC = c();
            if (aVarC != null) {
                return aVarC.c;
            }
            return null;
        }

        private boolean g() {
            return this.a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        private File h(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.a.getContentResolver().query(uri, k, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (TextUtils.isEmpty(string)) {
                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                }
                File file = new File(string);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return file;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<DataT> a() {
            return this.h;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.j;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.i = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource e() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(Priority priority, com.bumptech.glide.load.data.d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.data.d<DataT> dVarD = d();
                if (dVarD == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
                    return;
                }
                this.j = dVarD;
                if (this.i) {
                    cancel();
                } else {
                    dVarD.f(priority, aVar);
                }
            } catch (FileNotFoundException e2) {
                aVar.c(e2);
            }
        }
    }

    d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Class<DataT> cls) {
        this.a = context.getApplicationContext();
        this.f2337b = nVar;
        this.c = nVar2;
        this.d = cls;
    }

    @Override // com.bumptech.glide.load.j.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<DataT> b(Uri uri, int i, int i2, f fVar) {
        return new n.a<>(new com.bumptech.glide.o.d(uri), new C0131d(this.a, this.f2337b, this.c, uri, i, i2, fVar, this.d));
    }

    @Override // com.bumptech.glide.load.j.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && com.bumptech.glide.load.data.o.b.b(uri);
    }
}
