.class public Lcom/clevertap/android/sdk/k0/a;
.super Ljava/lang/Object;
.source "CTFeatureFlagsController.java"


# instance fields
.field final a:Lcom/clevertap/android/sdk/n;

.field b:Ljava/lang/String;

.field c:Z

.field final d:Lcom/clevertap/android/sdk/c;

.field final e:Lcom/clevertap/android/sdk/d;

.field f:Lcom/clevertap/android/sdk/p0/b;

.field private final g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ljava/lang/String;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/c;Lcom/clevertap/android/sdk/p0/b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/clevertap/android/sdk/k0/a;->c:Z

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lcom/clevertap/android/sdk/k0/a;->g:Ljava/util/Map;

    .line 4
    iput-object p1, p0, Lcom/clevertap/android/sdk/k0/a;->b:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/clevertap/android/sdk/k0/a;->a:Lcom/clevertap/android/sdk/n;

    .line 6
    iput-object p3, p0, Lcom/clevertap/android/sdk/k0/a;->e:Lcom/clevertap/android/sdk/d;

    .line 7
    iput-object p4, p0, Lcom/clevertap/android/sdk/k0/a;->d:Lcom/clevertap/android/sdk/c;

    .line 8
    iput-object p5, p0, Lcom/clevertap/android/sdk/k0/a;->f:Lcom/clevertap/android/sdk/p0/b;

    .line 9
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/k0/a;->m()V

    return-void
.end method

.method static synthetic a(Lcom/clevertap/android/sdk/k0/a;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->l()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic b(Lcom/clevertap/android/sdk/k0/a;)Lcom/clevertap/android/sdk/d0;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->j()Lcom/clevertap/android/sdk/d0;

    move-result-object p0

    return-object p0
.end method

.method static synthetic c(Lcom/clevertap/android/sdk/k0/a;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/k0/a;->g:Ljava/util/Map;

    return-object p0
.end method

.method private declared-synchronized d(Lorg/json/JSONObject;)V
    .locals 4

    monitor-enter p0

    if-eqz p1, :cond_0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a;->f:Lcom/clevertap/android/sdk/p0/b;

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/k0/a;->g()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/k0/a;->h()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2, p1}, Lcom/clevertap/android/sdk/p0/b;->d(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->j()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    .line 3
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->l()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Feature flags saved into file-["

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/k0/a;->i()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "]"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/clevertap/android/sdk/k0/a;->g:Ljava/util/Map;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    .line 4
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    .line 5
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->j()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->l()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "ArchiveData failed - "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :goto_0
    monitor-exit p0

    throw p1

    .line 6
    :cond_0
    :goto_1
    monitor-exit p0

    return-void
.end method

.method private j()Lcom/clevertap/android/sdk/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a;->a:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    return-object v0
.end method

.method private l()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/clevertap/android/sdk/k0/a;->a:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "[Feature Flag]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private o()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a;->e:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/d;->d()Lcom/clevertap/android/sdk/g;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a;->a:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->b()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 3
    new-instance v1, Lcom/clevertap/android/sdk/k0/a$d;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/k0/a$d;-><init>(Lcom/clevertap/android/sdk/k0/a;)V

    const-string v2, "notifyFeatureFlagUpdate"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public e()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a;->a:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->b()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/clevertap/android/sdk/k0/a$a;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/k0/a$a;-><init>(Lcom/clevertap/android/sdk/k0/a;)V

    const-string v2, "fetchFeatureFlags"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method public f(Ljava/lang/String;Z)Ljava/lang/Boolean;
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/k0/a;->c:Z

    if-nez v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->j()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    .line 3
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->l()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Controller not initialized, returning default value - "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    .line 5
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->j()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->l()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Getting feature flag with key - "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " and default value - "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a;->g:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    if-eqz p1, :cond_1

    return-object p1

    .line 7
    :cond_1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->j()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    .line 8
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->l()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Feature flag not found, returning default value - "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method g()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Feature_Flag_"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/clevertap/android/sdk/k0/a;->a:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "_"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/clevertap/android/sdk/k0/a;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method h()Ljava/lang/String;
    .locals 1

    const-string v0, "ff_cache.json"

    return-object v0
.end method

.method i()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/k0/a;->g()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/k0/a;->h()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a;->b:Ljava/lang/String;

    return-object v0
.end method

.method m()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a;->b:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a;->a:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->a()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 3
    new-instance v1, Lcom/clevertap/android/sdk/k0/a$b;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/k0/a$b;-><init>(Lcom/clevertap/android/sdk/k0/a;)V

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/task/Task;->b(Lcom/clevertap/android/sdk/task/g;)Lcom/clevertap/android/sdk/task/Task;

    .line 4
    new-instance v1, Lcom/clevertap/android/sdk/k0/a$c;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/k0/a$c;-><init>(Lcom/clevertap/android/sdk/k0/a;)V

    const-string v2, "initFeatureFlags"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method public n()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/k0/a;->c:Z

    return v0
.end method

.method public p(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/k0/a;->b:Ljava/lang/String;

    .line 2
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/k0/a;->m()V

    return-void
.end method

.method public q(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/k0/a;->c:Z

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iput-object p1, p0, Lcom/clevertap/android/sdk/k0/a;->b:Ljava/lang/String;

    .line 3
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/k0/a;->m()V

    return-void
.end method

.method public declared-synchronized r(Lorg/json/JSONObject;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    const-string v0, "kv"

    .line 1
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    .line 2
    :goto_0
    :try_start_1
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-ge v1, v2, :cond_0

    .line 3
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v2

    .line 4
    iget-object v3, p0, Lcom/clevertap/android/sdk/k0/a;->g:Ljava/util/Map;

    const-string v4, "n"

    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "v"

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 5
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->j()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->l()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Updating feature flags..."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/clevertap/android/sdk/k0/a;->g:Ljava/util/Map;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 6
    :try_start_2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->j()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->l()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Error parsing Feature Flag array "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lorg/json/JSONException;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    :goto_1
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/k0/a;->d(Lorg/json/JSONObject;)V

    .line 8
    invoke-direct {p0}, Lcom/clevertap/android/sdk/k0/a;->o()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 9
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
