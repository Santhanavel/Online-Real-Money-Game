.class Lcom/clevertap/android/sdk/a;
.super Ljava/lang/Object;
.source "ActivityLifeCycleManager.java"


# instance fields
.field private final a:Lcom/clevertap/android/sdk/AnalyticsManager;

.field private final b:Lcom/clevertap/android/sdk/events/a;

.field private final c:Lcom/clevertap/android/sdk/d;

.field private final d:Lcom/clevertap/android/sdk/n;

.field private final e:Landroid/content/Context;

.field private final f:Lcom/clevertap/android/sdk/s;

.field private final g:Lcom/clevertap/android/sdk/inapp/InAppController;

.field private final h:Lcom/clevertap/android/sdk/pushnotification/k;

.field private final i:Lcom/clevertap/android/sdk/f0;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/AnalyticsManager;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/f0;Lcom/clevertap/android/sdk/pushnotification/k;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/inapp/InAppController;Lcom/clevertap/android/sdk/events/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/a;->e:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    .line 4
    iput-object p3, p0, Lcom/clevertap/android/sdk/a;->a:Lcom/clevertap/android/sdk/AnalyticsManager;

    .line 5
    iput-object p4, p0, Lcom/clevertap/android/sdk/a;->f:Lcom/clevertap/android/sdk/s;

    .line 6
    iput-object p5, p0, Lcom/clevertap/android/sdk/a;->i:Lcom/clevertap/android/sdk/f0;

    .line 7
    iput-object p6, p0, Lcom/clevertap/android/sdk/a;->h:Lcom/clevertap/android/sdk/pushnotification/k;

    .line 8
    iput-object p7, p0, Lcom/clevertap/android/sdk/a;->c:Lcom/clevertap/android/sdk/d;

    .line 9
    iput-object p8, p0, Lcom/clevertap/android/sdk/a;->g:Lcom/clevertap/android/sdk/inapp/InAppController;

    .line 10
    iput-object p9, p0, Lcom/clevertap/android/sdk/a;->b:Lcom/clevertap/android/sdk/events/a;

    return-void
.end method

.method static synthetic a(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/a;->f:Lcom/clevertap/android/sdk/s;

    return-object p0
.end method

.method static synthetic b(Lcom/clevertap/android/sdk/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/a;->g()V

    return-void
.end method

.method static synthetic c(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/AnalyticsManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/a;->a:Lcom/clevertap/android/sdk/AnalyticsManager;

    return-object p0
.end method

.method static synthetic d(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    return-object p0
.end method

.method private g()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Starting to handle install referrer"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lcom/android/installreferrer/api/InstallReferrerClient;->newBuilder(Landroid/content/Context;)Lcom/android/installreferrer/api/InstallReferrerClient$Builder;

    move-result-object v0

    invoke-virtual {v0}, Lcom/android/installreferrer/api/InstallReferrerClient$Builder;->build()Lcom/android/installreferrer/api/InstallReferrerClient;

    move-result-object v0

    .line 3
    new-instance v1, Lcom/clevertap/android/sdk/a$b;

    invoke-direct {v1, p0, v0}, Lcom/clevertap/android/sdk/a$b;-><init>(Lcom/clevertap/android/sdk/a;Lcom/android/installreferrer/api/InstallReferrerClient;)V

    invoke-virtual {v0, v1}, Lcom/android/installreferrer/api/InstallReferrerClient;->startConnection(Lcom/android/installreferrer/api/InstallReferrerStateListener;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 4
    iget-object v1, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Google Play Install Referrer\'s InstallReferrerClient Class not found - "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " \n Please add implementation \'com.android.installreferrer:installreferrer:2.1\' to your build.gradle"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 6
    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public e()V
    .locals 5

    const/4 v0, 0x0

    .line 1
    invoke-static {v0}, Lcom/clevertap/android/sdk/s;->G(Z)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->i:Lcom/clevertap/android/sdk/f0;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/f0;->f(J)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "App in background"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    long-to-int v1, v0

    .line 5
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->t()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->e:Landroid/content/Context;

    iget-object v2, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    const-string v3, "sexe"

    .line 7
    invoke-static {v2, v3}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 8
    invoke-static {v0, v2, v1}, Lcom/clevertap/android/sdk/g0;->o(Landroid/content/Context;Ljava/lang/String;I)V

    .line 9
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v2, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Updated session time: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 10
    iget-object v1, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    .line 11
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Failed to update session time time: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    :goto_0
    return-void
.end method

.method public f(Landroid/app/Activity;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "App in foreground"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->i:Lcom/clevertap/android/sdk/f0;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/f0;->a()V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->w()Z

    move-result v0

    if-nez v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->a:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/AnalyticsManager;->E()V

    .line 5
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->a:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/AnalyticsManager;->a()V

    .line 6
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->h:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/pushnotification/k;->N()V

    .line 7
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 8
    new-instance v1, Lcom/clevertap/android/sdk/a$a;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/a$a;-><init>(Lcom/clevertap/android/sdk/a;)V

    const-string v2, "HandlingInstallReferrer"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    .line 9
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->c:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/d;->e()Lcom/clevertap/android/sdk/w;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->c:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/d;->e()Lcom/clevertap/android/sdk/w;

    move-result-object v0

    invoke-interface {v0}, Lcom/clevertap/android/sdk/w;->a()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 11
    :catch_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to trigger location"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :catch_1
    move-exception v0

    .line 12
    iget-object v1, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/IllegalStateException;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->b:Lcom/clevertap/android/sdk/events/a;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/events/a;->e()V

    .line 14
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->g:Lcom/clevertap/android/sdk/inapp/InAppController;

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/inapp/InAppController;->n(Landroid/app/Activity;)V

    .line 15
    iget-object v0, p0, Lcom/clevertap/android/sdk/a;->g:Lcom/clevertap/android/sdk/inapp/InAppController;

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/inapp/InAppController;->o(Landroid/app/Activity;)V

    return-void
.end method

.method public h(Landroid/os/Bundle;Landroid/net/Uri;Ljava/lang/String;)V
    .locals 2

    const/4 v0, 0x0

    if-nez p3, :cond_0

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->s()Z

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/a;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_2

    :cond_1
    const/4 p3, 0x1

    goto :goto_0

    :cond_2
    const/4 p3, 0x0

    :goto_0
    if-eqz p3, :cond_4

    if-eqz p1, :cond_3

    .line 2
    invoke-virtual {p1}, Landroid/os/Bundle;->isEmpty()Z

    move-result p3

    if-nez p3, :cond_3

    const-string p3, "wzrk_pn"

    .line 3
    invoke-virtual {p1, p3}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result p3

    if-eqz p3, :cond_3

    .line 4
    iget-object p3, p0, Lcom/clevertap/android/sdk/a;->a:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-virtual {p3, p1}, Lcom/clevertap/android/sdk/AnalyticsManager;->O(Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_3
    if-eqz p2, :cond_4

    .line 5
    :try_start_1
    iget-object p1, p0, Lcom/clevertap/android/sdk/a;->a:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-virtual {p1, p2, v0}, Lcom/clevertap/android/sdk/AnalyticsManager;->G(Landroid/net/Uri;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_0
    move-exception p1

    .line 6
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Throwable - "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    :catchall_1
    :cond_4
    :goto_1
    return-void
.end method
