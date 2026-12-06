package com.google.firebase.crashlytics.h.j;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: QueueFileLogStore.java */
/* JADX INFO: loaded from: classes2.dex */
class h implements c {
    private static final Charset d = Charset.forName("UTF-8");
    private final File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4490b;
    private g c;

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    class a implements g.d {
        final /* synthetic */ byte[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f4491b;

        a(h hVar, byte[] bArr, int[] iArr) {
            this.a = bArr;
            this.f4491b = iArr;
        }

        @Override // com.google.firebase.crashlytics.h.j.g.d
        public void a(InputStream inputStream, int i) throws IOException {
            try {
                inputStream.read(this.a, this.f4491b[0], i);
                int[] iArr = this.f4491b;
                iArr[0] = iArr[0] + i;
            } finally {
                inputStream.close();
            }
        }
    }

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    private static class b {
        public final byte[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4492b;

        b(byte[] bArr, int i) {
            this.a = bArr;
            this.f4492b = i;
        }
    }

    h(File file, int i) {
        this.a = file;
        this.f4490b = i;
    }

    private void f(long j, String str) {
        if (this.c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i = this.f4490b / 4;
            if (str.length() > i) {
                str = "..." + str.substring(str.length() - i);
            }
            this.c.g(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, " ")).getBytes(d));
            while (!this.c.x() && this.c.T() > this.f4490b) {
                this.c.H();
            }
        } catch (IOException e2) {
            com.google.firebase.crashlytics.h.f.f().e("There was a problem writing to the Crashlytics log.", e2);
        }
    }

    private b g() {
        if (!this.a.exists()) {
            return null;
        }
        h();
        g gVar = this.c;
        if (gVar == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[gVar.T()];
        try {
            this.c.s(new a(this, bArr, iArr));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.h.f.f().e("A problem occurred while reading the Crashlytics log file.", e2);
        }
        return new b(bArr, iArr[0]);
    }

    private void h() {
        if (this.c == null) {
            try {
                this.c = new g(this.a);
            } catch (IOException e2) {
                com.google.firebase.crashlytics.h.f.f().e("Could not open log file: " + this.a, e2);
            }
        }
    }

    @Override // com.google.firebase.crashlytics.h.j.c
    public void a() {
        CommonUtils.e(this.c, "There was a problem closing the Crashlytics log file.");
        this.c = null;
    }

    @Override // com.google.firebase.crashlytics.h.j.c
    public String b() {
        byte[] bArrC = c();
        if (bArrC != null) {
            return new String(bArrC, d);
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.h.j.c
    public byte[] c() {
        b bVarG = g();
        if (bVarG == null) {
            return null;
        }
        int i = bVarG.f4492b;
        byte[] bArr = new byte[i];
        System.arraycopy(bVarG.a, 0, bArr, 0, i);
        return bArr;
    }

    @Override // com.google.firebase.crashlytics.h.j.c
    public void d() {
        a();
        this.a.delete();
    }

    @Override // com.google.firebase.crashlytics.h.j.c
    public void e(long j, String str) {
        h();
        f(j, str);
    }
}
