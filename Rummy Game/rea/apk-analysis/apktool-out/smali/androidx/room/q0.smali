.class final Landroidx/room/q0;
.super Ljava/lang/Object;
.source "QueryInterceptorStatement.java"

# interfaces
.implements Lu/g/a/f;


# instance fields
.field private final a:Lu/g/a/f;

.field private final b:Landroidx/room/RoomDatabase$e;

.field private final c:Ljava/lang/String;

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ljava/util/concurrent/Executor;


# direct methods
.method constructor <init>(Lu/g/a/f;Landroidx/room/RoomDatabase$e;Ljava/lang/String;Ljava/util/concurrent/Executor;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/room/q0;->d:Ljava/util/List;

    .line 3
    iput-object p1, p0, Landroidx/room/q0;->a:Lu/g/a/f;

    .line 4
    iput-object p2, p0, Landroidx/room/q0;->b:Landroidx/room/RoomDatabase$e;

    .line 5
    iput-object p3, p0, Landroidx/room/q0;->c:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Landroidx/room/q0;->e:Ljava/util/concurrent/Executor;

    return-void
.end method

.method private c(ILjava/lang/Object;)V
    .locals 3

    add-int/lit8 p1, p1, -0x1

    .line 1
    iget-object v0, p0, Landroidx/room/q0;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lt p1, v0, :cond_0

    .line 2
    iget-object v0, p0, Landroidx/room/q0;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    :goto_0
    if-gt v0, p1, :cond_0

    .line 3
    iget-object v1, p0, Landroidx/room/q0;->d:Ljava/util/List;

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/room/q0;->d:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public synthetic a()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/room/q0;->b:Landroidx/room/RoomDatabase$e;

    iget-object v1, p0, Landroidx/room/q0;->c:Ljava/lang/String;

    iget-object v2, p0, Landroidx/room/q0;->d:Ljava/util/List;

    invoke-interface {v0, v1, v2}, Landroidx/room/RoomDatabase$e;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public synthetic b()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/room/q0;->b:Landroidx/room/RoomDatabase$e;

    iget-object v1, p0, Landroidx/room/q0;->c:Ljava/lang/String;

    iget-object v2, p0, Landroidx/room/q0;->d:Ljava/util/List;

    invoke-interface {v0, v1, v2}, Landroidx/room/RoomDatabase$e;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public bindBlob(I[B)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/room/q0;->c(ILjava/lang/Object;)V

    .line 2
    iget-object v0, p0, Landroidx/room/q0;->a:Lu/g/a/f;

    invoke-interface {v0, p1, p2}, Lu/g/a/d;->bindBlob(I[B)V

    return-void
.end method

.method public bindDouble(ID)V
    .locals 1

    .line 1
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Landroidx/room/q0;->c(ILjava/lang/Object;)V

    .line 2
    iget-object v0, p0, Landroidx/room/q0;->a:Lu/g/a/f;

    invoke-interface {v0, p1, p2, p3}, Lu/g/a/d;->bindDouble(ID)V

    return-void
.end method

.method public bindLong(IJ)V
    .locals 1

    .line 1
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Landroidx/room/q0;->c(ILjava/lang/Object;)V

    .line 2
    iget-object v0, p0, Landroidx/room/q0;->a:Lu/g/a/f;

    invoke-interface {v0, p1, p2, p3}, Lu/g/a/d;->bindLong(IJ)V

    return-void
.end method

.method public bindNull(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/q0;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Landroidx/room/q0;->c(ILjava/lang/Object;)V

    .line 2
    iget-object v0, p0, Landroidx/room/q0;->a:Lu/g/a/f;

    invoke-interface {v0, p1}, Lu/g/a/d;->bindNull(I)V

    return-void
.end method

.method public bindString(ILjava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/room/q0;->c(ILjava/lang/Object;)V

    .line 2
    iget-object v0, p0, Landroidx/room/q0;->a:Lu/g/a/f;

    invoke-interface {v0, p1, p2}, Lu/g/a/d;->bindString(ILjava/lang/String;)V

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
    iget-object v0, p0, Landroidx/room/q0;->a:Lu/g/a/f;

    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    return-void
.end method

.method public executeInsert()J
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/q0;->e:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/room/s;

    invoke-direct {v1, p0}, Landroidx/room/s;-><init>(Landroidx/room/q0;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 2
    iget-object v0, p0, Landroidx/room/q0;->a:Lu/g/a/f;

    invoke-interface {v0}, Lu/g/a/f;->executeInsert()J

    move-result-wide v0

    return-wide v0
.end method

.method public executeUpdateDelete()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/q0;->e:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/room/t;

    invoke-direct {v1, p0}, Landroidx/room/t;-><init>(Landroidx/room/q0;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 2
    iget-object v0, p0, Landroidx/room/q0;->a:Lu/g/a/f;

    invoke-interface {v0}, Lu/g/a/f;->executeUpdateDelete()I

    move-result v0

    return v0
.end method
