package com.google.firebase.iid;

import androidx.annotation.Keep;
import com.google.android.gms.tasks.Task;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class Registrar implements com.google.firebase.components.r {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
    static class a implements com.google.firebase.iid.w.a {
        final FirebaseInstanceId a;

        public a(FirebaseInstanceId firebaseInstanceId) {
            this.a = firebaseInstanceId;
        }

        @Override // com.google.firebase.iid.w.a
        public String a() {
            return this.a.p();
        }

        @Override // com.google.firebase.iid.w.a
        public void b(String str, String str2) throws IOException {
            this.a.f(str, str2);
        }

        @Override // com.google.firebase.iid.w.a
        public Task<String> c() {
            String strP = this.a.p();
            return strP != null ? com.google.android.gms.tasks.h.f(strP) : this.a.l().j(q.a);
        }

        @Override // com.google.firebase.iid.w.a
        public void d(com.google.firebase.iid.w.a.InterfaceC0274a interfaceC0274a) {
            this.a.a(interfaceC0274a);
        }
    }

    static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(com.google.firebase.components.o oVar) {
        return new FirebaseInstanceId((com.google.firebase.h) oVar.a(com.google.firebase.h.class), oVar.b(com.google.firebase.o.i.class), oVar.b(HeartBeatInfo.class), (com.google.firebase.installations.h) oVar.a(com.google.firebase.installations.h.class));
    }

    static final /* synthetic */ com.google.firebase.iid.w.a lambda$getComponents$1$Registrar(com.google.firebase.components.o oVar) {
        return new a((FirebaseInstanceId) oVar.a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.r
    @Keep
    public List<com.google.firebase.components.n<?>> getComponents() {
        com.google.firebase.components.n.b bVarA = com.google.firebase.components.n.a(FirebaseInstanceId.class);
        bVarA.b(com.google.firebase.components.u.j(com.google.firebase.h.class));
        bVarA.b(com.google.firebase.components.u.i(com.google.firebase.o.i.class));
        bVarA.b(com.google.firebase.components.u.i(HeartBeatInfo.class));
        bVarA.b(com.google.firebase.components.u.j(com.google.firebase.installations.h.class));
        bVarA.f(o.a);
        bVarA.c();
        com.google.firebase.components.n nVarD = bVarA.d();
        com.google.firebase.components.n.b bVarA2 = com.google.firebase.components.n.a(com.google.firebase.iid.w.a.class);
        bVarA2.b(com.google.firebase.components.u.j(FirebaseInstanceId.class));
        bVarA2.f(p.a);
        return Arrays.asList(nVarD, bVarA2.d(), com.google.firebase.o.h.a("fire-iid", "21.1.0"));
    }
}
