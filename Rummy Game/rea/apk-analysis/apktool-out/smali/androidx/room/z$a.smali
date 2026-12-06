.class final Landroidx/room/z$a;
.super Ljava/lang/Object;
.source "AutoClosingRoomOpenHelper.java"

# interfaces
.implements Lu/g/a/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/room/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation


# instance fields
.field private final a:Landroidx/room/y;


# direct methods
.method constructor <init>(Landroidx/room/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    return-void
.end method

.method static synthetic a(Ljava/lang/String;Lu/g/a/b;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p1, p0}, Lu/g/a/b;->execSQL(Ljava/lang/String;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method static synthetic b(Ljava/lang/String;[Ljava/lang/Object;Lu/g/a/b;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p2, p0, p1}, Lu/g/a/b;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method static synthetic c(Lu/g/a/b;)Ljava/lang/Boolean;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x10

    if-lt v0, v1, :cond_0

    .line 2
    invoke-interface {p0}, Lu/g/a/b;->isWriteAheadLoggingEnabled()Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 3
    :cond_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p0
.end method

.method static synthetic f(Lu/g/a/b;)Ljava/lang/Object;
    .locals 0

    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public M(Lu/g/a/e;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->e()Lu/g/a/b;

    move-result-object v0

    .line 2
    invoke-interface {v0, p1, p2}, Lu/g/a/b;->M(Lu/g/a/e;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    new-instance p2, Landroidx/room/z$c;

    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-direct {p2, p1, v0}, Landroidx/room/z$c;-><init>(Landroid/database/Cursor;Landroidx/room/y;)V

    return-object p2

    :catchall_0
    move-exception p1

    .line 4
    iget-object p2, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {p2}, Landroidx/room/y;->b()V

    .line 5
    throw p1
.end method

.method public b0(Ljava/lang/String;)Landroid/database/Cursor;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->e()Lu/g/a/b;

    move-result-object v0

    .line 2
    invoke-interface {v0, p1}, Lu/g/a/b;->b0(Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    new-instance v0, Landroidx/room/z$c;

    iget-object v1, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-direct {v0, p1, v1}, Landroidx/room/z$c;-><init>(Landroid/database/Cursor;Landroidx/room/y;)V

    return-object v0

    :catchall_0
    move-exception p1

    .line 4
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->b()V

    .line 5
    throw p1
.end method

.method public beginTransaction()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->e()Lu/g/a/b;

    move-result-object v0

    .line 2
    :try_start_0
    invoke-interface {v0}, Lu/g/a/b;->beginTransaction()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 3
    iget-object v1, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v1}, Landroidx/room/y;->b()V

    .line 4
    throw v0
.end method

.method public beginTransactionNonExclusive()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->e()Lu/g/a/b;

    move-result-object v0

    .line 2
    :try_start_0
    invoke-interface {v0}, Lu/g/a/b;->beginTransactionNonExclusive()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 3
    iget-object v1, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v1}, Landroidx/room/y;->b()V

    .line 4
    throw v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->a()V

    return-void
.end method

.method public endTransaction()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->d()Lu/g/a/b;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->d()Lu/g/a/b;

    move-result-object v0

    invoke-interface {v0}, Lu/g/a/b;->endTransaction()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->b()V

    return-void

    :catchall_0
    move-exception v0

    iget-object v1, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v1}, Landroidx/room/y;->b()V

    .line 4
    throw v0

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "End transaction called but delegateDb is null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public execSQL(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/SQLException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    new-instance v1, Landroidx/room/f;

    invoke-direct {v1, p1}, Landroidx/room/f;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroidx/room/y;->c(Lu/a/a/c/a;)Ljava/lang/Object;

    return-void
.end method

.method public execSQL(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/SQLException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    new-instance v1, Landroidx/room/d;

    invoke-direct {v1, p1, p2}, Landroidx/room/d;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroidx/room/y;->c(Lu/a/a/c/a;)Ljava/lang/Object;

    return-void
.end method

.method g()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    sget-object v1, Landroidx/room/e;->a:Landroidx/room/e;

    invoke-virtual {v0, v1}, Landroidx/room/y;->c(Lu/a/a/c/a;)Ljava/lang/Object;

    return-void
.end method

.method public getAttachedDbs()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    sget-object v1, Landroidx/room/h;->a:Landroidx/room/h;

    invoke-virtual {v0, v1}, Landroidx/room/y;->c(Lu/a/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public getPath()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    sget-object v1, Landroidx/room/x;->a:Landroidx/room/x;

    invoke-virtual {v0, v1}, Landroidx/room/y;->c(Lu/a/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public inTransaction()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->d()Lu/g/a/b;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_0
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    sget-object v1, Landroidx/room/w;->a:Landroidx/room/w;

    invoke-virtual {v0, v1}, Landroidx/room/y;->c(Lu/a/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->d()Lu/g/a/b;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_0
    invoke-interface {v0}, Lu/g/a/b;->isOpen()Z

    move-result v0

    return v0
.end method

.method public isWriteAheadLoggingEnabled()Z
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnsafeNewApiCall"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    sget-object v1, Landroidx/room/c;->a:Landroidx/room/c;

    invoke-virtual {v0, v1}, Landroidx/room/y;->c(Lu/a/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public l0(Lu/g/a/e;)Landroid/database/Cursor;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->e()Lu/g/a/b;

    move-result-object v0

    .line 2
    invoke-interface {v0, p1}, Lu/g/a/b;->l0(Lu/g/a/e;)Landroid/database/Cursor;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    new-instance v0, Landroidx/room/z$c;

    iget-object v1, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-direct {v0, p1, v1}, Landroidx/room/z$c;-><init>(Landroid/database/Cursor;Landroidx/room/y;)V

    return-object v0

    :catchall_0
    move-exception p1

    .line 4
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->b()V

    .line 5
    throw p1
.end method

.method public setTransactionSuccessful()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->d()Lu/g/a/b;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0}, Lu/g/a/b;->setTransactionSuccessful()V

    return-void

    .line 3
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "setTransactionSuccessful called but delegateDb is null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public t(Ljava/lang/String;)Lu/g/a/f;
    .locals 2

    .line 1
    new-instance v0, Landroidx/room/z$b;

    iget-object v1, p0, Landroidx/room/z$a;->a:Landroidx/room/y;

    invoke-direct {v0, p1, v1}, Landroidx/room/z$b;-><init>(Ljava/lang/String;Landroidx/room/y;)V

    return-object v0
.end method
