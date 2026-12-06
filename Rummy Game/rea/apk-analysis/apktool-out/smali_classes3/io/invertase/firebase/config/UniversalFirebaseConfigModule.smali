.class public Lio/invertase/firebase/config/UniversalFirebaseConfigModule;
.super Lio/invertase/firebase/common/UniversalFirebaseModule;
.source "UniversalFirebaseConfigModule.java"


# static fields
.field private static final SOURCE:Ljava/lang/String; = "source"

.field private static final VALUE:Ljava/lang/String; = "value"


# direct methods
.method constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lio/invertase/firebase/common/UniversalFirebaseModule;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic a(Lcom/google/firebase/h;J)Ljava/lang/Void;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/google/firebase/remoteconfig/o;->h(Lcom/google/firebase/h;)Lcom/google/firebase/remoteconfig/o;

    move-result-object p0

    const-wide/16 v0, -0x1

    cmp-long v2, p1, v0

    if-nez v2, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/google/firebase/remoteconfig/o;->c()Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/remoteconfig/o;->d(J)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    :goto_0
    invoke-static {p0}, Lcom/google/android/gms/tasks/h;->a(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;

    const/4 p0, 0x0

    return-object p0
.end method

.method static synthetic b(Landroid/os/Bundle;Lcom/google/firebase/h;)Ljava/lang/Void;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/firebase/remoteconfig/q$b;

    invoke-direct {v0}, Lcom/google/firebase/remoteconfig/q$b;-><init>()V

    const-string v1, "minimumFetchInterval"

    .line 2
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 3
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    double-to-long v1, v1

    .line 4
    invoke-virtual {v0, v1, v2}, Lcom/google/firebase/remoteconfig/q$b;->e(J)Lcom/google/firebase/remoteconfig/q$b;

    :cond_0
    const-string v1, "fetchTimeout"

    .line 5
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 6
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    double-to-long v1, v1

    .line 7
    invoke-virtual {v0, v1, v2}, Lcom/google/firebase/remoteconfig/q$b;->d(J)Lcom/google/firebase/remoteconfig/q$b;

    .line 8
    :cond_1
    invoke-static {p1}, Lcom/google/firebase/remoteconfig/o;->h(Lcom/google/firebase/h;)Lcom/google/firebase/remoteconfig/o;

    move-result-object p0

    .line 9
    invoke-virtual {v0}, Lcom/google/firebase/remoteconfig/q$b;->c()Lcom/google/firebase/remoteconfig/q;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/firebase/remoteconfig/o;->u(Lcom/google/firebase/remoteconfig/q;)Lcom/google/android/gms/tasks/Task;

    const/4 p0, 0x0

    return-object p0
.end method

.method private convertRemoteConfigValue(Lcom/google/firebase/remoteconfig/r;)Landroid/os/Bundle;
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Bundle;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(I)V

    .line 2
    invoke-interface {p1}, Lcom/google/firebase/remoteconfig/r;->asString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "value"

    invoke-virtual {v0, v3, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-interface {p1}, Lcom/google/firebase/remoteconfig/r;->b()I

    move-result p1

    const/4 v2, 0x1

    const-string v3, "source"

    if-eq p1, v2, :cond_1

    if-eq p1, v1, :cond_0

    const-string p1, "static"

    .line 4
    invoke-virtual {v0, v3, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const-string p1, "remote"

    .line 5
    invoke-virtual {v0, v3, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    const-string p1, "default"

    .line 6
    invoke-virtual {v0, v3, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-object v0
.end method

.method private getXmlResourceIdByName(Ljava/lang/String;)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lio/invertase/firebase/common/UniversalFirebaseModule;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-virtual {p0}, Lio/invertase/firebase/common/UniversalFirebaseModule;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v2, "xml"

    invoke-virtual {v1, p1, v2, v0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method private lastFetchStatusToString(I)Ljava/lang/String;
    .locals 1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_3

    if-eqz p1, :cond_2

    const/4 v0, 0x1

    if-eq p1, v0, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    const-string p1, "unknown"

    goto :goto_0

    :cond_0
    const-string p1, "throttled"

    goto :goto_0

    :cond_1
    const-string p1, "failure"

    goto :goto_0

    :cond_2
    const-string p1, "no_fetch_yet"

    goto :goto_0

    :cond_3
    const-string p1, "success"

    :goto_0
    return-object p1
.end method


# virtual methods
.method activate(Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/firebase/h;->m(Ljava/lang/String;)Lcom/google/firebase/h;

    move-result-object p1

    .line 2
    invoke-static {p1}, Lcom/google/firebase/remoteconfig/o;->h(Lcom/google/firebase/h;)Lcom/google/firebase/remoteconfig/o;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/firebase/remoteconfig/o;->a()Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method public synthetic c(Ljava/lang/String;Lcom/google/firebase/h;)Ljava/lang/Void;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lio/invertase/firebase/config/UniversalFirebaseConfigModule;->getXmlResourceIdByName(Ljava/lang/String;)I

    move-result p1

    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lio/invertase/firebase/common/UniversalFirebaseModule;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object v1
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v1, v0

    :goto_0
    if-eqz v1, :cond_0

    .line 3
    invoke-static {p2}, Lcom/google/firebase/remoteconfig/o;->h(Lcom/google/firebase/h;)Lcom/google/firebase/remoteconfig/o;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/google/firebase/remoteconfig/o;->v(I)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/gms/tasks/h;->a(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;

    return-object v0

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "resource_not_found"

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method ensureInitialized(Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Lcom/google/firebase/remoteconfig/p;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/firebase/h;->m(Ljava/lang/String;)Lcom/google/firebase/h;

    move-result-object v0

    .line 2
    invoke-static {v0}, Lcom/google/firebase/remoteconfig/o;->h(Lcom/google/firebase/h;)Lcom/google/firebase/remoteconfig/o;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/remoteconfig/o;->b()Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    .line 4
    :try_start_0
    invoke-virtual {p0, p1}, Lio/invertase/firebase/config/UniversalFirebaseConfigModule;->fetchAndActivate(Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/gms/tasks/h;->a(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-object v0
.end method

.method fetch(Ljava/lang/String;J)Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J)",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/firebase/h;->m(Ljava/lang/String;)Lcom/google/firebase/h;

    move-result-object p1

    .line 2
    invoke-virtual {p0}, Lio/invertase/firebase/common/UniversalFirebaseModule;->getExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    new-instance v1, Lio/invertase/firebase/config/k;

    invoke-direct {v1, p1, p2, p3}, Lio/invertase/firebase/config/k;-><init>(Lcom/google/firebase/h;J)V

    .line 3
    invoke-static {v0, v1}, Lcom/google/android/gms/tasks/h;->d(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method fetchAndActivate(Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/firebase/h;->m(Ljava/lang/String;)Lcom/google/firebase/h;

    move-result-object p1

    .line 2
    invoke-static {p1}, Lcom/google/firebase/remoteconfig/o;->h(Lcom/google/firebase/h;)Lcom/google/firebase/remoteconfig/o;

    move-result-object p1

    .line 3
    invoke-virtual {p1}, Lcom/google/firebase/remoteconfig/o;->e()Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method getAllValuesForApp(Ljava/lang/String;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/firebase/h;->m(Ljava/lang/String;)Lcom/google/firebase/h;

    move-result-object p1

    invoke-static {p1}, Lcom/google/firebase/remoteconfig/o;->h(Lcom/google/firebase/h;)Lcom/google/firebase/remoteconfig/o;

    move-result-object p1

    .line 2
    invoke-virtual {p1}, Lcom/google/firebase/remoteconfig/o;->f()Ljava/util/Map;

    move-result-object p1

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-interface {p1}, Ljava/util/Map;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 4
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 5
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/firebase/remoteconfig/r;

    invoke-direct {p0, v1}, Lio/invertase/firebase/config/UniversalFirebaseConfigModule;->convertRemoteConfigValue(Lcom/google/firebase/remoteconfig/r;)Landroid/os/Bundle;

    move-result-object v1

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public getConstantsForApp(Ljava/lang/String;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 2
    invoke-static {p1}, Lcom/google/firebase/h;->m(Ljava/lang/String;)Lcom/google/firebase/h;

    move-result-object v1

    invoke-static {v1}, Lcom/google/firebase/remoteconfig/o;->h(Lcom/google/firebase/h;)Lcom/google/firebase/remoteconfig/o;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/firebase/remoteconfig/o;->g()Lcom/google/firebase/remoteconfig/p;

    move-result-object v1

    .line 3
    invoke-interface {v1}, Lcom/google/firebase/remoteconfig/p;->c()Lcom/google/firebase/remoteconfig/q;

    move-result-object v2

    .line 4
    invoke-virtual {p0, p1}, Lio/invertase/firebase/config/UniversalFirebaseConfigModule;->getAllValuesForApp(Ljava/lang/String;)Ljava/util/Map;

    move-result-object p1

    const-string v3, "values"

    invoke-interface {v0, v3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-interface {v1}, Lcom/google/firebase/remoteconfig/p;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string v3, "lastFetchTime"

    invoke-interface {v0, v3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {v1}, Lcom/google/firebase/remoteconfig/p;->a()I

    move-result p1

    invoke-direct {p0, p1}, Lio/invertase/firebase/config/UniversalFirebaseConfigModule;->lastFetchStatusToString(I)Ljava/lang/String;

    move-result-object p1

    const-string v1, "lastFetchStatus"

    .line 7
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    invoke-virtual {v2}, Lcom/google/firebase/remoteconfig/q;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string v1, "minimumFetchInterval"

    .line 9
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {v2}, Lcom/google/firebase/remoteconfig/q;->a()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string v1, "fetchTimeout"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method reset(Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/firebase/h;->m(Ljava/lang/String;)Lcom/google/firebase/h;

    move-result-object p1

    .line 2
    invoke-static {p1}, Lcom/google/firebase/remoteconfig/o;->h(Lcom/google/firebase/h;)Lcom/google/firebase/remoteconfig/o;

    move-result-object p1

    .line 3
    invoke-virtual {p1}, Lcom/google/firebase/remoteconfig/o;->t()Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method setConfigSettings(Ljava/lang/String;Landroid/os/Bundle;)Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/os/Bundle;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/firebase/h;->m(Ljava/lang/String;)Lcom/google/firebase/h;

    move-result-object p1

    .line 2
    invoke-virtual {p0}, Lio/invertase/firebase/common/UniversalFirebaseModule;->getExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    new-instance v1, Lio/invertase/firebase/config/i;

    invoke-direct {v1, p2, p1}, Lio/invertase/firebase/config/i;-><init>(Landroid/os/Bundle;Lcom/google/firebase/h;)V

    .line 3
    invoke-static {v0, v1}, Lcom/google/android/gms/tasks/h;->d(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method setDefaults(Ljava/lang/String;Ljava/util/HashMap;)Lcom/google/android/gms/tasks/Task;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/firebase/h;->m(Ljava/lang/String;)Lcom/google/firebase/h;

    move-result-object p1

    .line 2
    invoke-static {p1}, Lcom/google/firebase/remoteconfig/o;->h(Lcom/google/firebase/h;)Lcom/google/firebase/remoteconfig/o;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/google/firebase/remoteconfig/o;->w(Ljava/util/Map;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method setDefaultsFromResource(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/firebase/h;->m(Ljava/lang/String;)Lcom/google/firebase/h;

    move-result-object p1

    .line 2
    invoke-virtual {p0}, Lio/invertase/firebase/common/UniversalFirebaseModule;->getExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    new-instance v1, Lio/invertase/firebase/config/j;

    invoke-direct {v1, p0, p2, p1}, Lio/invertase/firebase/config/j;-><init>(Lio/invertase/firebase/config/UniversalFirebaseConfigModule;Ljava/lang/String;Lcom/google/firebase/h;)V

    .line 3
    invoke-static {v0, v1}, Lcom/google/android/gms/tasks/h;->d(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method
