.class public Lcom/facebook/imagepipeline/cache/g;
.super Ljava/lang/Object;
.source "CountingLruBitmapMemoryCacheFactory.java"

# interfaces
.implements Lcom/facebook/imagepipeline/cache/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lp1/b/d/c/n;Lcom/facebook/common/memory/c;Lcom/facebook/imagepipeline/cache/s$a;Lcom/facebook/imagepipeline/cache/i$b;)Lcom/facebook/imagepipeline/cache/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/b/d/c/n<",
            "Lcom/facebook/imagepipeline/cache/t;",
            ">;",
            "Lcom/facebook/common/memory/c;",
            "Lcom/facebook/imagepipeline/cache/s$a;",
            "Lcom/facebook/imagepipeline/cache/i$b<",
            "Lcom/facebook/cache/common/b;",
            ">;)",
            "Lcom/facebook/imagepipeline/cache/i<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/cache/g$a;

    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/cache/g$a;-><init>(Lcom/facebook/imagepipeline/cache/g;)V

    .line 2
    new-instance v1, Lcom/facebook/imagepipeline/cache/r;

    invoke-direct {v1, v0, p3, p1, p4}, Lcom/facebook/imagepipeline/cache/r;-><init>(Lcom/facebook/imagepipeline/cache/y;Lcom/facebook/imagepipeline/cache/s$a;Lp1/b/d/c/n;Lcom/facebook/imagepipeline/cache/i$b;)V

    .line 3
    invoke-interface {p2, v1}, Lcom/facebook/common/memory/c;->a(Lcom/facebook/common/memory/b;)V

    return-object v1
.end method
