package live.hms.video.sdk.models;

import java.util.ArrayList;
import java.util.List;
import live.hms.video.sdk.models.enums.HMSMessageRecipientType;

/* JADX INFO: compiled from: HMSMessageRecipient.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    private l a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<live.hms.video.sdk.models.z.b> f6396b;
    private HMSMessageRecipientType c;

    public j(l lVar, List<live.hms.video.sdk.models.z.b> list, HMSMessageRecipientType hMSMessageRecipientType) {
        kotlin.u.d.l.e(list, "recipientRoles");
        kotlin.u.d.l.e(hMSMessageRecipientType, "recipientType");
        this.a = lVar;
        this.f6396b = list;
        this.c = hMSMessageRecipientType;
    }

    public final l a() {
        return this.a;
    }

    public final List<live.hms.video.sdk.models.z.b> b() {
        return this.f6396b;
    }

    public final HMSMessageRecipientType c() {
        return this.c;
    }

    public final void d(l lVar) {
        this.a = lVar;
    }

    public final void e(List<live.hms.video.sdk.models.z.b> list) {
        kotlin.u.d.l.e(list, "<set-?>");
        this.f6396b = list;
    }

    public final void f(HMSMessageRecipientType hMSMessageRecipientType) {
        kotlin.u.d.l.e(hMSMessageRecipientType, "<set-?>");
        this.c = hMSMessageRecipientType;
    }

    public /* synthetic */ j(l lVar, List list, HMSMessageRecipientType hMSMessageRecipientType, int i, kotlin.u.d.g gVar) {
        this((i & 1) != 0 ? null : lVar, (i & 2) != 0 ? new ArrayList() : list, (i & 4) != 0 ? HMSMessageRecipientType.BROADCAST : hMSMessageRecipientType);
    }
}
