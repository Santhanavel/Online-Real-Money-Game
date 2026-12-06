package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class FirebaseMessagingRegistrar implements com.google.firebase.components.r {
    static /* synthetic */ FirebaseMessaging a(com.google.firebase.components.o oVar) {
        return new FirebaseMessaging((com.google.firebase.h) oVar.a(com.google.firebase.h.class), (com.google.firebase.iid.w.a) oVar.a(com.google.firebase.iid.w.a.class), oVar.b(com.google.firebase.o.i.class), oVar.b(HeartBeatInfo.class), (com.google.firebase.installations.h) oVar.a(com.google.firebase.installations.h.class), (com.google.android.datatransport.f) oVar.a(com.google.android.datatransport.f.class), (com.google.firebase.l.d) oVar.a(com.google.firebase.l.d.class));
    }

    @Override // com.google.firebase.components.r
    @Keep
    public List<com.google.firebase.components.n<?>> getComponents() {
        com.google.firebase.components.n.b bVarA = com.google.firebase.components.n.a(FirebaseMessaging.class);
        bVarA.b(com.google.firebase.components.u.j(com.google.firebase.h.class));
        bVarA.b(com.google.firebase.components.u.h(com.google.firebase.iid.w.a.class));
        bVarA.b(com.google.firebase.components.u.i(com.google.firebase.o.i.class));
        bVarA.b(com.google.firebase.components.u.i(HeartBeatInfo.class));
        bVarA.b(com.google.firebase.components.u.h(com.google.android.datatransport.f.class));
        bVarA.b(com.google.firebase.components.u.j(com.google.firebase.installations.h.class));
        bVarA.b(com.google.firebase.components.u.j(com.google.firebase.l.d.class));
        bVarA.f(new com.google.firebase.components.q() { // from class: com.google.firebase.messaging.t
            @Override // com.google.firebase.components.q
            public final Object a(com.google.firebase.components.o oVar) {
                return FirebaseMessagingRegistrar.a(oVar);
            }
        });
        bVarA.c();
        return Arrays.asList(bVarA.d(), com.google.firebase.o.h.a("fire-fcm", BuildConfig.VERSION_NAME));
    }
}
