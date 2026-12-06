.class public Lcom/facebook/imagepipeline/cache/m;
.super Ljava/lang/Object;
.source "EncodedCountingMemoryCacheFactory.java"


# direct methods
.method public static a(Lp1/b/d/c/n;Lcom/facebook/common/memory/c;)Lcom/facebook/imagepipeline/cache/i;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/b/d/c/n<",
            "Lcom/facebook/imagepipeline/cache/t;",
            ">;",
            "Lcom/facebook/common/memory/c;",
            ")",
            "Lcom/facebook/imagepipeline/cache/i<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/cache/m$a;

    invoke-direct {v0}, Lcom/facebook/imagepipeline/cache/m$a;-><init>()V

    .line 2
    new-instance v1, Lcom/facebook/imagepipeline/cache/v;

    invoke-direct {v1}, Lcom/facebook/imagepipeline/cache/v;-><init>()V

    .line 3
    new-instance v2, Lcom/facebook/imagepipeline/cache/r;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v1, p0, v3}, Lcom/facebook/imagepipeline/cache/r;-><init>(Lcom/facebook/imagepipeline/cache/y;Lcom/facebook/imagepipeline/cache/s$a;Lp1/b/d/c/n;Lcom/facebook/imagepipeline/cache/i$b;)V

    .line 4
    invoke-interface {p1, v2}, Lcom/facebook/common/memory/c;->a(Lcom/facebook/common/memory/b;)V

    return-object v2
.end method
