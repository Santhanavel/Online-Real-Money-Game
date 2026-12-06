package com.facebook.drawee.components;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: compiled from: DeferredReleaserConcurrentImpl.java */
/* JADX INFO: loaded from: classes.dex */
class b extends com.facebook.drawee.components.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f2722b = new Object();
    private final Runnable f = new a();
    private ArrayList<com.facebook.drawee.components.a.InterfaceC0165a> d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<com.facebook.drawee.components.a.InterfaceC0165a> f2723e = new ArrayList<>();
    private final Handler c = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: DeferredReleaserConcurrentImpl.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (b.this.f2722b) {
                ArrayList arrayList = b.this.f2723e;
                b.this.f2723e = b.this.d;
                b.this.d = arrayList;
            }
            int size = b.this.f2723e.size();
            for (int i = 0; i < size; i++) {
                ((com.facebook.drawee.components.a.InterfaceC0165a) b.this.f2723e.get(i)).release();
            }
            b.this.f2723e.clear();
        }
    }

    @Override // com.facebook.drawee.components.a
    public void a(com.facebook.drawee.components.a.InterfaceC0165a interfaceC0165a) {
        synchronized (this.f2722b) {
            this.d.remove(interfaceC0165a);
        }
    }

    @Override // com.facebook.drawee.components.a
    public void d(com.facebook.drawee.components.a.InterfaceC0165a interfaceC0165a) {
        if (!com.facebook.drawee.components.a.c()) {
            interfaceC0165a.release();
            return;
        }
        synchronized (this.f2722b) {
            if (this.d.contains(interfaceC0165a)) {
                return;
            }
            this.d.add(interfaceC0165a);
            boolean z = true;
            if (this.d.size() != 1) {
                z = false;
            }
            if (z) {
                this.c.post(this.f);
            }
        }
    }
}
