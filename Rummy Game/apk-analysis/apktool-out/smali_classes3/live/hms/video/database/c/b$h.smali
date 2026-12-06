.class Llive/hms/video/database/c/b$h;
.super Ljava/lang/Object;
.source "AnalyticsEventsDao_Impl.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/database/c/b;->b(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Llive/hms/video/database/c/b;


# direct methods
.method constructor <init>(Llive/hms/video/database/c/b;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/database/c/b$h;->b:Llive/hms/video/database/c/b;

    iput-object p2, p0, Llive/hms/video/database/c/b$h;->a:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lkotlin/q;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/database/c/b$h;->b:Llive/hms/video/database/c/b;

    invoke-static {v0}, Llive/hms/video/database/c/b;->h(Llive/hms/video/database/c/b;)Landroidx/room/x0;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/room/x0;->a()Lu/g/a/f;

    move-result-object v0

    .line 2
    iget-object v1, p0, Llive/hms/video/database/c/b$h;->a:Ljava/lang/String;

    const/4 v2, 0x1

    if-nez v1, :cond_0

    .line 3
    invoke-interface {v0, v2}, Lu/g/a/d;->bindNull(I)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {v0, v2, v1}, Lu/g/a/d;->bindString(ILjava/lang/String;)V

    .line 5
    :goto_0
    iget-object v1, p0, Llive/hms/video/database/c/b$h;->b:Llive/hms/video/database/c/b;

    invoke-static {v1}, Llive/hms/video/database/c/b;->e(Llive/hms/video/database/c/b;)Landroidx/room/RoomDatabase;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->c()V

    .line 6
    :try_start_0
    invoke-interface {v0}, Lu/g/a/f;->executeUpdateDelete()I

    .line 7
    iget-object v1, p0, Llive/hms/video/database/c/b$h;->b:Llive/hms/video/database/c/b;

    invoke-static {v1}, Llive/hms/video/database/c/b;->e(Llive/hms/video/database/c/b;)Landroidx/room/RoomDatabase;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->y()V

    .line 8
    sget-object v1, Lkotlin/q;->a:Lkotlin/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v2, p0, Llive/hms/video/database/c/b$h;->b:Llive/hms/video/database/c/b;

    invoke-static {v2}, Llive/hms/video/database/c/b;->e(Llive/hms/video/database/c/b;)Landroidx/room/RoomDatabase;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/room/RoomDatabase;->g()V

    .line 10
    iget-object v2, p0, Llive/hms/video/database/c/b$h;->b:Llive/hms/video/database/c/b;

    invoke-static {v2}, Llive/hms/video/database/c/b;->h(Llive/hms/video/database/c/b;)Landroidx/room/x0;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroidx/room/x0;->f(Lu/g/a/f;)V

    return-object v1

    :catchall_0
    move-exception v1

    .line 11
    iget-object v2, p0, Llive/hms/video/database/c/b$h;->b:Llive/hms/video/database/c/b;

    invoke-static {v2}, Llive/hms/video/database/c/b;->e(Llive/hms/video/database/c/b;)Landroidx/room/RoomDatabase;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/room/RoomDatabase;->g()V

    .line 12
    iget-object v2, p0, Llive/hms/video/database/c/b$h;->b:Llive/hms/video/database/c/b;

    invoke-static {v2}, Llive/hms/video/database/c/b;->h(Llive/hms/video/database/c/b;)Landroidx/room/x0;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroidx/room/x0;->f(Lu/g/a/f;)V

    .line 13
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
    invoke-virtual {p0}, Llive/hms/video/database/c/b$h;->a()Lkotlin/q;

    move-result-object v0

    return-object v0
.end method
