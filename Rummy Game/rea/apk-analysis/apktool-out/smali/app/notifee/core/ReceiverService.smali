.class public Lapp/notifee/core/ReceiverService;
.super Landroid/app/Service;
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

    sput-object v0, Lapp/notifee/core/ReceiverService;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    return-void
.end method

.method public static varargs a(Ljava/lang/String;[Ljava/lang/String;[Landroid/os/Bundle;)Landroid/app/PendingIntent;
    .locals 4

    .line 1
    sget-object v0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 2
    new-instance v1, Landroid/content/Intent;

    const-class v2, Lapp/notifee/core/ReceiverService;

    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 3
    invoke-virtual {v1, p0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/4 p0, 0x0

    .line 4
    :goto_0
    array-length v2, p1

    if-ge p0, v2, :cond_1

    .line 5
    aget-object v2, p1, p0

    .line 6
    array-length v3, p2

    add-int/lit8 v3, v3, -0x1

    if-gt p0, v3, :cond_0

    .line 7
    aget-object v3, p2, p0

    .line 8
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    goto :goto_1

    :cond_0
    const/4 v3, 0x0

    .line 9
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :goto_1
    add-int/lit8 p0, p0, 0x1

    goto :goto_0

    .line 10
    :cond_1
    sget-object p0, Lapp/notifee/core/ReceiverService;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result p0

    const/high16 p1, 0xa000000

    .line 11
    invoke-static {v0, p0, v1, p1}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final b(Lc2$b/a/a/a/a/a/g;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 3

    .line 1
    invoke-static {p2}, Lc2$b/a/a/a/a/a/h;->a(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p2

    const-string v0, "ReceiverService"

    if-nez p2, :cond_0

    const-string p1, "Failed to get launch activity"

    .line 2
    invoke-static {v0, p1}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    new-instance v1, Landroid/content/Intent;

    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/4 p2, -0x1

    if-eq p4, p2, :cond_1

    .line 4
    invoke-virtual {v1, p4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :cond_1
    if-eqz p3, :cond_2

    const-string p2, "mainComponent"

    .line 5
    invoke-virtual {v1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 6
    :cond_2
    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    .line 7
    iget-object p4, p1, Lc2$b/a/a/a/a/a/g;->a:Lapp/notifee/core/model/NotificationModel;

    .line 8
    invoke-virtual {p4}, Lapp/notifee/core/model/NotificationModel;->b()Ljava/lang/Integer;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    const/high16 v2, 0xa000000

    .line 9
    invoke-static {p2, p4, v1, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p2

    .line 10
    :try_start_0
    invoke-virtual {p2}, Landroid/app/PendingIntent;->send()V

    .line 11
    invoke-static {p1}, Lc2$b/a/a/a/a/a/f;->b(Ljava/lang/Object;)V

    if-eqz p3, :cond_3

    .line 12
    new-instance p2, Lc2$b/a/a/a/a/a/i;

    invoke-direct {p2, p3}, Lc2$b/a/a/a/a/a/i;-><init>(Ljava/lang/String;)V

    invoke-static {p2}, Lc2$b/a/a/a/a/a/f;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p2

    .line 13
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string p4, "Failed to send PendingIntent from launchPendingIntentActivity for notification "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    iget-object p1, p1, Lc2$b/a/a/a/a/a/g;->a:Lapp/notifee/core/model/NotificationModel;

    .line 15
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationModel;->c()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 16
    invoke-static {v0, p1, p2}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_3
    :goto_0
    return-void
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p2

    const/4 p3, 0x2

    if-nez p2, :cond_0

    return p3

    :cond_0
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, -0x7a2bfceb

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v1, v2, :cond_5

    const v2, -0x79412bdc

    if-eq v1, v2, :cond_3

    const v2, -0x74e48cbc

    if-eq v1, v2, :cond_1

    goto :goto_0

    :cond_1
    const-string v1, "app.notifee.core.ReceiverService.PRESS_INTENT"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_0

    :cond_2
    const/4 v0, 0x2

    goto :goto_0

    :cond_3
    const-string v1, "app.notifee.core.ReceiverService.DELETE_INTENT"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_4

    goto :goto_0

    :cond_4
    const/4 v0, 0x1

    goto :goto_0

    :cond_5
    const-string v1, "app.notifee.core.ReceiverService.ACTION_PRESS_INTENT"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_6

    goto :goto_0

    :cond_6
    const/4 v0, 0x0

    :goto_0
    const-string p2, "notification"

    const-string v1, "pressAction"

    if-eqz v0, :cond_e

    if-eq v0, v4, :cond_c

    if-eq v0, p3, :cond_7

    goto/16 :goto_1

    .line 3
    :cond_7
    invoke-virtual {p1, p2}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p2

    if-nez p2, :cond_8

    goto/16 :goto_1

    .line 4
    :cond_8
    new-instance v0, Lapp/notifee/core/model/NotificationModel;

    invoke-direct {v0, p2}, Lapp/notifee/core/model/NotificationModel;-><init>(Landroid/os/Bundle;)V

    .line 5
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    const/4 p2, 0x0

    .line 6
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    if-eqz p1, :cond_9

    .line 7
    invoke-static {p1}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->fromBundle(Landroid/os/Bundle;)Lapp/notifee/core/model/NotificationAndroidPressActionModel;

    move-result-object p2

    .line 8
    invoke-virtual {p2}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->toBundle()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v2, v1, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 9
    :cond_9
    new-instance p1, Lapp/notifee/core/event/NotificationEvent;

    invoke-direct {p1, v4, v0, v2}, Lapp/notifee/core/event/NotificationEvent;-><init>(ILapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)V

    invoke-static {p1}, Lc2$b/a/a/a/a/a/f;->a(Ljava/lang/Object;)V

    if-nez p2, :cond_a

    goto/16 :goto_1

    .line 10
    :cond_a
    invoke-virtual {p2}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getLaunchActivity()Ljava/lang/String;

    move-result-object p1

    .line 11
    invoke-virtual {p2}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getMainComponent()Ljava/lang/String;

    move-result-object v1

    if-nez p1, :cond_b

    if-eqz v1, :cond_13

    .line 12
    :cond_b
    new-instance v3, Lc2$b/a/a/a/a/a/g;

    invoke-direct {v3, v0, v2}, Lc2$b/a/a/a/a/a/g;-><init>(Lapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)V

    .line 13
    invoke-virtual {p2}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getLaunchActivityFlags()I

    move-result p2

    .line 14
    invoke-virtual {p0, v3, p1, v1, p2}, Lapp/notifee/core/ReceiverService;->b(Lc2$b/a/a/a/a/a/g;Ljava/lang/String;Ljava/lang/String;I)V

    goto/16 :goto_1

    .line 15
    :cond_c
    invoke-virtual {p1, p2}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_d

    goto/16 :goto_1

    .line 16
    :cond_d
    new-instance p2, Lapp/notifee/core/model/NotificationModel;

    invoke-direct {p2, p1}, Lapp/notifee/core/model/NotificationModel;-><init>(Landroid/os/Bundle;)V

    .line 17
    new-instance p1, Lapp/notifee/core/event/NotificationEvent;

    invoke-direct {p1, v3, p2}, Lapp/notifee/core/event/NotificationEvent;-><init>(ILapp/notifee/core/model/NotificationModel;)V

    invoke-static {p1}, Lc2$b/a/a/a/a/a/f;->a(Ljava/lang/Object;)V

    goto/16 :goto_1

    .line 18
    :cond_e
    invoke-virtual {p1, p2}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p2

    .line 19
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-eqz p2, :cond_13

    if-nez v0, :cond_f

    goto/16 :goto_1

    .line 20
    :cond_f
    new-instance v2, Lapp/notifee/core/model/NotificationModel;

    invoke-direct {v2, p2}, Lapp/notifee/core/model/NotificationModel;-><init>(Landroid/os/Bundle;)V

    .line 21
    invoke-virtual {v2}, Lapp/notifee/core/model/NotificationModel;->a()Lapp/notifee/core/model/NotificationAndroidModel;

    move-result-object p2

    .line 22
    invoke-static {v0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->fromBundle(Landroid/os/Bundle;)Lapp/notifee/core/model/NotificationAndroidPressActionModel;

    move-result-object v0

    .line 23
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 24
    invoke-virtual {v0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->toBundle()Landroid/os/Bundle;

    move-result-object v4

    invoke-virtual {v3, v1, v4}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 25
    invoke-static {p1}, Landroidx/core/app/n;->k(Landroid/content/Intent;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_10

    const-string v1, "app.notifee.core.ReceiverService.REMOTE_INPUT_RECEIVER_KEY"

    .line 26
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object p1

    if-eqz p1, :cond_10

    .line 27
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "input"

    invoke-virtual {v3, v1, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    :cond_10
    new-instance p1, Lapp/notifee/core/event/NotificationEvent;

    invoke-direct {p1, p3, v2, v3}, Lapp/notifee/core/event/NotificationEvent;-><init>(ILapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)V

    invoke-static {p1}, Lc2$b/a/a/a/a/a/f;->a(Ljava/lang/Object;)V

    .line 29
    invoke-virtual {v2}, Lapp/notifee/core/model/NotificationModel;->a()Lapp/notifee/core/model/NotificationAndroidModel;

    move-result-object p1

    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationAndroidModel;->getAutoCancel()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_11

    .line 30
    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Landroidx/core/app/l;->i(Landroid/content/Context;)Landroidx/core/app/l;

    move-result-object p1

    .line 31
    invoke-virtual {p2}, Lapp/notifee/core/model/NotificationAndroidModel;->getTag()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2}, Lapp/notifee/core/model/NotificationModel;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    .line 32
    invoke-virtual {p1, p2, v1}, Landroidx/core/app/l;->c(Ljava/lang/String;I)V

    .line 33
    :cond_11
    invoke-virtual {v0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getLaunchActivity()Ljava/lang/String;

    move-result-object p1

    .line 34
    invoke-virtual {v0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getMainComponent()Ljava/lang/String;

    move-result-object p2

    if-nez p1, :cond_12

    if-eqz p2, :cond_13

    .line 35
    :cond_12
    new-instance v1, Lc2$b/a/a/a/a/a/g;

    invoke-direct {v1, v2, v3}, Lc2$b/a/a/a/a/a/g;-><init>(Lapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)V

    .line 36
    invoke-virtual {v0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getLaunchActivityFlags()I

    move-result v0

    .line 37
    invoke-virtual {p0, v1, p1, p2, v0}, Lapp/notifee/core/ReceiverService;->b(Lc2$b/a/a/a/a/a/g;Ljava/lang/String;Ljava/lang/String;I)V

    .line 38
    sget-object p1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 39
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p1

    iget p1, p1, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    const/16 p2, 0x1f

    if-ge p1, p2, :cond_13

    .line 40
    sget-object p1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 41
    new-instance p2, Landroid/content/Intent;

    const-string v0, "android.intent.action.CLOSE_SYSTEM_DIALOGS"

    invoke-direct {p2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 42
    invoke-virtual {p1, p2}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    :cond_13
    :goto_1
    return p3
.end method
