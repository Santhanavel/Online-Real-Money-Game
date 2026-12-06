.class public Lcom/clevertap/android/sdk/gif/GifImageView;
.super Landroidx/appcompat/widget/AppCompatImageView;
.source "GifImageView.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/clevertap/android/sdk/gif/GifImageView$c;,
        Lcom/clevertap/android/sdk/gif/GifImageView$d;,
        Lcom/clevertap/android/sdk/gif/GifImageView$e;
    }
.end annotation


# instance fields
.field private c:Z

.field private d:Lcom/clevertap/android/sdk/gif/GifImageView$c;

.field private e:Lcom/clevertap/android/sdk/gif/GifImageView$d;

.field private f:Ljava/lang/Thread;

.field private g:Lcom/clevertap/android/sdk/gif/GifImageView$e;

.field private h:J

.field private i:Lcom/clevertap/android/sdk/gif/a;

.field private final j:Landroid/os/Handler;

.field private k:Z

.field private l:Z

.field private m:Landroid/graphics/Bitmap;

.field private final n:Ljava/lang/Runnable;

.field private final o:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/appcompat/widget/AppCompatImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->d:Lcom/clevertap/android/sdk/gif/GifImageView$c;

    .line 3
    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->e:Lcom/clevertap/android/sdk/gif/GifImageView$d;

    .line 4
    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->g:Lcom/clevertap/android/sdk/gif/GifImageView$e;

    const-wide/16 p1, -0x1

    .line 5
    iput-wide p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->h:J

    .line 6
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->j:Landroid/os/Handler;

    .line 7
    new-instance p1, Lcom/clevertap/android/sdk/gif/GifImageView$a;

    invoke-direct {p1, p0}, Lcom/clevertap/android/sdk/gif/GifImageView$a;-><init>(Lcom/clevertap/android/sdk/gif/GifImageView;)V

    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->n:Ljava/lang/Runnable;

    .line 8
    new-instance p1, Lcom/clevertap/android/sdk/gif/GifImageView$b;

    invoke-direct {p1, p0}, Lcom/clevertap/android/sdk/gif/GifImageView$b;-><init>(Lcom/clevertap/android/sdk/gif/GifImageView;)V

    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->o:Ljava/lang/Runnable;

    return-void
.end method

.method static synthetic c(Lcom/clevertap/android/sdk/gif/GifImageView;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->m:Landroid/graphics/Bitmap;

    return-object p0
.end method

.method static synthetic d(Lcom/clevertap/android/sdk/gif/GifImageView;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->m:Landroid/graphics/Bitmap;

    return-object p1
.end method

.method static synthetic e(Lcom/clevertap/android/sdk/gif/GifImageView;Lcom/clevertap/android/sdk/gif/a;)Lcom/clevertap/android/sdk/gif/a;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    return-object p1
.end method

.method static synthetic f(Lcom/clevertap/android/sdk/gif/GifImageView;Ljava/lang/Thread;)Ljava/lang/Thread;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->f:Ljava/lang/Thread;

    return-object p1
.end method

.method static synthetic g(Lcom/clevertap/android/sdk/gif/GifImageView;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->l:Z

    return p1
.end method

.method private h()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->c:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->k:Z

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->f:Ljava/lang/Thread;

    if-nez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private l()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/gif/GifImageView;->h()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    new-instance v0, Ljava/lang/Thread;

    invoke-direct {v0, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->f:Ljava/lang/Thread;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_0
    return-void
.end method


# virtual methods
.method public getFrameCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/gif/a;->g()I

    move-result v0

    return v0
.end method

.method public getFramesDisplayDuration()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->h:J

    return-wide v0
.end method

.method public getGifHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/gif/a;->i()I

    move-result v0

    return v0
.end method

.method public getGifWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/gif/a;->m()I

    move-result v0

    return v0
.end method

.method public getOnAnimationStop()Lcom/clevertap/android/sdk/gif/GifImageView$d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->e:Lcom/clevertap/android/sdk/gif/GifImageView$d;

    return-object v0
.end method

.method public getOnFrameAvailable()Lcom/clevertap/android/sdk/gif/GifImageView$e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->g:Lcom/clevertap/android/sdk/gif/GifImageView$e;

    return-object v0
.end method

.method public i()V
    .locals 2

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->c:Z

    .line 2
    iput-boolean v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->k:Z

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->l:Z

    .line 4
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/gif/GifImageView;->m()V

    .line 5
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->j:Landroid/os/Handler;

    iget-object v1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->n:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public j(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/gif/a;->e()I

    move-result v0

    if-ne v0, p1, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    const/4 v1, 0x1

    sub-int/2addr p1, v1

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/gif/a;->w(I)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-boolean p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->c:Z

    if-nez p1, :cond_1

    .line 3
    iput-boolean v1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->k:Z

    .line 4
    invoke-direct {p0}, Lcom/clevertap/android/sdk/gif/GifImageView;->l()V

    :cond_1
    return-void
.end method

.method public k()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->c:Z

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/gif/GifImageView;->l()V

    return-void
.end method

.method public m()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->c:Z

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->f:Ljava/lang/Thread;

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->f:Ljava/lang/Thread;

    :cond_0
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->onDetachedFromWindow()V

    .line 2
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/gif/GifImageView;->i()V

    return-void
.end method

.method public run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->d:Lcom/clevertap/android/sdk/gif/GifImageView$c;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0}, Lcom/clevertap/android/sdk/gif/GifImageView$c;->a()V

    .line 3
    :cond_0
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->c:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->k:Z

    if-nez v0, :cond_1

    goto :goto_4

    .line 4
    :cond_1
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/gif/a;->a()Z

    move-result v0

    const-wide/16 v1, 0x0

    .line 5
    :try_start_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v3

    .line 6
    iget-object v5, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/gif/a;->l()Landroid/graphics/Bitmap;

    move-result-object v5

    iput-object v5, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->m:Landroid/graphics/Bitmap;

    .line 7
    iget-object v6, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->g:Lcom/clevertap/android/sdk/gif/GifImageView$e;

    if-eqz v6, :cond_2

    .line 8
    iget-object v6, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->g:Lcom/clevertap/android/sdk/gif/GifImageView$e;

    invoke-interface {v6, v5}, Lcom/clevertap/android/sdk/gif/GifImageView$e;->a(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v5

    iput-object v5, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->m:Landroid/graphics/Bitmap;

    .line 9
    :cond_2
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v5

    sub-long/2addr v5, v3

    const-wide/32 v3, 0xf4240

    div-long/2addr v5, v3
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1

    .line 10
    :try_start_1
    iget-object v3, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->j:Landroid/os/Handler;

    iget-object v4, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->o:Ljava/lang/Runnable;

    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_1
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    nop

    goto :goto_0

    :catch_1
    move-wide v5, v1

    :goto_0
    const/4 v3, 0x0

    .line 11
    iput-boolean v3, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->k:Z

    .line 12
    iget-boolean v4, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->c:Z

    if-eqz v4, :cond_6

    if-nez v0, :cond_3

    goto :goto_3

    .line 13
    :cond_3
    :try_start_2
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/gif/a;->k()I

    move-result v0

    int-to-long v3, v0

    sub-long/2addr v3, v5

    long-to-int v0, v3

    if-lez v0, :cond_5

    .line 14
    iget-wide v3, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->h:J

    cmp-long v5, v3, v1

    if-lez v5, :cond_4

    iget-wide v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->h:J

    goto :goto_1

    :cond_4
    int-to-long v0, v0

    :goto_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    nop

    .line 15
    :cond_5
    :goto_2
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->c:Z

    if-nez v0, :cond_0

    goto :goto_4

    .line 16
    :cond_6
    :goto_3
    iput-boolean v3, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->c:Z

    .line 17
    :goto_4
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->l:Z

    if-eqz v0, :cond_7

    .line 18
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->j:Landroid/os/Handler;

    iget-object v1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->n:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_7
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->f:Ljava/lang/Thread;

    .line 20
    iget-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->e:Lcom/clevertap/android/sdk/gif/GifImageView$d;

    if-eqz v0, :cond_8

    .line 21
    invoke-interface {v0}, Lcom/clevertap/android/sdk/gif/GifImageView$d;->a()V

    :cond_8
    return-void
.end method

.method public setBytes([B)V
    .locals 1

    .line 1
    new-instance v0, Lcom/clevertap/android/sdk/gif/a;

    invoke-direct {v0}, Lcom/clevertap/android/sdk/gif/a;-><init>()V

    iput-object v0, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    .line 2
    :try_start_0
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/gif/a;->n([B)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 3
    iget-boolean p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->c:Z

    if-eqz p1, :cond_0

    .line 4
    invoke-direct {p0}, Lcom/clevertap/android/sdk/gif/GifImageView;->l()V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 5
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/gif/GifImageView;->j(I)V

    :goto_0
    return-void

    :catch_0
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->i:Lcom/clevertap/android/sdk/gif/a;

    return-void
.end method

.method public setFramesDisplayDuration(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->h:J

    return-void
.end method

.method public setOnAnimationStart(Lcom/clevertap/android/sdk/gif/GifImageView$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->d:Lcom/clevertap/android/sdk/gif/GifImageView$c;

    return-void
.end method

.method public setOnAnimationStop(Lcom/clevertap/android/sdk/gif/GifImageView$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->e:Lcom/clevertap/android/sdk/gif/GifImageView$d;

    return-void
.end method

.method public setOnFrameAvailable(Lcom/clevertap/android/sdk/gif/GifImageView$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/gif/GifImageView;->g:Lcom/clevertap/android/sdk/gif/GifImageView$e;

    return-void
.end method
