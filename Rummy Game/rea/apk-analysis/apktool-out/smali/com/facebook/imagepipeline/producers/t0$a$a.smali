.class Lcom/facebook/imagepipeline/producers/t0$a$a;
.super Ljava/lang/Object;
.source "ResizeAndRotateProducer.java"

# interfaces
.implements Lcom/facebook/imagepipeline/producers/JobScheduler$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/producers/t0$a;-><init>(Lcom/facebook/imagepipeline/producers/t0;Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;ZLcom/facebook/imagepipeline/k/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/imagepipeline/producers/t0$a;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/producers/t0$a;Lcom/facebook/imagepipeline/producers/t0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/t0$a$a;->a:Lcom/facebook/imagepipeline/producers/t0$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/imagepipeline/image/d;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/t0$a$a;->a:Lcom/facebook/imagepipeline/producers/t0$a;

    .line 2
    invoke-static {v0}, Lcom/facebook/imagepipeline/producers/t0$a;->q(Lcom/facebook/imagepipeline/producers/t0$a;)Lcom/facebook/imagepipeline/k/d;

    move-result-object v1

    .line 3
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->x()Lp1/b/h/c;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/imagepipeline/producers/t0$a$a;->a:Lcom/facebook/imagepipeline/producers/t0$a;

    invoke-static {v3}, Lcom/facebook/imagepipeline/producers/t0$a;->p(Lcom/facebook/imagepipeline/producers/t0$a;)Z

    move-result v3

    .line 4
    invoke-interface {v1, v2, v3}, Lcom/facebook/imagepipeline/k/d;->createImageTranscoder(Lp1/b/h/c;Z)Lcom/facebook/imagepipeline/k/c;

    move-result-object v1

    .line 5
    invoke-static {v1}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v1, Lcom/facebook/imagepipeline/k/c;

    .line 6
    invoke-static {v0, p1, p2, v1}, Lcom/facebook/imagepipeline/producers/t0$a;->r(Lcom/facebook/imagepipeline/producers/t0$a;Lcom/facebook/imagepipeline/image/d;ILcom/facebook/imagepipeline/k/c;)V

    return-void
.end method
