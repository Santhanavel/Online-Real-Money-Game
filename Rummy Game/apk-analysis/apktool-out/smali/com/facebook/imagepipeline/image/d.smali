.class public Lcom/facebook/imagepipeline/image/d;
.super Ljava/lang/Object;
.source "EncodedImage.java"

# interfaces
.implements Ljava/io/Closeable;


# static fields
.field private static m:Z


# instance fields
.field private final a:Lcom/facebook/common/references/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/io/FileInputStream;",
            ">;"
        }
    .end annotation
.end field

.field private c:Lp1/b/h/c;

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:Lcom/facebook/imagepipeline/common/a;

.field private k:Landroid/graphics/ColorSpace;

.field private l:Z


# direct methods
.method public constructor <init>(Lcom/facebook/common/references/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lp1/b/h/c;->b:Lp1/b/h/c;

    iput-object v0, p0, Lcom/facebook/imagepipeline/image/d;->c:Lp1/b/h/c;

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    const/4 v1, 0x0

    .line 4
    iput v1, p0, Lcom/facebook/imagepipeline/image/d;->e:I

    .line 5
    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->f:I

    .line 6
    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->g:I

    const/4 v1, 0x1

    .line 7
    iput v1, p0, Lcom/facebook/imagepipeline/image/d;->h:I

    .line 8
    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->i:I

    .line 9
    invoke-static {p1}, Lcom/facebook/common/references/a;->s(Lcom/facebook/common/references/a;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0}, Lp1/b/d/c/k;->b(Ljava/lang/Boolean;)V

    .line 10
    invoke-virtual {p1}, Lcom/facebook/common/references/a;->b()Lcom/facebook/common/references/a;

    move-result-object p1

    iput-object p1, p0, Lcom/facebook/imagepipeline/image/d;->a:Lcom/facebook/common/references/a;

    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lcom/facebook/imagepipeline/image/d;->b:Lp1/b/d/c/n;

    return-void
.end method

.method public constructor <init>(Lp1/b/d/c/n;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/b/d/c/n<",
            "Ljava/io/FileInputStream;",
            ">;)V"
        }
    .end annotation

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    sget-object v0, Lp1/b/h/c;->b:Lp1/b/h/c;

    iput-object v0, p0, Lcom/facebook/imagepipeline/image/d;->c:Lp1/b/h/c;

    const/4 v0, -0x1

    .line 14
    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    const/4 v1, 0x0

    .line 15
    iput v1, p0, Lcom/facebook/imagepipeline/image/d;->e:I

    .line 16
    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->f:I

    .line 17
    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->g:I

    const/4 v1, 0x1

    .line 18
    iput v1, p0, Lcom/facebook/imagepipeline/image/d;->h:I

    .line 19
    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->i:I

    .line 20
    invoke-static {p1}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lcom/facebook/imagepipeline/image/d;->a:Lcom/facebook/common/references/a;

    .line 22
    iput-object p1, p0, Lcom/facebook/imagepipeline/image/d;->b:Lp1/b/d/c/n;

    return-void
.end method

.method public constructor <init>(Lp1/b/d/c/n;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/b/d/c/n<",
            "Ljava/io/FileInputStream;",
            ">;I)V"
        }
    .end annotation

    .line 23
    invoke-direct {p0, p1}, Lcom/facebook/imagepipeline/image/d;-><init>(Lp1/b/d/c/n;)V

    .line 24
    iput p2, p0, Lcom/facebook/imagepipeline/image/d;->i:I

    return-void
.end method

.method private J()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->y()Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Lp1/b/h/d;->c(Ljava/io/InputStream;)Lp1/b/h/c;

    move-result-object v0

    .line 2
    iput-object v0, p0, Lcom/facebook/imagepipeline/image/d;->c:Lp1/b/h/c;

    .line 3
    invoke-static {v0}, Lp1/b/h/b;->b(Lp1/b/h/c;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    invoke-direct {p0}, Lcom/facebook/imagepipeline/image/d;->j0()Landroid/util/Pair;

    move-result-object v1

    goto :goto_0

    .line 5
    :cond_0
    invoke-direct {p0}, Lcom/facebook/imagepipeline/image/d;->i0()Lcom/facebook/imageutils/b;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imageutils/b;->b()Landroid/util/Pair;

    move-result-object v1

    .line 6
    :goto_0
    sget-object v2, Lp1/b/h/b;->a:Lp1/b/h/c;

    const/4 v3, -0x1

    if-ne v0, v2, :cond_1

    iget v2, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    if-ne v2, v3, :cond_1

    if-eqz v1, :cond_3

    .line 7
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->y()Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Lcom/facebook/imageutils/c;->b(Ljava/io/InputStream;)I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->e:I

    .line 8
    invoke-static {v0}, Lcom/facebook/imageutils/c;->a(I)I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    goto :goto_1

    .line 9
    :cond_1
    sget-object v1, Lp1/b/h/b;->k:Lp1/b/h/c;

    if-ne v0, v1, :cond_2

    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    if-ne v0, v3, :cond_2

    .line 10
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->y()Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Lcom/facebook/imageutils/HeifExifUtil;->a(Ljava/io/InputStream;)I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->e:I

    .line 11
    invoke-static {v0}, Lcom/facebook/imageutils/c;->a(I)I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    goto :goto_1

    .line 12
    :cond_2
    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    if-ne v0, v3, :cond_3

    const/4 v0, 0x0

    .line 13
    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    :cond_3
    :goto_1
    return-void
.end method

.method public static N(Lcom/facebook/imagepipeline/image/d;)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    if-ltz v0, :cond_0

    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->f:I

    if-ltz v0, :cond_0

    iget p0, p0, Lcom/facebook/imagepipeline/image/d;->g:I

    if-ltz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static W(Lcom/facebook/imagepipeline/image/d;)Z
    .locals 0

    if-eqz p0, :cond_0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->T()Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method private a0()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->f:I

    if-ltz v0, :cond_0

    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->g:I

    if-gez v0, :cond_1

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->Y()V

    :cond_1
    return-void
.end method

.method public static b(Lcom/facebook/imagepipeline/image/d;)Lcom/facebook/imagepipeline/image/d;
    .locals 0

    if-eqz p0, :cond_0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->a()Lcom/facebook/imagepipeline/image/d;

    move-result-object p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return-object p0
.end method

.method public static c(Lcom/facebook/imagepipeline/image/d;)V
    .locals 0

    if-eqz p0, :cond_0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->close()V

    :cond_0
    return-void
.end method

.method private i0()Lcom/facebook/imageutils/b;
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->y()Ljava/io/InputStream;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 2
    :try_start_1
    invoke-static {v0}, Lcom/facebook/imageutils/a;->b(Ljava/io/InputStream;)Lcom/facebook/imageutils/b;

    move-result-object v1

    .line 3
    invoke-virtual {v1}, Lcom/facebook/imageutils/b;->a()Landroid/graphics/ColorSpace;

    move-result-object v2

    iput-object v2, p0, Lcom/facebook/imagepipeline/image/d;->k:Landroid/graphics/ColorSpace;

    .line 4
    invoke-virtual {v1}, Lcom/facebook/imageutils/b;->b()Landroid/util/Pair;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 5
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    iput v3, p0, Lcom/facebook/imagepipeline/image/d;->f:I

    .line 6
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iput v2, p0, Lcom/facebook/imagepipeline/image/d;->g:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_0
    if-eqz v0, :cond_1

    .line 7
    :try_start_2
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    :cond_1
    return-object v1

    :catchall_0
    move-exception v1

    goto :goto_0

    :catchall_1
    move-exception v1

    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    :try_start_3
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 8
    :catch_1
    :cond_2
    throw v1
.end method

.method private j0()Landroid/util/Pair;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->y()Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Lcom/facebook/imageutils/f;->g(Ljava/io/InputStream;)Landroid/util/Pair;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, p0, Lcom/facebook/imagepipeline/image/d;->f:I

    .line 3
    iget-object v1, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, p0, Lcom/facebook/imagepipeline/image/d;->g:I

    :cond_0
    return-object v0
.end method


# virtual methods
.method public A0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/facebook/imagepipeline/image/d;->h:I

    return-void
.end method

.method public D()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/imagepipeline/image/d;->a0()V

    .line 2
    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    return v0
.end method

.method public E()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->h:I

    return v0
.end method

.method public F()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->a:Lcom/facebook/common/references/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/facebook/common/references/a;->l()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->a:Lcom/facebook/common/references/a;

    invoke-virtual {v0}, Lcom/facebook/common/references/a;->l()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/common/memory/PooledByteBuffer;

    invoke-interface {v0}, Lcom/facebook/common/memory/PooledByteBuffer;->size()I

    move-result v0

    return v0

    .line 3
    :cond_0
    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->i:I

    return v0
.end method

.method public F0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/facebook/imagepipeline/image/d;->f:I

    return-void
.end method

.method public G()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/imagepipeline/image/d;->a0()V

    .line 2
    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->f:I

    return v0
.end method

.method protected H()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/image/d;->l:Z

    return v0
.end method

.method public L(I)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->c:Lp1/b/h/c;

    sget-object v1, Lp1/b/h/b;->a:Lp1/b/h/c;

    const/4 v2, 0x1

    if-eq v0, v1, :cond_0

    sget-object v1, Lp1/b/h/b;->l:Lp1/b/h/c;

    if-eq v0, v1, :cond_0

    return v2

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->b:Lp1/b/d/c/n;

    if-eqz v0, :cond_1

    return v2

    .line 3
    :cond_1
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->a:Lcom/facebook/common/references/a;

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->a:Lcom/facebook/common/references/a;

    invoke-virtual {v0}, Lcom/facebook/common/references/a;->l()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/common/memory/PooledByteBuffer;

    add-int/lit8 v1, p1, -0x2

    .line 5
    invoke-interface {v0, v1}, Lcom/facebook/common/memory/PooledByteBuffer;->d(I)B

    move-result v1

    const/4 v3, -0x1

    if-ne v1, v3, :cond_2

    sub-int/2addr p1, v2

    .line 6
    invoke-interface {v0, p1}, Lcom/facebook/common/memory/PooledByteBuffer;->d(I)B

    move-result p1

    const/16 v0, -0x27

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    :goto_0
    return v2
.end method

.method public declared-synchronized T()Z
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->a:Lcom/facebook/common/references/a;

    invoke-static {v0}, Lcom/facebook/common/references/a;->s(Lcom/facebook/common/references/a;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->b:Lp1/b/d/c/n;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public Y()V
    .locals 1

    .line 1
    sget-boolean v0, Lcom/facebook/imagepipeline/image/d;->m:Z

    if-nez v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/facebook/imagepipeline/image/d;->J()V

    return-void

    .line 3
    :cond_0
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/image/d;->l:Z

    if-eqz v0, :cond_1

    return-void

    .line 4
    :cond_1
    invoke-direct {p0}, Lcom/facebook/imagepipeline/image/d;->J()V

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/facebook/imagepipeline/image/d;->l:Z

    return-void
.end method

.method public a()Lcom/facebook/imagepipeline/image/d;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->b:Lp1/b/d/c/n;

    if-eqz v0, :cond_0

    .line 2
    new-instance v1, Lcom/facebook/imagepipeline/image/d;

    iget v2, p0, Lcom/facebook/imagepipeline/image/d;->i:I

    invoke-direct {v1, v0, v2}, Lcom/facebook/imagepipeline/image/d;-><init>(Lp1/b/d/c/n;I)V

    goto :goto_1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->a:Lcom/facebook/common/references/a;

    .line 4
    invoke-static {v0}, Lcom/facebook/common/references/a;->f(Lcom/facebook/common/references/a;)Lcom/facebook/common/references/a;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v1, 0x0

    goto :goto_0

    .line 5
    :cond_1
    :try_start_0
    new-instance v1, Lcom/facebook/imagepipeline/image/d;

    invoke-direct {v1, v0}, Lcom/facebook/imagepipeline/image/d;-><init>(Lcom/facebook/common/references/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    :goto_0
    invoke-static {v0}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V

    :goto_1
    if-eqz v1, :cond_2

    .line 7
    invoke-virtual {v1, p0}, Lcom/facebook/imagepipeline/image/d;->f(Lcom/facebook/imagepipeline/image/d;)V

    :cond_2
    return-object v1

    :catchall_0
    move-exception v1

    .line 8
    invoke-static {v0}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V

    .line 9
    throw v1
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->a:Lcom/facebook/common/references/a;

    invoke-static {v0}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V

    return-void
.end method

.method public f(Lcom/facebook/imagepipeline/image/d;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->x()Lp1/b/h/c;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/image/d;->c:Lp1/b/h/c;

    .line 2
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->G()I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->f:I

    .line 3
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->w()I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->g:I

    .line 4
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->D()I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    .line 5
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->p()I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->e:I

    .line 6
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->E()I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->h:I

    .line 7
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->F()I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/image/d;->i:I

    .line 8
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->l()Lcom/facebook/imagepipeline/common/a;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/image/d;->j:Lcom/facebook/imagepipeline/common/a;

    .line 9
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->m()Landroid/graphics/ColorSpace;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/image/d;->k:Landroid/graphics/ColorSpace;

    .line 10
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/d;->H()Z

    move-result p1

    iput-boolean p1, p0, Lcom/facebook/imagepipeline/image/d;->l:Z

    return-void
.end method

.method public g()Lcom/facebook/common/references/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->a:Lcom/facebook/common/references/a;

    invoke-static {v0}, Lcom/facebook/common/references/a;->f(Lcom/facebook/common/references/a;)Lcom/facebook/common/references/a;

    move-result-object v0

    return-object v0
.end method

.method public l()Lcom/facebook/imagepipeline/common/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->j:Lcom/facebook/imagepipeline/common/a;

    return-object v0
.end method

.method public m()Landroid/graphics/ColorSpace;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/imagepipeline/image/d;->a0()V

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->k:Landroid/graphics/ColorSpace;

    return-object v0
.end method

.method public m0(Lcom/facebook/imagepipeline/common/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/image/d;->j:Lcom/facebook/imagepipeline/common/a;

    return-void
.end method

.method public p()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/imagepipeline/image/d;->a0()V

    .line 2
    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->e:I

    return v0
.end method

.method public r0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/facebook/imagepipeline/image/d;->e:I

    return-void
.end method

.method public s(I)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->g()Lcom/facebook/common/references/a;

    move-result-object v0

    const-string v1, ""

    if-nez v0, :cond_0

    return-object v1

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->F()I

    move-result v2

    .line 3
    invoke-static {v2, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    .line 4
    new-array v2, p1, [B

    .line 5
    :try_start_0
    invoke-virtual {v0}, Lcom/facebook/common/references/a;->l()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/facebook/common/memory/PooledByteBuffer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v3, :cond_1

    .line 6
    invoke-virtual {v0}, Lcom/facebook/common/references/a;->close()V

    return-object v1

    :cond_1
    const/4 v1, 0x0

    .line 7
    :try_start_1
    invoke-interface {v3, v1, v2, v1, p1}, Lcom/facebook/common/memory/PooledByteBuffer;->k(I[BII)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    invoke-virtual {v0}, Lcom/facebook/common/references/a;->close()V

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    mul-int/lit8 v3, p1, 0x2

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v3, 0x0

    :goto_0
    if-ge v3, p1, :cond_2

    .line 10
    aget-byte v4, v2, v3

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/Object;

    .line 11
    invoke-static {v4}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v4

    aput-object v4, v5, v1

    const-string v4, "%02X"

    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 12
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    .line 13
    invoke-virtual {v0}, Lcom/facebook/common/references/a;->close()V

    .line 14
    throw p1
.end method

.method public w()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/imagepipeline/image/d;->a0()V

    .line 2
    iget v0, p0, Lcom/facebook/imagepipeline/image/d;->g:I

    return v0
.end method

.method public x()Lp1/b/h/c;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/imagepipeline/image/d;->a0()V

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->c:Lp1/b/h/c;

    return-object v0
.end method

.method public x0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/facebook/imagepipeline/image/d;->g:I

    return-void
.end method

.method public y()Ljava/io/InputStream;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->b:Lp1/b/d/c/n;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0}, Lp1/b/d/c/n;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/InputStream;

    return-object v0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/image/d;->a:Lcom/facebook/common/references/a;

    .line 4
    invoke-static {v0}, Lcom/facebook/common/references/a;->f(Lcom/facebook/common/references/a;)Lcom/facebook/common/references/a;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 5
    :try_start_0
    new-instance v1, Lcom/facebook/common/memory/h;

    invoke-virtual {v0}, Lcom/facebook/common/references/a;->l()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/common/memory/PooledByteBuffer;

    invoke-direct {v1, v2}, Lcom/facebook/common/memory/h;-><init>(Lcom/facebook/common/memory/PooledByteBuffer;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    invoke-static {v0}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V

    return-object v1

    :catchall_0
    move-exception v1

    invoke-static {v0}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V

    .line 7
    throw v1

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public y0(Lp1/b/h/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/image/d;->c:Lp1/b/h/c;

    return-void
.end method

.method public z()Ljava/io/InputStream;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->y()Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Ljava/io/InputStream;

    return-object v0
.end method

.method public z0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/facebook/imagepipeline/image/d;->d:I

    return-void
.end method
