package com.facebook.systrace;

/* JADX INFO: compiled from: SystraceMessage.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static final b a = new c();

    /* JADX INFO: compiled from: SystraceMessage.java */
    public static abstract class b {
        public abstract b a(String str, int i);

        public abstract b b(String str, Object obj);

        public abstract void c();
    }

    /* JADX INFO: compiled from: SystraceMessage.java */
    private static class c extends b {
        private c() {
        }

        @Override // com.facebook.systrace.a.b
        public b a(String str, int i) {
            return this;
        }

        @Override // com.facebook.systrace.a.b
        public b b(String str, Object obj) {
            return this;
        }

        @Override // com.facebook.systrace.a.b
        public void c() {
        }
    }

    public static b a(long j, String str) {
        return a;
    }

    public static b b(long j) {
        return a;
    }
}
