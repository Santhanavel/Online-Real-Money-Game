.class public Lcom/clevertap/android/sdk/CleverTapAPI;
.super Ljava/lang/Object;
.source "CleverTapAPI.java"

# interfaces
.implements Lcom/clevertap/android/sdk/inbox/CTInboxActivity$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/clevertap/android/sdk/CleverTapAPI$LogLevel;,
        Lcom/clevertap/android/sdk/CleverTapAPI$p;
    }
.end annotation


# static fields
.field private static d:I

.field static e:Lcom/clevertap/android/sdk/n;

.field private static f:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/clevertap/android/sdk/CleverTapAPI;",
            ">;"
        }
    .end annotation
.end field

.field private static g:Lcom/clevertap/android/sdk/l0/c;


# instance fields
.field private final a:Landroid/content/Context;

.field private b:Lcom/clevertap/android/sdk/t;

.field private c:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/clevertap/android/sdk/a0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/CleverTapAPI$LogLevel;->INFO:Lcom/clevertap/android/sdk/CleverTapAPI$LogLevel;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI$LogLevel;->intValue()I

    move-result v0

    sput v0, Lcom/clevertap/android/sdk/CleverTapAPI;->d:I

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->a:Landroid/content/Context;

    .line 3
    invoke-static {p1, p2, p3}, Lcom/clevertap/android/sdk/m;->a(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Lcom/clevertap/android/sdk/t;

    move-result-object p3

    .line 4
    invoke-virtual {p0, p3}, Lcom/clevertap/android/sdk/CleverTapAPI;->j1(Lcom/clevertap/android/sdk/t;)V

    .line 5
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ":async_deviceID"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "CoreState is set"

    invoke-virtual {p3, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-static {p2}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object p3

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object p3

    .line 7
    new-instance v0, Lcom/clevertap/android/sdk/CleverTapAPI$o;

    invoke-direct {v0, p0, p2}, Lcom/clevertap/android/sdk/CleverTapAPI$o;-><init>(Lcom/clevertap/android/sdk/CleverTapAPI;Lcom/clevertap/android/sdk/n;)V

    const-string v1, "CleverTapAPI#initializeDeviceInfo"

    invoke-virtual {p3, v1, v0}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    .line 8
    invoke-static {}, Lcom/clevertap/android/sdk/j0;->p()I

    move-result p3

    .line 9
    invoke-static {}, Lcom/clevertap/android/sdk/s;->l()I

    move-result v0

    sub-int/2addr p3, v0

    const/4 v0, 0x5

    if-le p3, v0, :cond_0

    .line 10
    iget-object p3, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object p3

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->A()V

    .line 11
    :cond_0
    invoke-static {p2}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object p3

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object p3

    .line 12
    new-instance v0, Lcom/clevertap/android/sdk/CleverTapAPI$a;

    invoke-direct {v0, p0}, Lcom/clevertap/android/sdk/CleverTapAPI$a;-><init>(Lcom/clevertap/android/sdk/CleverTapAPI;)V

    const-string v1, "setStatesAsync"

    invoke-virtual {p3, v1, v0}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    .line 13
    invoke-static {p2}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object p3

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object p3

    .line 14
    new-instance v0, Lcom/clevertap/android/sdk/CleverTapAPI$b;

    invoke-direct {v0, p0, p2, p1}, Lcom/clevertap/android/sdk/CleverTapAPI$b;-><init>(Lcom/clevertap/android/sdk/CleverTapAPI;Lcom/clevertap/android/sdk/n;Landroid/content/Context;)V

    const-string p1, "saveConfigtoSharedPrefs"

    invoke-virtual {p3, p1, v0}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    .line 15
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "CleverTap SDK initialized with accountId: "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " accountToken: "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->f()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " accountRegion: "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->e()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 17
    invoke-static {p1}, Lcom/clevertap/android/sdk/d0;->j(Ljava/lang/String;)V

    return-void
.end method

.method static A0(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 6

    const-string v0, "wzrk_from"

    const-string v1, "wzrk_acct_id"

    .line 1
    sget-object v2, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    .line 2
    invoke-virtual {p0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v3, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    .line 3
    :cond_0
    sget-object p1, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    if-nez p1, :cond_1

    const-string p0, "Instances is null in onActivityCreated!"

    .line 4
    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    return-void

    :cond_1
    const/4 p1, 0x1

    .line 5
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v2

    .line 6
    invoke-virtual {v2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_2

    .line 7
    :try_start_1
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, p1}, Lcom/clevertap/android/sdk/p0/e;->a(Ljava/lang/String;Z)Landroid/os/Bundle;

    move-result-object v4

    .line 8
    invoke-virtual {v4, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_0
    move-object v2, v3

    :catchall_1
    :cond_2
    move-object v4, v3

    :goto_0
    const/4 v5, 0x0

    .line 9
    :try_start_2
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v3

    if-eqz v3, :cond_6

    .line 10
    invoke-virtual {v3}, Landroid/os/Bundle;->isEmpty()Z

    move-result p0

    if-nez p0, :cond_6

    .line 11
    invoke-virtual {v3, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_3

    const-string p0, "CTPushNotificationReceiver"

    .line 12
    invoke-virtual {v3, v0}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    if-eqz p0, :cond_3

    goto :goto_1

    :cond_3
    const/4 p1, 0x0

    :goto_1
    if-eqz p1, :cond_5

    .line 13
    :try_start_3
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "ActivityLifecycleCallback: Notification Clicked already processed for "

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    invoke-virtual {v3}, Landroid/os/Bundle;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", dropping duplicate."

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 15
    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    goto :goto_3

    :catchall_2
    :cond_4
    :goto_2
    move v5, p1

    goto :goto_4

    .line 16
    :cond_5
    :goto_3
    invoke-virtual {v3, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_4

    .line 17
    invoke-virtual {v3, v1}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    move-object v4, p0

    goto :goto_2

    :catchall_3
    nop

    :cond_6
    :goto_4
    if-eqz v5, :cond_7

    if-nez v2, :cond_7

    return-void

    .line 18
    :cond_7
    :try_start_4
    sget-object p0, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {p0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_8
    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_9

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    .line 19
    sget-object v0, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/clevertap/android/sdk/CleverTapAPI;

    if-eqz p1, :cond_8

    .line 20
    iget-object p1, p1, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/t;->a()Lcom/clevertap/android/sdk/a;

    move-result-object p1

    invoke-virtual {p1, v3, v2, v4}, Lcom/clevertap/android/sdk/a;->h(Landroid/os/Bundle;Landroid/net/Uri;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto :goto_5

    :catchall_4
    move-exception p0

    .line 21
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Throwable - "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    :cond_9
    return-void
.end method

.method public static B0()V
    .locals 3

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 3
    sget-object v2, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/clevertap/android/sdk/CleverTapAPI;

    if-eqz v1, :cond_1

    .line 4
    :try_start_0
    iget-object v1, v1, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->a()Lcom/clevertap/android/sdk/a;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/a;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    nop

    goto :goto_0

    :cond_2
    return-void
.end method

.method public static C0(Landroid/app/Activity;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->D0(Landroid/app/Activity;Ljava/lang/String;)V

    return-void
.end method

.method public static D0(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    :cond_0
    const/4 p1, 0x1

    .line 3
    invoke-static {p1}, Lcom/clevertap/android/sdk/s;->G(Z)V

    .line 4
    sget-object p1, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    if-nez p1, :cond_1

    const-string p0, "Instances is null in onActivityResumed!"

    .line 5
    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    return-void

    .line 6
    :cond_1
    invoke-static {}, Lcom/clevertap/android/sdk/s;->i()Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-static {p0}, Lcom/clevertap/android/sdk/s;->L(Landroid/app/Activity;)V

    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p0}, Landroid/app/Activity;->getLocalClassName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    .line 9
    :cond_2
    invoke-static {}, Lcom/clevertap/android/sdk/s;->u()V

    .line 10
    :cond_3
    invoke-static {}, Lcom/clevertap/android/sdk/s;->l()I

    move-result p1

    if-gtz p1, :cond_4

    .line 11
    invoke-static {}, Lcom/clevertap/android/sdk/j0;->p()I

    move-result p1

    .line 12
    invoke-static {p1}, Lcom/clevertap/android/sdk/s;->S(I)V

    .line 13
    :cond_4
    sget-object p1, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 14
    sget-object v1, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/CleverTapAPI;

    if-eqz v0, :cond_5

    .line 15
    :try_start_0
    iget-object v0, v0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->a()Lcom/clevertap/android/sdk/a;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/clevertap/android/sdk/a;->f(Landroid/app/Activity;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Throwable - "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    goto :goto_0

    :cond_6
    return-void
.end method

.method private static E(Landroid/content/Context;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;
    .locals 3

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    if-nez v0, :cond_0

    .line 2
    invoke-static {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->j(Landroid/content/Context;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    return-object p0

    .line 3
    :cond_0
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 4
    sget-object v1, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/CleverTapAPI;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    if-nez p1, :cond_2

    .line 5
    iget-object v2, v0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->s()Z

    move-result v2

    if-nez v2, :cond_3

    .line 6
    :cond_2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v2

    .line 7
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    :cond_3
    const/4 v1, 0x1

    :cond_4
    if-eqz v1, :cond_1

    return-object v0

    :cond_5
    const/4 p0, 0x0

    return-object p0
.end method

.method private static F(Landroid/content/Context;Landroid/os/Bundle;)Lcom/clevertap/android/sdk/CleverTapAPI;
    .locals 1

    const-string v0, "wzrk_acct_id"

    .line 1
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 2
    invoke-static {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->E(Landroid/content/Context;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    return-object p0
.end method

.method public static G0(Landroid/content/Context;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->F(Landroid/content/Context;Landroid/os/Bundle;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 2
    iget-object p0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object p0

    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/pushnotification/k;->P(Landroid/os/Bundle;)V

    :cond_0
    return-void
.end method

.method private static J(Landroid/content/Context;)Ljava/util/ArrayList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/ArrayList<",
            "Lcom/clevertap/android/sdk/CleverTapAPI;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    sget-object v1, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    sget-object p0, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    .line 4
    :cond_1
    :goto_0
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->T(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    if-eqz p0, :cond_2

    .line 5
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_1
    return-object v0
.end method

.method private N()Lcom/clevertap/android/sdk/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    return-object v0
.end method

.method private O()Lcom/clevertap/android/sdk/d0;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    return-object v0
.end method

.method public static R()I
    .locals 1

    .line 1
    sget v0, Lcom/clevertap/android/sdk/CleverTapAPI;->d:I

    return v0
.end method

.method private static S(Landroid/content/Context;)Lcom/clevertap/android/sdk/n;
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/e0;->h(Landroid/content/Context;)Lcom/clevertap/android/sdk/e0;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/e0;->c()Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/e0;->e()Ljava/lang/String;

    move-result-object v2

    .line 4
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/e0;->d()Ljava/lang/String;

    move-result-object v0

    if-eqz v1, :cond_2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    if-nez v0, :cond_1

    const-string v3, "Account Region not specified in the AndroidManifest - using default region"

    .line 5
    invoke-static {v3}, Lcom/clevertap/android/sdk/d0;->j(Ljava/lang/String;)V

    .line 6
    :cond_1
    invoke-static {p0, v1, v2, v0}, Lcom/clevertap/android/sdk/n;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/clevertap/android/sdk/n;

    move-result-object p0

    return-object p0

    :cond_2
    :goto_0
    const-string p0, "Account ID or Account token is missing from AndroidManifest.xml, unable to create default instance"

    .line 7
    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->j(Ljava/lang/String;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static T(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->U(Landroid/content/Context;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    return-object p0
.end method

.method public static U(Landroid/content/Context;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;
    .locals 1

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/CleverTapAPI;->e:Lcom/clevertap/android/sdk/n;

    if-eqz v0, :cond_0

    .line 2
    invoke-static {p0, v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->t0(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    return-object p0

    .line 3
    :cond_0
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->S(Landroid/content/Context;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    sput-object v0, Lcom/clevertap/android/sdk/CleverTapAPI;->e:Lcom/clevertap/android/sdk/n;

    if-eqz v0, :cond_1

    .line 4
    invoke-static {p0, v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->t0(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method private static V(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->T(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    if-nez p0, :cond_1

    .line 2
    sget-object v0, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    .line 3
    sget-object v0, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    .line 4
    sget-object v1, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {v1, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/clevertap/android/sdk/CleverTapAPI;

    if-eqz p0, :cond_0

    :cond_1
    return-object p0
.end method

.method public static Z(Landroid/content/Context;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->E(Landroid/content/Context;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    return-object p0
.end method

.method static synthetic c(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/d0;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p0

    return-object p0
.end method

.method static synthetic d(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/t;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    return-object p0
.end method

.method public static d1(Landroid/content/Context;)V
    .locals 6

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    const/4 v1, 0x0

    const-string v2, "Instance doesn\'t allow Background sync, not running the Job"

    if-nez v0, :cond_2

    .line 2
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->T(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 3
    invoke-direct {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v3

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->p()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 4
    iget-object v0, v0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v0

    invoke-virtual {v0, p0, v1}, Lcom/clevertap/android/sdk/pushnotification/k;->W(Landroid/content/Context;Landroid/app/job/JobParameters;)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {v2}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void

    .line 6
    :cond_2
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 7
    sget-object v4, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/clevertap/android/sdk/CleverTapAPI;

    if-nez v4, :cond_3

    goto :goto_1

    .line 8
    :cond_3
    invoke-direct {v4}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v5

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v5

    if-eqz v5, :cond_4

    const-string v4, "Instance is Analytics Only not processing device token"

    .line 9
    invoke-static {v3, v4}, Lcom/clevertap/android/sdk/d0;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    .line 10
    :cond_4
    invoke-direct {v4}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v5

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/n;->p()Z

    move-result v5

    if-nez v5, :cond_5

    .line 11
    invoke-static {v3, v2}, Lcom/clevertap/android/sdk/d0;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    .line 12
    :cond_5
    iget-object v3, v4, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v3

    invoke-virtual {v3, p0, v1}, Lcom/clevertap/android/sdk/pushnotification/k;->W(Landroid/content/Context;Landroid/app/job/JobParameters;)V

    goto :goto_1

    :cond_6
    return-void
.end method

.method static synthetic e(Lcom/clevertap/android/sdk/CleverTapAPI;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->w0()V

    return-void
.end method

.method public static e1(Landroid/content/Context;Landroid/app/job/JobParameters;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    const-string v1, "Instance doesn\'t allow Background sync, not running the Job"

    if-nez v0, :cond_2

    .line 2
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->T(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 3
    invoke-direct {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->p()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 4
    iget-object v0, v0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lcom/clevertap/android/sdk/pushnotification/k;->W(Landroid/content/Context;Landroid/app/job/JobParameters;)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {v1}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void

    .line 6
    :cond_2
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 7
    sget-object v3, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/clevertap/android/sdk/CleverTapAPI;

    if-eqz v3, :cond_3

    .line 8
    invoke-direct {v3}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v4

    invoke-virtual {v4}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v4

    if-eqz v4, :cond_3

    const-string v3, "Instance is Analytics Only not running the Job"

    .line 9
    invoke-static {v2, v3}, Lcom/clevertap/android/sdk/d0;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    if-eqz v3, :cond_5

    .line 10
    invoke-direct {v3}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v4

    invoke-virtual {v4}, Lcom/clevertap/android/sdk/n;->p()Z

    move-result v4

    if-nez v4, :cond_4

    goto :goto_2

    .line 11
    :cond_4
    iget-object v2, v3, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v2

    invoke-virtual {v2, p0, p1}, Lcom/clevertap/android/sdk/pushnotification/k;->W(Landroid/content/Context;Landroid/app/job/JobParameters;)V

    goto :goto_1

    .line 12
    :cond_5
    :goto_2
    invoke-static {v2, v1}, Lcom/clevertap/android/sdk/d0;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_6
    return-void
.end method

.method static synthetic f(Lcom/clevertap/android/sdk/CleverTapAPI;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->a:Landroid/content/Context;

    return-object p0
.end method

.method public static f0()Lcom/clevertap/android/sdk/l0/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/CleverTapAPI;->g:Lcom/clevertap/android/sdk/l0/c;

    return-object v0
.end method

.method static synthetic g(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/n;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object p0

    return-object p0
.end method

.method public static g0(Landroid/os/Bundle;)Lcom/clevertap/android/sdk/pushnotification/h;
    .locals 3

    const/4 v0, 0x0

    if-nez p0, :cond_0

    .line 1
    new-instance p0, Lcom/clevertap/android/sdk/pushnotification/h;

    invoke-direct {p0, v0, v0}, Lcom/clevertap/android/sdk/pushnotification/h;-><init>(ZZ)V

    return-object p0

    :cond_0
    const-string v1, "wzrk_pn"

    .line 2
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v2, "nm"

    .line 3
    invoke-virtual {p0, v2}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_1

    const/4 v0, 0x1

    .line 4
    :cond_1
    new-instance p0, Lcom/clevertap/android/sdk/pushnotification/h;

    invoke-direct {p0, v1, v0}, Lcom/clevertap/android/sdk/pushnotification/h;-><init>(ZZ)V

    return-object p0
.end method

.method private static j(Landroid/content/Context;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    return-object p0
.end method

.method private static k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;
    .locals 4

    const-string v0, "Error creating shared Instance: "

    const/4 v1, 0x0

    if-nez p1, :cond_0

    .line 1
    :try_start_0
    invoke-static {p0, p2}, Lcom/clevertap/android/sdk/CleverTapAPI;->U(Landroid/content/Context;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 2
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    invoke-static {v0, p0}, Lcom/clevertap/android/sdk/d0;->q(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v1

    .line 3
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "instance:"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, ""

    invoke-static {p0, v2, v3}, Lcom/clevertap/android/sdk/g0;->i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 4
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_2

    .line 5
    invoke-static {v2}, Lcom/clevertap/android/sdk/n;->b(Ljava/lang/String;)Lcom/clevertap/android/sdk/n;

    move-result-object p1

    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Inflated Instance Config: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    if-eqz p1, :cond_1

    .line 7
    invoke-static {p0, p1, p2}, Lcom/clevertap/android/sdk/CleverTapAPI;->t0(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :cond_1
    return-object v1

    .line 8
    :cond_2
    :try_start_2
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->T(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    if-eqz p0, :cond_3

    .line 9
    iget-object p2, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object p2

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eqz p1, :cond_3

    move-object v1, p0

    :cond_3
    return-object v1

    :catchall_1
    move-exception p0

    .line 10
    :try_start_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    invoke-static {v0, p0}, Lcom/clevertap/android/sdk/d0;->q(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    return-object v1
.end method

.method public static k1(I)V
    .locals 0

    .line 1
    sput p0, Lcom/clevertap/android/sdk/CleverTapAPI;->d:I

    return-void
.end method

.method public static l(Landroid/content/Context;Landroid/os/Bundle;)V
    .locals 1

    const/16 v0, -0x3e8

    .line 1
    invoke-static {p0, p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->m(Landroid/content/Context;Landroid/os/Bundle;I)V

    return-void
.end method

.method public static m(Landroid/content/Context;Landroid/os/Bundle;I)V
    .locals 3

    .line 1
    invoke-static {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->F(Landroid/content/Context;Landroid/os/Bundle;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    :try_start_0
    iget-object v1, v0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v1

    new-instance v2, Lcom/clevertap/android/sdk/pushnotification/d;

    invoke-direct {v2}, Lcom/clevertap/android/sdk/pushnotification/d;-><init>()V

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/pushnotification/k;->Y(Lcom/clevertap/android/sdk/pushnotification/f;)V

    .line 3
    iget-object v0, v0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v0

    invoke-virtual {v0, p0, p1, p2}, Lcom/clevertap/android/sdk/pushnotification/k;->b(Landroid/content/Context;Landroid/os/Bundle;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_0
    return-void
.end method

.method public static n(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/String;Z)V
    .locals 13

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->V(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v10

    if-nez v10, :cond_0

    const-string v0, "No CleverTap Instance found in CleverTapAPI#createNotificatonChannel"

    .line 2
    invoke-static {v0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_1

    .line 4
    iget-object v0, v10, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    const-string v11, "creatingNotificationChannel"

    .line 5
    new-instance v12, Lcom/clevertap/android/sdk/CleverTapAPI$h;

    move-object v1, v12

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move/from16 v5, p4

    move-object/from16 v6, p3

    move-object/from16 v7, p5

    move/from16 v8, p6

    move-object v9, v10

    invoke-direct/range {v1 .. v9}, Lcom/clevertap/android/sdk/CleverTapAPI$h;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;ILjava/lang/String;Ljava/lang/String;ZLcom/clevertap/android/sdk/CleverTapAPI;)V

    invoke-virtual {v0, v11, v12}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 6
    invoke-direct {v10}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    invoke-virtual {v10}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Failure creating Notification Channel"

    invoke-virtual {v1, v2, v3, v0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static o(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;)V
    .locals 14

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->V(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v11

    if-nez v11, :cond_0

    const-string v0, "No CleverTap Instance found in CleverTapAPI#createNotificatonChannel"

    .line 2
    invoke-static {v0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_1

    .line 4
    iget-object v0, v11, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    const-string v12, "creatingNotificationChannel"

    .line 5
    new-instance v13, Lcom/clevertap/android/sdk/CleverTapAPI$j;

    move-object v1, v13

    move-object v2, p0

    move-object/from16 v3, p7

    move-object v4, v11

    move-object v5, p1

    move-object/from16 v6, p2

    move/from16 v7, p4

    move-object/from16 v8, p3

    move-object/from16 v9, p5

    move/from16 v10, p6

    invoke-direct/range {v1 .. v10}, Lcom/clevertap/android/sdk/CleverTapAPI$j;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/clevertap/android/sdk/CleverTapAPI;Ljava/lang/String;Ljava/lang/CharSequence;ILjava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {v0, v12, v13}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 6
    invoke-direct {v11}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    invoke-virtual {v11}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Failure creating Notification Channel"

    invoke-virtual {v1, v2, v3, v0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static p(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;IZ)V
    .locals 12

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->V(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v9

    if-nez v9, :cond_0

    const-string v0, "No CleverTap Instance found in CleverTapAPI#createNotificatonChannel"

    .line 2
    invoke-static {v0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_1

    .line 4
    iget-object v0, v9, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    const-string v10, "createNotificationChannel"

    .line 5
    new-instance v11, Lcom/clevertap/android/sdk/CleverTapAPI$g;

    move-object v1, v11

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move/from16 v5, p4

    move-object v6, p3

    move/from16 v7, p5

    move-object v8, v9

    invoke-direct/range {v1 .. v8}, Lcom/clevertap/android/sdk/CleverTapAPI$g;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;ILjava/lang/String;ZLcom/clevertap/android/sdk/CleverTapAPI;)V

    invoke-virtual {v0, v10, v11}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 6
    invoke-direct {v9}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    invoke-virtual {v9}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Failure creating Notification Channel"

    invoke-virtual {v1, v2, v3, v0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static p0(Landroid/content/Context;Landroid/os/Bundle;)V
    .locals 4

    if-nez p1, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    const-string v1, "wzrk_acct_id"

    .line 1
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    nop

    .line 2
    :goto_0
    sget-object v1, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    if-nez v1, :cond_2

    .line 3
    invoke-static {p0, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->j(Landroid/content/Context;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    if-eqz p0, :cond_1

    .line 4
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->T0(Landroid/os/Bundle;)V

    :cond_1
    return-void

    .line 5
    :cond_2
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 6
    sget-object v2, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/clevertap/android/sdk/CleverTapAPI;

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    if-nez v0, :cond_4

    .line 7
    iget-object v3, v1, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v3

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->s()Z

    move-result v3

    if-nez v3, :cond_5

    .line 8
    :cond_4
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v3

    .line 9
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    :cond_5
    const/4 v2, 0x1

    :cond_6
    if-eqz v2, :cond_3

    .line 10
    invoke-virtual {v1, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->T0(Landroid/os/Bundle;)V

    :cond_7
    return-void
.end method

.method public static q(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;IZLjava/lang/String;)V
    .locals 13

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->V(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v10

    if-nez v10, :cond_0

    const-string v0, "No CleverTap Instance found in CleverTapAPI#createNotificatonChannel"

    .line 2
    invoke-static {v0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_1

    .line 4
    iget-object v0, v10, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    const-string v11, "createNotificationChannel"

    .line 5
    new-instance v12, Lcom/clevertap/android/sdk/CleverTapAPI$i;

    move-object v1, v12

    move-object v2, p0

    move-object/from16 v3, p6

    move-object v4, v10

    move-object v5, p1

    move-object v6, p2

    move/from16 v7, p4

    move-object/from16 v8, p3

    move/from16 v9, p5

    invoke-direct/range {v1 .. v9}, Lcom/clevertap/android/sdk/CleverTapAPI$i;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/clevertap/android/sdk/CleverTapAPI;Ljava/lang/String;Ljava/lang/CharSequence;ILjava/lang/String;Z)V

    invoke-virtual {v0, v11, v12}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 6
    invoke-direct {v10}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    invoke-virtual {v10}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Failure creating Notification Channel"

    invoke-virtual {v1, v2, v3, v0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static r(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->V(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    const-string p0, "No CleverTap Instance found in CleverTapAPI#createNotificationChannelGroup"

    .line 2
    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    :try_start_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_1

    .line 4
    iget-object v1, v0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-static {v1}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v1

    const-string v2, "creatingNotificationChannelGroup"

    .line 5
    new-instance v3, Lcom/clevertap/android/sdk/CleverTapAPI$k;

    invoke-direct {v3, p0, p1, p2, v0}, Lcom/clevertap/android/sdk/CleverTapAPI$k;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Lcom/clevertap/android/sdk/CleverTapAPI;)V

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    .line 6
    invoke-direct {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    .line 7
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object p2

    const-string v0, "Failure creating Notification Channel Group"

    invoke-virtual {p1, p2, v0, p0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static s0(Landroid/content/Context;Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/CleverTapAPI;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->t0(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p0

    return-object p0
.end method

.method public static t0(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Lcom/clevertap/android/sdk/CleverTapAPI;
    .locals 3

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const-string p0, "CleverTapInstanceConfig cannot be null"

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    return-object v0

    .line 2
    :cond_0
    sget-object v1, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    if-nez v1, :cond_1

    .line 3
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    sput-object v1, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    .line 4
    :cond_1
    sget-object v1, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/clevertap/android/sdk/CleverTapAPI;

    if-nez v1, :cond_2

    .line 5
    new-instance v1, Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-direct {v1, p0, p1, p2}, Lcom/clevertap/android/sdk/CleverTapAPI;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)V

    .line 6
    sget-object p0, Lcom/clevertap/android/sdk/CleverTapAPI;->f:Ljava/util/HashMap;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    iget-object p0, v1, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object p0

    invoke-static {p0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object p0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object p0

    .line 8
    new-instance p2, Lcom/clevertap/android/sdk/CleverTapAPI$n;

    invoke-direct {p2, v1}, Lcom/clevertap/android/sdk/CleverTapAPI$n;-><init>(Lcom/clevertap/android/sdk/CleverTapAPI;)V

    const-string v0, "recordDeviceIDErrors"

    invoke-virtual {p0, v0, p2}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    goto :goto_0

    .line 9
    :cond_2
    invoke-direct {v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->v0()Z

    move-result p0

    if-eqz p0, :cond_3

    invoke-direct {v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object p0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n;->j()Z

    move-result p0

    if-eqz p0, :cond_3

    .line 10
    invoke-static {p2}, Lcom/clevertap/android/sdk/j0;->x(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_3

    .line 11
    iget-object p0, v1, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->n()Lcom/clevertap/android/sdk/m0/f;

    move-result-object p0

    invoke-virtual {p0, v0, v0, p2}, Lcom/clevertap/android/sdk/m0/f;->u(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    :cond_3
    :goto_0
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ":async_deviceID"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "CleverTapAPI instance = "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/clevertap/android/sdk/d0;->o(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1
.end method

.method public static u0()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/clevertap/android/sdk/s;->v()Z

    move-result v0

    return v0
.end method

.method public static v(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->V(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    const-string p0, "No CleverTap Instance found in CleverTapAPI#deleteNotificationChannel"

    .line 2
    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    :try_start_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_1

    .line 4
    iget-object v1, v0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-static {v1}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v1

    const-string v2, "deletingNotificationChannel"

    .line 5
    new-instance v3, Lcom/clevertap/android/sdk/CleverTapAPI$l;

    invoke-direct {v3, p0, p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI$l;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/clevertap/android/sdk/CleverTapAPI;)V

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    .line 6
    invoke-direct {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failure deleting Notification Channel"

    invoke-virtual {p1, v0, v1, p0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private v0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->T()Z

    move-result v0

    return v0
.end method

.method public static w(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->V(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    const-string p0, "No CleverTap Instance found in CleverTapAPI#deleteNotificationChannelGroup"

    .line 2
    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    :try_start_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_1

    .line 4
    iget-object v1, v0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-static {v1}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v1

    const-string v2, "deletingNotificationChannelGroup"

    .line 5
    new-instance v3, Lcom/clevertap/android/sdk/CleverTapAPI$m;

    invoke-direct {v3, p0, p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI$m;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/clevertap/android/sdk/CleverTapAPI;)V

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    .line 6
    invoke-direct {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    .line 7
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failure deleting Notification Channel Group"

    invoke-virtual {p1, v0, v1, p0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private w0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/clevertap/android/sdk/CleverTapAPI$e;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/CleverTapAPI$e;-><init>(Lcom/clevertap/android/sdk/CleverTapAPI;)V

    const-string v2, "Manifest Validation"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method public static x1(Landroid/content/Context;Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->J(Landroid/content/Context;)Ljava/util/ArrayList;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/CleverTapAPI;

    .line 2
    iget-object v0, v0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/pushnotification/k;->x(Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method static z0(Landroid/app/Activity;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->A0(Landroid/app/Activity;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public A(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/u;->g(Z)V

    return-void
.end method

.method public B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/n;->c(Z)V

    return-void
.end method

.method public C()Lcom/clevertap/android/sdk/k0/a;
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    .line 3
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Feature flag is not supported with analytics only configuration"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->d()Lcom/clevertap/android/sdk/k0/a;

    move-result-object v0

    return-object v0
.end method

.method public D()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->c()Lcom/clevertap/android/sdk/events/a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/events/a;->b()V

    return-void
.end method

.method public E0(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->F0(Ljava/util/Map;Ljava/lang/String;)V

    return-void
.end method

.method public F0(Ljava/util/Map;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->n()Lcom/clevertap/android/sdk/m0/f;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/m0/f;->w(Ljava/util/Map;Ljava/lang/String;)V

    return-void
.end method

.method public G()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public H()Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/clevertap/android/sdk/displayunits/c/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->c()Lcom/clevertap/android/sdk/displayunits/a;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->c()Lcom/clevertap/android/sdk/displayunits/a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/displayunits/a;->a()Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    .line 3
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    .line 4
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DisplayUnit : Failed to get all Display Units"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public H0()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Product config is not supported with analytics only configuration"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->i()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    return-object v0
.end method

.method public I()Ljava/util/ArrayList;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/clevertap/android/sdk/inbox/i;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->d()Lcom/clevertap/android/sdk/j;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/j;->b()Ljava/lang/Object;

    move-result-object v1

    monitor-enter v1

    .line 3
    :try_start_0
    iget-object v2, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 4
    iget-object v2, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    .line 5
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/inbox/g;->k()Ljava/util/ArrayList;

    move-result-object v2

    .line 6
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/clevertap/android/sdk/inbox/m;

    .line 7
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "CTMessage Dao - "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/inbox/m;->v()Lorg/json/JSONObject;

    move-result-object v5

    invoke-virtual {v5}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    .line 8
    new-instance v4, Lcom/clevertap/android/sdk/inbox/i;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/inbox/m;->v()Lorg/json/JSONObject;

    move-result-object v3

    invoke-direct {v4, v3}, Lcom/clevertap/android/sdk/inbox/i;-><init>(Lorg/json/JSONObject;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 9
    :cond_0
    monitor-exit v1

    return-object v0

    .line 10
    :cond_1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v3

    const-string v4, "Notification Inbox not initialized"

    invoke-virtual {v2, v3, v4}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    monitor-exit v1

    return-object v0

    :catchall_0
    move-exception v0

    .line 12
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public I0(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v0

    sget-object v1, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->BPS:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    invoke-virtual {v0, p1, v1, p2}, Lcom/clevertap/android/sdk/pushnotification/k;->G(Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;Z)V

    return-void
.end method

.method public J0(Ljava/util/HashMap;Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/AnalyticsManager;->F(Ljava/util/HashMap;Ljava/util/ArrayList;)V

    return-void
.end method

.method public K()Ljava/lang/String;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->q()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public K0(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/AnalyticsManager;->H(Ljava/lang/String;)V

    return-void
.end method

.method public L()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public L0(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/AnalyticsManager;->I(Ljava/lang/String;)V

    return-void
.end method

.method public M(Lcom/clevertap/android/sdk/l0/d;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->a()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/clevertap/android/sdk/CleverTapAPI$f;

    invoke-direct {v1, p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI$f;-><init>(Lcom/clevertap/android/sdk/CleverTapAPI;Lcom/clevertap/android/sdk/l0/d;)V

    const-string p1, "getCleverTapID"

    invoke-virtual {v0, p1, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method public M0(Ljava/lang/String;)V
    .locals 2

    if-eqz p1, :cond_1

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    const-string v1, ""

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N0(Ljava/lang/String;Ljava/util/Map;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public N0(Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/AnalyticsManager;->J(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public O0(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v0

    sget-object v1, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->FCM:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    invoke-virtual {v0, p1, v1, p2}, Lcom/clevertap/android/sdk/pushnotification/k;->G(Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;Z)V

    return-void
.end method

.method public P()Lcom/clevertap/android/sdk/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    return-object v0
.end method

.method public P0(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v0

    sget-object v1, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->HPS:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    invoke-virtual {v0, p1, v1, p2}, Lcom/clevertap/android/sdk/pushnotification/k;->G(Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;Z)V

    return-void
.end method

.method public Q(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->l()Lcom/clevertap/android/sdk/b0;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/b0;->r(Ljava/lang/String;)Lcom/clevertap/android/sdk/events/b;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/events/b;->a()I

    move-result p1

    return p1

    :cond_0
    const/4 p1, -0x1

    return p1
.end method

.method public Q0(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->c0(Ljava/lang/String;)Lcom/clevertap/android/sdk/inbox/i;

    move-result-object p1

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Lcom/clevertap/android/sdk/AnalyticsManager;->L(ZLcom/clevertap/android/sdk/inbox/i;Landroid/os/Bundle;)V

    return-void
.end method

.method public R0(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->c0(Ljava/lang/String;)Lcom/clevertap/android/sdk/inbox/i;

    move-result-object p1

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Lcom/clevertap/android/sdk/AnalyticsManager;->L(ZLcom/clevertap/android/sdk/inbox/i;Landroid/os/Bundle;)V

    return-void
.end method

.method public declared-synchronized S0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/AnalyticsManager;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public T0(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/AnalyticsManager;->O(Landroid/os/Bundle;)V

    return-void
.end method

.method public U0(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/AnalyticsManager;->P(Landroid/os/Bundle;)V

    return-void
.end method

.method public V0(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/AnalyticsManager;->Q(Ljava/util/Map;)V

    return-void
.end method

.method public W(Ljava/lang/String;)Lcom/clevertap/android/sdk/events/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->l()Lcom/clevertap/android/sdk/b0;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/b0;->r(Ljava/lang/String;)Lcom/clevertap/android/sdk/events/b;

    move-result-object p1

    return-object p1
.end method

.method public W0(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v0

    sget-object v1, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->XPS:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    invoke-virtual {v0, p1, v1, p2}, Lcom/clevertap/android/sdk/pushnotification/k;->G(Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;Z)V

    return-void
.end method

.method public X(Ljava/lang/String;)Lcom/clevertap/android/sdk/displayunits/c/a;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->c()Lcom/clevertap/android/sdk/displayunits/a;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->c()Lcom/clevertap/android/sdk/displayunits/a;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/displayunits/a;->b(Ljava/lang/String;)Lcom/clevertap/android/sdk/displayunits/c/a;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "DisplayUnit : Failed to get Display Unit for id: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public X0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->h()Lcom/clevertap/android/sdk/s;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->q()Ljava/lang/String;

    move-result-object v0

    if-eqz p1, :cond_1

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Screen changed to "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->h()Lcom/clevertap/android/sdk/s;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/s;->M(Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/clevertap/android/sdk/AnalyticsManager;->R(Lorg/json/JSONObject;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public Y(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->l()Lcom/clevertap/android/sdk/b0;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/b0;->r(Ljava/lang/String;)Lcom/clevertap/android/sdk/events/b;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/events/b;->b()I

    move-result p1

    return p1

    :cond_0
    const/4 p1, -0x1

    return p1
.end method

.method public Y0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    if-eqz p2, :cond_1

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-direct {v0, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {p0, p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->Z0(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-void

    .line 3
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/clevertap/android/sdk/AnalyticsManager;->f(Ljava/lang/String;)V

    return-void
.end method

.method public Z0(Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/AnalyticsManager;->S(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-void
.end method

.method public a(Lcom/clevertap/android/sdk/inbox/CTInboxActivity;Lcom/clevertap/android/sdk/inbox/i;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object p1

    invoke-static {p1}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object p1

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object p1

    .line 2
    new-instance v0, Lcom/clevertap/android/sdk/CleverTapAPI$c;

    invoke-direct {v0, p0, p2, p3}, Lcom/clevertap/android/sdk/CleverTapAPI$c;-><init>(Lcom/clevertap/android/sdk/CleverTapAPI;Lcom/clevertap/android/sdk/inbox/i;Landroid/os/Bundle;)V

    const-string p2, "handleMessageDidShow"

    invoke-virtual {p1, p2, v0}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method public a0()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/clevertap/android/sdk/events/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->l()Lcom/clevertap/android/sdk/b0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->a:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/b0;->s(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public a1(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/AnalyticsManager;->T(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/clevertap/android/sdk/inbox/CTInboxActivity;Lcom/clevertap/android/sdk/inbox/i;Landroid/os/Bundle;Ljava/util/HashMap;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/clevertap/android/sdk/inbox/CTInboxActivity;",
            "Lcom/clevertap/android/sdk/inbox/i;",
            "Landroid/os/Bundle;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p1, v0, p2, p3}, Lcom/clevertap/android/sdk/AnalyticsManager;->L(ZLcom/clevertap/android/sdk/inbox/i;Landroid/os/Bundle;)V

    if-eqz p4, :cond_0

    .line 2
    invoke-virtual {p4}, Ljava/util/HashMap;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->c:Ljava/lang/ref/WeakReference;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->c:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/clevertap/android/sdk/a0;

    invoke-interface {p1, p4}, Lcom/clevertap/android/sdk/a0;->onInboxButtonClick(Ljava/util/HashMap;)V

    :cond_0
    return-void
.end method

.method public b0()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->d()Lcom/clevertap/android/sdk/j;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->b()Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inbox/g;->g()I

    move-result v1

    monitor-exit v0

    return v1

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Notification Inbox not initialized"

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v1, -0x1

    .line 5
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public b1(Lcom/clevertap/android/sdk/pushnotification/f;Landroid/content/Context;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/pushnotification/k;->Y(Lcom/clevertap/android/sdk/pushnotification/f;)V

    if-eqz p3, :cond_0

    const-string p1, "notificationId"

    .line 2
    invoke-virtual {p3, p1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v0

    invoke-virtual {p3, p1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result p1

    invoke-virtual {v0, p2, p3, p1}, Lcom/clevertap/android/sdk/pushnotification/k;->b(Landroid/content/Context;Landroid/os/Bundle;I)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/t;->o()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object p1

    const/16 v0, -0x3e8

    invoke-virtual {p1, p2, p3, v0}, Lcom/clevertap/android/sdk/pushnotification/k;->b(Landroid/content/Context;Landroid/os/Bundle;I)V

    :goto_0
    return-void
.end method

.method public c0(Ljava/lang/String;)Lcom/clevertap/android/sdk/inbox/i;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->d()Lcom/clevertap/android/sdk/j;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->b()Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v1

    .line 4
    invoke-virtual {v1, p1}, Lcom/clevertap/android/sdk/inbox/g;->j(Ljava/lang/String;)Lcom/clevertap/android/sdk/inbox/m;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 5
    new-instance v2, Lcom/clevertap/android/sdk/inbox/i;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/m;->v()Lorg/json/JSONObject;

    move-result-object p1

    invoke-direct {v2, p1}, Lcom/clevertap/android/sdk/inbox/i;-><init>(Lorg/json/JSONObject;)V

    :cond_0
    monitor-exit v0

    return-object v2

    .line 6
    :cond_1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Notification Inbox not initialized"

    invoke-virtual {p1, v1, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    monitor-exit v0

    return-object v2

    :catchall_0
    move-exception p1

    .line 8
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public c1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->P()Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Resuming InApp Notifications..."

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->P()Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->k()Lcom/clevertap/android/sdk/inapp/InAppController;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/inapp/InAppController;->u()V

    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "CleverTap instance is set for Analytics only! Cannot resume InApp Notifications."

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public d0()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->d()Lcom/clevertap/android/sdk/j;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->b()Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inbox/g;->o()I

    move-result v1

    monitor-exit v0

    return v1

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Notification Inbox not initialized"

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v1, -0x1

    .line 5
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public e0(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->l()Lcom/clevertap/android/sdk/b0;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/b0;->r(Ljava/lang/String;)Lcom/clevertap/android/sdk/events/b;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/events/b;->c()I

    move-result p1

    return p1

    :cond_0
    const/4 p1, -0x1

    return p1
.end method

.method public f1(Lcom/clevertap/android/sdk/g;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/d;->q(Lcom/clevertap/android/sdk/g;)V

    return-void
.end method

.method public g1(Lcom/clevertap/android/sdk/h;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/d;->t(Lcom/clevertap/android/sdk/h;)V

    return-void
.end method

.method public h(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    if-eqz p2, :cond_1

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-direct {v0, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {p0, p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->i(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-void

    .line 3
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/clevertap/android/sdk/AnalyticsManager;->f(Ljava/lang/String;)V

    return-void
.end method

.method public h0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->p()Lcom/clevertap/android/sdk/f0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/f0;->d()I

    move-result v0

    return v0
.end method

.method public h1(Lcom/clevertap/android/sdk/product_config/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/d;->v(Lcom/clevertap/android/sdk/product_config/c;)V

    return-void
.end method

.method public i(Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/AnalyticsManager;->x(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-void
.end method

.method public i0(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->u()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->l()Lcom/clevertap/android/sdk/b0;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/b0;->w(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public i1(Lcom/clevertap/android/sdk/pushnotification/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/d;->w(Lcom/clevertap/android/sdk/pushnotification/a;)V

    return-void
.end method

.method public j0()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/clevertap/android/sdk/s;->e()I

    move-result v0

    return v0
.end method

.method j1(Lcom/clevertap/android/sdk/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    return-void
.end method

.method public k0()Lcom/clevertap/android/sdk/h0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/d;->l()Lcom/clevertap/android/sdk/h0;

    move-result-object v0

    return-object v0
.end method

.method public l0()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->h()Lcom/clevertap/android/sdk/s;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->j()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, -0x1

    return v0

    .line 2
    :cond_0
    invoke-static {}, Lcom/clevertap/android/sdk/j0;->p()I

    move-result v1

    sub-int/2addr v1, v0

    return v1
.end method

.method public l1(Lcom/clevertap/android/sdk/displayunits/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/d;->o(Lcom/clevertap/android/sdk/displayunits/b;)V

    return-void
.end method

.method public m0()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->l()Lcom/clevertap/android/sdk/b0;

    move-result-object v0

    const-string v1, "App Launched"

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/b0;->r(Ljava/lang/String;)Lcom/clevertap/android/sdk/events/b;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/events/b;->a()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public m1(Lcom/clevertap/android/sdk/y;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/d;->r(Lcom/clevertap/android/sdk/y;)V

    return-void
.end method

.method public n0()Lcom/clevertap/android/sdk/i0;
    .locals 2

    .line 1
    new-instance v0, Lcom/clevertap/android/sdk/i0;

    invoke-direct {v0}, Lcom/clevertap/android/sdk/i0;-><init>()V

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->h()Lcom/clevertap/android/sdk/s;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/s;->r()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/i0;->f(Ljava/lang/String;)V

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->h()Lcom/clevertap/android/sdk/s;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/s;->o()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/i0;->e(Ljava/lang/String;)V

    .line 4
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->h()Lcom/clevertap/android/sdk/s;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/s;->g()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/i0;->d(Ljava/lang/String;)V

    return-object v0
.end method

.method public n1(Lcom/clevertap/android/sdk/z;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/d;->s(Lcom/clevertap/android/sdk/z;)V

    return-void
.end method

.method public o0()Ljava/util/ArrayList;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/clevertap/android/sdk/inbox/i;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->d()Lcom/clevertap/android/sdk/j;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/j;->b()Ljava/lang/Object;

    move-result-object v1

    monitor-enter v1

    .line 3
    :try_start_0
    iget-object v2, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 4
    iget-object v2, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    .line 5
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/inbox/g;->l()Ljava/util/ArrayList;

    move-result-object v2

    .line 6
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/clevertap/android/sdk/inbox/m;

    .line 7
    new-instance v4, Lcom/clevertap/android/sdk/inbox/i;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/inbox/m;->v()Lorg/json/JSONObject;

    move-result-object v3

    invoke-direct {v4, v3}, Lcom/clevertap/android/sdk/inbox/i;-><init>(Lorg/json/JSONObject;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    monitor-exit v1

    return-object v0

    .line 9
    :cond_1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v3

    const-string v4, "Notification Inbox not initialized"

    invoke-virtual {v2, v3, v4}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    monitor-exit v1

    return-object v0

    :catchall_0
    move-exception v0

    .line 11
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public o1(Lcom/clevertap/android/sdk/a0;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->c:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public p1(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/u;->c0(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public q0(Ljava/lang/String;Ljava/lang/Number;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/AnalyticsManager;->D(Ljava/lang/String;Ljava/lang/Number;)V

    return-void
.end method

.method public q1(Landroid/location/Location;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->m()Lcom/clevertap/android/sdk/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/e;->a(Landroid/location/Location;)Ljava/util/concurrent/Future;

    return-void
.end method

.method public r0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->j()V

    return-void
.end method

.method public r1(Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/AnalyticsManager;->W(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-void
.end method

.method public s(Ljava/lang/String;Ljava/lang/Number;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/AnalyticsManager;->z(Ljava/lang/String;Ljava/lang/Number;)V

    return-void
.end method

.method public s1(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->h()Lcom/clevertap/android/sdk/s;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/s;->Y(Z)V

    if-eqz p1, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    .line 3
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v0

    const-string v1, "CleverTap Instance has been set to offline, won\'t send events queue"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    .line 5
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v0

    const-string v1, "CleverTap Instance has been set to online, sending events queue"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->D()V

    :goto_0
    return-void
.end method

.method public t(Lcom/clevertap/android/sdk/inbox/i;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/inbox/g;->h(Lcom/clevertap/android/sdk/inbox/i;)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Notification Inbox not initialized"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public t1(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/clevertap/android/sdk/CleverTapAPI$d;

    invoke-direct {v1, p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI$d;-><init>(Lcom/clevertap/android/sdk/CleverTapAPI;Z)V

    const-string p1, "setOptOut"

    invoke-virtual {v0, p1, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method public u(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->c0(Ljava/lang/String;)Lcom/clevertap/android/sdk/inbox/i;

    move-result-object p1

    .line 2
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->t(Lcom/clevertap/android/sdk/inbox/i;)V

    return-void
.end method

.method public u1(Lcom/clevertap/android/sdk/h0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/d;->x(Lcom/clevertap/android/sdk/h0;)V

    return-void
.end method

.method public v1(Lcom/clevertap/android/sdk/i;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->d()Lcom/clevertap/android/sdk/j;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->b()Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v1

    if-nez v1, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Notification Inbox not initialized"

    invoke-virtual {p1, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    monitor-exit v0

    return-void

    .line 5
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    new-instance v0, Lcom/clevertap/android/sdk/i;

    invoke-direct {v0, p1}, Lcom/clevertap/android/sdk/i;-><init>(Lcom/clevertap/android/sdk/i;)V

    .line 7
    new-instance p1, Landroid/content/Intent;

    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->a:Landroid/content/Context;

    const-class v2, Lcom/clevertap/android/sdk/inbox/CTInboxActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "styleConfig"

    .line 8
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 9
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v1, "config"

    .line 10
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N()Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    const-string v1, "configBundle"

    .line 11
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 12
    :try_start_1
    invoke-static {}, Lcom/clevertap/android/sdk/s;->h()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    const-string p1, "Displaying Notification Inbox"

    .line 14
    invoke-static {p1}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    goto :goto_0

    .line 15
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Current activity reference not found"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    const-string v0, "Please verify the integration of your app. It is not setup to support Notification Inbox yet."

    .line 16
    invoke-static {v0, p1}, Lcom/clevertap/android/sdk/d0;->q(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void

    :catchall_1
    move-exception p1

    .line 17
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1
.end method

.method public w1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->P()Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Suspending InApp Notifications..."

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Please Note - InApp Notifications will be suspended till resumeInAppNotifications() is not called again"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->P()Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->k()Lcom/clevertap/android/sdk/inapp/InAppController;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/inapp/InAppController;->y()V

    goto :goto_0

    .line 5
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "CleverTap instance is set for Analytics only! Cannot suspend InApp Notifications."

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method x(Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    const-string v2, ":async_deviceID"

    if-nez v1, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ControllerManager not set yet! Returning from deviceIDCreated()"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v1

    if-nez v1, :cond_1

    .line 5
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Initializing InAppFC after Device ID Created = "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    new-instance v3, Lcom/clevertap/android/sdk/x;

    iget-object v4, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->a:Landroid/content/Context;

    iget-object v5, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    .line 7
    invoke-virtual {v5}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v5

    invoke-direct {v3, v4, v5, p1}, Lcom/clevertap/android/sdk/x;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Lcom/clevertap/android/sdk/r;->p(Lcom/clevertap/android/sdk/x;)V

    .line 8
    :cond_1
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->d()Lcom/clevertap/android/sdk/k0/a;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 10
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/k0/a;->k()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 11
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Initializing Feature Flags after Device ID Created = "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v4, v5}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    invoke-virtual {v1, p1}, Lcom/clevertap/android/sdk/k0/a;->q(Ljava/lang/String;)V

    .line 13
    :cond_2
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    .line 14
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->f()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 15
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->s()Lcom/clevertap/android/sdk/product_config/d;

    move-result-object v3

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/product_config/d;->g()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 16
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Initializing Product Config after Device ID Created = "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v4, v5}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    invoke-virtual {v1, p1}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->I(Ljava/lang/String;)V

    .line 18
    :cond_3
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Got device id from DeviceInfo, notifying user profile initialized to SyncListener"

    invoke-virtual {v1, v0, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/d;->n(Ljava/lang/String;)V

    .line 20
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/d;->h()Lcom/clevertap/android/sdk/l0/d;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 21
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->e()Lcom/clevertap/android/sdk/d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/d;->h()Lcom/clevertap/android/sdk/l0/d;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/clevertap/android/sdk/l0/d;->a(Ljava/lang/String;)V

    :cond_4
    return-void
.end method

.method public x0(Lcom/clevertap/android/sdk/inbox/i;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/inbox/g;->m(Lcom/clevertap/android/sdk/inbox/i;)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Notification Inbox not initialized"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public y()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI;->b:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/n;->c(Z)V

    return-void
.end method

.method public y0(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->c0(Ljava/lang/String;)Lcom/clevertap/android/sdk/inbox/i;

    move-result-object p1

    .line 2
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->x0(Lcom/clevertap/android/sdk/inbox/i;)V

    return-void
.end method

.method public z()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->P()Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Discarding InApp Notifications..."

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Please Note - InApp Notifications will be dropped till resumeInAppNotifications() is not called again"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->P()Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->k()Lcom/clevertap/android/sdk/inapp/InAppController;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/inapp/InAppController;->q()V

    goto :goto_0

    .line 5
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->O()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v1

    const-string v2, "CleverTap instance is set for Analytics only! Cannot discard InApp Notifications."

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method
