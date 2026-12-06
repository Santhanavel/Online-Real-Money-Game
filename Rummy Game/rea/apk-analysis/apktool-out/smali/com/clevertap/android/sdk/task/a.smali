.class public Lcom/clevertap/android/sdk/task/a;
.super Ljava/lang/Object;
.source "CTExecutorFactory.java"


# static fields
.field private static final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/clevertap/android/sdk/task/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 2
    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lcom/clevertap/android/sdk/task/a;->a:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;
    .locals 3

    if-eqz p0, :cond_2

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/task/a;->a:Ljava/util/Map;

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/task/b;

    if-nez v0, :cond_1

    .line 2
    const-class v1, Lcom/clevertap/android/sdk/task/a;

    monitor-enter v1

    .line 3
    :try_start_0
    sget-object v0, Lcom/clevertap/android/sdk/task/a;->a:Ljava/util/Map;

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/task/b;

    if-nez v0, :cond_0

    .line 4
    new-instance v0, Lcom/clevertap/android/sdk/task/b;

    invoke-direct {v0, p0}, Lcom/clevertap/android/sdk/task/b;-><init>(Lcom/clevertap/android/sdk/n;)V

    .line 5
    sget-object v2, Lcom/clevertap/android/sdk/task/a;->a:Ljava/util/Map;

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p0

    invoke-interface {v2, p0, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    :cond_0
    monitor-exit v1

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_1
    :goto_0
    return-object v0

    .line 7
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Can\'t create task for null config"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
