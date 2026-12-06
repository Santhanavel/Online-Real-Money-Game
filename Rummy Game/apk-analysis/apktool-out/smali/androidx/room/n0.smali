.class final Landroidx/room/n0;
.super Ljava/lang/Object;
.source "QueryInterceptorOpenHelper.java"

# interfaces
.implements Lu/g/a/c;
.implements Landroidx/room/e0;


# instance fields
.field private final a:Lu/g/a/c;

.field private final b:Landroidx/room/RoomDatabase$e;

.field private final c:Ljava/util/concurrent/Executor;


# direct methods
.method constructor <init>(Lu/g/a/c;Landroidx/room/RoomDatabase$e;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/room/n0;->a:Lu/g/a/c;

    .line 3
    iput-object p2, p0, Landroidx/room/n0;->b:Landroidx/room/RoomDatabase$e;

    .line 4
    iput-object p3, p0, Landroidx/room/n0;->c:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public V()Lu/g/a/b;
    .locals 4

    .line 1
    new-instance v0, Landroidx/room/m0;

    iget-object v1, p0, Landroidx/room/n0;->a:Lu/g/a/c;

    invoke-interface {v1}, Lu/g/a/c;->V()Lu/g/a/b;

    move-result-object v1

    iget-object v2, p0, Landroidx/room/n0;->b:Landroidx/room/RoomDatabase$e;

    iget-object v3, p0, Landroidx/room/n0;->c:Ljava/util/concurrent/Executor;

    invoke-direct {v0, v1, v2, v3}, Landroidx/room/m0;-><init>(Lu/g/a/b;Landroidx/room/RoomDatabase$e;Ljava/util/concurrent/Executor;)V

    return-object v0
.end method

.method public Z()Lu/g/a/b;
    .locals 4

    .line 1
    new-instance v0, Landroidx/room/m0;

    iget-object v1, p0, Landroidx/room/n0;->a:Lu/g/a/c;

    invoke-interface {v1}, Lu/g/a/c;->Z()Lu/g/a/b;

    move-result-object v1

    iget-object v2, p0, Landroidx/room/n0;->b:Landroidx/room/RoomDatabase$e;

    iget-object v3, p0, Landroidx/room/n0;->c:Ljava/util/concurrent/Executor;

    invoke-direct {v0, v1, v2, v3}, Landroidx/room/m0;-><init>(Lu/g/a/b;Landroidx/room/RoomDatabase$e;Ljava/util/concurrent/Executor;)V

    return-object v0
.end method

.method public a()Lu/g/a/c;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/n0;->a:Lu/g/a/c;

    return-object v0
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/n0;->a:Lu/g/a/c;

    invoke-interface {v0}, Lu/g/a/c;->close()V

    return-void
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/n0;->a:Lu/g/a/c;

    invoke-interface {v0}, Lu/g/a/c;->getDatabaseName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public setWriteAheadLoggingEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/n0;->a:Lu/g/a/c;

    invoke-interface {v0, p1}, Lu/g/a/c;->setWriteAheadLoggingEnabled(Z)V

    return-void
.end method
