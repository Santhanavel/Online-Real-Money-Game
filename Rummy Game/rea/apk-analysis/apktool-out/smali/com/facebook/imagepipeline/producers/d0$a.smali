.class Lcom/facebook/imagepipeline/producers/d0$a;
.super Lcom/facebook/imagepipeline/producers/v0;
.source "LocalFetchProducer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/producers/d0;->b(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/imagepipeline/producers/v0<",
        "Lcom/facebook/imagepipeline/image/d;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic f:Lcom/facebook/imagepipeline/request/ImageRequest;

.field final synthetic g:Lcom/facebook/imagepipeline/producers/q0;

.field final synthetic h:Lcom/facebook/imagepipeline/producers/o0;

.field final synthetic i:Lcom/facebook/imagepipeline/producers/d0;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/q0;Lcom/facebook/imagepipeline/producers/o0;Ljava/lang/String;Lcom/facebook/imagepipeline/request/ImageRequest;Lcom/facebook/imagepipeline/producers/q0;Lcom/facebook/imagepipeline/producers/o0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/d0$a;->i:Lcom/facebook/imagepipeline/producers/d0;

    iput-object p6, p0, Lcom/facebook/imagepipeline/producers/d0$a;->f:Lcom/facebook/imagepipeline/request/ImageRequest;

    iput-object p7, p0, Lcom/facebook/imagepipeline/producers/d0$a;->g:Lcom/facebook/imagepipeline/producers/q0;

    iput-object p8, p0, Lcom/facebook/imagepipeline/producers/d0$a;->h:Lcom/facebook/imagepipeline/producers/o0;

    invoke-direct {p0, p2, p3, p4, p5}, Lcom/facebook/imagepipeline/producers/v0;-><init>(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/q0;Lcom/facebook/imagepipeline/producers/o0;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method protected bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/imagepipeline/image/d;

    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/producers/d0$a;->j(Lcom/facebook/imagepipeline/image/d;)V

    return-void
.end method

.method protected bridge synthetic c()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/d0$a;->k()Lcom/facebook/imagepipeline/image/d;

    move-result-object v0

    return-object v0
.end method

.method protected j(Lcom/facebook/imagepipeline/image/d;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/facebook/imagepipeline/image/d;->c(Lcom/facebook/imagepipeline/image/d;)V

    return-void
.end method

.method protected k()Lcom/facebook/imagepipeline/image/d;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/d0$a;->i:Lcom/facebook/imagepipeline/producers/d0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/producers/d0$a;->f:Lcom/facebook/imagepipeline/request/ImageRequest;

    invoke-virtual {v0, v1}, Lcom/facebook/imagepipeline/producers/d0;->d(Lcom/facebook/imagepipeline/request/ImageRequest;)Lcom/facebook/imagepipeline/image/d;

    move-result-object v0

    const-string v1, "local"

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/d0$a;->g:Lcom/facebook/imagepipeline/producers/q0;

    iget-object v2, p0, Lcom/facebook/imagepipeline/producers/d0$a;->h:Lcom/facebook/imagepipeline/producers/o0;

    iget-object v3, p0, Lcom/facebook/imagepipeline/producers/d0$a;->i:Lcom/facebook/imagepipeline/producers/d0;

    invoke-virtual {v3}, Lcom/facebook/imagepipeline/producers/d0;->f()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-interface {v0, v2, v3, v4}, Lcom/facebook/imagepipeline/producers/q0;->c(Lcom/facebook/imagepipeline/producers/o0;Ljava/lang/String;Z)V

    .line 3
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/d0$a;->h:Lcom/facebook/imagepipeline/producers/o0;

    invoke-interface {v0, v1}, Lcom/facebook/imagepipeline/producers/o0;->n(Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0

    .line 4
    :cond_0
    invoke-virtual {v0}, Lcom/facebook/imagepipeline/image/d;->Y()V

    .line 5
    iget-object v2, p0, Lcom/facebook/imagepipeline/producers/d0$a;->g:Lcom/facebook/imagepipeline/producers/q0;

    iget-object v3, p0, Lcom/facebook/imagepipeline/producers/d0$a;->h:Lcom/facebook/imagepipeline/producers/o0;

    iget-object v4, p0, Lcom/facebook/imagepipeline/producers/d0$a;->i:Lcom/facebook/imagepipeline/producers/d0;

    invoke-virtual {v4}, Lcom/facebook/imagepipeline/producers/d0;->f()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x1

    invoke-interface {v2, v3, v4, v5}, Lcom/facebook/imagepipeline/producers/q0;->c(Lcom/facebook/imagepipeline/producers/o0;Ljava/lang/String;Z)V

    .line 6
    iget-object v2, p0, Lcom/facebook/imagepipeline/producers/d0$a;->h:Lcom/facebook/imagepipeline/producers/o0;

    invoke-interface {v2, v1}, Lcom/facebook/imagepipeline/producers/o0;->n(Ljava/lang/String;)V

    return-object v0
.end method
