.class final Lme/furtado/smsretriever/b;
.super Ljava/lang/Object;
.source "PhoneNumberHelper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lme/furtado/smsretriever/b$c;
    }
.end annotation


# instance fields
.field private a:Lcom/google/android/gms/common/api/d;

.field private b:Lcom/facebook/react/bridge/Promise;

.field private c:Lme/furtado/smsretriever/b$c;

.field private final d:Lcom/google/android/gms/common/api/d$b;

.field private final e:Lcom/facebook/react/bridge/ActivityEventListener;


# direct methods
.method constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lme/furtado/smsretriever/b$a;

    invoke-direct {v0, p0}, Lme/furtado/smsretriever/b$a;-><init>(Lme/furtado/smsretriever/b;)V

    iput-object v0, p0, Lme/furtado/smsretriever/b;->d:Lcom/google/android/gms/common/api/d$b;

    .line 3
    new-instance v0, Lme/furtado/smsretriever/b$b;

    invoke-direct {v0, p0}, Lme/furtado/smsretriever/b$b;-><init>(Lme/furtado/smsretriever/b;)V

    iput-object v0, p0, Lme/furtado/smsretriever/b;->e:Lcom/facebook/react/bridge/ActivityEventListener;

    return-void
.end method

.method static synthetic a(Lme/furtado/smsretriever/b;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lme/furtado/smsretriever/b;->g(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic b(Lme/furtado/smsretriever/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lme/furtado/smsretriever/b;->d()V

    return-void
.end method

.method static synthetic c(Lme/furtado/smsretriever/b;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lme/furtado/smsretriever/b;->h(Ljava/lang/Object;)V

    return-void
.end method

.method private d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lme/furtado/smsretriever/b;->c:Lme/furtado/smsretriever/b$c;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0}, Lme/furtado/smsretriever/b$c;->a()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lme/furtado/smsretriever/b;->c:Lme/furtado/smsretriever/b$c;

    :cond_0
    return-void
.end method

.method private f(Landroid/content/Context;)Lcom/google/android/gms/common/api/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lme/furtado/smsretriever/b;->a:Lcom/google/android/gms/common/api/d;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/google/android/gms/common/api/d$a;

    invoke-direct {v0, p1}, Lcom/google/android/gms/common/api/d$a;-><init>(Landroid/content/Context;)V

    .line 3
    iget-object p1, p0, Lme/furtado/smsretriever/b;->d:Lcom/google/android/gms/common/api/d$b;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/common/api/d$a;->b(Lcom/google/android/gms/common/api/d$b;)Lcom/google/android/gms/common/api/d$a;

    .line 4
    sget-object p1, Lcom/google/android/gms/auth/api/a;->a:Lcom/google/android/gms/common/api/a;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/common/api/d$a;->a(Lcom/google/android/gms/common/api/a;)Lcom/google/android/gms/common/api/d$a;

    .line 5
    invoke-virtual {v0}, Lcom/google/android/gms/common/api/d$a;->c()Lcom/google/android/gms/common/api/d;

    move-result-object p1

    iput-object p1, p0, Lme/furtado/smsretriever/b;->a:Lcom/google/android/gms/common/api/d;

    .line 6
    :cond_0
    iget-object p1, p0, Lme/furtado/smsretriever/b;->a:Lcom/google/android/gms/common/api/d;

    invoke-virtual {p1}, Lcom/google/android/gms/common/api/d;->m()Z

    move-result p1

    if-nez p1, :cond_1

    .line 7
    iget-object p1, p0, Lme/furtado/smsretriever/b;->a:Lcom/google/android/gms/common/api/d;

    invoke-virtual {p1}, Lcom/google/android/gms/common/api/d;->d()V

    .line 8
    :cond_1
    iget-object p1, p0, Lme/furtado/smsretriever/b;->a:Lcom/google/android/gms/common/api/d;

    return-object p1
.end method

.method private g(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lme/furtado/smsretriever/b;->b:Lcom/facebook/react/bridge/Promise;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0, p1, p2}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lme/furtado/smsretriever/b;->b:Lcom/facebook/react/bridge/Promise;

    :cond_0
    return-void
.end method

.method private h(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lme/furtado/smsretriever/b;->b:Lcom/facebook/react/bridge/Promise;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lme/furtado/smsretriever/b;->b:Lcom/facebook/react/bridge/Promise;

    :cond_0
    return-void
.end method


# virtual methods
.method e()Lcom/facebook/react/bridge/ActivityEventListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lme/furtado/smsretriever/b;->e:Lcom/facebook/react/bridge/ActivityEventListener;

    return-object v0
.end method

.method i(Landroid/content/Context;Landroid/app/Activity;Lcom/facebook/react/bridge/Promise;)V
    .locals 7

    if-nez p3, :cond_0

    .line 1
    invoke-direct {p0}, Lme/furtado/smsretriever/b;->d()V

    return-void

    .line 2
    :cond_0
    iput-object p3, p0, Lme/furtado/smsretriever/b;->b:Lcom/facebook/react/bridge/Promise;

    .line 3
    invoke-static {p1}, Lme/furtado/smsretriever/a;->b(Landroid/content/Context;)Z

    move-result p3

    if-nez p3, :cond_1

    const-string p1, "UNAVAILABLE_ERROR_TYPE"

    const-string p2, "Google Play Services is not available."

    .line 4
    invoke-direct {p0, p1, p2}, Lme/furtado/smsretriever/b;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Lme/furtado/smsretriever/b;->d()V

    return-void

    .line 6
    :cond_1
    invoke-static {p1}, Lme/furtado/smsretriever/a;->a(Landroid/content/Context;)Z

    move-result p3

    if-nez p3, :cond_2

    const-string p1, "UNSUPORTED_VERSION_ERROR_TYPE"

    const-string p2, "The device version of Google Play Services is not supported."

    .line 7
    invoke-direct {p0, p1, p2}, Lme/furtado/smsretriever/b;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    invoke-direct {p0}, Lme/furtado/smsretriever/b;->d()V

    return-void

    :cond_2
    if-nez p2, :cond_3

    const-string p1, "ACTIVITY_NULL_ERROR_TYPE"

    const-string p2, "Activity is null."

    .line 9
    invoke-direct {p0, p1, p2}, Lme/furtado/smsretriever/b;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    invoke-direct {p0}, Lme/furtado/smsretriever/b;->d()V

    return-void

    .line 11
    :cond_3
    new-instance p3, Lcom/google/android/gms/auth/api/credentials/HintRequest$a;

    invoke-direct {p3}, Lcom/google/android/gms/auth/api/credentials/HintRequest$a;-><init>()V

    const/4 v0, 0x1

    .line 12
    invoke-virtual {p3, v0}, Lcom/google/android/gms/auth/api/credentials/HintRequest$a;->b(Z)Lcom/google/android/gms/auth/api/credentials/HintRequest$a;

    .line 13
    invoke-virtual {p3}, Lcom/google/android/gms/auth/api/credentials/HintRequest$a;->a()Lcom/google/android/gms/auth/api/credentials/HintRequest;

    move-result-object p3

    .line 14
    invoke-direct {p0, p1}, Lme/furtado/smsretriever/b;->f(Landroid/content/Context;)Lcom/google/android/gms/common/api/d;

    move-result-object p1

    .line 15
    sget-object v0, Lcom/google/android/gms/auth/api/a;->c:Lcom/google/android/gms/auth/api/credentials/a;

    .line 16
    invoke-interface {v0, p1, p3}, Lcom/google/android/gms/auth/api/credentials/a;->a(Lcom/google/android/gms/common/api/d;Lcom/google/android/gms/auth/api/credentials/HintRequest;)Landroid/app/PendingIntent;

    move-result-object p3

    .line 17
    :try_start_0
    invoke-virtual {p3}, Landroid/app/PendingIntent;->getIntentSender()Landroid/content/IntentSender;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p2

    invoke-virtual/range {v0 .. v6}, Landroid/app/Activity;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;III)V
    :try_end_0
    .catch Landroid/content/IntentSender$SendIntentException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    invoke-virtual {p1}, Lcom/google/android/gms/common/api/d;->m()Z

    move-result p2

    if-eqz p2, :cond_4

    .line 19
    :goto_0
    invoke-virtual {p1}, Lcom/google/android/gms/common/api/d;->e()V

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_2

    :catch_0
    :try_start_1
    const-string p2, "SEND_INTENT_ERROR_TYPE"

    const-string p3, "There was an error trying to send intent."

    .line 20
    invoke-direct {p0, p2, p3}, Lme/furtado/smsretriever/b;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    invoke-direct {p0}, Lme/furtado/smsretriever/b;->d()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    invoke-virtual {p1}, Lcom/google/android/gms/common/api/d;->m()Z

    move-result p2

    if-eqz p2, :cond_4

    goto :goto_0

    :cond_4
    :goto_1
    return-void

    :goto_2
    invoke-virtual {p1}, Lcom/google/android/gms/common/api/d;->m()Z

    move-result p3

    if-eqz p3, :cond_5

    .line 23
    invoke-virtual {p1}, Lcom/google/android/gms/common/api/d;->e()V

    .line 24
    :cond_5
    throw p2
.end method

.method j(Lme/furtado/smsretriever/b$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lme/furtado/smsretriever/b;->c:Lme/furtado/smsretriever/b$c;

    return-void
.end method
