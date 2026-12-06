package com.xiaomi.push;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.push.service.XMJobService;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(21)
public class bp implements bn.a {
    JobScheduler a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Context f210a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f211a = false;

    bp(Context context) {
        this.f210a = context;
        this.a = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.xiaomi.push.bn.a
    public void a() {
        this.f211a = false;
        this.a.cancel(1);
    }

    void a(long j) {
        JobInfo.Builder builder = new JobInfo.Builder(1, new ComponentName(this.f210a.getPackageName(), XMJobService.class.getName()));
        builder.setMinimumLatency(j);
        builder.setOverrideDeadline(j);
        builder.setRequiredNetworkType(1);
        builder.setPersisted(false);
        com.xiaomi.channel.commonutils.logger.b.c("schedule Job = " + builder.build().getId() + " in " + j);
        this.a.schedule(builder.build());
    }

    @Override // com.xiaomi.push.bn.a
    public void a(boolean z) {
        if (z || this.f211a) {
            long jB = cj.b();
            if (z) {
                a();
                jB -= SystemClock.elapsedRealtime() % jB;
            }
            this.f211a = true;
            a(jB);
        }
    }

    @Override // com.xiaomi.push.bn.a
    /* JADX INFO: renamed from: a */
    public boolean mo215a() {
        return this.f211a;
    }
}
