.class public Lapp/notifee/core/c1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/concurrent/ExecutorService;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    sput-object v0, Lapp/notifee/core/c1;->a:Ljava/util/concurrent/ExecutorService;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Ljava/lang/String;)Landroid/app/PendingIntent;
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 2
    new-instance v1, Landroid/content/Intent;

    const-class v2, Lapp/notifee/core/NotificationAlarmReceiver;

    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "notificationId"

    .line 3
    invoke-virtual {v1, v2, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result p0

    const/high16 v2, 0xa000000

    .line 5
    invoke-static {v0, p0, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    const-string v0, "NotifeeAlarmManager"

    const-string v1, "Unable to create AlarmManager intent"

    .line 6
    invoke-static {v0, v1, p0}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static b()Lcom/google/android/gms/tasks/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/a<",
            "Ljava/lang/Object;",
            "Lcom/google/android/gms/tasks/Task;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lapp/notifee/core/j;->a:Lapp/notifee/core/j;

    return-object v0
.end method

.method public static c(Ljava/lang/String;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc2$b/a/a/a/a/a/r;

    if-eqz p1, :cond_1

    .line 2
    iget-object v0, p1, Lc2$b/a/a/a/a/a/r;->b:[B

    if-eqz v0, :cond_1

    .line 3
    iget-object v0, p1, Lc2$b/a/a/a/a/a/r;->c:[B

    if-nez v0, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    invoke-static {v0}, Lc2$b/a/a/a/a/a/l;->a([B)Landroid/os/Bundle;

    move-result-object v0

    .line 5
    iget-object v1, p1, Lc2$b/a/a/a/a/a/r;->b:[B

    .line 6
    invoke-static {v1}, Lc2$b/a/a/a/a/a/l;->a([B)Landroid/os/Bundle;

    move-result-object v1

    .line 7
    new-instance v2, Lapp/notifee/core/model/NotificationModel;

    invoke-direct {v2, v1}, Lapp/notifee/core/model/NotificationModel;-><init>(Landroid/os/Bundle;)V

    .line 8
    invoke-static {v2, v0}, Lapp/notifee/core/d1;->u(Lapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)Lcom/google/android/gms/tasks/Task;

    move-result-object v1

    new-instance v3, Lapp/notifee/core/c0;

    invoke-direct {v3, v0, v2, p0, p1}, Lapp/notifee/core/c0;-><init>(Landroid/os/Bundle;Lapp/notifee/core/model/NotificationModel;Ljava/lang/String;Lc2$b/a/a/a/a/a/r;)V

    .line 9
    invoke-virtual {v1, v3}, Lcom/google/android/gms/tasks/Task;->b(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    return-object v1

    :cond_1
    :goto_0
    const-string p0, "NotifeeAlarmManager"

    const-string p1, "Attempted to handle doScheduledWork but no notification data was found."

    .line 10
    invoke-static {p0, p1}, Lapp/notifee/core/Logger;->w(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static d(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/tasks/Task;->r()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p0}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/List;

    .line 3
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc2$b/a/a/a/a/a/r;

    .line 4
    iget-object v0, v0, Lc2$b/a/a/a/a/a/r;->a:Ljava/lang/String;

    .line 5
    invoke-static {v0}, Lapp/notifee/core/c1;->a(Ljava/lang/String;)Landroid/app/PendingIntent;

    move-result-object v0

    .line 6
    sget-object v1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    const-string v2, "alarm"

    .line 7
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/AlarmManager;

    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v1, v0}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static e(Landroid/os/Bundle;)V
    .locals 2

    if-nez p0, :cond_0

    return-void

    :cond_0
    const-string v0, "notificationId"

    .line 1
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_1

    return-void

    .line 2
    :cond_1
    new-instance v0, Lapp/notifee/core/database/i;

    .line 3
    sget-object v1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 4
    invoke-direct {v0, v1}, Lapp/notifee/core/database/i;-><init>(Landroid/content/Context;)V

    .line 5
    new-instance v1, Lapp/notifee/core/p0;

    invoke-direct {v1, p0}, Lapp/notifee/core/p0;-><init>(Ljava/lang/String;)V

    .line 6
    invoke-virtual {v0, p0}, Lapp/notifee/core/database/i;->h(Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    sget-object v0, Lapp/notifee/core/c1;->a:Ljava/util/concurrent/ExecutorService;

    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/android/gms/tasks/Task;->l(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/a;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    sget-object v0, Lapp/notifee/core/z0;->a:Lapp/notifee/core/z0;

    .line 8
    invoke-virtual {p0, v0}, Lcom/google/android/gms/tasks/Task;->b(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    return-void
.end method

.method public static f(Landroid/os/Bundle;Lapp/notifee/core/model/NotificationModel;Ljava/lang/String;Lc2$b/a/a/a/a/a/r;Lcom/google/android/gms/tasks/Task;)V
    .locals 10

    .line 1
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->r()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->m()Ljava/lang/Exception;

    move-result-object p0

    const-string p1, "NotifeeAlarmManager"

    const-string p2, "Failed to display notification"

    .line 3
    invoke-static {p1, p2, p0}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto/16 :goto_2

    :cond_0
    const-string p4, "repeatFrequency"

    .line 4
    invoke-virtual {p0, p4}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_b

    .line 5
    invoke-virtual {p0, p4}, Landroid/os/Bundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    const-wide/high16 v2, -0x4010000000000000L    # -1.0

    cmpl-double p4, v0, v2

    if-eqz p4, :cond_b

    .line 6
    new-instance p4, Lc2$b/a/a/a/a/a/o;

    invoke-direct {p4, p0}, Lc2$b/a/a/a/a/a/o;-><init>(Landroid/os/Bundle;)V

    .line 7
    iget-object v0, p4, Lc2$b/a/a/a/a/a/o;->g:Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    .line 8
    iget-object v4, p4, Lc2$b/a/a/a/a/a/o;->f:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, -0x1

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v6

    const v7, -0x679d8b7f

    const/4 v8, 0x2

    const/4 v9, 0x1

    if-eq v6, v7, :cond_5

    const v7, 0x3dce5f9

    if-eq v6, v7, :cond_3

    const v7, 0x7f5e0e71

    if-eq v6, v7, :cond_1

    goto :goto_0

    :cond_1
    const-string v6, "HOURLY"

    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_0

    :cond_2
    const/4 v5, 0x2

    goto :goto_0

    :cond_3
    const-string v6, "DAILY"

    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    goto :goto_0

    :cond_4
    const/4 v5, 0x1

    goto :goto_0

    :cond_5
    const-string v6, "WEEKLY"

    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_0

    :cond_6
    const/4 v5, 0x0

    :goto_0
    if-eqz v5, :cond_9

    if-eq v5, v9, :cond_8

    if-eq v5, v8, :cond_7

    goto :goto_1

    :cond_7
    const-wide/32 v2, 0x36ee80

    goto :goto_1

    :cond_8
    const-wide/32 v2, 0x5265c00

    goto :goto_1

    :cond_9
    const-wide/32 v2, 0x240c8400

    .line 9
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    cmp-long v6, v0, v4

    if-gez v6, :cond_a

    add-long/2addr v0, v2

    goto :goto_1

    .line 10
    :cond_a
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p4, Lc2$b/a/a/a/a/a/o;->g:Ljava/lang/Long;

    .line 11
    invoke-static {p1, p4}, Lapp/notifee/core/c1;->g(Lapp/notifee/core/model/NotificationModel;Lc2$b/a/a/a/a/a/o;)V

    .line 12
    sget-object p1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 13
    invoke-static {p1}, Lapp/notifee/core/database/i;->a(Landroid/content/Context;)Lapp/notifee/core/database/i;

    move-result-object p1

    new-instance p4, Lc2$b/a/a/a/a/a/r;

    .line 14
    iget-object p3, p3, Lc2$b/a/a/a/a/a/r;->b:[B

    .line 15
    invoke-static {p0}, Lc2$b/a/a/a/a/a/l;->b(Landroid/os/Bundle;)[B

    move-result-object p0

    .line 16
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {p4, p2, p3, p0, v0}, Lc2$b/a/a/a/a/a/r;-><init>(Ljava/lang/String;[B[BLjava/lang/Boolean;)V

    .line 17
    invoke-virtual {p1, p4}, Lapp/notifee/core/database/i;->q(Lc2$b/a/a/a/a/a/r;)V

    goto :goto_2

    .line 18
    :cond_b
    sget-object p0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 19
    invoke-static {p0}, Lapp/notifee/core/database/i;->a(Landroid/content/Context;)Lapp/notifee/core/database/i;

    move-result-object p0

    invoke-virtual {p0, p2}, Lapp/notifee/core/database/i;->d(Ljava/lang/String;)V

    :goto_2
    return-void
.end method

.method public static g(Lapp/notifee/core/model/NotificationModel;Lc2$b/a/a/a/a/a/o;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationModel;->c()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lapp/notifee/core/c1;->a(Ljava/lang/String;)Landroid/app/PendingIntent;

    move-result-object p0

    .line 2
    sget-object v0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    const-string v1, "alarm"

    .line 3
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlarmManager;

    .line 4
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1f

    if-lt v1, v2, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/app/AlarmManager;->canScheduleExactAlarms()Z

    move-result v1

    if-nez v1, :cond_0

    .line 6
    sget-object p0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    const-string p1, "Missing SCHEDULE_EXACT_ALARM permission. Trigger not scheduled. Issue #239"

    invoke-virtual {p0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    return-void

    .line 7
    :cond_0
    iget-object v1, p1, Lc2$b/a/a/a/a/a/o;->e:Ljava/lang/Boolean;

    .line 8
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    .line 9
    iget-object p1, p1, Lc2$b/a/a/a/a/a/o;->g:Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    .line 10
    invoke-static {v0, v2, v3, v4, p0}, Landroidx/core/app/d;->b(Landroid/app/AlarmManager;IJLandroid/app/PendingIntent;)V

    goto :goto_0

    .line 11
    :cond_1
    iget-object p1, p1, Lc2$b/a/a/a/a/a/o;->g:Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    .line 12
    invoke-static {v0, v2, v3, v4, p0}, Landroidx/core/app/d;->a(Landroid/app/AlarmManager;IJLandroid/app/PendingIntent;)V

    :goto_0
    return-void
.end method

.method public static h(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    sget-object p0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 2
    invoke-static {p0}, Lapp/notifee/core/database/i;->a(Landroid/content/Context;)Lapp/notifee/core/database/i;

    move-result-object p0

    .line 3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0}, Lapp/notifee/core/database/i;->b(Ljava/lang/Boolean;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    sget-object v0, Lapp/notifee/core/u0;->a:Lapp/notifee/core/u0;

    .line 4
    invoke-virtual {p0, v0}, Lcom/google/android/gms/tasks/Task;->j(Lcom/google/android/gms/tasks/a;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic j(Lcom/google/android/gms/tasks/Task;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/tasks/Task;->r()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/google/android/gms/tasks/Task;->m()Ljava/lang/Exception;

    move-result-object p0

    const-string v0, "NotifeeAlarmManager"

    const-string v1, "Failed to display notification"

    invoke-static {v0, v1, p0}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_0
    return-void
.end method

.method private k(Lcom/google/android/gms/tasks/Task;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    .line 2
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc2$b/a/a/a/a/a/r;

    .line 3
    iget-object v1, v0, Lc2$b/a/a/a/a/a/r;->b:[B

    if-eqz v1, :cond_0

    .line 4
    iget-object v2, v0, Lc2$b/a/a/a/a/a/r;->c:[B

    if-eqz v2, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, v0, Lc2$b/a/a/a/a/a/r;->c:[B

    .line 6
    invoke-static {v0}, Lc2$b/a/a/a/a/a/l;->a([B)Landroid/os/Bundle;

    move-result-object v0

    .line 7
    invoke-static {v1}, Lc2$b/a/a/a/a/a/l;->a([B)Landroid/os/Bundle;

    move-result-object v1

    .line 8
    new-instance v2, Lapp/notifee/core/model/NotificationModel;

    invoke-direct {v2, v1}, Lapp/notifee/core/model/NotificationModel;-><init>(Landroid/os/Bundle;)V

    const-string v1, "type"

    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v3

    double-to-int v1, v3

    if-eqz v1, :cond_1

    goto :goto_0

    .line 10
    :cond_1
    new-instance v1, Lc2$b/a/a/a/a/a/o;

    invoke-direct {v1, v0}, Lc2$b/a/a/a/a/a/o;-><init>(Landroid/os/Bundle;)V

    .line 11
    invoke-static {v2, v1}, Lapp/notifee/core/c1;->g(Lapp/notifee/core/model/NotificationModel;Lc2$b/a/a/a/a/a/o;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public static synthetic l(Lapp/notifee/core/c1;Lcom/google/android/gms/tasks/Task;)V
    .locals 0

    invoke-direct {p0, p1}, Lapp/notifee/core/c1;->k(Lcom/google/android/gms/tasks/Task;)V

    return-void
.end method


# virtual methods
.method public i()V
    .locals 2

    .line 1
    new-instance v0, Lapp/notifee/core/database/i;

    .line 2
    sget-object v1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 3
    invoke-direct {v0, v1}, Lapp/notifee/core/database/i;-><init>(Landroid/content/Context;)V

    .line 4
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lapp/notifee/core/database/i;->b(Ljava/lang/Boolean;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    .line 5
    new-instance v1, Lapp/notifee/core/d0;

    invoke-direct {v1, p0}, Lapp/notifee/core/d0;-><init>(Lapp/notifee/core/c1;)V

    .line 6
    invoke-virtual {v0, v1}, Lcom/google/android/gms/tasks/Task;->b(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    return-void
.end method
