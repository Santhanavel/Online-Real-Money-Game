.class Lcom/facebook/imagepipeline/cache/g$a;
.super Ljava/lang/Object;
.source "CountingLruBitmapMemoryCacheFactory.java"

# interfaces
.implements Lcom/facebook/imagepipeline/cache/y;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/cache/g;->a(Lp1/b/d/c/n;Lcom/facebook/common/memory/c;Lcom/facebook/imagepipeline/cache/s$a;Lcom/facebook/imagepipeline/cache/i$b;)Lcom/facebook/imagepipeline/cache/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/facebook/imagepipeline/cache/y<",
        "Lcom/facebook/imagepipeline/image/b;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/cache/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/imagepipeline/image/b;

    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/cache/g$a;->b(Lcom/facebook/imagepipeline/image/b;)I

    move-result p1

    return p1
.end method

.method public b(Lcom/facebook/imagepipeline/image/b;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/b;->f()I

    move-result p1

    return p1
.end method
