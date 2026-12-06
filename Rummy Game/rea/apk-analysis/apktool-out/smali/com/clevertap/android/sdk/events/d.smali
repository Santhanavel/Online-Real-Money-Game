.class public Lcom/clevertap/android/sdk/events/d;
.super Lcom/clevertap/android/sdk/events/a;
.source "EventQueueManager.java"

# interfaces
.implements Lcom/clevertap/android/sdk/v;


# instance fields
.field private a:Ljava/lang/Runnable;

.field private final b:Lcom/clevertap/android/sdk/db/a;

.field private final c:Lcom/clevertap/android/sdk/s;

.field private final d:Lcom/clevertap/android/sdk/n;

.field private final e:Landroid/content/Context;

.field private final f:Lcom/clevertap/android/sdk/j;

.field private final g:Lcom/clevertap/android/sdk/u;

.field private final h:Lcom/clevertap/android/sdk/events/c;

.field private final i:Lcom/clevertap/android/sdk/b0;

.field private final j:Lcom/clevertap/android/sdk/d0;

.field private k:Lcom/clevertap/android/sdk/m0/g;

.field private final l:Lcom/clevertap/android/sdk/task/e;

.field private final m:Lcom/clevertap/android/sdk/n0/a;

.field private final n:Lcom/clevertap/android/sdk/f0;

.field private final o:Lcom/clevertap/android/sdk/validation/d;

.field private p:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/db/a;Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/events/c;Lcom/clevertap/android/sdk/f0;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/task/e;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/validation/d;Lcom/clevertap/android/sdk/n0/b;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/j;Lcom/clevertap/android/sdk/b0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/events/a;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/clevertap/android/sdk/events/d;->a:Ljava/lang/Runnable;

    .line 3
    iput-object v0, p0, Lcom/clevertap/android/sdk/events/d;->p:Ljava/lang/Runnable;

    .line 4
    iput-object p1, p0, Lcom/clevertap/android/sdk/events/d;->b:Lcom/clevertap/android/sdk/db/a;

    .line 5
    iput-object p2, p0, Lcom/clevertap/android/sdk/events/d;->e:Landroid/content/Context;

    .line 6
    iput-object p3, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    .line 7
    iput-object p4, p0, Lcom/clevertap/android/sdk/events/d;->h:Lcom/clevertap/android/sdk/events/c;

    .line 8
    iput-object p5, p0, Lcom/clevertap/android/sdk/events/d;->n:Lcom/clevertap/android/sdk/f0;

    .line 9
    iput-object p7, p0, Lcom/clevertap/android/sdk/events/d;->l:Lcom/clevertap/android/sdk/task/e;

    .line 10
    iput-object p8, p0, Lcom/clevertap/android/sdk/events/d;->g:Lcom/clevertap/android/sdk/u;

    .line 11
    iput-object p9, p0, Lcom/clevertap/android/sdk/events/d;->o:Lcom/clevertap/android/sdk/validation/d;

    .line 12
    iput-object p10, p0, Lcom/clevertap/android/sdk/events/d;->m:Lcom/clevertap/android/sdk/n0/a;

    .line 13
    iput-object p13, p0, Lcom/clevertap/android/sdk/events/d;->i:Lcom/clevertap/android/sdk/b0;

    .line 14
    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/events/d;->j:Lcom/clevertap/android/sdk/d0;

    .line 15
    iput-object p11, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    .line 16
    iput-object p12, p0, Lcom/clevertap/android/sdk/events/d;->f:Lcom/clevertap/android/sdk/j;

    .line 17
    invoke-virtual {p6, p0}, Lcom/clevertap/android/sdk/d;->p(Lcom/clevertap/android/sdk/v;)V

    return-void
.end method

.method static synthetic g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    return-object p0
.end method

.method static synthetic h(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/events/d;->j:Lcom/clevertap/android/sdk/d0;

    return-object p0
.end method

.method static synthetic i(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n0/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/events/d;->m:Lcom/clevertap/android/sdk/n0/a;

    return-object p0
.end method

.method static synthetic j(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/events/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/events/d;->h:Lcom/clevertap/android/sdk/events/c;

    return-object p0
.end method

.method static synthetic k(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/f0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/events/d;->n:Lcom/clevertap/android/sdk/f0;

    return-object p0
.end method

.method static synthetic l(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/task/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/events/d;->l:Lcom/clevertap/android/sdk/task/e;

    return-object p0
.end method

.method private n(Lorg/json/JSONObject;Landroid/content/Context;)V
    .locals 3

    :try_start_0
    const-string v0, "mc"

    .line 1
    invoke-static {}, Lcom/clevertap/android/sdk/j0;->n()J

    move-result-wide v1

    invoke-virtual {p1, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :try_start_1
    const-string v0, "nt"

    .line 2
    invoke-static {p2}, Lcom/clevertap/android/sdk/j0;->l(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, v0, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    return-void
.end method

.method private o(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 2

    :try_start_0
    const-string v0, "type"

    .line 1
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "event"

    .line 2
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "App Launched"

    const-string v1, "evtName"

    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "pai"

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_0
    return-void
.end method

.method private q()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->g:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private v(Landroid/content/Context;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->p:Ljava/lang/Runnable;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/clevertap/android/sdk/events/d$f;

    invoke-direct {v0, p0, p1}, Lcom/clevertap/android/sdk/events/d$f;-><init>(Lcom/clevertap/android/sdk/events/d;Landroid/content/Context;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/events/d;->p:Ljava/lang/Runnable;

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/events/d;->l:Lcom/clevertap/android/sdk/task/e;

    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->p:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 4
    iget-object p1, p0, Lcom/clevertap/android/sdk/events/d;->l:Lcom/clevertap/android/sdk/task/e;

    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->p:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private y(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 1

    const/4 v0, 0x4

    if-ne p3, v0, :cond_0

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->i:Lcom/clevertap/android/sdk/b0;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/b0;->D(Landroid/content/Context;Lorg/json/JSONObject;I)V

    :cond_0
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/events/d;->w(Landroid/content/Context;)V

    return-void
.end method

.method public b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->e:Landroid/content/Context;

    sget-object v1, Lcom/clevertap/android/sdk/events/EventGroup;->REGULAR:Lcom/clevertap/android/sdk/events/EventGroup;

    invoke-virtual {p0, v0, v1}, Lcom/clevertap/android/sdk/events/d;->p(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V

    return-void
.end method

.method public c(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/clevertap/android/sdk/n0/b;->x(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    iget-object p1, p0, Lcom/clevertap/android/sdk/events/d;->j:Lcom/clevertap/android/sdk/d0;

    iget-object p2, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    const-string v0, "Network connectivity unavailable. Will retry later"

    invoke-virtual {p1, p2, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->D()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    iget-object p1, p0, Lcom/clevertap/android/sdk/events/d;->j:Lcom/clevertap/android/sdk/d0;

    iget-object p2, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    const-string v0, "CleverTap Instance has been set to offline, won\'t send events queue"

    invoke-virtual {p1, p2, v0}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->m:Lcom/clevertap/android/sdk/n0/a;

    invoke-virtual {v0, p2}, Lcom/clevertap/android/sdk/n0/a;->d(Lcom/clevertap/android/sdk/events/EventGroup;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->m:Lcom/clevertap/android/sdk/n0/a;

    new-instance v1, Lcom/clevertap/android/sdk/events/d$b;

    invoke-direct {v1, p0, p1, p2}, Lcom/clevertap/android/sdk/events/d$b;-><init>(Lcom/clevertap/android/sdk/events/d;Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V

    invoke-virtual {v0, p2, v1}, Lcom/clevertap/android/sdk/n0/a;->c(Lcom/clevertap/android/sdk/events/EventGroup;Ljava/lang/Runnable;)V

    goto :goto_0

    .line 7
    :cond_2
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Pushing Notification Viewed event onto queue DB flush"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->m:Lcom/clevertap/android/sdk/n0/a;

    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/n0/a;->a(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V

    :goto_0
    return-void
.end method

.method public d(Lorg/json/JSONObject;)V
    .locals 8

    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/events/d;->q()Ljava/lang/String;

    move-result-object v0

    .line 2
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {p1}, Lorg/json/JSONObject;->length()I

    move-result v2

    if-lez v2, :cond_1

    .line 4
    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v2

    .line 5
    iget-object v3, p0, Lcom/clevertap/android/sdk/events/d;->e:Landroid/content/Context;

    iget-object v4, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    iget-object v5, p0, Lcom/clevertap/android/sdk/events/d;->g:Lcom/clevertap/android/sdk/u;

    iget-object v6, p0, Lcom/clevertap/android/sdk/events/d;->o:Lcom/clevertap/android/sdk/validation/d;

    .line 6
    invoke-static {v3, v4, v5, v6}, Lcom/clevertap/android/sdk/m0/c;->a(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/validation/d;)Lcom/clevertap/android/sdk/m0/b;

    move-result-object v3

    .line 7
    new-instance v4, Lcom/clevertap/android/sdk/m0/g;

    iget-object v5, p0, Lcom/clevertap/android/sdk/events/d;->e:Landroid/content/Context;

    iget-object v6, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    iget-object v7, p0, Lcom/clevertap/android/sdk/events/d;->g:Lcom/clevertap/android/sdk/u;

    invoke-direct {v4, v5, v6, v7}, Lcom/clevertap/android/sdk/m0/g;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;)V

    invoke-virtual {p0, v4}, Lcom/clevertap/android/sdk/events/d;->x(Lcom/clevertap/android/sdk/m0/g;)V

    .line 8
    :catchall_0
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    .line 9
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    const/4 v5, 0x0

    .line 10
    :try_start_1
    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    .line 11
    :catchall_1
    :try_start_2
    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_1

    :catch_0
    nop

    :goto_1
    if-eqz v5, :cond_0

    .line 12
    :try_start_3
    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 13
    invoke-interface {v3, v4}, Lcom/clevertap/android/sdk/m0/b;->a(Ljava/lang/String;)Z

    move-result v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-eqz v6, :cond_0

    .line 14
    :try_start_4
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/events/d;->r()Lcom/clevertap/android/sdk/m0/g;

    move-result-object v6

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v6, v0, v4, v5}, Lcom/clevertap/android/sdk/m0/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_0

    .line 15
    :cond_1
    :try_start_5
    iget-object p1, p0, Lcom/clevertap/android/sdk/events/d;->g:Lcom/clevertap/android/sdk/u;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/u;->t()Ljava/lang/String;

    move-result-object p1
    :try_end_5
    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    const-string v0, ""

    if-eqz p1, :cond_2

    .line 16
    :try_start_6
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    const-string v2, "Carrier"

    .line 17
    invoke-virtual {v1, v2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 18
    :cond_2
    iget-object p1, p0, Lcom/clevertap/android/sdk/events/d;->g:Lcom/clevertap/android/sdk/u;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/u;->w()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    const-string v0, "cc"

    .line 20
    invoke-virtual {v1, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_3
    const-string p1, "tz"

    .line 21
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, p1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 22
    new-instance p1, Lorg/json/JSONObject;

    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    const-string v0, "profile"

    .line 23
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 24
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->e:Landroid/content/Context;

    const/4 v1, 0x3

    invoke-virtual {p0, v0, p1, v1}, Lcom/clevertap/android/sdk/events/d;->f(Landroid/content/Context;Lorg/json/JSONObject;I)Ljava/util/concurrent/Future;
    :try_end_6
    .catch Lorg/json/JSONException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    goto :goto_2

    .line 25
    :catch_1
    :try_start_7
    iget-object p1, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    .line 26
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "FATAL: Creating basic profile update event failed!"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception p1

    .line 27
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Basic profile sync"

    invoke-virtual {v0, v1, v2, p1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    return-void
.end method

.method public e()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->t()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 3
    new-instance v1, Lcom/clevertap/android/sdk/events/d$c;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/events/d$c;-><init>(Lcom/clevertap/android/sdk/events/d;)V

    const-string v2, "CleverTapAPI#pushInitialEventsAsync"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    :cond_0
    return-void
.end method

.method public f(Landroid/content/Context;Lorg/json/JSONObject;I)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lorg/json/JSONObject;",
            "I)",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/clevertap/android/sdk/events/d$d;

    invoke-direct {v1, p0, p2, p3, p1}, Lcom/clevertap/android/sdk/events/d$d;-><init>(Lcom/clevertap/android/sdk/events/d;Lorg/json/JSONObject;ILandroid/content/Context;)V

    const-string p1, "queueEvent"

    invoke-virtual {v0, p1, v1}, Lcom/clevertap/android/sdk/task/Task;->j(Ljava/lang/String;Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public m(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 2

    const/4 v0, 0x6

    if-ne p3, v0, :cond_0

    .line 1
    iget-object p3, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p3

    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Pushing Notification Viewed event onto separate queue"

    invoke-virtual {p3, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/clevertap/android/sdk/events/d;->u(Landroid/content/Context;Lorg/json/JSONObject;)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/clevertap/android/sdk/events/d;->t(Landroid/content/Context;Lorg/json/JSONObject;I)V

    :goto_0
    return-void
.end method

.method public p(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/clevertap/android/sdk/events/d$a;

    invoke-direct {v1, p0, p2, p1}, Lcom/clevertap/android/sdk/events/d$a;-><init>(Lcom/clevertap/android/sdk/events/d;Lcom/clevertap/android/sdk/events/EventGroup;Landroid/content/Context;)V

    const-string p1, "CommsManager#flushQueueAsync"

    invoke-virtual {v0, p1, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method public r()Lcom/clevertap/android/sdk/m0/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->k:Lcom/clevertap/android/sdk/m0/g;

    return-object v0
.end method

.method public s()I
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    long-to-int v1, v0

    return v1
.end method

.method public t(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->f:Lcom/clevertap/android/sdk/j;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->a()Ljava/lang/Boolean;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/clevertap/android/sdk/s;->e()I

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_0

    .line 3
    invoke-static {v2}, Lcom/clevertap/android/sdk/s;->F(I)V

    :cond_0
    if-ne p3, v2, :cond_1

    const-string v1, "page"

    goto :goto_0

    :cond_1
    const/4 v1, 0x2

    if-ne p3, v1, :cond_3

    const-string v1, "ping"

    .line 4
    invoke-direct {p0, p2, p1}, Lcom/clevertap/android/sdk/events/d;->n(Lorg/json/JSONObject;Landroid/content/Context;)V

    const-string v3, "bk"

    .line 5
    invoke-virtual {p2, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 6
    iget-object v3, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v3, v2}, Lcom/clevertap/android/sdk/s;->J(Z)V

    const-string v3, "bk"

    .line 7
    invoke-virtual {p2, v3}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    :cond_2
    iget-object v3, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/s;->C()Z

    move-result v3

    if-eqz v3, :cond_6

    const-string v3, "gf"

    .line 9
    invoke-virtual {p2, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 10
    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Lcom/clevertap/android/sdk/s;->V(Z)V

    const-string v2, "gfSDKVersion"

    .line 11
    iget-object v4, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v4}, Lcom/clevertap/android/sdk/s;->k()I

    move-result v4

    invoke-virtual {p2, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 12
    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2, v3}, Lcom/clevertap/android/sdk/s;->R(I)V

    goto :goto_0

    :cond_3
    const/4 v1, 0x3

    if-ne p3, v1, :cond_4

    const-string v1, "profile"

    goto :goto_0

    :cond_4
    const/4 v1, 0x5

    if-ne p3, v1, :cond_5

    const-string v1, "data"

    goto :goto_0

    :cond_5
    const-string v1, "event"

    .line 13
    :cond_6
    :goto_0
    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->q()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_7

    const-string v3, "n"

    .line 14
    invoke-virtual {p2, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 15
    :cond_7
    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->j()I

    move-result v2

    const-string v3, "s"

    .line 16
    invoke-virtual {p2, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v2, "pg"

    .line 17
    invoke-static {}, Lcom/clevertap/android/sdk/s;->e()I

    move-result v3

    invoke-virtual {p2, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v2, "type"

    .line 18
    invoke-virtual {p2, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "ep"

    .line 19
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/events/d;->s()I

    move-result v2

    invoke-virtual {p2, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "f"

    .line 20
    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->A()Z

    move-result v2

    invoke-virtual {p2, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "lsl"

    .line 21
    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->m()I

    move-result v2

    invoke-virtual {p2, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 22
    invoke-direct {p0, p1, p2}, Lcom/clevertap/android/sdk/events/d;->o(Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 23
    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->o:Lcom/clevertap/android/sdk/validation/d;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/validation/d;->a()Lcom/clevertap/android/sdk/validation/b;

    move-result-object v1

    if-eqz v1, :cond_8

    const-string v2, "wzrk_error"

    .line 24
    invoke-static {v1}, Lcom/clevertap/android/sdk/p0/a;->c(Lcom/clevertap/android/sdk/validation/b;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {p2, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 25
    :cond_8
    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->i:Lcom/clevertap/android/sdk/b0;

    invoke-virtual {v1, p2}, Lcom/clevertap/android/sdk/b0;->L(Lorg/json/JSONObject;)V

    .line 26
    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->b:Lcom/clevertap/android/sdk/db/a;

    invoke-virtual {v1, p1, p2, p3}, Lcom/clevertap/android/sdk/db/a;->d(Landroid/content/Context;Lorg/json/JSONObject;I)V

    .line 27
    invoke-direct {p0, p1, p2, p3}, Lcom/clevertap/android/sdk/events/d;->y(Landroid/content/Context;Lorg/json/JSONObject;I)V

    .line 28
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/events/d;->w(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    .line 29
    :try_start_1
    iget-object p3, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p3

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Failed to queue event: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, v1, p2, p1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    :goto_1
    monitor-exit v0

    return-void

    :catchall_1
    move-exception p1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw p1
.end method

.method public u(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->f:Lcom/clevertap/android/sdk/j;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->a()Ljava/lang/Boolean;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/s;->j()I

    move-result v1

    const-string v2, "s"

    .line 3
    invoke-virtual {p2, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "type"

    const-string v2, "event"

    .line 4
    invoke-virtual {p2, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "ep"

    .line 5
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/events/d;->s()I

    move-result v2

    invoke-virtual {p2, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 6
    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->o:Lcom/clevertap/android/sdk/validation/d;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/validation/d;->a()Lcom/clevertap/android/sdk/validation/b;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "wzrk_error"

    .line 7
    invoke-static {v1}, Lcom/clevertap/android/sdk/p0/a;->c(Lcom/clevertap/android/sdk/validation/b;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {p2, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 8
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Pushing Notification Viewed event onto DB"

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->b:Lcom/clevertap/android/sdk/db/a;

    invoke-virtual {v1, p1, p2}, Lcom/clevertap/android/sdk/db/a;->e(Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 10
    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    .line 11
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Pushing Notification Viewed event onto queue flush"

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/events/d;->v(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 13
    :try_start_1
    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    .line 14
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Failed to queue notification viewed event: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 16
    invoke-virtual {v1, v2, p2, p1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    :goto_0
    monitor-exit v0

    return-void

    :catchall_1
    move-exception p1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw p1
.end method

.method public w(Landroid/content/Context;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->a:Ljava/lang/Runnable;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/clevertap/android/sdk/events/d$e;

    invoke-direct {v0, p0, p1}, Lcom/clevertap/android/sdk/events/d$e;-><init>(Lcom/clevertap/android/sdk/events/d;Landroid/content/Context;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/events/d;->a:Ljava/lang/Runnable;

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/events/d;->l:Lcom/clevertap/android/sdk/task/e;

    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->a:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 4
    iget-object p1, p0, Lcom/clevertap/android/sdk/events/d;->l:Lcom/clevertap/android/sdk/task/e;

    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->a:Ljava/lang/Runnable;

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d;->m:Lcom/clevertap/android/sdk/n0/a;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n0/a;->b()I

    move-result v1

    int-to-long v1, v1

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 5
    iget-object p1, p0, Lcom/clevertap/android/sdk/events/d;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Scheduling delayed queue flush on main event loop"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public x(Lcom/clevertap/android/sdk/m0/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/events/d;->k:Lcom/clevertap/android/sdk/m0/g;

    return-void
.end method
