.class Lcom/facebook/imagepipeline/cache/r$a;
.super Ljava/lang/Object;
.source "LruCountingMemoryCache.java"

# interfaces
.implements Lcom/facebook/imagepipeline/cache/y;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/cache/r;->z(Lcom/facebook/imagepipeline/cache/y;)Lcom/facebook/imagepipeline/cache/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/facebook/imagepipeline/cache/y<",
        "Lcom/facebook/imagepipeline/cache/i$a<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/imagepipeline/cache/y;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/cache/r;Lcom/facebook/imagepipeline/cache/y;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/facebook/imagepipeline/cache/r$a;->a:Lcom/facebook/imagepipeline/cache/y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/imagepipeline/cache/i$a;

    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/cache/r$a;->b(Lcom/facebook/imagepipeline/cache/i$a;)I

    move-result p1

    return p1
.end method

.method public b(Lcom/facebook/imagepipeline/cache/i$a;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/cache/i$a<",
            "TK;TV;>;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/cache/r$a;->a:Lcom/facebook/imagepipeline/cache/y;

    iget-object p1, p1, Lcom/facebook/imagepipeline/cache/i$a;->b:Lcom/facebook/common/references/a;

    invoke-virtual {p1}, Lcom/facebook/common/references/a;->l()Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/imagepipeline/cache/y;->a(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method
