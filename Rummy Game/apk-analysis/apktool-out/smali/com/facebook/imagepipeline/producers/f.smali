.class public Lcom/facebook/imagepipeline/producers/f;
.super Lcom/facebook/imagepipeline/producers/h;
.source "BitmapMemoryCacheGetProducer.java"


# direct methods
.method public constructor <init>(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/producers/n0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;",
            "Lcom/facebook/imagepipeline/cache/f;",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/imagepipeline/producers/h;-><init>(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/producers/n0;)V

    return-void
.end method


# virtual methods
.method protected d()Ljava/lang/String;
    .locals 1

    const-string v0, "pipe_ui"

    return-object v0
.end method

.method protected e()Ljava/lang/String;
    .locals 1

    const-string v0, "BitmapMemoryCacheGetProducer"

    return-object v0
.end method

.method protected g(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/cache/common/b;Z)Lcom/facebook/imagepipeline/producers/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/l<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;",
            "Lcom/facebook/cache/common/b;",
            "Z)",
            "Lcom/facebook/imagepipeline/producers/l<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;"
        }
    .end annotation

    return-object p1
.end method
