.class final Lcom/facebook/imagepipeline/cache/q$a;
.super Ljava/lang/Object;
.source "InstrumentedMemoryCacheBitmapMemoryCacheFactory.java"

# interfaces
.implements Lcom/facebook/imagepipeline/cache/u;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/cache/q;->a(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/o;)Lcom/facebook/imagepipeline/cache/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/facebook/imagepipeline/cache/u<",
        "Lcom/facebook/cache/common/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/imagepipeline/cache/o;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/cache/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/cache/q$a;->a:Lcom/facebook/imagepipeline/cache/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/cache/common/b;

    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/cache/q$a;->d(Lcom/facebook/cache/common/b;)V

    return-void
.end method

.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/cache/common/b;

    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/cache/q$a;->e(Lcom/facebook/cache/common/b;)V

    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/cache/common/b;

    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/cache/q$a;->f(Lcom/facebook/cache/common/b;)V

    return-void
.end method

.method public d(Lcom/facebook/cache/common/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/cache/q$a;->a:Lcom/facebook/imagepipeline/cache/o;

    invoke-interface {v0, p1}, Lcom/facebook/imagepipeline/cache/o;->d(Lcom/facebook/cache/common/b;)V

    return-void
.end method

.method public e(Lcom/facebook/cache/common/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/cache/q$a;->a:Lcom/facebook/imagepipeline/cache/o;

    invoke-interface {v0, p1}, Lcom/facebook/imagepipeline/cache/o;->c(Lcom/facebook/cache/common/b;)V

    return-void
.end method

.method public f(Lcom/facebook/cache/common/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/cache/q$a;->a:Lcom/facebook/imagepipeline/cache/o;

    invoke-interface {v0, p1}, Lcom/facebook/imagepipeline/cache/o;->j(Lcom/facebook/cache/common/b;)V

    return-void
.end method
