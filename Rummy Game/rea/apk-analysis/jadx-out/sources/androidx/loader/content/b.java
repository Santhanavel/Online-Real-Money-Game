package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: compiled from: CursorLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends a<Cursor> {
    final c<Cursor>.a p;
    Uri q;
    String[] r;
    String s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String[] f1439t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    String f1440u;
    Cursor v;
    androidx.core.os.b w;

    public b(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context);
        this.p = new c.a();
        this.q = uri;
        this.r = strArr;
        this.s = str;
        this.f1439t = strArr2;
        this.f1440u = str2;
    }

    @Override // androidx.loader.content.a
    public void B() {
        super.B();
        synchronized (this) {
            if (this.w != null) {
                this.w.a();
            }
        }
    }

    @Override // androidx.loader.content.c
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void g(Cursor cursor) {
        if (l()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.v;
        this.v = cursor;
        if (m()) {
            super.g(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // androidx.loader.content.a
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public Cursor G() {
        synchronized (this) {
            if (F()) {
                throw new OperationCanceledException();
            }
            this.w = new androidx.core.os.b();
        }
        try {
            Cursor cursorA = androidx.core.content.a.a(j().getContentResolver(), this.q, this.r, this.s, this.f1439t, this.f1440u, this.w);
            if (cursorA != null) {
                try {
                    cursorA.getCount();
                    cursorA.registerContentObserver(this.p);
                } catch (RuntimeException e2) {
                    cursorA.close();
                    throw e2;
                }
            }
            synchronized (this) {
                this.w = null;
            }
            return cursorA;
        } catch (Throwable th) {
            synchronized (this) {
                this.w = null;
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.a
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void H(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // androidx.loader.content.a, androidx.loader.content.c
    @Deprecated
    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.h(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.q);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.r));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.s);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f1439t));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f1440u);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.v);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.h);
    }

    @Override // androidx.loader.content.c
    protected void r() {
        super.r();
        t();
        Cursor cursor = this.v;
        if (cursor != null && !cursor.isClosed()) {
            this.v.close();
        }
        this.v = null;
    }

    @Override // androidx.loader.content.c
    protected void s() {
        Cursor cursor = this.v;
        if (cursor != null) {
            g(cursor);
        }
        if (z() || this.v == null) {
            i();
        }
    }

    @Override // androidx.loader.content.c
    protected void t() {
        c();
    }
}
