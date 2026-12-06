.class public final Lc2$b/a/a/a/a/a/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc2$b/a/a/a/a/a/p;


# instance fields
.field public final a:Landroidx/room/RoomDatabase;

.field public final b:Landroidx/room/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/g0<",
            "Lc2$b/a/a/a/a/a/r;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Landroidx/room/f0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/f0<",
            "Lc2$b/a/a/a/a/a/r;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Landroidx/room/x0;

.field public final e:Landroidx/room/x0;


# direct methods
.method public constructor <init>(Landroidx/room/RoomDatabase;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    .line 3
    new-instance v0, Lc2$b/a/a/a/a/a/q$a;

    invoke-direct {v0, p0, p1}, Lc2$b/a/a/a/a/a/q$a;-><init>(Lc2$b/a/a/a/a/a/q;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lc2$b/a/a/a/a/a/q;->b:Landroidx/room/g0;

    .line 4
    new-instance v0, Lc2$b/a/a/a/a/a/q$b;

    invoke-direct {v0, p0, p1}, Lc2$b/a/a/a/a/a/q$b;-><init>(Lc2$b/a/a/a/a/a/q;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lc2$b/a/a/a/a/a/q;->c:Landroidx/room/f0;

    .line 5
    new-instance v0, Lc2$b/a/a/a/a/a/q$c;

    invoke-direct {v0, p0, p1}, Lc2$b/a/a/a/a/a/q$c;-><init>(Lc2$b/a/a/a/a/a/q;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lc2$b/a/a/a/a/a/q;->d:Landroidx/room/x0;

    .line 6
    new-instance v0, Lc2$b/a/a/a/a/a/q$d;

    invoke-direct {v0, p0, p1}, Lc2$b/a/a/a/a/a/q$d;-><init>(Lc2$b/a/a/a/a/a/q;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lc2$b/a/a/a/a/a/q;->e:Landroidx/room/x0;

    return-void
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc2$b/a/a/a/a/a/r;",
            ">;"
        }
    .end annotation

    const-string v0, "SELECT * FROM work_data"

    const/4 v1, 0x0

    .line 13
    invoke-static {v0, v1}, Landroidx/room/u0;->c(Ljava/lang/String;I)Landroidx/room/u0;

    move-result-object v0

    .line 14
    iget-object v2, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v2}, Landroidx/room/RoomDatabase;->b()V

    .line 15
    iget-object v2, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    const/4 v3, 0x0

    invoke-static {v2, v0, v1, v3}, Landroidx/room/b1/c;->c(Landroidx/room/RoomDatabase;Lu/g/a/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object v2

    :try_start_0
    const-string v4, "id"

    .line 16
    invoke-static {v2, v4}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v5, "notification"

    .line 17
    invoke-static {v2, v5}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    const-string v6, "trigger"

    .line 18
    invoke-static {v2, v6}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6

    const-string v7, "with_alarm_manager"

    .line 19
    invoke-static {v2, v7}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    .line 20
    new-instance v8, Ljava/util/ArrayList;

    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    move-result v9

    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    move-result v9

    if-eqz v9, :cond_6

    .line 22
    invoke-interface {v2, v4}, Landroid/database/Cursor;->isNull(I)Z

    move-result v9

    if-eqz v9, :cond_0

    move-object v9, v3

    goto :goto_1

    .line 23
    :cond_0
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v9

    .line 24
    :goto_1
    invoke-interface {v2, v5}, Landroid/database/Cursor;->isNull(I)Z

    move-result v10

    if-eqz v10, :cond_1

    move-object v10, v3

    goto :goto_2

    .line 25
    :cond_1
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v10

    .line 26
    :goto_2
    invoke-interface {v2, v6}, Landroid/database/Cursor;->isNull(I)Z

    move-result v11

    if-eqz v11, :cond_2

    move-object v11, v3

    goto :goto_3

    .line 27
    :cond_2
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v11

    .line 28
    :goto_3
    invoke-interface {v2, v7}, Landroid/database/Cursor;->isNull(I)Z

    move-result v12

    if-eqz v12, :cond_3

    move-object v12, v3

    goto :goto_4

    .line 29
    :cond_3
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    :goto_4
    if-nez v12, :cond_4

    move-object v12, v3

    goto :goto_6

    .line 30
    :cond_4
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    move-result v12

    if-eqz v12, :cond_5

    const/4 v12, 0x1

    goto :goto_5

    :cond_5
    const/4 v12, 0x0

    :goto_5
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v12

    .line 31
    :goto_6
    new-instance v13, Lc2$b/a/a/a/a/a/r;

    invoke-direct {v13, v9, v10, v11, v12}, Lc2$b/a/a/a/a/a/r;-><init>(Ljava/lang/String;[B[BLjava/lang/Boolean;)V

    .line 32
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 33
    :cond_6
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 34
    invoke-virtual {v0}, Landroidx/room/u0;->l()V

    return-object v8

    :catchall_0
    move-exception v1

    .line 35
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 36
    invoke-virtual {v0}, Landroidx/room/u0;->l()V

    .line 37
    throw v1
.end method

.method public a(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->b()V

    .line 2
    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->e:Landroidx/room/x0;

    invoke-virtual {v0}, Landroidx/room/x0;->a()Lu/g/a/f;

    move-result-object v0

    const/4 v1, 0x1

    if-nez p1, :cond_0

    .line 3
    invoke-interface {v0, v1}, Lu/g/a/d;->bindNull(I)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {v0, v1, p1}, Lu/g/a/d;->bindString(ILjava/lang/String;)V

    .line 5
    :goto_0
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->c()V

    .line 6
    :try_start_0
    invoke-interface {v0}, Lu/g/a/f;->executeUpdateDelete()I

    .line 7
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->y()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->g()V

    .line 9
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->e:Landroidx/room/x0;

    invoke-virtual {p1, v0}, Landroidx/room/x0;->f(Lu/g/a/f;)V

    return-void

    :catchall_0
    move-exception p1

    .line 10
    iget-object v1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->g()V

    .line 11
    iget-object v1, p0, Lc2$b/a/a/a/a/a/q;->e:Landroidx/room/x0;

    invoke-virtual {v1, v0}, Landroidx/room/x0;->f(Lu/g/a/f;)V

    .line 12
    throw p1
.end method

.method public a(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 38
    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->b()V

    .line 39
    invoke-static {}, Landroidx/room/b1/f;->b()Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "DELETE FROM work_data WHERE id in ("

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    .line 42
    invoke-static {v0, v1}, Landroidx/room/b1/f;->a(Ljava/lang/StringBuilder;I)V

    const-string v1, ")"

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 45
    iget-object v1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v1, v0}, Landroidx/room/RoomDatabase;->d(Ljava/lang/String;)Lu/g/a/f;

    move-result-object v0

    .line 46
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v1, 0x1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_0

    .line 47
    invoke-interface {v0, v1}, Lu/g/a/d;->bindNull(I)V

    goto :goto_1

    .line 48
    :cond_0
    invoke-interface {v0, v1, v2}, Lu/g/a/d;->bindString(ILjava/lang/String;)V

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 49
    :cond_1
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->c()V

    .line 50
    :try_start_0
    invoke-interface {v0}, Lu/g/a/f;->executeUpdateDelete()I

    .line 51
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->y()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->g()V

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->g()V

    .line 53
    throw p1
.end method

.method public b(Ljava/lang/String;)Lc2$b/a/a/a/a/a/r;
    .locals 9

    const-string v0, "SELECT * from work_data WHERE id = ?"

    const/4 v1, 0x1

    .line 11
    invoke-static {v0, v1}, Landroidx/room/u0;->c(Ljava/lang/String;I)Landroidx/room/u0;

    move-result-object v0

    if-nez p1, :cond_0

    .line 12
    invoke-virtual {v0, v1}, Landroidx/room/u0;->bindNull(I)V

    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0, v1, p1}, Landroidx/room/u0;->bindString(ILjava/lang/String;)V

    .line 14
    :goto_0
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->b()V

    .line 15
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static {p1, v0, v2, v3}, Landroidx/room/b1/c;->c(Landroidx/room/RoomDatabase;Lu/g/a/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    const-string v4, "id"

    .line 16
    invoke-static {p1, v4}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v5, "notification"

    .line 17
    invoke-static {p1, v5}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    const-string v6, "trigger"

    .line 18
    invoke-static {p1, v6}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6

    const-string v7, "with_alarm_manager"

    .line 19
    invoke-static {p1, v7}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    .line 20
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v8

    if-eqz v8, :cond_7

    .line 21
    invoke-interface {p1, v4}, Landroid/database/Cursor;->isNull(I)Z

    move-result v8

    if-eqz v8, :cond_1

    move-object v4, v3

    goto :goto_1

    .line 22
    :cond_1
    invoke-interface {p1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    .line 23
    :goto_1
    invoke-interface {p1, v5}, Landroid/database/Cursor;->isNull(I)Z

    move-result v8

    if-eqz v8, :cond_2

    move-object v5, v3

    goto :goto_2

    .line 24
    :cond_2
    invoke-interface {p1, v5}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v5

    .line 25
    :goto_2
    invoke-interface {p1, v6}, Landroid/database/Cursor;->isNull(I)Z

    move-result v8

    if-eqz v8, :cond_3

    move-object v6, v3

    goto :goto_3

    .line 26
    :cond_3
    invoke-interface {p1, v6}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v6

    .line 27
    :goto_3
    invoke-interface {p1, v7}, Landroid/database/Cursor;->isNull(I)Z

    move-result v8

    if-eqz v8, :cond_4

    move-object v7, v3

    goto :goto_4

    .line 28
    :cond_4
    invoke-interface {p1, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    :goto_4
    if-nez v7, :cond_5

    goto :goto_6

    .line 29
    :cond_5
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-eqz v3, :cond_6

    goto :goto_5

    :cond_6
    const/4 v1, 0x0

    :goto_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    .line 30
    :goto_6
    new-instance v1, Lc2$b/a/a/a/a/a/r;

    invoke-direct {v1, v4, v5, v6, v3}, Lc2$b/a/a/a/a/a/r;-><init>(Ljava/lang/String;[B[BLjava/lang/Boolean;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v3, v1

    .line 31
    :cond_7
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 32
    invoke-virtual {v0}, Landroidx/room/u0;->l()V

    return-object v3

    :catchall_0
    move-exception v1

    .line 33
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 34
    invoke-virtual {v0}, Landroidx/room/u0;->l()V

    .line 35
    throw v1
.end method

.method public b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->b()V

    .line 2
    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->d:Landroidx/room/x0;

    invoke-virtual {v0}, Landroidx/room/x0;->a()Lu/g/a/f;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->c()V

    .line 4
    :try_start_0
    invoke-interface {v0}, Lu/g/a/f;->executeUpdateDelete()I

    .line 5
    iget-object v1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->y()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    iget-object v1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->g()V

    .line 7
    iget-object v1, p0, Lc2$b/a/a/a/a/a/q;->d:Landroidx/room/x0;

    invoke-virtual {v1, v0}, Landroidx/room/x0;->f(Lu/g/a/f;)V

    return-void

    :catchall_0
    move-exception v1

    .line 8
    iget-object v2, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v2}, Landroidx/room/RoomDatabase;->g()V

    .line 9
    iget-object v2, p0, Lc2$b/a/a/a/a/a/q;->d:Landroidx/room/x0;

    invoke-virtual {v2, v0}, Landroidx/room/x0;->f(Lu/g/a/f;)V

    .line 10
    throw v1
.end method

.method public c(Ljava/lang/Boolean;)Ljava/util/List;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            ")",
            "Ljava/util/List<",
            "Lc2$b/a/a/a/a/a/r;",
            ">;"
        }
    .end annotation

    const-string v0, "SELECT * FROM work_data WHERE with_alarm_manager = ?"

    const/4 v1, 0x1

    .line 1
    invoke-static {v0, v1}, Landroidx/room/u0;->c(Ljava/lang/String;I)Landroidx/room/u0;

    move-result-object v0

    const/4 v2, 0x0

    if-nez p1, :cond_0

    move-object p1, v2

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    :goto_0
    if-nez p1, :cond_1

    .line 3
    invoke-virtual {v0, v1}, Landroidx/room/u0;->bindNull(I)V

    goto :goto_1

    .line 4
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    int-to-long v3, p1

    invoke-virtual {v0, v1, v3, v4}, Landroidx/room/u0;->bindLong(IJ)V

    .line 5
    :goto_1
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->b()V

    .line 6
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    const/4 v3, 0x0

    invoke-static {p1, v0, v3, v2}, Landroidx/room/b1/c;->c(Landroidx/room/RoomDatabase;Lu/g/a/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    const-string v4, "id"

    .line 7
    invoke-static {p1, v4}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v5, "notification"

    .line 8
    invoke-static {p1, v5}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    const-string v6, "trigger"

    .line 9
    invoke-static {p1, v6}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6

    const-string v7, "with_alarm_manager"

    .line 10
    invoke-static {p1, v7}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    .line 11
    new-instance v8, Ljava/util/ArrayList;

    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result v9

    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    :goto_2
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v9

    if-eqz v9, :cond_8

    .line 13
    invoke-interface {p1, v4}, Landroid/database/Cursor;->isNull(I)Z

    move-result v9

    if-eqz v9, :cond_2

    move-object v9, v2

    goto :goto_3

    .line 14
    :cond_2
    invoke-interface {p1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v9

    .line 15
    :goto_3
    invoke-interface {p1, v5}, Landroid/database/Cursor;->isNull(I)Z

    move-result v10

    if-eqz v10, :cond_3

    move-object v10, v2

    goto :goto_4

    .line 16
    :cond_3
    invoke-interface {p1, v5}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v10

    .line 17
    :goto_4
    invoke-interface {p1, v6}, Landroid/database/Cursor;->isNull(I)Z

    move-result v11

    if-eqz v11, :cond_4

    move-object v11, v2

    goto :goto_5

    .line 18
    :cond_4
    invoke-interface {p1, v6}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v11

    .line 19
    :goto_5
    invoke-interface {p1, v7}, Landroid/database/Cursor;->isNull(I)Z

    move-result v12

    if-eqz v12, :cond_5

    move-object v12, v2

    goto :goto_6

    .line 20
    :cond_5
    invoke-interface {p1, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    :goto_6
    if-nez v12, :cond_6

    move-object v12, v2

    goto :goto_8

    .line 21
    :cond_6
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    move-result v12

    if-eqz v12, :cond_7

    const/4 v12, 0x1

    goto :goto_7

    :cond_7
    const/4 v12, 0x0

    :goto_7
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v12

    .line 22
    :goto_8
    new-instance v13, Lc2$b/a/a/a/a/a/r;

    invoke-direct {v13, v9, v10, v11, v12}, Lc2$b/a/a/a/a/a/r;-><init>(Ljava/lang/String;[B[BLjava/lang/Boolean;)V

    .line 23
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    .line 24
    :cond_8
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 25
    invoke-virtual {v0}, Landroidx/room/u0;->l()V

    return-object v8

    :catchall_0
    move-exception v1

    .line 26
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 27
    invoke-virtual {v0}, Landroidx/room/u0;->l()V

    .line 28
    throw v1
.end method

.method public d(Lc2$b/a/a/a/a/a/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->b()V

    .line 2
    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->c()V

    .line 3
    :try_start_0
    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->b:Landroidx/room/g0;

    invoke-virtual {v0, p1}, Landroidx/room/g0;->h(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->y()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->g()V

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->g()V

    .line 6
    throw p1
.end method

.method public e(Lc2$b/a/a/a/a/a/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->b()V

    .line 2
    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->c()V

    .line 3
    :try_start_0
    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->c:Landroidx/room/f0;

    invoke-virtual {v0, p1}, Landroidx/room/f0;->h(Ljava/lang/Object;)I

    .line 4
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->y()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    iget-object p1, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->g()V

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Lc2$b/a/a/a/a/a/q;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->g()V

    .line 6
    throw p1
.end method
