.class public Lcom/facebook/imagepipeline/cache/w;
.super Ljava/lang/Object;
.source "NoOpImageCacheStatsTracker.java"

# interfaces
.implements Lcom/facebook/imagepipeline/cache/o;


# static fields
.field private static a:Lcom/facebook/imagepipeline/cache/w;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static declared-synchronized o()Lcom/facebook/imagepipeline/cache/w;
    .locals 2

    const-class v0, Lcom/facebook/imagepipeline/cache/w;

    monitor-enter v0

    .line 1
    :try_start_0
    sget-object v1, Lcom/facebook/imagepipeline/cache/w;->a:Lcom/facebook/imagepipeline/cache/w;

    if-nez v1, :cond_0

    .line 2
    new-instance v1, Lcom/facebook/imagepipeline/cache/w;

    invoke-direct {v1}, Lcom/facebook/imagepipeline/cache/w;-><init>()V

    sput-object v1, Lcom/facebook/imagepipeline/cache/w;->a:Lcom/facebook/imagepipeline/cache/w;

    .line 3
    :cond_0
    sget-object v1, Lcom/facebook/imagepipeline/cache/w;->a:Lcom/facebook/imagepipeline/cache/w;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method


# virtual methods
.method public a(Lcom/facebook/imagepipeline/cache/s;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/cache/s<",
            "**>;)V"
        }
    .end annotation

    return-void
.end method

.method public b(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method

.method public c(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method

.method public d(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method

.method public e(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method

.method public f(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method

.method public g(Lcom/facebook/imagepipeline/cache/s;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/cache/s<",
            "**>;)V"
        }
    .end annotation

    return-void
.end method

.method public h(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method

.method public i(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method

.method public j(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method

.method public k(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method

.method public l(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method

.method public m(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method

.method public n(Lcom/facebook/cache/common/b;)V
    .locals 0

    return-void
.end method
