.class public Lapp/notifee/core/d1;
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

    sput-object v0, Lapp/notifee/core/d1;->a:Ljava/util/concurrent/ExecutorService;

    return-void
.end method

.method public static a(Lapp/notifee/core/model/NotificationAndroidModel;Lapp/notifee/core/model/NotificationModel;)Landroidx/core/app/i$e;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    new-instance v1, Landroidx/core/app/i$e;

    .line 3
    sget-object v2, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 4
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getChannelId()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Landroidx/core/app/i$e;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 5
    iget-object v2, p1, Lapp/notifee/core/model/NotificationModel;->a:Landroid/os/Bundle;

    const-string v3, "data"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 6
    invoke-virtual {v2}, Landroid/os/Bundle;->clone()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Bundle;

    goto :goto_0

    .line 7
    :cond_0
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 8
    :goto_0
    invoke-virtual {v1, v2}, Landroidx/core/app/i$e;->w(Landroid/os/Bundle;)Landroidx/core/app/i$e;

    const-string v2, "notification"

    .line 9
    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    new-array v5, v4, [Landroid/os/Bundle;

    .line 10
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationModel;->toBundle()Landroid/os/Bundle;

    move-result-object v6

    const/4 v7, 0x0

    aput-object v6, v5, v7

    const-string v6, "app.notifee.core.ReceiverService.DELETE_INTENT"

    .line 11
    invoke-static {v6, v3, v5}, Lapp/notifee/core/ReceiverService;->a(Ljava/lang/String;[Ljava/lang/String;[Landroid/os/Bundle;)Landroid/app/PendingIntent;

    move-result-object v3

    .line 12
    invoke-virtual {v1, v3}, Landroidx/core/app/i$e;->v(Landroid/app/PendingIntent;)Landroidx/core/app/i$e;

    .line 13
    sget-object v3, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 14
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v3

    iget v3, v3, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    const-string v5, "pressAction"

    const/16 v6, 0x1f

    const/4 v8, 0x2

    if-lt v3, v6, :cond_1

    .line 15
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v3, v6, :cond_1

    .line 16
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationModel;->b()Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    .line 17
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getPressAction()Landroid/os/Bundle;

    move-result-object v6

    filled-new-array {v2, v5}, [Ljava/lang/String;

    move-result-object v2

    new-array v5, v8, [Landroid/os/Bundle;

    .line 18
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationModel;->toBundle()Landroid/os/Bundle;

    move-result-object v9

    aput-object v9, v5, v7

    .line 19
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getPressAction()Landroid/os/Bundle;

    move-result-object v9

    aput-object v9, v5, v4

    .line 20
    invoke-static {v3, v6, v4, v2, v5}, Lc2$b/a/a/a/a/a/j;->a(ILandroid/os/Bundle;I[Ljava/lang/String;[Landroid/os/Bundle;)Landroid/app/PendingIntent;

    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Landroidx/core/app/i$e;->p(Landroid/app/PendingIntent;)Landroidx/core/app/i$e;

    goto :goto_1

    .line 22
    :cond_1
    filled-new-array {v2, v5}, [Ljava/lang/String;

    move-result-object v2

    new-array v3, v8, [Landroid/os/Bundle;

    .line 23
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationModel;->toBundle()Landroid/os/Bundle;

    move-result-object v5

    aput-object v5, v3, v7

    .line 24
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getPressAction()Landroid/os/Bundle;

    move-result-object v5

    aput-object v5, v3, v4

    const-string v5, "app.notifee.core.ReceiverService.PRESS_INTENT"

    .line 25
    invoke-static {v5, v2, v3}, Lapp/notifee/core/ReceiverService;->a(Ljava/lang/String;[Ljava/lang/String;[Landroid/os/Bundle;)Landroid/app/PendingIntent;

    move-result-object v2

    .line 26
    invoke-virtual {v1, v2}, Landroidx/core/app/i$e;->p(Landroid/app/PendingIntent;)Landroidx/core/app/i$e;

    .line 27
    :goto_1
    iget-object v2, p1, Lapp/notifee/core/model/NotificationModel;->a:Landroid/os/Bundle;

    const-string v3, "title"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 28
    iget-object v2, p1, Lapp/notifee/core/model/NotificationModel;->a:Landroid/os/Bundle;

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 29
    invoke-static {v2, v7}, Landroidx/core/e/b;->a(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Landroidx/core/app/i$e;->r(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    .line 31
    :cond_2
    iget-object v2, p1, Lapp/notifee/core/model/NotificationModel;->a:Landroid/os/Bundle;

    const-string v3, "subtitle"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_3

    .line 32
    iget-object v2, p1, Lapp/notifee/core/model/NotificationModel;->a:Landroid/os/Bundle;

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 33
    invoke-static {v2, v7}, Landroidx/core/e/b;->a(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object v2

    .line 34
    invoke-virtual {v1, v2}, Landroidx/core/app/i$e;->S(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    .line 35
    :cond_3
    iget-object v2, p1, Lapp/notifee/core/model/NotificationModel;->a:Landroid/os/Bundle;

    const-string v3, "body"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_4

    .line 36
    iget-object p1, p1, Lapp/notifee/core/model/NotificationModel;->a:Landroid/os/Bundle;

    invoke-virtual {p1, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 37
    invoke-static {p1, v7}, Landroidx/core/e/b;->a(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object p1

    .line 38
    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->q(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    .line 39
    :cond_4
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getBadgeIconType()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_5

    .line 40
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getBadgeIconType()Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->j(I)Landroidx/core/app/i$e;

    .line 41
    :cond_5
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getCategory()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_6

    .line 42
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getCategory()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->k(Ljava/lang/String;)Landroidx/core/app/i$e;

    .line 43
    :cond_6
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getColor()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_7

    .line 44
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getColor()Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->n(I)Landroidx/core/app/i$e;

    .line 45
    :cond_7
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getColorized()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->o(Z)Landroidx/core/app/i$e;

    .line 46
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x18

    if-lt p1, v2, :cond_8

    .line 47
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getChronometerCountDown()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->m(Z)Landroidx/core/app/i$e;

    .line 48
    :cond_8
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getGroup()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_9

    .line 49
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getGroup()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->z(Ljava/lang/String;)Landroidx/core/app/i$e;

    .line 50
    :cond_9
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getGroupAlertBehaviour()I

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->A(I)Landroidx/core/app/i$e;

    .line 51
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getGroupSummary()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->B(Z)Landroidx/core/app/i$e;

    .line 52
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getInputHistory()[Ljava/lang/CharSequence;

    move-result-object p1

    if-eqz p1, :cond_a

    .line 53
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getInputHistory()[Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->K([Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    .line 54
    :cond_a
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getLights()Ljava/util/ArrayList;

    move-result-object p1

    if-eqz p1, :cond_b

    .line 55
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getLights()Ljava/util/ArrayList;

    move-result-object p1

    .line 56
    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {p1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v1, v2, v3, p1}, Landroidx/core/app/i$e;->D(III)Landroidx/core/app/i$e;

    .line 57
    :cond_b
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getLocalOnly()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->E(Z)Landroidx/core/app/i$e;

    .line 58
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getNumber()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_c

    .line 59
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getNumber()Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->F(I)Landroidx/core/app/i$e;

    .line 60
    :cond_c
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getSound()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_e

    .line 61
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getSound()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lc2$b/a/a/a/a/a/n;->e(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    if-eqz p1, :cond_d

    .line 62
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 63
    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->Q(Landroid/net/Uri;)Landroidx/core/app/i$e;

    goto :goto_2

    .line 64
    :cond_d
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unable to retrieve sound for notification, sound was specified as: "

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getSound()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "NotificationManager"

    .line 66
    invoke-static {v2, p1}, Lapp/notifee/core/Logger;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    :cond_e
    :goto_2
    invoke-virtual {p0, v0}, Lapp/notifee/core/model/NotificationAndroidModel;->getDefaults(Ljava/lang/Boolean;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->u(I)Landroidx/core/app/i$e;

    .line 68
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getOngoing()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->G(Z)Landroidx/core/app/i$e;

    .line 69
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getOnlyAlertOnce()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->H(Z)Landroidx/core/app/i$e;

    .line 70
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getPriority()I

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->I(I)Landroidx/core/app/i$e;

    .line 71
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getProgress()Lapp/notifee/core/model/NotificationAndroidModel$a;

    move-result-object p1

    if-eqz p1, :cond_f

    .line 72
    iget v0, p1, Lapp/notifee/core/model/NotificationAndroidModel$a;->a:I

    .line 73
    iget v2, p1, Lapp/notifee/core/model/NotificationAndroidModel$a;->b:I

    .line 74
    iget-boolean p1, p1, Lapp/notifee/core/model/NotificationAndroidModel$a;->c:Z

    .line 75
    invoke-virtual {v1, v0, v2, p1}, Landroidx/core/app/i$e;->J(IIZ)Landroidx/core/app/i$e;

    .line 76
    :cond_f
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getShortcutId()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_10

    .line 77
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getShortcutId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->L(Ljava/lang/String;)Landroidx/core/app/i$e;

    .line 78
    :cond_10
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getShowTimestamp()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->M(Z)Landroidx/core/app/i$e;

    .line 79
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getSmallIcon()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_12

    .line 80
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getSmallIconLevel()Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_11

    .line 81
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v1, p1, v0}, Landroidx/core/app/i$e;->O(II)Landroidx/core/app/i$e;

    goto :goto_3

    .line 82
    :cond_11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->N(I)Landroidx/core/app/i$e;

    .line 83
    :cond_12
    :goto_3
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getSortKey()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_13

    .line 84
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getSortKey()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->P(Ljava/lang/String;)Landroidx/core/app/i$e;

    .line 85
    :cond_13
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getTicker()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_14

    .line 86
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getTicker()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->T(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    .line 87
    :cond_14
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getTimeoutAfter()Ljava/lang/Long;

    move-result-object p1

    if-eqz p1, :cond_15

    .line 88
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getTimeoutAfter()Ljava/lang/Long;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Landroidx/core/app/i$e;->U(J)Landroidx/core/app/i$e;

    .line 89
    :cond_15
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getShowChronometer()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->V(Z)Landroidx/core/app/i$e;

    .line 90
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getVibrationPattern()[J

    move-result-object p1

    .line 91
    array-length v0, p1

    if-lez v0, :cond_16

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->W([J)Landroidx/core/app/i$e;

    .line 92
    :cond_16
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getVisibility()I

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/core/app/i$e;->X(I)Landroidx/core/app/i$e;

    .line 93
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getTimestamp()J

    move-result-wide v2

    const-wide/16 v4, -0x1

    cmp-long p1, v2, v4

    if-lez p1, :cond_17

    .line 94
    invoke-virtual {v1, v2, v3}, Landroidx/core/app/i$e;->Y(J)Landroidx/core/app/i$e;

    .line 95
    :cond_17
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getAutoCancel()Ljava/lang/Boolean;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    invoke-virtual {v1, p0}, Landroidx/core/app/i$e;->i(Z)Landroidx/core/app/i$e;

    return-object v1
.end method

.method public static b(Lapp/notifee/core/model/NotificationAndroidModel;Lapp/notifee/core/model/NotificationModel;Lcom/google/android/gms/tasks/Task;)Landroidx/core/app/i$e;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/core/app/i$e;

    .line 2
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->hasFullScreenAction()Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 3
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getFullScreenAction()Lapp/notifee/core/model/NotificationAndroidPressActionModel;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getLaunchActivity()Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-static {v0}, Lc2$b/a/a/a/a/a/h;->a(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x1

    if-nez v1, :cond_0

    new-array p0, v2, [Ljava/lang/Object;

    const/4 p1, 0x0

    aput-object v0, p0, p1

    const-string p1, "Launch Activity for full-screen action does not exist (\'%s\')."

    .line 6
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "NotificationManager"

    .line 7
    invoke-static {p1, p0}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-object p2

    .line 8
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 9
    sget-object v3, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 10
    invoke-direct {v0, v3, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 11
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getLaunchActivityFlags()I

    move-result v1

    const/4 v3, -0x1

    if-eq v1, v3, :cond_1

    .line 12
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getLaunchActivityFlags()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 13
    :cond_1
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getMainComponent()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 14
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getMainComponent()Ljava/lang/String;

    move-result-object v1

    const-string v3, "mainComponent"

    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 15
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationModel;->toBundle()Landroid/os/Bundle;

    move-result-object v1

    const-string v3, "notification"

    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 16
    new-instance v1, Lc2$b/a/a/a/a/a/i;

    .line 17
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getMainComponent()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0}, Lc2$b/a/a/a/a/a/i;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-static {v1}, Lc2$b/a/a/a/a/a/f;->b(Ljava/lang/Object;)V

    .line 19
    :cond_2
    sget-object p0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 20
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationModel;->b()Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/high16 v1, 0xa000000

    .line 21
    invoke-static {p0, p1, v0, v1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    .line 22
    invoke-virtual {p2, p0, v2}, Landroidx/core/app/i$e;->y(Landroid/app/PendingIntent;Z)Landroidx/core/app/i$e;

    :cond_3
    return-object p2
.end method

.method public static c(Lapp/notifee/core/model/NotificationAndroidModel;Lcom/google/android/gms/tasks/Task;)Landroidx/core/app/i$e;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const-string v0, "NotificationManager"

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/core/app/i$e;

    .line 2
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->hasLargeIcon()Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 3
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getLargeIcon()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    .line 4
    :try_start_0
    invoke-static {v1}, Lc2$b/a/a/a/a/a/n;->b(Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;

    move-result-object v3

    const-wide/16 v4, 0xa

    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {v3, v4, v5, v6}, Lcom/google/android/gms/tasks/h;->b(Lcom/google/android/gms/tasks/Task;JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object v2, v3

    goto :goto_0

    :catch_0
    move-exception v3

    .line 5
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "An error occurred whilst trying to retrieve a largeIcon image: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v3}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_0

    :catch_1
    move-exception v3

    .line 6
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Timeout occurred whilst trying to retrieve a largeIcon image: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v3}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :goto_0
    if-eqz v2, :cond_2

    .line 7
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getCircularLargeIcon()Ljava/lang/Boolean;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_1

    .line 8
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result p0

    .line 9
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v0

    const/4 v1, 0x0

    if-le p0, v0, :cond_0

    .line 10
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v0, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    sub-int/2addr p0, v0

    .line 11
    div-int/lit8 p0, p0, 0x2

    add-int v4, p0, v0

    .line 12
    new-instance v5, Landroid/graphics/Rect;

    invoke-direct {v5, p0, v1, v4, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 13
    new-instance p0, Landroid/graphics/Rect;

    invoke-direct {p0, v1, v1, v0, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 14
    div-int/lit8 v0, v0, 0x2

    int-to-float v0, v0

    goto :goto_1

    .line 15
    :cond_0
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p0, p0, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    sub-int/2addr v0, p0

    .line 16
    div-int/lit8 v0, v0, 0x2

    add-int v4, v0, p0

    .line 17
    new-instance v5, Landroid/graphics/Rect;

    invoke-direct {v5, v1, v0, p0, v4}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 18
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0, v1, v1, p0, p0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 19
    div-int/lit8 p0, p0, 0x2

    int-to-float p0, p0

    move-object v8, v0

    move v0, p0

    move-object p0, v8

    .line 20
    :goto_1
    new-instance v4, Landroid/graphics/Canvas;

    invoke-direct {v4, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 21
    new-instance v6, Landroid/graphics/Paint;

    invoke-direct {v6}, Landroid/graphics/Paint;-><init>()V

    const/4 v7, 0x1

    .line 22
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 23
    invoke-virtual {v4, v1, v1, v1, v1}, Landroid/graphics/Canvas;->drawARGB(IIII)V

    const/high16 v1, -0x10000

    .line 24
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 25
    invoke-virtual {v4, v0, v0, v0, v6}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 26
    new-instance v0, Landroid/graphics/PorterDuffXfermode;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v0, v1}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 27
    invoke-virtual {v4, v2, v5, p0, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    move-object v2, v3

    .line 28
    :cond_1
    invoke-virtual {p1, v2}, Landroidx/core/app/i$e;->C(Landroid/graphics/Bitmap;)Landroidx/core/app/i$e;

    :cond_2
    return-object p1
.end method

.method public static d()Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/util/List<",
            "Landroid/os/Bundle;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lapp/notifee/core/i0;->a:Lapp/notifee/core/i0;

    invoke-static {v0}, Lcom/google/android/gms/tasks/h;->c(Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    return-object v0
.end method

.method public static e(I)Lcom/google/android/gms/tasks/Task;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lapp/notifee/core/o;

    invoke-direct {v0, p0}, Lapp/notifee/core/o;-><init>(I)V

    invoke-static {v0}, Lcom/google/android/gms/tasks/h;->c(Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    sget-object v1, Lapp/notifee/core/d1;->a:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Lapp/notifee/core/o0;

    invoke-direct {v2, p0}, Lapp/notifee/core/o0;-><init>(I)V

    .line 2
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/tasks/Task;->k(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/a;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    return-object p0
.end method

.method public static f(ILjava/util/List;Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lapp/notifee/core/g0;

    invoke-direct {v0, p1, p0, p2}, Lapp/notifee/core/g0;-><init>(Ljava/util/List;ILjava/lang/String;)V

    invoke-static {v0}, Lcom/google/android/gms/tasks/h;->c(Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object p2

    new-instance v0, Lapp/notifee/core/f0;

    invoke-direct {v0, p0, p1}, Lapp/notifee/core/f0;-><init>(ILjava/util/List;)V

    .line 2
    invoke-virtual {p2, v0}, Lcom/google/android/gms/tasks/Task;->j(Lcom/google/android/gms/tasks/a;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    return-object p0
.end method

.method public static g(Landroidx/work/d;Landroidx/concurrent/futures/b$a;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc2$b/a/a/a/a/a/r;

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    .line 2
    iget-object v1, p2, Lc2$b/a/a/a/a/a/r;->b:[B

    if-nez v1, :cond_1

    :cond_0
    const-string v1, "notification"

    .line 3
    invoke-virtual {p0, v1}, Landroidx/work/d;->j(Ljava/lang/String;)[B

    move-result-object v1

    const-string p0, "NotificationManager"

    if-eqz v1, :cond_3

    const-string p1, "The trigger notification was created using an older version, please consider recreating the notification."

    .line 4
    invoke-static {p0, p1}, Lapp/notifee/core/Logger;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    :cond_1
    invoke-static {v1}, Lc2$b/a/a/a/a/a/l;->a([B)Landroid/os/Bundle;

    move-result-object p0

    .line 6
    new-instance p1, Lapp/notifee/core/model/NotificationModel;

    invoke-direct {p1, p0}, Lapp/notifee/core/model/NotificationModel;-><init>(Landroid/os/Bundle;)V

    .line 7
    iget-object p0, p2, Lc2$b/a/a/a/a/a/r;->c:[B

    if-eqz p0, :cond_2

    .line 8
    invoke-static {p0}, Lc2$b/a/a/a/a/a/l;->a([B)Landroid/os/Bundle;

    move-result-object v0

    .line 9
    :cond_2
    invoke-static {p1, v0}, Lapp/notifee/core/d1;->u(Lapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    return-object p0

    :cond_3
    const-string p2, "Attempted to handle doScheduledWork but no notification data was found."

    .line 10
    invoke-static {p0, p2}, Lapp/notifee/core/Logger;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    move-result-object p0

    invoke-virtual {p1, p0}, Landroidx/concurrent/futures/b$a;->b(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public static h(Lapp/notifee/core/model/NotificationModel;)Lcom/google/android/gms/tasks/Task;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lapp/notifee/core/model/NotificationModel;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Landroidx/core/app/i$e;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationModel;->a()Lapp/notifee/core/model/NotificationAndroidModel;

    move-result-object v0

    .line 2
    new-instance v1, Lapp/notifee/core/g;

    invoke-direct {v1, v0, p0}, Lapp/notifee/core/g;-><init>(Lapp/notifee/core/model/NotificationAndroidModel;Lapp/notifee/core/model/NotificationModel;)V

    .line 3
    new-instance v2, Lapp/notifee/core/t0;

    invoke-direct {v2, v0}, Lapp/notifee/core/t0;-><init>(Lapp/notifee/core/model/NotificationAndroidModel;)V

    .line 4
    new-instance v3, Lapp/notifee/core/k;

    invoke-direct {v3, v0, p0}, Lapp/notifee/core/k;-><init>(Lapp/notifee/core/model/NotificationAndroidModel;Lapp/notifee/core/model/NotificationModel;)V

    .line 5
    new-instance v4, Lapp/notifee/core/n;

    invoke-direct {v4, v0, p0}, Lapp/notifee/core/n;-><init>(Lapp/notifee/core/model/NotificationAndroidModel;Lapp/notifee/core/model/NotificationModel;)V

    .line 6
    new-instance p0, Lapp/notifee/core/s0;

    invoke-direct {p0, v0}, Lapp/notifee/core/s0;-><init>(Lapp/notifee/core/model/NotificationAndroidModel;)V

    .line 7
    sget-object v0, Lapp/notifee/core/d1;->a:Ljava/util/concurrent/ExecutorService;

    invoke-static {v0, v1}, Lcom/google/android/gms/tasks/h;->d(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object v1

    .line 8
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/tasks/Task;->k(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/a;)Lcom/google/android/gms/tasks/Task;

    move-result-object v1

    .line 9
    invoke-virtual {v1, v0, v4}, Lcom/google/android/gms/tasks/Task;->k(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/a;)Lcom/google/android/gms/tasks/Task;

    move-result-object v1

    .line 10
    invoke-virtual {v1, v0, p0}, Lcom/google/android/gms/tasks/Task;->k(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/a;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    .line 11
    invoke-virtual {p0, v0, v3}, Lcom/google/android/gms/tasks/Task;->k(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/a;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    return-object p0
.end method

.method public static i(Lapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lapp/notifee/core/model/NotificationModel;",
            "Landroid/os/Bundle;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lapp/notifee/core/d1;->a:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lapp/notifee/core/n0;

    invoke-direct {v1, p1, p0}, Lapp/notifee/core/n0;-><init>(Landroid/os/Bundle;Lapp/notifee/core/model/NotificationModel;)V

    invoke-static {v0, v1}, Lcom/google/android/gms/tasks/h;->d(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    return-object p0
.end method

.method public static j(Ljava/util/List;ILjava/lang/String;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    sget-object v0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 2
    invoke-static {v0}, Landroidx/work/t;->j(Landroid/content/Context;)Landroidx/work/t;

    move-result-object v0

    .line 3
    sget-object v1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 4
    invoke-static {v1}, Landroidx/core/app/l;->i(Landroid/content/Context;)Landroidx/core/app/l;

    move-result-object v1

    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 6
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Removing notification with id "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v6, "NotificationManager"

    invoke-static {v6, v4}, Lapp/notifee/core/Logger;->i(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v4, 0x2

    if-eq p1, v4, :cond_2

    if-eqz p2, :cond_1

    const-string v4, "0"

    .line 7
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    .line 8
    :try_start_0
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    .line 9
    :catch_0
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "cancelAllNotificationsWithIds -> Failed to parse id as integer  "

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v6, v4}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    if-eqz v3, :cond_1

    .line 10
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v1, p2, v3}, Landroidx/core/app/l;->c(Ljava/lang/String;I)V

    .line 11
    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    invoke-virtual {v1, p2, v3}, Landroidx/core/app/l;->c(Ljava/lang/String;I)V

    :cond_2
    const/4 v3, 0x1

    if-eq p1, v3, :cond_0

    .line 12
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v6, v3}, Lapp/notifee/core/Logger;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "trigger:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroidx/work/t;->d(Ljava/lang/String;)Landroidx/work/o;

    .line 14
    invoke-virtual {v0}, Landroidx/work/t;->l()Landroidx/work/o;

    .line 15
    invoke-static {v2}, Lapp/notifee/core/c1;->a(Ljava/lang/String;)Landroid/app/PendingIntent;

    move-result-object v2

    .line 16
    sget-object v3, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    const-string v4, "alarm"

    .line 17
    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/AlarmManager;

    if-eqz v2, :cond_0

    .line 18
    invoke-virtual {v3, v2}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    goto/16 :goto_0

    :cond_3
    return-object v3
.end method

.method public static k(ILcom/google/android/gms/tasks/Task;)Ljava/lang/Void;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const/4 p1, 0x2

    if-eq p0, p1, :cond_0

    if-nez p0, :cond_1

    .line 1
    :cond_0
    invoke-static {}, Lapp/notifee/core/c1;->b()Lcom/google/android/gms/tasks/a;

    .line 2
    sget-object p0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 3
    invoke-static {p0}, Lapp/notifee/core/database/i;->a(Landroid/content/Context;)Lapp/notifee/core/database/i;

    move-result-object p0

    invoke-virtual {p0}, Lapp/notifee/core/database/i;->c()V

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static l(ILjava/util/List;Lcom/google/android/gms/tasks/Task;)Ljava/lang/Void;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const/4 p2, 0x1

    if-eq p0, p2, :cond_0

    .line 1
    sget-object p0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 2
    invoke-static {p0}, Lapp/notifee/core/database/i;->a(Landroid/content/Context;)Lapp/notifee/core/database/i;

    move-result-object p0

    invoke-virtual {p0, p1}, Lapp/notifee/core/database/i;->e(Ljava/util/List;)V

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static m(Landroid/os/Bundle;Lapp/notifee/core/model/NotificationModel;)Ljava/lang/Void;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    const-class v2, Lapp/notifee/core/Worker;

    const-string v3, "type"

    invoke-virtual {v0, v3}, Landroid/os/Bundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v3

    double-to-int v3, v3

    const-string v5, "Periodic"

    const-string v6, "id"

    const-string v7, "workType"

    const-string v8, "trigger:"

    const-string v9, "workRequestType"

    const-string v10, "app.notifee.core.NotificationManager.TRIGGER"

    if-eqz v3, :cond_3

    const/4 v11, 0x1

    if-eq v3, v11, :cond_0

    goto/16 :goto_2

    .line 2
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p1 .. p1}, Lapp/notifee/core/model/NotificationModel;->c()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 3
    sget-object v8, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 4
    invoke-static {v8}, Landroidx/work/t;->j(Landroid/content/Context;)Landroidx/work/t;

    move-result-object v8

    .line 5
    new-instance v11, Landroidx/work/d$a;

    invoke-direct {v11}, Landroidx/work/d$a;-><init>()V

    .line 6
    invoke-virtual {v11, v7, v10}, Landroidx/work/d$a;->g(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/d$a;

    .line 7
    invoke-virtual {v11, v9, v5}, Landroidx/work/d$a;->g(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/d$a;

    .line 8
    invoke-virtual/range {p1 .. p1}, Lapp/notifee/core/model/NotificationModel;->c()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v11, v6, v5}, Landroidx/work/d$a;->g(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/d$a;

    .line 9
    sget-object v5, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 10
    invoke-static {v5}, Lapp/notifee/core/database/i;->a(Landroid/content/Context;)Lapp/notifee/core/database/i;

    .line 11
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    new-instance v6, Lc2$b/a/a/a/a/a/r;

    .line 13
    invoke-virtual/range {p1 .. p1}, Lapp/notifee/core/model/NotificationModel;->c()Ljava/lang/String;

    move-result-object v7

    .line 14
    invoke-virtual/range {p1 .. p1}, Lapp/notifee/core/model/NotificationModel;->toBundle()Landroid/os/Bundle;

    move-result-object v9

    invoke-static {v9}, Lc2$b/a/a/a/a/a/l;->b(Landroid/os/Bundle;)[B

    move-result-object v9

    .line 15
    invoke-static/range {p0 .. p0}, Lc2$b/a/a/a/a/a/l;->b(Landroid/os/Bundle;)[B

    move-result-object v12

    invoke-direct {v6, v7, v9, v12, v5}, Lc2$b/a/a/a/a/a/r;-><init>(Ljava/lang/String;[B[BLjava/lang/Boolean;)V

    .line 16
    sget-object v5, Lapp/notifee/core/database/i;->b:Lapp/notifee/core/database/i;

    invoke-virtual {v5, v6}, Lapp/notifee/core/database/i;->f(Lc2$b/a/a/a/a/a/r;)V

    const-string v5, "interval"

    .line 17
    invoke-virtual {v0, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_1

    .line 18
    invoke-virtual {v0, v5}, Landroid/os/Bundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    .line 19
    invoke-virtual {v4}, Ljava/lang/Double;->intValue()I

    move-result v4

    goto :goto_0

    :cond_1
    const/4 v4, -0x1

    :goto_0
    int-to-long v4, v4

    .line 20
    new-instance v6, Landroidx/work/p$a;

    .line 21
    sget-object v7, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-string v9, "timeUnit"

    .line 22
    invoke-virtual {v0, v9}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_2

    .line 23
    invoke-virtual {v0, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 24
    :try_start_0
    invoke-static {v9}, Ljava/util/concurrent/TimeUnit;->valueOf(Ljava/lang/String;)Ljava/util/concurrent/TimeUnit;

    move-result-object v7
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    move-object v12, v0

    .line 25
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "An error occurred whilst trying to convert interval time unit: "

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v9, "IntervalTriggerModel"

    invoke-static {v9, v0, v12}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 26
    :cond_2
    :goto_1
    invoke-direct {v6, v2, v4, v5, v7}, Landroidx/work/p$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 27
    invoke-virtual {v6, v10}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    .line 28
    invoke-virtual {v6, v3}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    .line 29
    invoke-virtual {v11}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v0

    invoke-virtual {v6, v0}, Landroidx/work/u$a;->g(Landroidx/work/d;)Landroidx/work/u$a;

    .line 30
    sget-object v0, Landroidx/work/ExistingPeriodicWorkPolicy;->REPLACE:Landroidx/work/ExistingPeriodicWorkPolicy;

    .line 31
    invoke-virtual {v6}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v2

    check-cast v2, Landroidx/work/p;

    .line 32
    invoke-virtual {v8, v3, v0, v2}, Landroidx/work/t;->g(Ljava/lang/String;Landroidx/work/ExistingPeriodicWorkPolicy;Landroidx/work/p;)Landroidx/work/o;

    goto/16 :goto_2

    .line 33
    :cond_3
    new-instance v3, Lc2$b/a/a/a/a/a/o;

    invoke-direct {v3, v0}, Lc2$b/a/a/a/a/a/o;-><init>(Landroid/os/Bundle;)V

    .line 34
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p1 .. p1}, Lapp/notifee/core/model/NotificationModel;->c()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 35
    iget-object v11, v3, Lc2$b/a/a/a/a/a/o;->a:Landroid/os/Bundle;

    const-string v12, "timestamp"

    invoke-virtual {v11, v12}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v11

    const-wide/16 v13, 0x0

    if-eqz v11, :cond_4

    .line 36
    iget-object v11, v3, Lc2$b/a/a/a/a/a/o;->a:Landroid/os/Bundle;

    invoke-virtual {v11, v12}, Landroid/os/Bundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v11

    double-to-long v11, v11

    cmp-long v15, v11, v13

    if-lez v15, :cond_4

    .line 37
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    sub-long/2addr v11, v13

    const-wide/16 v13, 0x3e8

    div-long/2addr v11, v13

    long-to-float v11, v11

    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    move-result v11

    int-to-long v13, v11

    .line 38
    :cond_4
    iget v11, v3, Lc2$b/a/a/a/a/a/o;->b:I

    .line 39
    new-instance v12, Landroidx/work/d$a;

    invoke-direct {v12}, Landroidx/work/d$a;-><init>()V

    .line 40
    invoke-virtual {v12, v7, v10}, Landroidx/work/d$a;->g(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/d$a;

    .line 41
    invoke-virtual/range {p1 .. p1}, Lapp/notifee/core/model/NotificationModel;->c()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v12, v6, v7}, Landroidx/work/d$a;->g(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/d$a;

    .line 42
    iget-object v6, v3, Lc2$b/a/a/a/a/a/o;->d:Ljava/lang/Boolean;

    .line 43
    sget-object v7, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 44
    invoke-static {v7}, Lapp/notifee/core/database/i;->a(Landroid/content/Context;)Lapp/notifee/core/database/i;

    .line 45
    new-instance v7, Lc2$b/a/a/a/a/a/r;

    .line 46
    invoke-virtual/range {p1 .. p1}, Lapp/notifee/core/model/NotificationModel;->c()Ljava/lang/String;

    move-result-object v15

    .line 47
    invoke-virtual/range {p1 .. p1}, Lapp/notifee/core/model/NotificationModel;->toBundle()Landroid/os/Bundle;

    move-result-object v16

    invoke-static/range {v16 .. v16}, Lc2$b/a/a/a/a/a/l;->b(Landroid/os/Bundle;)[B

    move-result-object v4

    .line 48
    invoke-static/range {p0 .. p0}, Lc2$b/a/a/a/a/a/l;->b(Landroid/os/Bundle;)[B

    move-result-object v0

    invoke-direct {v7, v15, v4, v0, v6}, Lc2$b/a/a/a/a/a/r;-><init>(Ljava/lang/String;[B[BLjava/lang/Boolean;)V

    .line 49
    sget-object v0, Lapp/notifee/core/database/i;->b:Lapp/notifee/core/database/i;

    invoke-virtual {v0, v7}, Lapp/notifee/core/database/i;->f(Lc2$b/a/a/a/a/a/r;)V

    .line 50
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 51
    invoke-static {v1, v3}, Lapp/notifee/core/c1;->g(Lapp/notifee/core/model/NotificationModel;Lc2$b/a/a/a/a/a/o;)V

    goto :goto_2

    .line 52
    :cond_5
    sget-object v0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 53
    invoke-static {v0}, Landroidx/work/t;->j(Landroid/content/Context;)Landroidx/work/t;

    move-result-object v0

    const/4 v4, -0x1

    if-ne v11, v4, :cond_6

    .line 54
    new-instance v3, Landroidx/work/n$a;

    invoke-direct {v3, v2}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 55
    invoke-virtual {v3, v10}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    .line 56
    invoke-virtual {v3, v8}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    const-string v2, "OneTime"

    .line 57
    invoke-virtual {v12, v9, v2}, Landroidx/work/d$a;->g(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/d$a;

    .line 58
    invoke-virtual {v12}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v2

    invoke-virtual {v3, v2}, Landroidx/work/u$a;->g(Landroidx/work/d;)Landroidx/work/u$a;

    .line 59
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v3, v13, v14, v2}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    .line 60
    sget-object v2, Landroidx/work/ExistingWorkPolicy;->REPLACE:Landroidx/work/ExistingWorkPolicy;

    .line 61
    invoke-virtual {v3}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v3

    check-cast v3, Landroidx/work/n;

    .line 62
    invoke-virtual {v0, v8, v2, v3}, Landroidx/work/t;->h(Ljava/lang/String;Landroidx/work/ExistingWorkPolicy;Landroidx/work/n;)Landroidx/work/o;

    goto :goto_2

    .line 63
    :cond_6
    new-instance v4, Landroidx/work/p$a;

    .line 64
    iget v6, v3, Lc2$b/a/a/a/a/a/o;->b:I

    int-to-long v6, v6

    .line 65
    iget-object v3, v3, Lc2$b/a/a/a/a/a/o;->c:Ljava/util/concurrent/TimeUnit;

    .line 66
    invoke-direct {v4, v2, v6, v7, v3}, Landroidx/work/p$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 67
    invoke-virtual {v4, v10}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    .line 68
    invoke-virtual {v4, v8}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    .line 69
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v4, v13, v14, v2}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    .line 70
    invoke-virtual {v12, v9, v5}, Landroidx/work/d$a;->g(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/d$a;

    .line 71
    invoke-virtual {v12}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v2

    invoke-virtual {v4, v2}, Landroidx/work/u$a;->g(Landroidx/work/d;)Landroidx/work/u$a;

    .line 72
    sget-object v2, Landroidx/work/ExistingPeriodicWorkPolicy;->REPLACE:Landroidx/work/ExistingPeriodicWorkPolicy;

    .line 73
    invoke-virtual {v4}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v3

    check-cast v3, Landroidx/work/p;

    .line 74
    invoke-virtual {v0, v8, v2, v3}, Landroidx/work/t;->g(Ljava/lang/String;Landroidx/work/ExistingPeriodicWorkPolicy;Landroidx/work/p;)Landroidx/work/o;

    .line 75
    :goto_2
    new-instance v0, Lapp/notifee/core/event/NotificationEvent;

    const/4 v2, 0x7

    invoke-direct {v0, v2, v1}, Lapp/notifee/core/event/NotificationEvent;-><init>(ILapp/notifee/core/model/NotificationModel;)V

    invoke-static {v0}, Lc2$b/a/a/a/a/a/f;->a(Ljava/lang/Object;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public static n(Lapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;Lcom/google/android/gms/tasks/Task;)Ljava/lang/Void;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/core/app/i$e;

    .line 2
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 3
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationModel;->toBundle()Landroid/os/Bundle;

    move-result-object v1

    const-string v2, "notifee.notification"

    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    if-eqz p1, :cond_0

    const-string v1, "notifee.trigger"

    .line 4
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 5
    :cond_0
    invoke-virtual {p2, v0}, Landroidx/core/app/i$e;->c(Landroid/os/Bundle;)Landroidx/core/app/i$e;

    .line 6
    invoke-virtual {p2}, Landroidx/core/app/i$e;->d()Landroid/app/Notification;

    move-result-object p1

    .line 7
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationModel;->b()Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    .line 8
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationModel;->a()Lapp/notifee/core/model/NotificationAndroidModel;

    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lapp/notifee/core/model/NotificationAndroidModel;->getAsForegroundService()Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 10
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationModel;->toBundle()Landroid/os/Bundle;

    move-result-object v0

    sget-object v1, Lapp/notifee/core/ForegroundService;->a:Ljava/lang/String;

    .line 11
    new-instance v1, Landroid/content/Intent;

    .line 12
    sget-object v2, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 13
    const-class v3, Lapp/notifee/core/ForegroundService;

    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "app.notifee.core.ForegroundService.START"

    .line 14
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string v2, "hashCode"

    .line 15
    invoke-virtual {v1, v2, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const-string p2, "notification"

    .line 16
    invoke-virtual {v1, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    const-string p1, "notificationBundle"

    .line 17
    invoke-virtual {v1, p1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 18
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x1a

    if-lt p1, p2, :cond_1

    .line 19
    sget-object p1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 20
    invoke-virtual {p1, v1}, Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_0

    .line 21
    :cond_1
    sget-object p1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 22
    invoke-virtual {p1, v1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_0

    .line 23
    :cond_2
    sget-object v1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 24
    invoke-static {v1}, Landroidx/core/app/l;->i(Landroid/content/Context;)Landroidx/core/app/l;

    move-result-object v1

    .line 25
    invoke-virtual {v0}, Lapp/notifee/core/model/NotificationAndroidModel;->getTag()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0, p2, p1}, Landroidx/core/app/l;->p(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 26
    :goto_0
    new-instance p1, Lapp/notifee/core/event/NotificationEvent;

    const/4 p2, 0x3

    invoke-direct {p1, p2, p0}, Lapp/notifee/core/event/NotificationEvent;-><init>(ILapp/notifee/core/model/NotificationModel;)V

    invoke-static {p1}, Lc2$b/a/a/a/a/a/f;->a(Ljava/lang/Object;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static o(Landroidx/concurrent/futures/b$a;Landroidx/work/d;Ljava/lang/String;Lcom/google/android/gms/tasks/Task;)V
    .locals 1

    .line 1
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/concurrent/futures/b$a;->b(Ljava/lang/Object;)Z

    .line 2
    invoke-virtual {p3}, Lcom/google/android/gms/tasks/Task;->r()Z

    move-result p0

    if-nez p0, :cond_0

    .line 3
    invoke-virtual {p3}, Lcom/google/android/gms/tasks/Task;->m()Ljava/lang/Exception;

    move-result-object p0

    const-string p1, "NotificationManager"

    const-string p2, "Failed to display notification"

    invoke-static {p1, p2, p0}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_0

    :cond_0
    const-string p0, "workRequestType"

    .line 4
    invoke-virtual {p1, p0}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_1

    const-string p1, "OneTime"

    .line 5
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    .line 6
    sget-object p0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 7
    invoke-static {p0}, Lapp/notifee/core/database/i;->a(Landroid/content/Context;)Lapp/notifee/core/database/i;

    move-result-object p0

    invoke-virtual {p0, p2}, Lapp/notifee/core/database/i;->d(Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static p(Landroidx/work/d;Landroidx/concurrent/futures/b$a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/d;",
            "Landroidx/concurrent/futures/b$a<",
            "Landroidx/work/ListenableWorker$a;",
            ">;)V"
        }
    .end annotation

    const-string v0, "id"

    .line 1
    invoke-virtual {p0, v0}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    new-instance v1, Lapp/notifee/core/database/i;

    .line 3
    sget-object v2, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 4
    invoke-direct {v1, v2}, Lapp/notifee/core/database/i;-><init>(Landroid/content/Context;)V

    .line 5
    new-instance v2, Lapp/notifee/core/y;

    invoke-direct {v2, p0, p1}, Lapp/notifee/core/y;-><init>(Landroidx/work/d;Landroidx/concurrent/futures/b$a;)V

    .line 6
    invoke-virtual {v1, v0}, Lapp/notifee/core/database/i;->h(Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;

    move-result-object v1

    sget-object v3, Lapp/notifee/core/d1;->a:Ljava/util/concurrent/ExecutorService;

    .line 7
    invoke-virtual {v1, v3, v2}, Lcom/google/android/gms/tasks/Task;->l(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/a;)Lcom/google/android/gms/tasks/Task;

    move-result-object v1

    new-instance v2, Lapp/notifee/core/y0;

    invoke-direct {v2, p1, p0, v0}, Lapp/notifee/core/y0;-><init>(Landroidx/concurrent/futures/b$a;Landroidx/work/d;Ljava/lang/String;)V

    .line 8
    invoke-virtual {v1, v2}, Lcom/google/android/gms/tasks/Task;->b(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    return-void
.end method

.method public static q(Lapp/notifee/core/interfaces/MethodCallResult;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lapp/notifee/core/interfaces/MethodCallResult<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lapp/notifee/core/database/i;

    .line 2
    sget-object v1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 3
    invoke-direct {v0, v1}, Lapp/notifee/core/database/i;-><init>(Landroid/content/Context;)V

    .line 4
    invoke-virtual {v0}, Lapp/notifee/core/database/i;->g()Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    new-instance v1, Lapp/notifee/core/l;

    invoke-direct {v1, p0}, Lapp/notifee/core/l;-><init>(Lapp/notifee/core/interfaces/MethodCallResult;)V

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/android/gms/tasks/Task;->b(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    return-void
.end method

.method public static r(Lapp/notifee/core/interfaces/MethodCallResult;Lcom/google/android/gms/tasks/Task;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->r()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    .line 3
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    .line 4
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc2$b/a/a/a/a/a/r;

    .line 5
    iget-object v1, v1, Lc2$b/a/a/a/a/a/r;->a:Ljava/lang/String;

    .line 6
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 7
    :cond_0
    invoke-interface {p0, v2, v0}, Lapp/notifee/core/interfaces/MethodCallResult;->onComplete(Ljava/lang/Exception;Ljava/lang/Object;)V

    goto :goto_1

    .line 8
    :cond_1
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->m()Ljava/lang/Exception;

    move-result-object p1

    invoke-interface {p0, p1, v2}, Lapp/notifee/core/interfaces/MethodCallResult;->onComplete(Ljava/lang/Exception;Ljava/lang/Object;)V

    :goto_1
    return-void
.end method

.method public static s(Lapp/notifee/core/model/NotificationAndroidModel;Lapp/notifee/core/model/NotificationModel;Lcom/google/android/gms/tasks/Task;)Landroidx/core/app/i$e;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const-string v0, "NotificationManager"

    .line 1
    invoke-virtual {p2}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/core/app/i$e;

    .line 2
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getActions()Ljava/util/ArrayList;

    move-result-object p0

    if-nez p0, :cond_0

    return-object p2

    .line 3
    :cond_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lapp/notifee/core/model/NotificationAndroidActionModel;

    .line 4
    sget-object v2, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 5
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v2

    iget v2, v2, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    const/4 v3, 0x1

    const-string v4, "pressAction"

    const-string v5, "notification"

    const/16 v6, 0x1f

    const/4 v7, 0x0

    const/4 v8, 0x2

    if-lt v2, v6, :cond_1

    .line 6
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v2, v6, :cond_1

    .line 7
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationModel;->b()Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 8
    invoke-virtual {v1}, Lapp/notifee/core/model/NotificationAndroidActionModel;->getPressAction()Lapp/notifee/core/model/NotificationAndroidPressActionModel;

    move-result-object v6

    invoke-virtual {v6}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->toBundle()Landroid/os/Bundle;

    move-result-object v6

    filled-new-array {v5, v4}, [Ljava/lang/String;

    move-result-object v4

    new-array v5, v8, [Landroid/os/Bundle;

    .line 9
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationModel;->toBundle()Landroid/os/Bundle;

    move-result-object v9

    aput-object v9, v5, v7

    .line 10
    invoke-virtual {v1}, Lapp/notifee/core/model/NotificationAndroidActionModel;->getPressAction()Lapp/notifee/core/model/NotificationAndroidPressActionModel;

    move-result-object v9

    invoke-virtual {v9}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->toBundle()Landroid/os/Bundle;

    move-result-object v9

    aput-object v9, v5, v3

    .line 11
    invoke-static {v2, v6, v8, v4, v5}, Lc2$b/a/a/a/a/a/j;->a(ILandroid/os/Bundle;I[Ljava/lang/String;[Landroid/os/Bundle;)Landroid/app/PendingIntent;

    move-result-object v2

    goto :goto_1

    .line 12
    :cond_1
    filled-new-array {v5, v4}, [Ljava/lang/String;

    move-result-object v2

    new-array v4, v8, [Landroid/os/Bundle;

    .line 13
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationModel;->toBundle()Landroid/os/Bundle;

    move-result-object v5

    aput-object v5, v4, v7

    .line 14
    invoke-virtual {v1}, Lapp/notifee/core/model/NotificationAndroidActionModel;->getPressAction()Lapp/notifee/core/model/NotificationAndroidPressActionModel;

    move-result-object v5

    invoke-virtual {v5}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->toBundle()Landroid/os/Bundle;

    move-result-object v5

    aput-object v5, v4, v3

    const-string v3, "app.notifee.core.ReceiverService.ACTION_PRESS_INTENT"

    .line 15
    invoke-static {v3, v2, v4}, Lapp/notifee/core/ReceiverService;->a(Ljava/lang/String;[Ljava/lang/String;[Landroid/os/Bundle;)Landroid/app/PendingIntent;

    move-result-object v2

    .line 16
    :goto_1
    invoke-virtual {v1}, Lapp/notifee/core/model/NotificationAndroidActionModel;->getIcon()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_2

    .line 17
    :try_start_0
    invoke-virtual {v1}, Lapp/notifee/core/model/NotificationAndroidActionModel;->getIcon()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lc2$b/a/a/a/a/a/n;->b(Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;

    move-result-object v5

    const-wide/16 v8, 0xa

    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 18
    invoke-static {v5, v8, v9, v6}, Lcom/google/android/gms/tasks/h;->b(Lcom/google/android/gms/tasks/Task;JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v5

    .line 19
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "An error occurred whilst trying to retrieve an action icon: "

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3, v5}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_2

    :catch_1
    move-exception v5

    .line 20
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Timeout occurred whilst trying to retrieve an action icon: "

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3, v5}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_2
    :goto_2
    move-object v5, v4

    :goto_3
    if-eqz v5, :cond_3

    .line 21
    invoke-static {v5}, Landroidx/core/graphics/drawable/IconCompat;->b(Landroid/graphics/Bitmap;)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v4

    .line 22
    :cond_3
    new-instance v3, Landroidx/core/app/i$a$a;

    .line 23
    invoke-virtual {v1}, Lapp/notifee/core/model/NotificationAndroidActionModel;->getTitle()Ljava/lang/String;

    move-result-object v5

    .line 24
    invoke-static {v5, v7}, Landroidx/core/e/b;->a(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object v5

    .line 25
    invoke-direct {v3, v4, v5, v2}, Landroidx/core/app/i$a$a;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 26
    invoke-virtual {v1, v3}, Lapp/notifee/core/model/NotificationAndroidActionModel;->getRemoteInput(Landroidx/core/app/i$a$a;)Landroidx/core/app/n;

    move-result-object v1

    if-eqz v1, :cond_4

    .line 27
    invoke-virtual {v3, v1}, Landroidx/core/app/i$a$a;->a(Landroidx/core/app/n;)Landroidx/core/app/i$a$a;

    .line 28
    :cond_4
    invoke-virtual {v3}, Landroidx/core/app/i$a$a;->b()Landroidx/core/app/i$a;

    move-result-object v1

    invoke-virtual {p2, v1}, Landroidx/core/app/i$e;->b(Landroidx/core/app/i$a;)Landroidx/core/app/i$e;

    goto/16 :goto_0

    :cond_5
    return-object p2
.end method

.method public static synthetic t(Lapp/notifee/core/model/NotificationAndroidModel;Lcom/google/android/gms/tasks/Task;)Landroidx/core/app/i$e;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/core/app/i$e;

    .line 2
    invoke-virtual {p0}, Lapp/notifee/core/model/NotificationAndroidModel;->getStyle()Lapp/notifee/core/model/NotificationAndroidStyleModel;

    move-result-object p0

    if-nez p0, :cond_0

    return-object p1

    .line 3
    :cond_0
    sget-object v0, Lapp/notifee/core/d1;->a:Ljava/util/concurrent/ExecutorService;

    .line 4
    invoke-virtual {p0, v0}, Lapp/notifee/core/model/NotificationAndroidStyleModel;->getStyleTask(Ljava/util/concurrent/Executor;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    if-nez p0, :cond_1

    return-object p1

    .line 5
    :cond_1
    invoke-static {p0}, Lcom/google/android/gms/tasks/h;->a(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroidx/core/app/i$h;

    if-eqz p0, :cond_2

    .line 6
    invoke-virtual {p1, p0}, Landroidx/core/app/i$e;->R(Landroidx/core/app/i$h;)Landroidx/core/app/i$e;

    :cond_2
    return-object p1
.end method

.method public static u(Lapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)Lcom/google/android/gms/tasks/Task;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lapp/notifee/core/model/NotificationModel;",
            "Landroid/os/Bundle;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lapp/notifee/core/d1;->h(Lapp/notifee/core/model/NotificationModel;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    sget-object v1, Lapp/notifee/core/d1;->a:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Lapp/notifee/core/l0;

    invoke-direct {v2, p0, p1}, Lapp/notifee/core/l0;-><init>(Lapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)V

    .line 2
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/tasks/Task;->k(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/a;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    return-object p0
.end method

.method public static v(I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    sget-object v0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 2
    invoke-static {v0}, Landroidx/core/app/l;->i(Landroid/content/Context;)Landroidx/core/app/l;

    move-result-object v0

    const/4 v1, 0x1

    if-eq p0, v1, :cond_0

    if-nez p0, :cond_1

    .line 3
    :cond_0
    invoke-virtual {v0}, Landroidx/core/app/l;->d()V

    :cond_1
    const/4 v0, 0x2

    if-eq p0, v0, :cond_2

    if-nez p0, :cond_3

    .line 4
    :cond_2
    sget-object p0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 5
    invoke-static {p0}, Landroidx/work/t;->j(Landroid/content/Context;)Landroidx/work/t;

    move-result-object p0

    const-string v0, "app.notifee.core.NotificationManager.TRIGGER"

    .line 6
    invoke-virtual {p0, v0}, Landroidx/work/t;->c(Ljava/lang/String;)Landroidx/work/o;

    .line 7
    invoke-virtual {p0}, Landroidx/work/t;->l()Landroidx/work/o;

    :cond_3
    const/4 p0, 0x0

    return-object p0
.end method

.method public static w()Ljava/util/List;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x17

    if-ge v1, v2, :cond_0

    return-object v0

    .line 3
    :cond_0
    sget-object v1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    const-string v2, "notification"

    .line 4
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationManager;

    .line 5
    invoke-virtual {v1}, Landroid/app/NotificationManager;->getActiveNotifications()[Landroid/service/notification/StatusBarNotification;

    move-result-object v1

    .line 6
    array-length v3, v1

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v3, :cond_7

    aget-object v5, v1, v4

    .line 7
    invoke-virtual {v5}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    move-result-object v6

    .line 8
    iget-object v7, v6, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 9
    new-instance v8, Landroid/os/Bundle;

    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    const-string v9, "notifee.notification"

    .line 10
    invoke-virtual {v7, v9}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v9

    const-string v10, "notifee.trigger"

    .line 11
    invoke-virtual {v7, v10}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v10

    const-string v11, "id"

    const-string v12, ""

    if-nez v9, :cond_5

    .line 12
    new-instance v9, Landroid/os/Bundle;

    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 13
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Landroid/service/notification/StatusBarNotification;->getId()I

    move-result v14

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9, v11, v13}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v13, "android.title"

    .line 14
    invoke-virtual {v7, v13}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v13

    if-eqz v13, :cond_1

    .line 15
    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v13

    const-string v14, "title"

    invoke-virtual {v9, v14, v13}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    const-string v13, "android.text"

    .line 16
    invoke-virtual {v7, v13}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v13

    if-eqz v13, :cond_2

    .line 17
    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v13

    const-string v14, "body"

    invoke-virtual {v9, v14, v13}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    const-string v13, "android.subText"

    .line 18
    invoke-virtual {v7, v13}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_3

    .line 19
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    const-string v13, "subtitle"

    invoke-virtual {v9, v13, v7}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    :cond_3
    new-instance v7, Landroid/os/Bundle;

    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 21
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v14, 0x1a

    if-lt v13, v14, :cond_4

    .line 22
    invoke-virtual {v6}, Landroid/app/Notification;->getChannelId()Ljava/lang/String;

    move-result-object v13

    const-string v14, "channelId"

    invoke-virtual {v7, v14, v13}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    :cond_4
    invoke-virtual {v5}, Landroid/service/notification/StatusBarNotification;->getTag()Ljava/lang/String;

    move-result-object v13

    const-string v14, "tag"

    invoke-virtual {v7, v14, v13}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    invoke-virtual {v6}, Landroid/app/Notification;->getGroup()Ljava/lang/String;

    move-result-object v6

    const-string v13, "group"

    invoke-virtual {v7, v13, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v6, "android"

    .line 25
    invoke-virtual {v9, v6, v7}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 26
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Landroid/service/notification/StatusBarNotification;->getId()I

    move-result v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v8, v11, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    .line 27
    :cond_5
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v11}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v8, v11, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    if-eqz v10, :cond_6

    const-string v6, "trigger"

    .line 28
    invoke-virtual {v8, v6, v10}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 29
    :cond_6
    invoke-virtual {v8, v2, v9}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 30
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Landroid/service/notification/StatusBarNotification;->getPostTime()J

    move-result-wide v9

    invoke-virtual {v6, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, "date"

    invoke-virtual {v8, v6, v5}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_0

    :cond_7
    return-object v0
.end method

.method public static x(Lapp/notifee/core/interfaces/MethodCallResult;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lapp/notifee/core/interfaces/MethodCallResult<",
            "Ljava/util/List<",
            "Landroid/os/Bundle;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lapp/notifee/core/database/i;

    .line 2
    sget-object v1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 3
    invoke-direct {v0, v1}, Lapp/notifee/core/database/i;-><init>(Landroid/content/Context;)V

    .line 4
    invoke-virtual {v0}, Lapp/notifee/core/database/i;->g()Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    new-instance v1, Lapp/notifee/core/r;

    invoke-direct {v1, p0}, Lapp/notifee/core/r;-><init>(Lapp/notifee/core/interfaces/MethodCallResult;)V

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/android/gms/tasks/Task;->b(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    return-void
.end method

.method public static y(Lapp/notifee/core/interfaces/MethodCallResult;Lcom/google/android/gms/tasks/Task;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->r()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 3
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    .line 4
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc2$b/a/a/a/a/a/r;

    .line 5
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 6
    iget-object v3, v1, Lc2$b/a/a/a/a/a/r;->b:[B

    .line 7
    invoke-static {v3}, Lc2$b/a/a/a/a/a/l;->a([B)Landroid/os/Bundle;

    move-result-object v3

    const-string v4, "notification"

    .line 8
    invoke-virtual {v2, v4, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 9
    iget-object v1, v1, Lc2$b/a/a/a/a/a/r;->c:[B

    .line 10
    invoke-static {v1}, Lc2$b/a/a/a/a/a/l;->a([B)Landroid/os/Bundle;

    move-result-object v1

    const-string v3, "trigger"

    .line 11
    invoke-virtual {v2, v3, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 12
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 13
    invoke-interface {p0, p1, v0}, Lapp/notifee/core/interfaces/MethodCallResult;->onComplete(Ljava/lang/Exception;Ljava/lang/Object;)V

    goto :goto_1

    .line 14
    :cond_1
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->m()Ljava/lang/Exception;

    move-result-object p1

    invoke-interface {p0, p1, v0}, Lapp/notifee/core/interfaces/MethodCallResult;->onComplete(Ljava/lang/Exception;Ljava/lang/Object;)V

    :goto_1
    return-void
.end method
