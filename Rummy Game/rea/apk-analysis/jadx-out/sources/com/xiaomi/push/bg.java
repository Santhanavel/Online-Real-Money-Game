package com.xiaomi.push;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class bg {

    public static final class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f136a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f137b;
        private boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5365e;
        private int a = 0;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f138c = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5364b = 0;
        private boolean f = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<String> f135a = Collections.emptyList();
        private int c = -1;

        public static a a(byte[] bArr) {
            return (a) new a().a(bArr);
        }

        public static a b(b bVar) {
            return new a().a(bVar);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.c < 0) {
                b();
            }
            return this.c;
        }

        public a a(int i) {
            this.f136a = true;
            this.a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public a a(b bVar) throws d {
            while (true) {
                int iM118a = bVar.m118a();
                if (iM118a == 0) {
                    return this;
                }
                if (iM118a == 8) {
                    a(bVar.c());
                } else if (iM118a == 16) {
                    a(bVar.m124a());
                } else if (iM118a == 24) {
                    b(bVar.m127b());
                } else if (iM118a == 32) {
                    b(bVar.m124a());
                } else if (iM118a == 42) {
                    a(bVar.m121a());
                } else if (!a(bVar, iM118a)) {
                    return this;
                }
            }
        }

        public a a(String str) {
            if (str == null) {
                throw null;
            }
            if (this.f135a.isEmpty()) {
                this.f135a = new ArrayList();
            }
            this.f135a.add(str);
            return this;
        }

        public a a(boolean z) {
            this.f137b = true;
            this.f138c = z;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public List<String> m135a() {
            return this.f135a;
        }

        @Override // com.xiaomi.push.e
        public void a(c cVar) throws IOException {
            if (m136a()) {
                cVar.m244b(1, c());
            }
            if (m138c()) {
                cVar.m236a(2, m137b());
            }
            if (m139d()) {
                cVar.m231a(3, d());
            }
            if (f()) {
                cVar.m236a(4, e());
            }
            Iterator<String> it = m135a().iterator();
            while (it.hasNext()) {
                cVar.m235a(5, it.next());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m136a() {
            return this.f136a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            int iB = m136a() ? c.b(1, c()) + 0 : 0;
            if (m138c()) {
                iB += c.a(2, m137b());
            }
            if (m139d()) {
                iB += c.a(3, d());
            }
            if (f()) {
                iB += c.a(4, e());
            }
            Iterator<String> it = m135a().iterator();
            while (it.hasNext()) {
                iA += c.a(it.next());
            }
            int size = iB + iA + (m135a().size() * 1);
            this.c = size;
            return size;
        }

        public a b(int i) {
            this.d = true;
            this.f5364b = i;
            return this;
        }

        public a b(boolean z) {
            this.f5365e = true;
            this.f = z;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m137b() {
            return this.f138c;
        }

        public int c() {
            return this.a;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m138c() {
            return this.f137b;
        }

        public int d() {
            return this.f5364b;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m139d() {
            return this.d;
        }

        public boolean e() {
            return this.f;
        }

        public boolean f() {
            return this.f5365e;
        }
    }
}
