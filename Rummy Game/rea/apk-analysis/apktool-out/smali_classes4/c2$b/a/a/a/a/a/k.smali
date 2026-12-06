.class public Lc2$b/a/a/a/a/a/k;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 6

    const-string v0, "notification"

    .line 1
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    .line 2
    :cond_0
    sget-object v1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    if-nez v1, :cond_1

    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lc2$b/a/a/a/a/a/e;->a(Landroid/content/Context;)V

    :cond_1
    const-string v1, "notifee_event_type"

    const/4 v2, 0x0

    .line 4
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/4 v3, 0x1

    const-string v4, "pressAction"

    if-eq v1, v3, :cond_6

    const/4 v3, 0x2

    if-eq v1, v3, :cond_3

    goto/16 :goto_0

    .line 5
    :cond_3
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    .line 6
    invoke-virtual {p1, v4}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v1

    if-eqz v0, :cond_a

    if-nez v1, :cond_4

    goto/16 :goto_0

    .line 7
    :cond_4
    new-instance v5, Lapp/notifee/core/model/NotificationModel;

    invoke-direct {v5, v0}, Lapp/notifee/core/model/NotificationModel;-><init>(Landroid/os/Bundle;)V

    .line 8
    invoke-static {v1}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->fromBundle(Landroid/os/Bundle;)Lapp/notifee/core/model/NotificationAndroidPressActionModel;

    move-result-object v0

    .line 9
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 10
    invoke-virtual {v0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->toBundle()Landroid/os/Bundle;

    move-result-object v0

    invoke-virtual {v1, v4, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 11
    invoke-static {p1}, Landroid/app/RemoteInput;->getResultsFromIntent(Landroid/content/Intent;)Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_5

    const-string v4, "app.notifee.core.ReceiverService.REMOTE_INPUT_RECEIVER_KEY"

    .line 12
    invoke-virtual {v0, v4}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 13
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "input"

    invoke-virtual {v1, v4, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    :cond_5
    invoke-static {p0}, Landroidx/core/app/l;->i(Landroid/content/Context;)Landroidx/core/app/l;

    move-result-object p0

    const-string v0, "notification_id"

    .line 15
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p1

    invoke-virtual {p0, p1}, Landroidx/core/app/l;->b(I)V

    .line 16
    new-instance p0, Lapp/notifee/core/event/NotificationEvent;

    invoke-direct {p0, v3, v5, v1}, Lapp/notifee/core/event/NotificationEvent;-><init>(ILapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)V

    invoke-static {p0}, Lc2$b/a/a/a/a/a/f;->a(Ljava/lang/Object;)V

    goto :goto_0

    .line 17
    :cond_6
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p0

    if-nez p0, :cond_7

    goto :goto_0

    .line 18
    :cond_7
    new-instance v0, Lapp/notifee/core/model/NotificationModel;

    invoke-direct {v0, p0}, Lapp/notifee/core/model/NotificationModel;-><init>(Landroid/os/Bundle;)V

    .line 19
    invoke-virtual {p1, v4}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p0

    const/4 p1, 0x0

    .line 20
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    if-eqz p0, :cond_8

    .line 21
    invoke-static {p0}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->fromBundle(Landroid/os/Bundle;)Lapp/notifee/core/model/NotificationAndroidPressActionModel;

    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->toBundle()Landroid/os/Bundle;

    move-result-object p0

    invoke-virtual {v1, v4, p0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 23
    :cond_8
    new-instance p0, Lapp/notifee/core/event/NotificationEvent;

    invoke-direct {p0, v3, v0, v1}, Lapp/notifee/core/event/NotificationEvent;-><init>(ILapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)V

    invoke-static {p0}, Lc2$b/a/a/a/a/a/f;->a(Ljava/lang/Object;)V

    if-nez p1, :cond_9

    goto :goto_0

    .line 24
    :cond_9
    invoke-virtual {p1}, Lapp/notifee/core/model/NotificationAndroidPressActionModel;->getMainComponent()Ljava/lang/String;

    move-result-object p0

    .line 25
    new-instance p1, Lc2$b/a/a/a/a/a/g;

    invoke-direct {p1, v0, v1}, Lc2$b/a/a/a/a/a/g;-><init>(Lapp/notifee/core/model/NotificationModel;Landroid/os/Bundle;)V

    .line 26
    invoke-static {p1}, Lc2$b/a/a/a/a/a/f;->b(Ljava/lang/Object;)V

    if-eqz p0, :cond_a

    .line 27
    new-instance p1, Lc2$b/a/a/a/a/a/i;

    invoke-direct {p1, p0}, Lc2$b/a/a/a/a/a/i;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lc2$b/a/a/a/a/a/f;->b(Ljava/lang/Object;)V

    :cond_a
    :goto_0
    return-void
.end method
