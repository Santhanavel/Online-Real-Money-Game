.class public Lcom/facebook/imagepipeline/decoder/a;
.super Ljava/lang/Object;
.source "DefaultImageDecoder.java"

# interfaces
.implements Lcom/facebook/imagepipeline/decoder/b;


# instance fields
.field private final a:Lcom/facebook/imagepipeline/decoder/b;

.field private final b:Lcom/facebook/imagepipeline/decoder/b;

.field private final c:Lcom/facebook/imagepipeline/platform/d;

.field private final d:Lcom/facebook/imagepipeline/decoder/b;

.field private final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lp1/b/h/c;",
            "Lcom/facebook/imagepipeline/decoder/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/platform/d;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/facebook/imagepipeline/decoder/a;-><init>(Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/platform/d;Ljava/util/Map;)V

    return-void
.end method

.method public constructor <init>(Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/platform/d;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/decoder/b;",
            "Lcom/facebook/imagepipeline/decoder/b;",
            "Lcom/facebook/imagepipeline/platform/d;",
            "Ljava/util/Map<",
            "Lp1/b/h/c;",
            "Lcom/facebook/imagepipeline/decoder/b;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lcom/facebook/imagepipeline/decoder/a$a;

    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/decoder/a$a;-><init>(Lcom/facebook/imagepipeline/decoder/a;)V

    iput-object v0, p0, Lcom/facebook/imagepipeline/decoder/a;->d:Lcom/facebook/imagepipeline/decoder/b;

    .line 4
    iput-object p1, p0, Lcom/facebook/imagepipeline/decoder/a;->a:Lcom/facebook/imagepipeline/decoder/b;

    .line 5
    iput-object p2, p0, Lcom/facebook/imagepipeline/decoder/a;->b:Lcom/facebook/imagepipeline/decoder/b;

    .line 6
    iput-object p3, p0, Lcom/facebook/imagepipeline/decoder/a;->c:Lcom/facebook/imagepipeline/platform/d;

    .line 7
    iput-object p4, p0, Lcom/facebook/imagepipeline/decoder/a;->e:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/imagepipeline/image/d;ILcom/facebook/imagepipeline/image/h;Lcom/facebook/imagepipeline/common/b;)Lcom/facebook/imagepipeline/image/b;
    .locals 2

    .line 1
    iget-object v0, p4, Lcom/facebook/imagepipeline/common/b;->i:Lcom/facebook/imagepipeline/decoder/b;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/facebook/imagepipeline/decoder/b;->a(Lcom/facebook/imagepipeline/image/d;ILcom/facebook/imagepipeline/image/h;Lcom/facebook/imagepipeline/common/b;)Lcom/facebook/imagepipeline/image/b;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->x()Lp1/b/h/c;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    sget-object v1, Lp1/b/h/c;->b:Lp1/b/h/c;

    if-ne v0, v1, :cond_2

    .line 5
    :cond_1
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->y()Ljava/io/InputStream;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 6
    invoke-static {v1}, Lp1/b/h/d;->c(Ljava/io/InputStream;)Lp1/b/h/c;

    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Lcom/facebook/imagepipeline/image/d;->y0(Lp1/b/h/c;)V

    .line 8
    :cond_2
    iget-object v1, p0, Lcom/facebook/imagepipeline/decoder/a;->e:Ljava/util/Map;

    if-eqz v1, :cond_3

    .line 9
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/imagepipeline/decoder/b;

    if-eqz v0, :cond_3

    .line 10
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/facebook/imagepipeline/decoder/b;->a(Lcom/facebook/imagepipeline/image/d;ILcom/facebook/imagepipeline/image/h;Lcom/facebook/imagepipeline/common/b;)Lcom/facebook/imagepipeline/image/b;

    move-result-object p1

    return-object p1

    .line 11
    :cond_3
    iget-object v0, p0, Lcom/facebook/imagepipeline/decoder/a;->d:Lcom/facebook/imagepipeline/decoder/b;

    invoke-interface {v0, p1, p2, p3, p4}, Lcom/facebook/imagepipeline/decoder/b;->a(Lcom/facebook/imagepipeline/image/d;ILcom/facebook/imagepipeline/image/h;Lcom/facebook/imagepipeline/common/b;)Lcom/facebook/imagepipeline/image/b;

    move-result-object p1

    return-object p1
.end method

.method public b(Lcom/facebook/imagepipeline/image/d;ILcom/facebook/imagepipeline/image/h;Lcom/facebook/imagepipeline/common/b;)Lcom/facebook/imagepipeline/image/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/decoder/a;->b:Lcom/facebook/imagepipeline/decoder/b;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/facebook/imagepipeline/decoder/b;->a(Lcom/facebook/imagepipeline/image/d;ILcom/facebook/imagepipeline/image/h;Lcom/facebook/imagepipeline/common/b;)Lcom/facebook/imagepipeline/image/b;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance p2, Lcom/facebook/imagepipeline/decoder/DecodeException;

    const-string p3, "Animated WebP support not set up!"

    invoke-direct {p2, p3, p1}, Lcom/facebook/imagepipeline/decoder/DecodeException;-><init>(Ljava/lang/String;Lcom/facebook/imagepipeline/image/d;)V

    throw p2
.end method

.method public c(Lcom/facebook/imagepipeline/image/d;ILcom/facebook/imagepipeline/image/h;Lcom/facebook/imagepipeline/common/b;)Lcom/facebook/imagepipeline/image/b;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->G()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    .line 2
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->w()I

    move-result v0

    if-eq v0, v1, :cond_1

    .line 3
    iget-boolean v0, p4, Lcom/facebook/imagepipeline/common/b;->f:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/facebook/imagepipeline/decoder/a;->a:Lcom/facebook/imagepipeline/decoder/b;

    if-eqz v0, :cond_0

    .line 4
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/facebook/imagepipeline/decoder/b;->a(Lcom/facebook/imagepipeline/image/d;ILcom/facebook/imagepipeline/image/h;Lcom/facebook/imagepipeline/common/b;)Lcom/facebook/imagepipeline/image/b;

    move-result-object p1

    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p0, p1, p4}, Lcom/facebook/imagepipeline/decoder/a;->e(Lcom/facebook/imagepipeline/image/d;Lcom/facebook/imagepipeline/common/b;)Lcom/facebook/imagepipeline/image/c;

    move-result-object p1

    return-object p1

    .line 6
    :cond_1
    new-instance p2, Lcom/facebook/imagepipeline/decoder/DecodeException;

    const-string p3, "image width or height is incorrect"

    invoke-direct {p2, p3, p1}, Lcom/facebook/imagepipeline/decoder/DecodeException;-><init>(Ljava/lang/String;Lcom/facebook/imagepipeline/image/d;)V

    throw p2
.end method

.method public d(Lcom/facebook/imagepipeline/image/d;ILcom/facebook/imagepipeline/image/h;Lcom/facebook/imagepipeline/common/b;)Lcom/facebook/imagepipeline/image/c;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/decoder/a;->c:Lcom/facebook/imagepipeline/platform/d;

    iget-object v2, p4, Lcom/facebook/imagepipeline/common/b;->g:Landroid/graphics/Bitmap$Config;

    iget-object v5, p4, Lcom/facebook/imagepipeline/common/b;->k:Landroid/graphics/ColorSpace;

    const/4 v3, 0x0

    move-object v1, p1

    move v4, p2

    .line 2
    invoke-interface/range {v0 .. v5}, Lcom/facebook/imagepipeline/platform/d;->c(Lcom/facebook/imagepipeline/image/d;Landroid/graphics/Bitmap$Config;Landroid/graphics/Rect;ILandroid/graphics/ColorSpace;)Lcom/facebook/common/references/a;

    move-result-object p2

    .line 3
    :try_start_0
    iget-object v0, p4, Lcom/facebook/imagepipeline/common/b;->j:Lcom/facebook/imagepipeline/l/a;

    .line 4
    invoke-static {v0, p2}, Lcom/facebook/imagepipeline/l/b;->a(Lcom/facebook/imagepipeline/l/a;Lcom/facebook/common/references/a;)Z

    move-result v0

    .line 5
    new-instance v1, Lcom/facebook/imagepipeline/image/c;

    .line 6
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->D()I

    move-result v2

    .line 7
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->p()I

    move-result p1

    invoke-direct {v1, p2, p3, v2, p1}, Lcom/facebook/imagepipeline/image/c;-><init>(Lcom/facebook/common/references/a;Lcom/facebook/imagepipeline/image/h;II)V

    const-string p1, "is_rounded"

    if-eqz v0, :cond_0

    .line 8
    iget-object p3, p4, Lcom/facebook/imagepipeline/common/b;->j:Lcom/facebook/imagepipeline/l/a;

    :cond_0
    const/4 p3, 0x0

    .line 9
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p3

    .line 10
    invoke-virtual {v1, p1, p3}, Lcom/facebook/imagepipeline/image/b;->l(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    invoke-virtual {p2}, Lcom/facebook/common/references/a;->close()V

    return-object v1

    :catchall_0
    move-exception p1

    invoke-virtual {p2}, Lcom/facebook/common/references/a;->close()V

    .line 12
    throw p1
.end method

.method public e(Lcom/facebook/imagepipeline/image/d;Lcom/facebook/imagepipeline/common/b;)Lcom/facebook/imagepipeline/image/c;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/decoder/a;->c:Lcom/facebook/imagepipeline/platform/d;

    iget-object v1, p2, Lcom/facebook/imagepipeline/common/b;->g:Landroid/graphics/Bitmap$Config;

    iget-object v2, p2, Lcom/facebook/imagepipeline/common/b;->k:Landroid/graphics/ColorSpace;

    const/4 v3, 0x0

    .line 2
    invoke-interface {v0, p1, v1, v3, v2}, Lcom/facebook/imagepipeline/platform/d;->a(Lcom/facebook/imagepipeline/image/d;Landroid/graphics/Bitmap$Config;Landroid/graphics/Rect;Landroid/graphics/ColorSpace;)Lcom/facebook/common/references/a;

    move-result-object v0

    .line 3
    :try_start_0
    iget-object v1, p2, Lcom/facebook/imagepipeline/common/b;->j:Lcom/facebook/imagepipeline/l/a;

    .line 4
    invoke-static {v1, v0}, Lcom/facebook/imagepipeline/l/b;->a(Lcom/facebook/imagepipeline/l/a;Lcom/facebook/common/references/a;)Z

    move-result v1

    .line 5
    new-instance v2, Lcom/facebook/imagepipeline/image/c;

    sget-object v3, Lcom/facebook/imagepipeline/image/g;->d:Lcom/facebook/imagepipeline/image/h;

    .line 6
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->D()I

    move-result v4

    .line 7
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->p()I

    move-result p1

    invoke-direct {v2, v0, v3, v4, p1}, Lcom/facebook/imagepipeline/image/c;-><init>(Lcom/facebook/common/references/a;Lcom/facebook/imagepipeline/image/h;II)V

    const-string p1, "is_rounded"

    if-eqz v1, :cond_0

    .line 8
    iget-object p2, p2, Lcom/facebook/imagepipeline/common/b;->j:Lcom/facebook/imagepipeline/l/a;

    :cond_0
    const/4 p2, 0x0

    .line 9
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    .line 10
    invoke-virtual {v2, p1, p2}, Lcom/facebook/imagepipeline/image/b;->l(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    invoke-virtual {v0}, Lcom/facebook/common/references/a;->close()V

    return-object v2

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, Lcom/facebook/common/references/a;->close()V

    .line 12
    throw p1
.end method
