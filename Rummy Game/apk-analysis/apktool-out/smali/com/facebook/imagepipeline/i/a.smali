.class public Lcom/facebook/imagepipeline/i/a;
.super Lcom/facebook/imagepipeline/request/a;
.source "IterativeBoxBlurPostProcessor.java"


# instance fields
.field private final a:I

.field private final b:I

.field private c:Lcom/facebook/cache/common/b;


# direct methods
.method public constructor <init>(II)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/facebook/imagepipeline/request/a;-><init>()V

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-lez p1, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    .line 2
    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-static {v2}, Lp1/b/d/c/k;->b(Ljava/lang/Boolean;)V

    if-lez p2, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    .line 3
    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0}, Lp1/b/d/c/k;->b(Ljava/lang/Boolean;)V

    .line 4
    iput p1, p0, Lcom/facebook/imagepipeline/i/a;->a:I

    .line 5
    iput p2, p0, Lcom/facebook/imagepipeline/i/a;->b:I

    return-void
.end method


# virtual methods
.method public getPostprocessorCacheKey()Lcom/facebook/cache/common/b;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/i/a;->c:Lcom/facebook/cache/common/b;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    .line 2
    iget v3, p0, Lcom/facebook/imagepipeline/i/a;->a:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v1, v2

    const/4 v2, 0x1

    iget v3, p0, Lcom/facebook/imagepipeline/i/a;->b:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v1, v2

    const-string v2, "i%dr%d"

    invoke-static {v0, v2, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 3
    new-instance v1, Lcom/facebook/cache/common/g;

    invoke-direct {v1, v0}, Lcom/facebook/cache/common/g;-><init>(Ljava/lang/String;)V

    iput-object v1, p0, Lcom/facebook/imagepipeline/i/a;->c:Lcom/facebook/cache/common/b;

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/i/a;->c:Lcom/facebook/cache/common/b;

    return-object v0
.end method

.method public process(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/facebook/imagepipeline/i/a;->a:I

    iget v1, p0, Lcom/facebook/imagepipeline/i/a;->b:I

    invoke-static {p1, v0, v1}, Lcom/facebook/imagepipeline/nativecode/NativeBlurFilter;->a(Landroid/graphics/Bitmap;II)V

    return-void
.end method
