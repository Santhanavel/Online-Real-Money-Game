.class Llive/hms/video/database/c/b$g;
.super Ljava/lang/Object;
.source "AnalyticsEventsDao_Impl.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/database/c/b;->c(Llive/hms/video/database/d/a;Lkotlin/t/d;)Ljava/lang/Object;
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
.field final synthetic a:Llive/hms/video/database/d/a;

.field final synthetic b:Llive/hms/video/database/c/b;


# direct methods
.method constructor <init>(Llive/hms/video/database/c/b;Llive/hms/video/database/d/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/database/c/b$g;->b:Llive/hms/video/database/c/b;

    iput-object p2, p0, Llive/hms/video/database/c/b$g;->a:Llive/hms/video/database/d/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lkotlin/q;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/database/c/b$g;->b:Llive/hms/video/database/c/b;

    invoke-static {v0}, Llive/hms/video/database/c/b;->e(Llive/hms/video/database/c/b;)Landroidx/room/RoomDatabase;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->c()V

    .line 2
    :try_start_0
    iget-object v0, p0, Llive/hms/video/database/c/b$g;->b:Llive/hms/video/database/c/b;

    invoke-static {v0}, Llive/hms/video/database/c/b;->g(Llive/hms/video/database/c/b;)Landroidx/room/f0;

    move-result-object v0

    iget-object v1, p0, Llive/hms/video/database/c/b$g;->a:Llive/hms/video/database/d/a;

    invoke-virtual {v0, v1}, Landroidx/room/f0;->h(Ljava/lang/Object;)I

    .line 3
    iget-object v0, p0, Llive/hms/video/database/c/b$g;->b:Llive/hms/video/database/c/b;

    invoke-static {v0}, Llive/hms/video/database/c/b;->e(Llive/hms/video/database/c/b;)Landroidx/room/RoomDatabase;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->y()V

    .line 4
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    iget-object v1, p0, Llive/hms/video/database/c/b$g;->b:Llive/hms/video/database/c/b;

    invoke-static {v1}, Llive/hms/video/database/c/b;->e(Llive/hms/video/database/c/b;)Landroidx/room/RoomDatabase;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->g()V

    return-object v0

    :catchall_0
    move-exception v0

    iget-object v1, p0, Llive/hms/video/database/c/b$g;->b:Llive/hms/video/database/c/b;

    invoke-static {v1}, Llive/hms/video/database/c/b;->e(Llive/hms/video/database/c/b;)Landroidx/room/RoomDatabase;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->g()V

    .line 6
    throw v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Llive/hms/video/database/c/b$g;->a()Lkotlin/q;

    move-result-object v0

    return-object v0
.end method
