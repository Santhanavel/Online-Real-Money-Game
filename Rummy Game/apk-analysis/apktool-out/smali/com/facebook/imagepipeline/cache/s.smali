.class public interface abstract Lcom/facebook/imagepipeline/cache/s;
.super Ljava/lang/Object;
.source "MemoryCache.java"

# interfaces
.implements Lcom/facebook/common/memory/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/imagepipeline/cache/s$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/facebook/common/memory/b;",
        "Ljava/lang/Object;"
    }
.end annotation


# virtual methods
.method public abstract b(Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)V"
        }
    .end annotation
.end method

.method public abstract c(Ljava/lang/Object;Lcom/facebook/common/references/a;)Lcom/facebook/common/references/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lcom/facebook/common/references/a<",
            "TV;>;)",
            "Lcom/facebook/common/references/a<",
            "TV;>;"
        }
    .end annotation
.end method

.method public abstract d(Lp1/b/d/c/l;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/b/d/c/l<",
            "TK;>;)I"
        }
    .end annotation
.end method

.method public abstract e(Lp1/b/d/c/l;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/b/d/c/l<",
            "TK;>;)Z"
        }
    .end annotation
.end method

.method public abstract get(Ljava/lang/Object;)Lcom/facebook/common/references/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)",
            "Lcom/facebook/common/references/a<",
            "TV;>;"
        }
    .end annotation
.end method
