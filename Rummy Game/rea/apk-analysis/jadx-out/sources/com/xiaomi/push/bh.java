package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class bh {

    public static final class a extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f141a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f143b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f145c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f147d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f149e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f150f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private int a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private long f139a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f140a = "";

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f142b = "";

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private String f144c = "";

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private String f146d = "";

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private String f148e = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5366b = 1;
        private int c = 0;
        private int d = 0;
        private String f = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5367e = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f5367e < 0) {
                b();
            }
            return this.f5367e;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public long m140a() {
            return this.f139a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public a m141a() {
            this.f150f = false;
            this.f146d = "";
            return this;
        }

        public a a(int i) {
            this.f141a = true;
            this.a = i;
            return this;
        }

        public a a(long j) {
            this.f143b = true;
            this.f139a = j;
            return this;
        }

        @Override // com.xiaomi.push.e
        public a a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM118a = bVar.m118a();
                switch (iM118a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.m127b());
                        break;
                    case 16:
                        a(bVar.m119a());
                        break;
                    case 26:
                        a(bVar.m121a());
                        break;
                    case 34:
                        b(bVar.m121a());
                        break;
                    case 42:
                        c(bVar.m121a());
                        break;
                    case 50:
                        d(bVar.m121a());
                        break;
                    case 58:
                        e(bVar.m121a());
                        break;
                    case 64:
                        b(bVar.m127b());
                        break;
                    case 72:
                        c(bVar.m127b());
                        break;
                    case 80:
                        d(bVar.m127b());
                        break;
                    case 90:
                        f(bVar.m121a());
                        break;
                    default:
                        if (!a(bVar, iM118a)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        public a a(String str) {
            this.f145c = true;
            this.f140a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m142a() {
            return this.f140a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m143a()) {
                cVar.m231a(1, c());
            }
            if (m145b()) {
                cVar.m232a(2, m140a());
            }
            if (m147c()) {
                cVar.m235a(3, m142a());
            }
            if (m149d()) {
                cVar.m235a(4, m144b());
            }
            if (m151e()) {
                cVar.m235a(5, m146c());
            }
            if (m153f()) {
                cVar.m235a(6, m148d());
            }
            if (g()) {
                cVar.m235a(7, m150e());
            }
            if (h()) {
                cVar.m231a(8, d());
            }
            if (i()) {
                cVar.m231a(9, e());
            }
            if (j()) {
                cVar.m231a(10, f());
            }
            if (k()) {
                cVar.m235a(11, m152f());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m143a() {
            return this.f141a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m143a() ? 0 + com.xiaomi.push.c.a(1, c()) : 0;
            if (m145b()) {
                iA += com.xiaomi.push.c.a(2, m140a());
            }
            if (m147c()) {
                iA += com.xiaomi.push.c.a(3, m142a());
            }
            if (m149d()) {
                iA += com.xiaomi.push.c.a(4, m144b());
            }
            if (m151e()) {
                iA += com.xiaomi.push.c.a(5, m146c());
            }
            if (m153f()) {
                iA += com.xiaomi.push.c.a(6, m148d());
            }
            if (g()) {
                iA += com.xiaomi.push.c.a(7, m150e());
            }
            if (h()) {
                iA += com.xiaomi.push.c.a(8, d());
            }
            if (i()) {
                iA += com.xiaomi.push.c.a(9, e());
            }
            if (j()) {
                iA += com.xiaomi.push.c.a(10, f());
            }
            if (k()) {
                iA += com.xiaomi.push.c.a(11, m152f());
            }
            this.f5367e = iA;
            return iA;
        }

        public a b(int i) {
            this.h = true;
            this.f5366b = i;
            return this;
        }

        public a b(String str) {
            this.f147d = true;
            this.f142b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m144b() {
            return this.f142b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m145b() {
            return this.f143b;
        }

        public int c() {
            return this.a;
        }

        public a c(int i) {
            this.i = true;
            this.c = i;
            return this;
        }

        public a c(String str) {
            this.f149e = true;
            this.f144c = str;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public String m146c() {
            return this.f144c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m147c() {
            return this.f145c;
        }

        public int d() {
            return this.f5366b;
        }

        public a d(int i) {
            this.j = true;
            this.d = i;
            return this;
        }

        public a d(String str) {
            this.f150f = true;
            this.f146d = str;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public String m148d() {
            return this.f146d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m149d() {
            return this.f147d;
        }

        public int e() {
            return this.c;
        }

        public a e(String str) {
            this.g = true;
            this.f148e = str;
            return this;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public String m150e() {
            return this.f148e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m151e() {
            return this.f149e;
        }

        public int f() {
            return this.d;
        }

        public a f(String str) {
            this.k = true;
            this.f = str;
            return this;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public String m152f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m153f() {
            return this.f150f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }

        public boolean k() {
            return this.k;
        }
    }

    public static final class b extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f151a;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f153c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5369e;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f152b = false;
        private int a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5368b = 0;
        private int c = 0;
        private int d = -1;

        public static b a(byte[] bArr) {
            return (b) new b().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d < 0) {
                b();
            }
            return this.d;
        }

        public b a(int i) {
            this.f153c = true;
            this.a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public b a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM118a = bVar.m118a();
                if (iM118a == 0) {
                    return this;
                }
                if (iM118a == 8) {
                    a(bVar.m124a());
                } else if (iM118a == 24) {
                    a(bVar.m127b());
                } else if (iM118a == 32) {
                    b(bVar.m127b());
                } else if (iM118a == 40) {
                    c(bVar.m127b());
                } else if (!a(bVar, iM118a)) {
                    return this;
                }
            }
        }

        public b a(boolean z) {
            this.f151a = true;
            this.f152b = z;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m155b()) {
                cVar.m236a(1, m154a());
            }
            if (m156c()) {
                cVar.m231a(3, c());
            }
            if (m157d()) {
                cVar.m231a(4, d());
            }
            if (m158e()) {
                cVar.m231a(5, e());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m154a() {
            return this.f152b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m155b() ? 0 + com.xiaomi.push.c.a(1, m154a()) : 0;
            if (m156c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            if (m157d()) {
                iA += com.xiaomi.push.c.a(4, d());
            }
            if (m158e()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            this.d = iA;
            return iA;
        }

        public b b(int i) {
            this.f154d = true;
            this.f5368b = i;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m155b() {
            return this.f151a;
        }

        public int c() {
            return this.a;
        }

        public b c(int i) {
            this.f5369e = true;
            this.c = i;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m156c() {
            return this.f153c;
        }

        public int d() {
            return this.f5368b;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m157d() {
            return this.f154d;
        }

        public int e() {
            return this.c;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m158e() {
            return this.f5369e;
        }
    }

    public static final class c extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f156a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f157b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f158c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f159d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f160e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f161f;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f155a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5370b = "";
        private String c = "";
        private String d = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f5371e = "";
        private String f = "";
        private int a = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public c a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM118a = bVar.m118a();
                if (iM118a == 0) {
                    return this;
                }
                if (iM118a == 10) {
                    a(bVar.m121a());
                } else if (iM118a == 18) {
                    b(bVar.m121a());
                } else if (iM118a == 26) {
                    c(bVar.m121a());
                } else if (iM118a == 34) {
                    d(bVar.m121a());
                } else if (iM118a == 42) {
                    e(bVar.m121a());
                } else if (iM118a == 50) {
                    f(bVar.m121a());
                } else if (!a(bVar, iM118a)) {
                    return this;
                }
            }
        }

        public c a(String str) {
            this.f156a = true;
            this.f155a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m159a() {
            return this.f155a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m160a()) {
                cVar.m235a(1, m159a());
            }
            if (m162b()) {
                cVar.m235a(2, m161b());
            }
            if (m163c()) {
                cVar.m235a(3, c());
            }
            if (m164d()) {
                cVar.m235a(4, d());
            }
            if (m165e()) {
                cVar.m235a(5, e());
            }
            if (m166f()) {
                cVar.m235a(6, f());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m160a() {
            return this.f156a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m160a() ? 0 + com.xiaomi.push.c.a(1, m159a()) : 0;
            if (m162b()) {
                iA += com.xiaomi.push.c.a(2, m161b());
            }
            if (m163c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            if (m164d()) {
                iA += com.xiaomi.push.c.a(4, d());
            }
            if (m165e()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            if (m166f()) {
                iA += com.xiaomi.push.c.a(6, f());
            }
            this.a = iA;
            return iA;
        }

        public c b(String str) {
            this.f157b = true;
            this.f5370b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m161b() {
            return this.f5370b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m162b() {
            return this.f157b;
        }

        public c c(String str) {
            this.f158c = true;
            this.c = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m163c() {
            return this.f158c;
        }

        public c d(String str) {
            this.f159d = true;
            this.d = str;
            return this;
        }

        public String d() {
            return this.d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m164d() {
            return this.f159d;
        }

        public c e(String str) {
            this.f160e = true;
            this.f5371e = str;
            return this;
        }

        public String e() {
            return this.f5371e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m165e() {
            return this.f160e;
        }

        public c f(String str) {
            this.f161f = true;
            this.f = str;
            return this;
        }

        public String f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m166f() {
            return this.f161f;
        }
    }

    public static final class d extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f163a;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f165c;
        private boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5373e;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f164b = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f162a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5372b = "";
        private String c = "";
        private int a = -1;

        public static d a(byte[] bArr) {
            return (d) new d().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public d a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM118a = bVar.m118a();
                if (iM118a == 0) {
                    return this;
                }
                if (iM118a == 8) {
                    a(bVar.m124a());
                } else if (iM118a == 18) {
                    a(bVar.m121a());
                } else if (iM118a == 26) {
                    b(bVar.m121a());
                } else if (iM118a == 34) {
                    c(bVar.m121a());
                } else if (!a(bVar, iM118a)) {
                    return this;
                }
            }
        }

        public d a(String str) {
            this.f165c = true;
            this.f162a = str;
            return this;
        }

        public d a(boolean z) {
            this.f163a = true;
            this.f164b = z;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m167a() {
            return this.f162a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m170b()) {
                cVar.m236a(1, m168a());
            }
            if (m171c()) {
                cVar.m235a(2, m167a());
            }
            if (d()) {
                cVar.m235a(3, m169b());
            }
            if (e()) {
                cVar.m235a(4, c());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m168a() {
            return this.f164b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m170b() ? 0 + com.xiaomi.push.c.a(1, m168a()) : 0;
            if (m171c()) {
                iA += com.xiaomi.push.c.a(2, m167a());
            }
            if (d()) {
                iA += com.xiaomi.push.c.a(3, m169b());
            }
            if (e()) {
                iA += com.xiaomi.push.c.a(4, c());
            }
            this.a = iA;
            return iA;
        }

        public d b(String str) {
            this.d = true;
            this.f5372b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m169b() {
            return this.f5372b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m170b() {
            return this.f163a;
        }

        public d c(String str) {
            this.f5373e = true;
            this.c = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m171c() {
            return this.f165c;
        }

        public boolean d() {
            return this.d;
        }

        public boolean e() {
            return this.f5373e;
        }
    }

    public static final class e extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f168a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f170b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f172c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f174d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f175e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f176f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private int a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f167a = "";

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f169b = "";

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private String f171c = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5374b = 0;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private String f173d = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f5375e = "";
        private String f = "";

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f166a = null;
        private int c = 0;
        private int d = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d < 0) {
                b();
            }
            return this.d;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m172a() {
            return this.f166a;
        }

        public e a(int i) {
            this.f168a = true;
            this.a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM118a = bVar.m118a();
                switch (iM118a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.c());
                        break;
                    case 18:
                        a(bVar.m121a());
                        break;
                    case 26:
                        b(bVar.m121a());
                        break;
                    case 34:
                        c(bVar.m121a());
                        break;
                    case 40:
                        b(bVar.m127b());
                        break;
                    case 50:
                        d(bVar.m121a());
                        break;
                    case 58:
                        e(bVar.m121a());
                        break;
                    case 66:
                        f(bVar.m121a());
                        break;
                    case 74:
                        b bVar2 = new b();
                        bVar.a(bVar2);
                        a(bVar2);
                        break;
                    case 80:
                        c(bVar.m127b());
                        break;
                    default:
                        if (!a(bVar, iM118a)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        public e a(b bVar) {
            if (bVar == null) {
                throw null;
            }
            this.i = true;
            this.f166a = bVar;
            return this;
        }

        public e a(String str) {
            this.f170b = true;
            this.f167a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m173a() {
            return this.f167a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m174a()) {
                cVar.m244b(1, c());
            }
            if (m176b()) {
                cVar.m235a(2, m173a());
            }
            if (m178c()) {
                cVar.m235a(3, m175b());
            }
            if (m180d()) {
                cVar.m235a(4, m177c());
            }
            if (m182e()) {
                cVar.m231a(5, d());
            }
            if (m183f()) {
                cVar.m235a(6, m179d());
            }
            if (g()) {
                cVar.m235a(7, m181e());
            }
            if (h()) {
                cVar.m235a(8, f());
            }
            if (i()) {
                cVar.m234a(9, (com.xiaomi.push.e) m172a());
            }
            if (j()) {
                cVar.m231a(10, e());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m174a() {
            return this.f168a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iB = m174a() ? 0 + com.xiaomi.push.c.b(1, c()) : 0;
            if (m176b()) {
                iB += com.xiaomi.push.c.a(2, m173a());
            }
            if (m178c()) {
                iB += com.xiaomi.push.c.a(3, m175b());
            }
            if (m180d()) {
                iB += com.xiaomi.push.c.a(4, m177c());
            }
            if (m182e()) {
                iB += com.xiaomi.push.c.a(5, d());
            }
            if (m183f()) {
                iB += com.xiaomi.push.c.a(6, m179d());
            }
            if (g()) {
                iB += com.xiaomi.push.c.a(7, m181e());
            }
            if (h()) {
                iB += com.xiaomi.push.c.a(8, f());
            }
            if (i()) {
                iB += com.xiaomi.push.c.a(9, (com.xiaomi.push.e) m172a());
            }
            if (j()) {
                iB += com.xiaomi.push.c.a(10, e());
            }
            this.d = iB;
            return iB;
        }

        public e b(int i) {
            this.f175e = true;
            this.f5374b = i;
            return this;
        }

        public e b(String str) {
            this.f172c = true;
            this.f169b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m175b() {
            return this.f169b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m176b() {
            return this.f170b;
        }

        public int c() {
            return this.a;
        }

        public e c(int i) {
            this.j = true;
            this.c = i;
            return this;
        }

        public e c(String str) {
            this.f174d = true;
            this.f171c = str;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public String m177c() {
            return this.f171c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m178c() {
            return this.f172c;
        }

        public int d() {
            return this.f5374b;
        }

        public e d(String str) {
            this.f176f = true;
            this.f173d = str;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public String m179d() {
            return this.f173d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m180d() {
            return this.f174d;
        }

        public int e() {
            return this.c;
        }

        public e e(String str) {
            this.g = true;
            this.f5375e = str;
            return this;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public String m181e() {
            return this.f5375e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m182e() {
            return this.f175e;
        }

        public e f(String str) {
            this.h = true;
            this.f = str;
            return this;
        }

        public String f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m183f() {
            return this.f176f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }
    }

    public static final class f extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f179a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f180b;
        private boolean c;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f178a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5376b = "";

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f177a = null;
        private int a = -1;

        public static f a(byte[] bArr) {
            return (f) new f().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m184a() {
            return this.f177a;
        }

        @Override // com.xiaomi.push.e
        public f a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM118a = bVar.m118a();
                if (iM118a == 0) {
                    return this;
                }
                if (iM118a == 10) {
                    a(bVar.m121a());
                } else if (iM118a == 18) {
                    b(bVar.m121a());
                } else if (iM118a == 26) {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                } else if (!a(bVar, iM118a)) {
                    return this;
                }
            }
        }

        public f a(b bVar) {
            if (bVar == null) {
                throw null;
            }
            this.c = true;
            this.f177a = bVar;
            return this;
        }

        public f a(String str) {
            this.f179a = true;
            this.f178a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m185a() {
            return this.f178a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m186a()) {
                cVar.m235a(1, m185a());
            }
            if (m188b()) {
                cVar.m235a(2, m187b());
            }
            if (c()) {
                cVar.m234a(3, (com.xiaomi.push.e) m184a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m186a() {
            return this.f179a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m186a() ? 0 + com.xiaomi.push.c.a(1, m185a()) : 0;
            if (m188b()) {
                iA += com.xiaomi.push.c.a(2, m187b());
            }
            if (c()) {
                iA += com.xiaomi.push.c.a(3, (com.xiaomi.push.e) m184a());
            }
            this.a = iA;
            return iA;
        }

        public f b(String str) {
            this.f180b = true;
            this.f5376b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m187b() {
            return this.f5376b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m188b() {
            return this.f180b;
        }

        public boolean c() {
            return this.c;
        }
    }

    public static final class g extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f182a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f183b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f184c;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f181a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5377b = "";
        private String c = "";
        private int a = -1;

        public static g a(byte[] bArr) {
            return (g) new g().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public g a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM118a = bVar.m118a();
                if (iM118a == 0) {
                    return this;
                }
                if (iM118a == 10) {
                    a(bVar.m121a());
                } else if (iM118a == 18) {
                    b(bVar.m121a());
                } else if (iM118a == 26) {
                    c(bVar.m121a());
                } else if (!a(bVar, iM118a)) {
                    return this;
                }
            }
        }

        public g a(String str) {
            this.f182a = true;
            this.f181a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m189a() {
            return this.f181a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m190a()) {
                cVar.m235a(1, m189a());
            }
            if (m192b()) {
                cVar.m235a(2, m191b());
            }
            if (m193c()) {
                cVar.m235a(3, c());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m190a() {
            return this.f182a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m190a() ? 0 + com.xiaomi.push.c.a(1, m189a()) : 0;
            if (m192b()) {
                iA += com.xiaomi.push.c.a(2, m191b());
            }
            if (m193c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            this.a = iA;
            return iA;
        }

        public g b(String str) {
            this.f183b = true;
            this.f5377b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m191b() {
            return this.f5377b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m192b() {
            return this.f183b;
        }

        public g c(String str) {
            this.f184c = true;
            this.c = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m193c() {
            return this.f184c;
        }
    }

    public static final class h extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f186a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f187b;
        private int a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f185a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5378b = -1;

        public static h a(byte[] bArr) {
            return (h) new h().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f5378b < 0) {
                b();
            }
            return this.f5378b;
        }

        public h a(int i) {
            this.f186a = true;
            this.a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public h a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM118a = bVar.m118a();
                if (iM118a == 0) {
                    return this;
                }
                if (iM118a == 8) {
                    a(bVar.m127b());
                } else if (iM118a == 18) {
                    a(bVar.m121a());
                } else if (!a(bVar, iM118a)) {
                    return this;
                }
            }
        }

        public h a(String str) {
            this.f187b = true;
            this.f185a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m194a() {
            return this.f185a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m195a()) {
                cVar.m231a(1, c());
            }
            if (m196b()) {
                cVar.m235a(2, m194a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m195a() {
            return this.f186a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m195a() ? 0 + com.xiaomi.push.c.a(1, c()) : 0;
            if (m196b()) {
                iA += com.xiaomi.push.c.a(2, m194a());
            }
            this.f5378b = iA;
            return iA;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m196b() {
            return this.f187b;
        }

        public int c() {
            return this.a;
        }
    }

    public static final class i extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f189a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f188a = com.xiaomi.push.a.a;
        private int a = -1;

        public static i a(byte[] bArr) {
            return (i) new i().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m197a() {
            return this.f188a;
        }

        public i a(com.xiaomi.push.a aVar) {
            this.f189a = true;
            this.f188a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public i a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM118a = bVar.m118a();
                if (iM118a == 0) {
                    return this;
                }
                if (iM118a == 10) {
                    a(bVar.m120a());
                } else if (!a(bVar, iM118a)) {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m198a()) {
                cVar.m233a(1, m197a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m198a() {
            return this.f189a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m198a() ? 0 + com.xiaomi.push.c.a(1, m197a()) : 0;
            this.a = iA;
            return iA;
        }
    }

    public static final class j extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5379b;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f190a = com.xiaomi.push.a.a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f191a = null;
        private int a = -1;

        public static j a(byte[] bArr) {
            return (j) new j().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m199a() {
            return this.f190a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m200a() {
            return this.f191a;
        }

        public j a(com.xiaomi.push.a aVar) {
            this.f192a = true;
            this.f190a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public j a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM118a = bVar.m118a();
                if (iM118a == 0) {
                    return this;
                }
                if (iM118a == 10) {
                    a(bVar.m120a());
                } else if (iM118a == 18) {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                } else if (!a(bVar, iM118a)) {
                    return this;
                }
            }
        }

        public j a(b bVar) {
            if (bVar == null) {
                throw null;
            }
            this.f5379b = true;
            this.f191a = bVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m201a()) {
                cVar.m233a(1, m199a());
            }
            if (m202b()) {
                cVar.m234a(2, (com.xiaomi.push.e) m200a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m201a() {
            return this.f192a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m201a() ? 0 + com.xiaomi.push.c.a(1, m199a()) : 0;
            if (m202b()) {
                iA += com.xiaomi.push.c.a(2, (com.xiaomi.push.e) m200a());
            }
            this.a = iA;
            return iA;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m202b() {
            return this.f5379b;
        }
    }
}
