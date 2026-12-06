.class final Landroidx/room/m0;
.super Ljava/lang/Object;
.source "QueryInterceptorDatabase.java"

# interfaces
.implements Lu/g/a/b;


# instance fields
.field private final a:Lu/g/a/b;

.field private final b:Landroidx/room/RoomDatabase$e;

.field private final c:Ljava/util/concurrent/Executor;


# direct methods
.method constructor <init>(Lu/g/a/b;Landroidx/room/RoomDatabase$e;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    .line 3
    iput-object p2, p0, Landroidx/room/m0;->b:Landroidx/room/RoomDatabase$e;

    .line 4
    iput-object p3, p0, Landroidx/room/m0;->c:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public M(Lu/g/a/e;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
    .locals 2

    .line 1
    new-instance p2, Landroidx/room/p0;

    invoke-direct {p2}, Landroidx/room/p0;-><init>()V

    .line 2
    invoke-interface {p1, p2}, Lu/g/a/e;->b(Lu/g/a/d;)V

    .line 3
    iget-object v0, p0, Landroidx/room/m0;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/room/j;

    invoke-direct {v1, p0, p1, p2}, Landroidx/room/j;-><init>(Landroidx/room/m0;Lu/g/a/e;Landroidx/room/p0;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 4
    iget-object p2, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {p2, p1}, Lu/g/a/b;->l0(Lu/g/a/e;)Landroid/database/Cursor;

    move-result-object p1

    return-object p1
.end method

.method public synthetic a()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->b:Landroidx/room/RoomDatabase$e;

    .line 2
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v1

    const-string v2, "BEGIN EXCLUSIVE TRANSACTION"

    .line 3
    invoke-interface {v0, v2, v1}, Landroidx/room/RoomDatabase$e;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public synthetic b()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->b:Landroidx/room/RoomDatabase$e;

    .line 2
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v1

    const-string v2, "BEGIN DEFERRED TRANSACTION"

    .line 3
    invoke-interface {v0, v2, v1}, Landroidx/room/RoomDatabase$e;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public b0(Ljava/lang/String;)Landroid/database/Cursor;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/room/k;

    invoke-direct {v1, p0, p1}, Landroidx/room/k;-><init>(Landroidx/room/m0;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 2
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0, p1}, Lu/g/a/b;->b0(Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p1

    return-object p1
.end method

.method public beginTransaction()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/room/q;

    invoke-direct {v1, p0}, Landroidx/room/q;-><init>(Landroidx/room/m0;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 2
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0}, Lu/g/a/b;->beginTransaction()V

    return-void
.end method

.method public beginTransactionNonExclusive()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/room/p;

    invoke-direct {v1, p0}, Landroidx/room/p;-><init>(Landroidx/room/m0;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 2
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0}, Lu/g/a/b;->beginTransactionNonExclusive()V

    return-void
.end method

.method public synthetic c()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->b:Landroidx/room/RoomDatabase$e;

    .line 2
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v1

    const-string v2, "END TRANSACTION"

    .line 3
    invoke-interface {v0, v2, v1}, Landroidx/room/RoomDatabase$e;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    return-void
.end method

.method public endTransaction()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/room/o;

    invoke-direct {v1, p0}, Landroidx/room/o;-><init>(Landroidx/room/m0;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 2
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0}, Lu/g/a/b;->endTransaction()V

    return-void
.end method

.method public execSQL(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/SQLException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/room/l;

    invoke-direct {v1, p0, p1}, Landroidx/room/l;-><init>(Landroidx/room/m0;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 2
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0, p1}, Lu/g/a/b;->execSQL(Ljava/lang/String;)V

    return-void
.end method

.method public execSQL(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/SQLException;
        }
    .end annotation

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-interface {v0, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 5
    iget-object p2, p0, Landroidx/room/m0;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/room/n;

    invoke-direct {v1, p0, p1, v0}, Landroidx/room/n;-><init>(Landroidx/room/m0;Ljava/lang/String;Ljava/util/List;)V

    invoke-interface {p2, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 6
    iget-object p2, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p2, p1, v0}, Lu/g/a/b;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public synthetic f(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->b:Landroidx/room/RoomDatabase$e;

    new-instance v1, Ljava/util/ArrayList;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0, p1, v1}, Landroidx/room/RoomDatabase$e;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public synthetic g(Ljava/lang/String;Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->b:Landroidx/room/RoomDatabase$e;

    invoke-interface {v0, p1, p2}, Landroidx/room/RoomDatabase$e;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public getAttachedDbs()Ljava/util/List;
    .locals 1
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
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0}, Lu/g/a/b;->getAttachedDbs()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public getPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0}, Lu/g/a/b;->getPath()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public inTransaction()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0}, Lu/g/a/b;->inTransaction()Z

    move-result v0

    return v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0}, Lu/g/a/b;->isOpen()Z

    move-result v0

    return v0
.end method

.method public isWriteAheadLoggingEnabled()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0}, Lu/g/a/b;->isWriteAheadLoggingEnabled()Z

    move-result v0

    return v0
.end method

.method public synthetic l(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->b:Landroidx/room/RoomDatabase$e;

    .line 2
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v1

    .line 3
    invoke-interface {v0, p1, v1}, Landroidx/room/RoomDatabase$e;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public l0(Lu/g/a/e;)Landroid/database/Cursor;
    .locals 3

    .line 1
    new-instance v0, Landroidx/room/p0;

    invoke-direct {v0}, Landroidx/room/p0;-><init>()V

    .line 2
    invoke-interface {p1, v0}, Lu/g/a/e;->b(Lu/g/a/d;)V

    .line 3
    iget-object v1, p0, Landroidx/room/m0;->c:Ljava/util/concurrent/Executor;

    new-instance v2, Landroidx/room/m;

    invoke-direct {v2, p0, p1, v0}, Landroidx/room/m;-><init>(Landroidx/room/m0;Lu/g/a/e;Landroidx/room/p0;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 4
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0, p1}, Lu/g/a/b;->l0(Lu/g/a/e;)Landroid/database/Cursor;

    move-result-object p1

    return-object p1
.end method

.method public synthetic m(Lu/g/a/e;Landroidx/room/p0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->b:Landroidx/room/RoomDatabase$e;

    invoke-interface {p1}, Lu/g/a/e;->a()Ljava/lang/String;

    move-result-object p1

    .line 2
    invoke-virtual {p2}, Landroidx/room/p0;->a()Ljava/util/List;

    move-result-object p2

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/room/RoomDatabase$e;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public synthetic p(Lu/g/a/e;Landroidx/room/p0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->b:Landroidx/room/RoomDatabase$e;

    invoke-interface {p1}, Lu/g/a/e;->a()Ljava/lang/String;

    move-result-object p1

    .line 2
    invoke-virtual {p2}, Landroidx/room/p0;->a()Ljava/util/List;

    move-result-object p2

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/room/RoomDatabase$e;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public synthetic s()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->b:Landroidx/room/RoomDatabase$e;

    .line 2
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v1

    const-string v2, "TRANSACTION SUCCESSFUL"

    .line 3
    invoke-interface {v0, v2, v1}, Landroidx/room/RoomDatabase$e;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public setTransactionSuccessful()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/m0;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/room/r;

    invoke-direct {v1, p0}, Landroidx/room/r;-><init>(Landroidx/room/m0;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 2
    iget-object v0, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v0}, Lu/g/a/b;->setTransactionSuccessful()V

    return-void
.end method

.method public t(Ljava/lang/String;)Lu/g/a/f;
    .locals 4

    .line 1
    new-instance v0, Landroidx/room/q0;

    iget-object v1, p0, Landroidx/room/m0;->a:Lu/g/a/b;

    invoke-interface {v1, p1}, Lu/g/a/b;->t(Ljava/lang/String;)Lu/g/a/f;

    move-result-object v1

    iget-object v2, p0, Landroidx/room/m0;->b:Landroidx/room/RoomDatabase$e;

    iget-object v3, p0, Landroidx/room/m0;->c:Ljava/util/concurrent/Executor;

    invoke-direct {v0, v1, v2, p1, v3}, Landroidx/room/q0;-><init>(Lu/g/a/f;Landroidx/room/RoomDatabase$e;Ljava/lang/String;Ljava/util/concurrent/Executor;)V

    return-object v0
.end method
