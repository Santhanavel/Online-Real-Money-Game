.class Lcom/facebook/imagepipeline/backends/okhttp3/b$a$a;
.super Ljava/lang/Object;
.source "OkHttpNetworkFetcher.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/backends/okhttp3/b$a;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/imagepipeline/backends/okhttp3/b$a;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/backends/okhttp3/b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b$a$a;->a:Lcom/facebook/imagepipeline/backends/okhttp3/b$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b$a$a;->a:Lcom/facebook/imagepipeline/backends/okhttp3/b$a;

    iget-object v0, v0, Lcom/facebook/imagepipeline/backends/okhttp3/b$a;->a:Lokhttp3/f;

    invoke-interface {v0}, Lokhttp3/f;->cancel()V

    return-void
.end method
