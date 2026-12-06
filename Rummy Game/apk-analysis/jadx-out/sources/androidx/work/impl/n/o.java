package androidx.work.impl.n;

import androidx.room.RoomDatabase;
import androidx.room.g0;
import androidx.room.x0;

/* JADX INFO: compiled from: WorkProgressDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class o implements n {
    private final RoomDatabase a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0<m> f1829b;
    private final x0 c;
    private final x0 d;

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class a extends g0<m> {
        a(o oVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // androidx.room.g0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(u.g.a.f fVar, m mVar) throws Throwable {
            String str = mVar.a;
            if (str == null) {
                fVar.bindNull(1);
            } else {
                fVar.bindString(1, str);
            }
            byte[] bArrO = androidx.work.d.o(mVar.f1828b);
            if (bArrO == null) {
                fVar.bindNull(2);
            } else {
                fVar.bindBlob(2, bArrO);
            }
        }
    }

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class b extends x0 {
        b(o oVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class c extends x0 {
        c(o oVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "DELETE FROM WorkProgress";
        }
    }

    public o(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f1829b = new a(this, roomDatabase);
        this.c = new b(this, roomDatabase);
        this.d = new c(this, roomDatabase);
    }

    @Override // androidx.work.impl.n.n
    public void a(String str) {
        this.a.b();
        u.g.a.f fVarA = this.c.a();
        if (str == null) {
            fVarA.bindNull(1);
        } else {
            fVarA.bindString(1, str);
        }
        this.a.c();
        try {
            fVarA.executeUpdateDelete();
            this.a.y();
        } finally {
            this.a.g();
            this.c.f(fVarA);
        }
    }

    @Override // androidx.work.impl.n.n
    public void b() {
        this.a.b();
        u.g.a.f fVarA = this.d.a();
        this.a.c();
        try {
            fVarA.executeUpdateDelete();
            this.a.y();
        } finally {
            this.a.g();
            this.d.f(fVarA);
        }
    }

    @Override // androidx.work.impl.n.n
    public void c(m mVar) {
        this.a.b();
        this.a.c();
        try {
            this.f1829b.h(mVar);
            this.a.y();
        } finally {
            this.a.g();
        }
    }
}
