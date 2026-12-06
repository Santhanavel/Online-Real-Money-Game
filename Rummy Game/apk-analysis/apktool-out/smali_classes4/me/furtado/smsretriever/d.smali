.class final Lme/furtado/smsretriever/d;
.super Ljava/lang/Object;
.source "SmsHelper.java"


# instance fields
.field private final a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field private b:Landroid/content/BroadcastReceiver;

.field private c:Lcom/facebook/react/bridge/Promise;

.field private final d:Lcom/google/android/gms/tasks/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/tasks/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Lcom/google/android/gms/tasks/c;


# direct methods
.method constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lme/furtado/smsretriever/d$a;

    invoke-direct {v0, p0}, Lme/furtado/smsretriever/d$a;-><init>(Lme/furtado/smsretriever/d;)V

    iput-object v0, p0, Lme/furtado/smsretriever/d;->d:Lcom/google/android/gms/tasks/d;

    .line 3
    new-instance v0, Lme/furtado/smsretriever/d$b;

    invoke-direct {v0, p0}, Lme/furtado/smsretriever/d$b;-><init>(Lme/furtado/smsretriever/d;)V

    iput-object v0, p0, Lme/furtado/smsretriever/d;->e:Lcom/google/android/gms/tasks/c;

    .line 4
    iput-object p1, p0, Lme/furtado/smsretriever/d;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    return-void
.end method

.method static synthetic a(Lme/furtado/smsretriever/d;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lme/furtado/smsretriever/d;->h()Z

    move-result p0

    return p0
.end method

.method static synthetic b(Lme/furtado/smsretriever/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lme/furtado/smsretriever/d;->f(Ljava/lang/Object;)V

    return-void
.end method

.method static synthetic c(Lme/furtado/smsretriever/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lme/furtado/smsretriever/d;->i()V

    return-void
.end method

.method static synthetic d(Lme/furtado/smsretriever/d;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lme/furtado/smsretriever/d;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private e(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lme/furtado/smsretriever/d;->c:Lcom/facebook/react/bridge/Promise;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0, p1, p2}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lme/furtado/smsretriever/d;->c:Lcom/facebook/react/bridge/Promise;

    :cond_0
    return-void
.end method

.method private f(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lme/furtado/smsretriever/d;->c:Lcom/facebook/react/bridge/Promise;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lme/furtado/smsretriever/d;->c:Lcom/facebook/react/bridge/Promise;

    :cond_0
    return-void
.end method

.method private h()Z
    .locals 3

    .line 1
    new-instance v0, Lme/furtado/smsretriever/SmsBroadcastReceiver;

    iget-object v1, p0, Lme/furtado/smsretriever/d;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-direct {v0, v1}, Lme/furtado/smsretriever/SmsBroadcastReceiver;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object v0, p0, Lme/furtado/smsretriever/d;->b:Landroid/content/BroadcastReceiver;

    .line 2
    new-instance v0, Landroid/content/IntentFilter;

    const-string v1, "com.google.android.gms.auth.api.phone.SMS_RETRIEVED"

    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 3
    :try_start_0
    iget-object v1, p0, Lme/furtado/smsretriever/d;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v2, p0, Lme/furtado/smsretriever/d;->b:Landroid/content/BroadcastReceiver;

    invoke-virtual {v1, v2, v0}, Landroid/content/ContextWrapper;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v0, 0x1

    return v0

    :catch_0
    move-exception v0

    .line 4
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    const/4 v0, 0x0

    return v0
.end method

.method private i()V
    .locals 2

    .line 1
    iget-object v0, p0, Lme/furtado/smsretriever/d;->b:Landroid/content/BroadcastReceiver;

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    :try_start_0
    iget-object v1, p0, Lme/furtado/smsretriever/d;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v1, v0}, Landroid/content/ContextWrapper;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 3
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    :goto_0
    return-void
.end method


# virtual methods
.method g(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lme/furtado/smsretriever/d;->c:Lcom/facebook/react/bridge/Promise;

    .line 2
    iget-object p1, p0, Lme/furtado/smsretriever/d;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p1}, Lme/furtado/smsretriever/a;->b(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_0

    const-string p1, "UNAVAILABLE_ERROR_TYPE"

    const-string v0, "Google Play Services is not available."

    .line 3
    invoke-direct {p0, p1, v0}, Lme/furtado/smsretriever/d;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    iget-object p1, p0, Lme/furtado/smsretriever/d;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p1}, Lme/furtado/smsretriever/a;->a(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "UNSUPORTED_VERSION_ERROR_TYPE"

    const-string v0, "The device version of Google Play Services is not supported."

    .line 5
    invoke-direct {p0, p1, v0}, Lme/furtado/smsretriever/d;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 6
    :cond_1
    iget-object p1, p0, Lme/furtado/smsretriever/d;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p1}, Lcom/google/android/gms/auth/api/d/a;->b(Landroid/content/Context;)Lcom/google/android/gms/auth/api/d/b;

    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/google/android/gms/auth/api/d/b;->u()Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    .line 8
    iget-object v0, p0, Lme/furtado/smsretriever/d;->d:Lcom/google/android/gms/tasks/d;

    invoke-virtual {p1, v0}, Lcom/google/android/gms/tasks/Task;->h(Lcom/google/android/gms/tasks/d;)Lcom/google/android/gms/tasks/Task;

    .line 9
    iget-object v0, p0, Lme/furtado/smsretriever/d;->e:Lcom/google/android/gms/tasks/c;

    invoke-virtual {p1, v0}, Lcom/google/android/gms/tasks/Task;->e(Lcom/google/android/gms/tasks/c;)Lcom/google/android/gms/tasks/Task;

    return-void
.end method
