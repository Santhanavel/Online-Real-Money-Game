.class public Lcom/facebook/drawee/backends/pipeline/i/c;
.super Lcom/facebook/imagepipeline/h/a;
.source "ImageOriginRequestListener.java"


# instance fields
.field private a:Ljava/lang/String;

.field private final b:Lcom/facebook/drawee/backends/pipeline/i/b;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/facebook/drawee/backends/pipeline/i/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/imagepipeline/h/a;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/facebook/drawee/backends/pipeline/i/c;->b:Lcom/facebook/drawee/backends/pipeline/i/b;

    .line 3
    invoke-virtual {p0, p1}, Lcom/facebook/drawee/backends/pipeline/i/c;->l(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public e(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/c;->b:Lcom/facebook/drawee/backends/pipeline/i/b;

    if-eqz p1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/c;->a:Ljava/lang/String;

    .line 3
    invoke-static {p2}, Lcom/facebook/drawee/backends/pipeline/i/d;->a(Ljava/lang/String;)I

    move-result v1

    .line 4
    invoke-interface {p1, v0, v1, p3, p2}, Lcom/facebook/drawee/backends/pipeline/i/b;->a(Ljava/lang/String;IZLjava/lang/String;)V

    :cond_0
    return-void
.end method

.method public l(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/c;->a:Ljava/lang/String;

    return-void
.end method
