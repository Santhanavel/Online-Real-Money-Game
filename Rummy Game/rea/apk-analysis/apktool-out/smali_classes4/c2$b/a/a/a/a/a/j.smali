.class public Lc2$b/a/a/a/a/a/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    sput-object v0, Lc2$b/a/a/a/a/a/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    return-void
.end method

.method public static varargs a(ILandroid/os/Bundle;I[Ljava/lang/String;[Landroid/os/Bundle;)Landroid/app/PendingIntent;
    .locals 5

    .line 1
    sget-object v0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    const/4 v1, 0x0

    if-eqz p1, :cond_4

    .line 2
    invoke-static {p1}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->fromBundle(Landroid/os/Bundle;)Lapp/notifee/core/model/NotificationAndroidPressActionModel;

    move-result-object p1

    .line 3
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v2

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getLaunchActivity()Ljava/lang/String;

    move-result-object v3

    goto :goto_0

    :cond_0
    move-object v3, v1

    :goto_0
    if-nez v2, :cond_1

    if-eqz v3, :cond_1

    .line 5
    invoke-static {v3}, Lc2$b/a/a/a/a/a/h;->a(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 6
    new-instance v3, Landroid/content/Intent;

    invoke-direct {v3, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 7
    invoke-virtual {v3, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v2, 0x10200000

    .line 8
    invoke-virtual {v3, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    move-object v2, v3

    .line 9
    :cond_1
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getLaunchActivityFlags()I

    move-result v3

    const/4 v4, -0x1

    if-eq v3, v4, :cond_2

    .line 10
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getLaunchActivityFlags()I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 11
    :cond_2
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getMainComponent()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_3

    const-string v3, "mainComponent"

    .line 12
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getMainComponent()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    new-instance v3, Lc2$b/a/a/a/a/a/i;

    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getMainComponent()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v3, p1}, Lc2$b/a/a/a/a/a/i;-><init>(Ljava/lang/String;)V

    invoke-static {v3}, Lc2$b/a/a/a/a/a/f;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_3
    move-object v1, v2

    goto :goto_1

    :catch_0
    move-exception p1

    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Failed to create LaunchActivityIntent for notification "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "NotificationPendingIntent"

    invoke-static {v3, v2, p1}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 15
    :cond_4
    :goto_1
    new-instance p1, Landroid/content/Intent;

    const-class v2, Lapp/notifee/core/NotificationReceiverActivity;

    invoke-direct {p1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 16
    invoke-static {v1, p2, p0, p3, p4}, Lc2$b/a/a/a/a/a/j;->b(Landroid/content/Intent;II[Ljava/lang/String;[Landroid/os/Bundle;)V

    .line 17
    invoke-static {p1, p2, p0, p3, p4}, Lc2$b/a/a/a/a/a/j;->b(Landroid/content/Intent;II[Ljava/lang/String;[Landroid/os/Bundle;)V

    .line 18
    sget-object p0, Lc2$b/a/a/a/a/a/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result p0

    const/4 p2, 0x0

    const/4 p3, 0x1

    if-eqz v1, :cond_5

    const/4 p4, 0x2

    new-array p4, p4, [Landroid/content/Intent;

    aput-object v1, p4, p2

    const/high16 p2, 0x24000000

    .line 19
    invoke-virtual {p1, p2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    aput-object p1, p4, p3

    goto :goto_2

    :cond_5
    new-array p4, p3, [Landroid/content/Intent;

    const/high16 p3, 0x18080000

    .line 20
    invoke-virtual {p1, p3}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    aput-object p1, p4, p2

    :goto_2
    const/high16 p1, 0xa000000

    .line 21
    invoke-static {v0, p0, p4, p1}, Landroid/app/PendingIntent;->getActivities(Landroid/content/Context;I[Landroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    return-object p0
.end method

.method public static varargs b(Landroid/content/Intent;II[Ljava/lang/String;[Landroid/os/Bundle;)V
    .locals 1

    if-nez p0, :cond_0

    return-void

    :cond_0
    const-string v0, "notifee_event_type"

    .line 1
    invoke-virtual {p0, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const-string p1, "notification_id"

    .line 2
    invoke-virtual {p0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/4 p1, 0x0

    .line 3
    :goto_0
    array-length p2, p3

    if-ge p1, p2, :cond_2

    .line 4
    aget-object p2, p3, p1

    .line 5
    array-length v0, p4

    add-int/lit8 v0, v0, -0x1

    if-gt p1, v0, :cond_1

    .line 6
    aget-object v0, p4, p1

    .line 7
    invoke-virtual {p0, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :goto_1
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method
