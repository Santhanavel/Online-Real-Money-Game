package androidx.core.view.k0;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: InputContentInfoCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private final InterfaceC0047c a;

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private static final class b implements InterfaceC0047c {
        private final Uri a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ClipDescription f1283b;
        private final Uri c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = uri;
            this.f1283b = clipDescription;
            this.c = uri2;
        }

        @Override // androidx.core.view.k0.c.InterfaceC0047c
        public Uri a() {
            return this.a;
        }

        @Override // androidx.core.view.k0.c.InterfaceC0047c
        public void b() {
        }

        @Override // androidx.core.view.k0.c.InterfaceC0047c
        public Uri c() {
            return this.c;
        }

        @Override // androidx.core.view.k0.c.InterfaceC0047c
        public Object d() {
            return null;
        }

        @Override // androidx.core.view.k0.c.InterfaceC0047c
        public ClipDescription getDescription() {
            return this.f1283b;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.k0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private interface InterfaceC0047c {
        Uri a();

        void b();

        Uri c();

        Object d();

        ClipDescription getDescription();
    }

    public c(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new a(uri, clipDescription, uri2);
        } else {
            this.a = new b(uri, clipDescription, uri2);
        }
    }

    public static c f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new c(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.a.a();
    }

    public ClipDescription b() {
        return this.a.getDescription();
    }

    public Uri c() {
        return this.a.c();
    }

    public void d() {
        this.a.b();
    }

    public Object e() {
        return this.a.d();
    }

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private static final class a implements InterfaceC0047c {
        final InputContentInfo a;

        a(Object obj) {
            this.a = (InputContentInfo) obj;
        }

        @Override // androidx.core.view.k0.c.InterfaceC0047c
        public Uri a() {
            return this.a.getContentUri();
        }

        @Override // androidx.core.view.k0.c.InterfaceC0047c
        public void b() {
            this.a.requestPermission();
        }

        @Override // androidx.core.view.k0.c.InterfaceC0047c
        public Uri c() {
            return this.a.getLinkUri();
        }

        @Override // androidx.core.view.k0.c.InterfaceC0047c
        public Object d() {
            return this.a;
        }

        @Override // androidx.core.view.k0.c.InterfaceC0047c
        public ClipDescription getDescription() {
            return this.a.getDescription();
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private c(InterfaceC0047c interfaceC0047c) {
        this.a = interfaceC0047c;
    }
}
