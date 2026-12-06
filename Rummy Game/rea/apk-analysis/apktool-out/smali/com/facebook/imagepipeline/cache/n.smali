.class public Lcom/facebook/imagepipeline/cache/n;
.super Ljava/lang/Object;
.source "EncodedMemoryCacheFactory.java"


# direct methods
.method public static a(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/o;)Lcom/facebook/imagepipeline/cache/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;",
            "Lcom/facebook/imagepipeline/cache/o;",
            ")",
            "Lcom/facebook/imagepipeline/cache/p<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p1, p0}, Lcom/facebook/imagepipeline/cache/o;->a(Lcom/facebook/imagepipeline/cache/s;)V

    .line 2
    new-instance v0, Lcom/facebook/imagepipeline/cache/n$a;

    invoke-direct {v0, p1}, Lcom/facebook/imagepipeline/cache/n$a;-><init>(Lcom/facebook/imagepipeline/cache/o;)V

    .line 3
    new-instance p1, Lcom/facebook/imagepipeline/cache/p;

    invoke-direct {p1, p0, v0}, Lcom/facebook/imagepipeline/cache/p;-><init>(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/u;)V

    return-object p1
.end method
