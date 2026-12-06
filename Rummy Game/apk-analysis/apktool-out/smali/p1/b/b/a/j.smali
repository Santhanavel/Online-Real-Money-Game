.class public Lp1/b/b/a/j;
.super Ljava/lang/Object;
.source "SettableCacheEvent.java"

# interfaces
.implements Lcom/facebook/cache/common/a;


# static fields
.field private static final b:Ljava/lang/Object;

.field private static c:Lp1/b/b/a/j;

.field private static d:I


# instance fields
.field private a:Lp1/b/b/a/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lp1/b/b/a/j;->b:Ljava/lang/Object;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a()Lp1/b/b/a/j;
    .locals 3

    .line 1
    sget-object v0, Lp1/b/b/a/j;->b:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    sget-object v1, Lp1/b/b/a/j;->c:Lp1/b/b/a/j;

    if-eqz v1, :cond_0

    .line 3
    sget-object v1, Lp1/b/b/a/j;->c:Lp1/b/b/a/j;

    .line 4
    iget-object v2, v1, Lp1/b/b/a/j;->a:Lp1/b/b/a/j;

    sput-object v2, Lp1/b/b/a/j;->c:Lp1/b/b/a/j;

    const/4 v2, 0x0

    .line 5
    iput-object v2, v1, Lp1/b/b/a/j;->a:Lp1/b/b/a/j;

    .line 6
    sget v2, Lp1/b/b/a/j;->d:I

    add-int/lit8 v2, v2, -0x1

    sput v2, Lp1/b/b/a/j;->d:I

    .line 7
    monitor-exit v0

    return-object v1

    .line 8
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    new-instance v0, Lp1/b/b/a/j;

    invoke-direct {v0}, Lp1/b/b/a/j;-><init>()V

    return-object v0

    :catchall_0
    move-exception v1

    .line 10
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method private c()V
    .locals 0

    return-void
.end method


# virtual methods
.method public b()V
    .locals 3

    .line 1
    sget-object v0, Lp1/b/b/a/j;->b:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    sget v1, Lp1/b/b/a/j;->d:I

    const/4 v2, 0x5

    if-ge v1, v2, :cond_1

    .line 3
    invoke-direct {p0}, Lp1/b/b/a/j;->c()V

    .line 4
    sget v1, Lp1/b/b/a/j;->d:I

    add-int/lit8 v1, v1, 0x1

    sput v1, Lp1/b/b/a/j;->d:I

    .line 5
    sget-object v1, Lp1/b/b/a/j;->c:Lp1/b/b/a/j;

    if-eqz v1, :cond_0

    .line 6
    sget-object v1, Lp1/b/b/a/j;->c:Lp1/b/b/a/j;

    iput-object v1, p0, Lp1/b/b/a/j;->a:Lp1/b/b/a/j;

    .line 7
    :cond_0
    sput-object p0, Lp1/b/b/a/j;->c:Lp1/b/b/a/j;

    .line 8
    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public d(Lcom/facebook/cache/common/b;)Lp1/b/b/a/j;
    .locals 0

    return-object p0
.end method

.method public e(J)Lp1/b/b/a/j;
    .locals 0

    return-object p0
.end method

.method public f(J)Lp1/b/b/a/j;
    .locals 0

    return-object p0
.end method

.method public g(Lcom/facebook/cache/common/CacheEventListener$EvictionReason;)Lp1/b/b/a/j;
    .locals 0

    return-object p0
.end method

.method public h(Ljava/io/IOException;)Lp1/b/b/a/j;
    .locals 0

    return-object p0
.end method

.method public i(J)Lp1/b/b/a/j;
    .locals 0

    return-object p0
.end method

.method public j(Ljava/lang/String;)Lp1/b/b/a/j;
    .locals 0

    return-object p0
.end method
