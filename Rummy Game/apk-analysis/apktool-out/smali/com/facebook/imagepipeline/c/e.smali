.class public Lcom/facebook/imagepipeline/c/e;
.super Ljava/lang/Object;
.source "DynamicDefaultDiskStorageFactory.java"

# interfaces
.implements Lcom/facebook/imagepipeline/c/d;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lp1/b/b/a/c;)Lp1/b/b/a/d;
    .locals 4

    .line 1
    new-instance v0, Lp1/b/b/a/f;

    .line 2
    invoke-virtual {p1}, Lp1/b/b/a/c;->l()I

    move-result v1

    .line 3
    invoke-virtual {p1}, Lp1/b/b/a/c;->c()Lp1/b/d/c/n;

    move-result-object v2

    .line 4
    invoke-virtual {p1}, Lp1/b/b/a/c;->b()Ljava/lang/String;

    move-result-object v3

    .line 5
    invoke-virtual {p1}, Lp1/b/b/a/c;->d()Lcom/facebook/cache/common/CacheErrorLogger;

    move-result-object p1

    invoke-direct {v0, v1, v2, v3, p1}, Lp1/b/b/a/f;-><init>(ILp1/b/d/c/n;Ljava/lang/String;Lcom/facebook/cache/common/CacheErrorLogger;)V

    return-object v0
.end method
