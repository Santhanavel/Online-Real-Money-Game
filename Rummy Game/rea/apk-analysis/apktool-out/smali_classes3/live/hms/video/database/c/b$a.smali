.class Llive/hms/video/database/c/b$a;
.super Ljava/lang/Object;
.source "AnalyticsEventsDao_Impl.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/database/c/b;->d(Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/util/List<",
        "Llive/hms/video/database/d/a;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/room/u0;

.field final synthetic b:Llive/hms/video/database/c/b;


# direct methods
.method constructor <init>(Llive/hms/video/database/c/b;Landroidx/room/u0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/database/c/b$a;->b:Llive/hms/video/database/c/b;

    iput-object p2, p0, Llive/hms/video/database/c/b$a;->a:Landroidx/room/u0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Llive/hms/video/database/d/a;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/database/c/b$a;->b:Llive/hms/video/database/c/b;

    invoke-static {v0}, Llive/hms/video/database/c/b;->e(Llive/hms/video/database/c/b;)Landroidx/room/RoomDatabase;

    move-result-object v0

    iget-object v1, p0, Llive/hms/video/database/c/b$a;->a:Landroidx/room/u0;

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static {v0, v1, v2, v3}, Landroidx/room/b1/c;->c(Landroidx/room/RoomDatabase;Lu/g/a/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object v0

    :try_start_0
    const-string v1, "timestamp"

    .line 2
    invoke-static {v0, v1}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    const-string v2, "eventId"

    .line 3
    invoke-static {v0, v2}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v2

    const-string v4, "payload"

    .line 4
    invoke-static {v0, v4}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v5, "eventName"

    .line 5
    invoke-static {v0, v5}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    const-string v6, "sessionId"

    .line 6
    invoke-static {v0, v6}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6

    const-string v7, "peerId"

    .line 7
    invoke-static {v0, v7}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    const-string v8, "token"

    .line 8
    invoke-static {v0, v8}, Landroidx/room/b1/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    .line 9
    new-instance v9, Ljava/util/ArrayList;

    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    move-result v10

    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v10

    if-eqz v10, :cond_6

    .line 11
    new-instance v10, Llive/hms/video/database/d/a;

    invoke-direct {v10}, Llive/hms/video/database/d/a;-><init>()V

    .line 12
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v11

    .line 13
    invoke-virtual {v10, v11, v12}, Llive/hms/video/database/d/a;->o(J)V

    .line 14
    invoke-interface {v0, v2}, Landroid/database/Cursor;->isNull(I)Z

    move-result v11

    if-eqz v11, :cond_0

    move-object v11, v3

    goto :goto_1

    .line 15
    :cond_0
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v11

    .line 16
    :goto_1
    invoke-virtual {v10, v11}, Llive/hms/video/database/d/a;->j(Ljava/lang/String;)V

    .line 17
    invoke-interface {v0, v4}, Landroid/database/Cursor;->isNull(I)Z

    move-result v11

    if-eqz v11, :cond_1

    move-object v11, v3

    goto :goto_2

    .line 18
    :cond_1
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v11

    .line 19
    :goto_2
    invoke-static {v11}, Llive/hms/video/database/b/a;->b(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v11

    .line 20
    invoke-virtual {v10, v11}, Llive/hms/video/database/d/a;->l(Ljava/util/HashMap;)V

    .line 21
    invoke-interface {v0, v5}, Landroid/database/Cursor;->isNull(I)Z

    move-result v11

    if-eqz v11, :cond_2

    move-object v11, v3

    goto :goto_3

    .line 22
    :cond_2
    invoke-interface {v0, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v11

    .line 23
    :goto_3
    invoke-virtual {v10, v11}, Llive/hms/video/database/d/a;->k(Ljava/lang/String;)V

    .line 24
    invoke-interface {v0, v6}, Landroid/database/Cursor;->isNull(I)Z

    move-result v11

    if-eqz v11, :cond_3

    move-object v11, v3

    goto :goto_4

    .line 25
    :cond_3
    invoke-interface {v0, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v11

    .line 26
    :goto_4
    invoke-virtual {v10, v11}, Llive/hms/video/database/d/a;->n(Ljava/lang/String;)V

    .line 27
    invoke-interface {v0, v7}, Landroid/database/Cursor;->isNull(I)Z

    move-result v11

    if-eqz v11, :cond_4

    move-object v11, v3

    goto :goto_5

    .line 28
    :cond_4
    invoke-interface {v0, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v11

    .line 29
    :goto_5
    invoke-virtual {v10, v11}, Llive/hms/video/database/d/a;->m(Ljava/lang/String;)V

    .line 30
    invoke-interface {v0, v8}, Landroid/database/Cursor;->isNull(I)Z

    move-result v11

    if-eqz v11, :cond_5

    move-object v11, v3

    goto :goto_6

    .line 31
    :cond_5
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v11

    .line 32
    :goto_6
    invoke-virtual {v10, v11}, Llive/hms/video/database/d/a;->p(Ljava/lang/String;)V

    .line 33
    invoke-interface {v9, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 34
    :cond_6
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 35
    iget-object v0, p0, Llive/hms/video/database/c/b$a;->a:Landroidx/room/u0;

    invoke-virtual {v0}, Landroidx/room/u0;->l()V

    return-object v9

    :catchall_0
    move-exception v1

    .line 36
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 37
    iget-object v0, p0, Llive/hms/video/database/c/b$a;->a:Landroidx/room/u0;

    invoke-virtual {v0}, Landroidx/room/u0;->l()V

    .line 38
    throw v1
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Llive/hms/video/database/c/b$a;->a()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
