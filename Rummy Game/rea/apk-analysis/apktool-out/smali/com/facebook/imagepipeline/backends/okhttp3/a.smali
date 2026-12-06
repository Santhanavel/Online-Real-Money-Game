.class public Lcom/facebook/imagepipeline/backends/okhttp3/a;
.super Ljava/lang/Object;
.source "OkHttpImagePipelineConfigFactory.java"


# direct methods
.method public static a(Landroid/content/Context;Lokhttp3/c0;)Lcom/facebook/imagepipeline/c/i$b;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/facebook/imagepipeline/c/i;->J(Landroid/content/Context;)Lcom/facebook/imagepipeline/c/i$b;

    move-result-object p0

    new-instance v0, Lcom/facebook/imagepipeline/backends/okhttp3/b;

    invoke-direct {v0, p1}, Lcom/facebook/imagepipeline/backends/okhttp3/b;-><init>(Lokhttp3/c0;)V

    .line 2
    invoke-virtual {p0, v0}, Lcom/facebook/imagepipeline/c/i$b;->M(Lcom/facebook/imagepipeline/producers/j0;)Lcom/facebook/imagepipeline/c/i$b;

    return-object p0
.end method
