.class Landroidx/room/y$b;
.super Ljava/lang/Object;
.source "AutoCloser.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/room/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/room/y;


# direct methods
.method constructor <init>(Landroidx/room/y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/room/y$b;->a:Landroidx/room/y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/room/y$b;->a:Landroidx/room/y;

    iget-object v0, v0, Landroidx/room/y;->d:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v1

    iget-object v3, p0, Landroidx/room/y$b;->a:Landroidx/room/y;

    iget-wide v3, v3, Landroidx/room/y;->h:J

    sub-long/2addr v1, v3

    iget-object v3, p0, Landroidx/room/y$b;->a:Landroidx/room/y;

    iget-wide v3, v3, Landroidx/room/y;->e:J

    cmp-long v5, v1, v3

    if-gez v5, :cond_0

    .line 3
    monitor-exit v0

    return-void

    .line 4
    :cond_0
    iget-object v1, p0, Landroidx/room/y$b;->a:Landroidx/room/y;

    iget v1, v1, Landroidx/room/y;->g:I

    if-eqz v1, :cond_1

    .line 5
    monitor-exit v0

    return-void

    .line 6
    :cond_1
    iget-object v1, p0, Landroidx/room/y$b;->a:Landroidx/room/y;

    iget-object v1, v1, Landroidx/room/y;->c:Ljava/lang/Runnable;

    if-eqz v1, :cond_3

    .line 7
    iget-object v1, p0, Landroidx/room/y$b;->a:Landroidx/room/y;

    iget-object v1, v1, Landroidx/room/y;->c:Ljava/lang/Runnable;

    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    .line 8
    iget-object v1, p0, Landroidx/room/y$b;->a:Landroidx/room/y;

    iget-object v1, v1, Landroidx/room/y;->i:Lu/g/a/b;

    if-eqz v1, :cond_2

    iget-object v1, p0, Landroidx/room/y$b;->a:Landroidx/room/y;

    iget-object v1, v1, Landroidx/room/y;->i:Lu/g/a/b;

    invoke-interface {v1}, Lu/g/a/b;->isOpen()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_2

    const/4 v1, 0x0

    .line 9
    :try_start_1
    iget-object v2, p0, Landroidx/room/y$b;->a:Landroidx/room/y;

    iget-object v2, v2, Landroidx/room/y;->i:Lu/g/a/b;

    invoke-interface {v2}, Ljava/io/Closeable;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    :try_start_2
    iget-object v2, p0, Landroidx/room/y$b;->a:Landroidx/room/y;

    iput-object v1, v2, Landroidx/room/y;->i:Lu/g/a/b;

    goto :goto_0

    :catch_0
    move-exception v2

    .line 11
    invoke-static {v2}, Landroidx/room/b1/e;->a(Ljava/lang/Exception;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1

    .line 12
    :cond_2
    :goto_0
    :try_start_3
    monitor-exit v0

    return-void

    .line 13
    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "mOnAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :catchall_0
    move-exception v1

    .line 14
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v1
.end method
