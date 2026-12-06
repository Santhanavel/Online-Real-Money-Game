.class Lcom/bumptech/glide/load/engine/x$a;
.super Ljava/lang/Object;
.source "SourceGenerator.java"

# interfaces
.implements Lcom/bumptech/glide/load/data/d$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/bumptech/glide/load/engine/x;->j(Lcom/bumptech/glide/load/j/n$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/bumptech/glide/load/data/d$a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/bumptech/glide/load/j/n$a;

.field final synthetic b:Lcom/bumptech/glide/load/engine/x;


# direct methods
.method constructor <init>(Lcom/bumptech/glide/load/engine/x;Lcom/bumptech/glide/load/j/n$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/load/engine/x$a;->b:Lcom/bumptech/glide/load/engine/x;

    iput-object p2, p0, Lcom/bumptech/glide/load/engine/x$a;->a:Lcom/bumptech/glide/load/j/n$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/x$a;->b:Lcom/bumptech/glide/load/engine/x;

    iget-object v1, p0, Lcom/bumptech/glide/load/engine/x$a;->a:Lcom/bumptech/glide/load/j/n$a;

    invoke-virtual {v0, v1}, Lcom/bumptech/glide/load/engine/x;->g(Lcom/bumptech/glide/load/j/n$a;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/x$a;->b:Lcom/bumptech/glide/load/engine/x;

    iget-object v1, p0, Lcom/bumptech/glide/load/engine/x$a;->a:Lcom/bumptech/glide/load/j/n$a;

    invoke-virtual {v0, v1, p1}, Lcom/bumptech/glide/load/engine/x;->i(Lcom/bumptech/glide/load/j/n$a;Ljava/lang/Exception;)V

    :cond_0
    return-void
.end method

.method public d(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/x$a;->b:Lcom/bumptech/glide/load/engine/x;

    iget-object v1, p0, Lcom/bumptech/glide/load/engine/x$a;->a:Lcom/bumptech/glide/load/j/n$a;

    invoke-virtual {v0, v1}, Lcom/bumptech/glide/load/engine/x;->g(Lcom/bumptech/glide/load/j/n$a;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/x$a;->b:Lcom/bumptech/glide/load/engine/x;

    iget-object v1, p0, Lcom/bumptech/glide/load/engine/x$a;->a:Lcom/bumptech/glide/load/j/n$a;

    invoke-virtual {v0, v1, p1}, Lcom/bumptech/glide/load/engine/x;->h(Lcom/bumptech/glide/load/j/n$a;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
