.class Lcom/facebook/imagepipeline/d/a$a;
.super Lcom/facebook/imagepipeline/producers/b;
.source "AbstractProducerToDataSourceAdapter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/d/a;->A()Lcom/facebook/imagepipeline/producers/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/imagepipeline/producers/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic b:Lcom/facebook/imagepipeline/d/a;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/d/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/d/a$a;->b:Lcom/facebook/imagepipeline/d/a;

    invoke-direct {p0}, Lcom/facebook/imagepipeline/producers/b;-><init>()V

    return-void
.end method


# virtual methods
.method protected f()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/d/a$a;->b:Lcom/facebook/imagepipeline/d/a;

    invoke-static {v0}, Lcom/facebook/imagepipeline/d/a;->y(Lcom/facebook/imagepipeline/d/a;)V

    return-void
.end method

.method protected g(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/d/a$a;->b:Lcom/facebook/imagepipeline/d/a;

    invoke-static {v0, p1}, Lcom/facebook/imagepipeline/d/a;->x(Lcom/facebook/imagepipeline/d/a;Ljava/lang/Throwable;)V

    return-void
.end method

.method protected h(Ljava/lang/Object;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/d/a$a;->b:Lcom/facebook/imagepipeline/d/a;

    .line 2
    invoke-static {v0}, Lcom/facebook/imagepipeline/d/a;->w(Lcom/facebook/imagepipeline/d/a;)Lcom/facebook/imagepipeline/producers/u0;

    move-result-object v1

    .line 3
    invoke-virtual {v0, p1, p2, v1}, Lcom/facebook/imagepipeline/d/a;->E(Ljava/lang/Object;ILcom/facebook/imagepipeline/producers/o0;)V

    return-void
.end method

.method protected i(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/d/a$a;->b:Lcom/facebook/imagepipeline/d/a;

    invoke-static {v0, p1}, Lcom/facebook/imagepipeline/d/a;->z(Lcom/facebook/imagepipeline/d/a;F)Z

    return-void
.end method
