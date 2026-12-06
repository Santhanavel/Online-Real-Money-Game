.class Lcom/facebook/imagepipeline/producers/e1$a;
.super Lcom/facebook/imagepipeline/producers/v0;
.source "WebpTranscodeProducer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/producers/e1;->i(Lcom/facebook/imagepipeline/image/d;Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)V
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
.field final synthetic f:Lcom/facebook/imagepipeline/image/d;

.field final synthetic g:Lcom/facebook/imagepipeline/producers/e1;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/producers/e1;Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/q0;Lcom/facebook/imagepipeline/producers/o0;Ljava/lang/String;Lcom/facebook/imagepipeline/image/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/e1$a;->g:Lcom/facebook/imagepipeline/producers/e1;

    iput-object p6, p0, Lcom/facebook/imagepipeline/producers/e1$a;->f:Lcom/facebook/imagepipeline/image/d;

    invoke-direct {p0, p2, p3, p4, p5}, Lcom/facebook/imagepipeline/producers/v0;-><init>(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/q0;Lcom/facebook/imagepipeline/producers/o0;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method protected bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/imagepipeline/image/d;

    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/producers/e1$a;->j(Lcom/facebook/imagepipeline/image/d;)V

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
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/e1$a;->k()Lcom/facebook/imagepipeline/image/d;

    move-result-object v0

    return-object v0
.end method

.method protected d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/e1$a;->f:Lcom/facebook/imagepipeline/image/d;

    invoke-static {v0}, Lcom/facebook/imagepipeline/image/d;->c(Lcom/facebook/imagepipeline/image/d;)V

    .line 2
    invoke-super {p0}, Lcom/facebook/imagepipeline/producers/v0;->d()V

    return-void
.end method

.method protected e(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/e1$a;->f:Lcom/facebook/imagepipeline/image/d;

    invoke-static {v0}, Lcom/facebook/imagepipeline/image/d;->c(Lcom/facebook/imagepipeline/image/d;)V

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/imagepipeline/producers/v0;->e(Ljava/lang/Exception;)V

    return-void
.end method

.method protected bridge synthetic f(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/imagepipeline/image/d;

    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/producers/e1$a;->l(Lcom/facebook/imagepipeline/image/d;)V

    return-void
.end method

.method protected j(Lcom/facebook/imagepipeline/image/d;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/facebook/imagepipeline/image/d;->c(Lcom/facebook/imagepipeline/image/d;)V

    return-void
.end method

.method protected k()Lcom/facebook/imagepipeline/image/d;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/e1$a;->g:Lcom/facebook/imagepipeline/producers/e1;

    invoke-static {v0}, Lcom/facebook/imagepipeline/producers/e1;->e(Lcom/facebook/imagepipeline/producers/e1;)Lcom/facebook/common/memory/g;

    move-result-object v0

    invoke-interface {v0}, Lcom/facebook/common/memory/g;->a()Lcom/facebook/common/memory/i;

    move-result-object v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/facebook/imagepipeline/producers/e1$a;->f:Lcom/facebook/imagepipeline/image/d;

    invoke-static {v1, v0}, Lcom/facebook/imagepipeline/producers/e1;->f(Lcom/facebook/imagepipeline/image/d;Lcom/facebook/common/memory/i;)V

    .line 3
    invoke-virtual {v0}, Lcom/facebook/common/memory/i;->a()Lcom/facebook/common/memory/PooledByteBuffer;

    move-result-object v1

    invoke-static {v1}, Lcom/facebook/common/references/a;->x(Ljava/io/Closeable;)Lcom/facebook/common/references/a;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 4
    :try_start_1
    new-instance v2, Lcom/facebook/imagepipeline/image/d;

    invoke-direct {v2, v1}, Lcom/facebook/imagepipeline/image/d;-><init>(Lcom/facebook/common/references/a;)V

    .line 5
    iget-object v3, p0, Lcom/facebook/imagepipeline/producers/e1$a;->f:Lcom/facebook/imagepipeline/image/d;

    invoke-virtual {v2, v3}, Lcom/facebook/imagepipeline/image/d;->f(Lcom/facebook/imagepipeline/image/d;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 6
    :try_start_2
    invoke-static {v1}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 7
    invoke-virtual {v0}, Lcom/facebook/common/memory/i;->close()V

    return-object v2

    :catchall_0
    move-exception v2

    .line 8
    :try_start_3
    invoke-static {v1}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V

    .line 9
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v1

    .line 10
    invoke-virtual {v0}, Lcom/facebook/common/memory/i;->close()V

    .line 11
    throw v1
.end method

.method protected l(Lcom/facebook/imagepipeline/image/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/e1$a;->f:Lcom/facebook/imagepipeline/image/d;

    invoke-static {v0}, Lcom/facebook/imagepipeline/image/d;->c(Lcom/facebook/imagepipeline/image/d;)V

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/imagepipeline/producers/v0;->f(Ljava/lang/Object;)V

    return-void
.end method
