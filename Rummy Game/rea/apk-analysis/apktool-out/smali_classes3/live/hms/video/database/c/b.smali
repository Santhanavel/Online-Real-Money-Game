.class public final Llive/hms/video/database/c/b;
.super Ljava/lang/Object;
.source "AnalyticsEventsDao_Impl.java"

# interfaces
.implements Llive/hms/video/database/c/a;


# instance fields
.field private final a:Landroidx/room/RoomDatabase;

.field private final b:Landroidx/room/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/g0<",
            "Llive/hms/video/database/d/a;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Landroidx/room/f0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/f0<",
            "Llive/hms/video/database/d/a;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Landroidx/room/x0;


# direct methods
.method public constructor <init>(Landroidx/room/RoomDatabase;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/database/c/b;->a:Landroidx/room/RoomDatabase;

    .line 3
    new-instance v0, Llive/hms/video/database/c/b$b;

    invoke-direct {v0, p0, p1}, Llive/hms/video/database/c/b$b;-><init>(Llive/hms/video/database/c/b;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Llive/hms/video/database/c/b;->b:Landroidx/room/g0;

    .line 4
    new-instance v0, Llive/hms/video/database/c/b$c;

    invoke-direct {v0, p0, p1}, Llive/hms/video/database/c/b$c;-><init>(Llive/hms/video/database/c/b;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Llive/hms/video/database/c/b;->c:Landroidx/room/f0;

    .line 5
    new-instance v0, Llive/hms/video/database/c/b$d;

    invoke-direct {v0, p0, p1}, Llive/hms/video/database/c/b$d;-><init>(Llive/hms/video/database/c/b;Landroidx/room/RoomDatabase;)V

    .line 6
    new-instance v0, Llive/hms/video/database/c/b$e;

    invoke-direct {v0, p0, p1}, Llive/hms/video/database/c/b$e;-><init>(Llive/hms/video/database/c/b;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Llive/hms/video/database/c/b;->d:Landroidx/room/x0;

    return-void
.end method

.method static synthetic e(Llive/hms/video/database/c/b;)Landroidx/room/RoomDatabase;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/database/c/b;->a:Landroidx/room/RoomDatabase;

    return-object p0
.end method

.method static synthetic f(Llive/hms/video/database/c/b;)Landroidx/room/g0;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/database/c/b;->b:Landroidx/room/g0;

    return-object p0
.end method

.method static synthetic g(Llive/hms/video/database/c/b;)Landroidx/room/f0;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/database/c/b;->c:Landroidx/room/f0;

    return-object p0
.end method

.method static synthetic h(Llive/hms/video/database/c/b;)Landroidx/room/x0;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/database/c/b;->d:Landroidx/room/x0;

    return-object p0
.end method

.method public static i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public a(Llive/hms/video/database/d/a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/database/d/a;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/database/c/b;->a:Landroidx/room/RoomDatabase;

    new-instance v1, Llive/hms/video/database/c/b$f;

    invoke-direct {v1, p0, p1}, Llive/hms/video/database/c/b$f;-><init>(Llive/hms/video/database/c/b;Llive/hms/video/database/d/a;)V

    const/4 p1, 0x1

    invoke-static {v0, p1, v1, p2}, Landroidx/room/b0;->b(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public b(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/database/c/b;->a:Landroidx/room/RoomDatabase;

    new-instance v1, Llive/hms/video/database/c/b$h;

    invoke-direct {v1, p0, p1}, Llive/hms/video/database/c/b$h;-><init>(Llive/hms/video/database/c/b;Ljava/lang/String;)V

    const/4 p1, 0x1

    invoke-static {v0, p1, v1, p2}, Landroidx/room/b0;->b(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public c(Llive/hms/video/database/d/a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/database/d/a;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/database/c/b;->a:Landroidx/room/RoomDatabase;

    new-instance v1, Llive/hms/video/database/c/b$g;

    invoke-direct {v1, p0, p1}, Llive/hms/video/database/c/b$g;-><init>(Llive/hms/video/database/c/b;Llive/hms/video/database/d/a;)V

    const/4 p1, 0x1

    invoke-static {v0, p1, v1, p2}, Landroidx/room/b0;->b(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public d(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Ljava/util/List<",
            "Llive/hms/video/database/d/a;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "Select * FROM analytics_table"

    const/4 v1, 0x0

    .line 1
    invoke-static {v0, v1}, Landroidx/room/u0;->c(Ljava/lang/String;I)Landroidx/room/u0;

    move-result-object v0

    .line 2
    invoke-static {}, Landroidx/room/b1/c;->a()Landroid/os/CancellationSignal;

    move-result-object v2

    .line 3
    iget-object v3, p0, Llive/hms/video/database/c/b;->a:Landroidx/room/RoomDatabase;

    new-instance v4, Llive/hms/video/database/c/b$a;

    invoke-direct {v4, p0, v0}, Llive/hms/video/database/c/b$a;-><init>(Llive/hms/video/database/c/b;Landroidx/room/u0;)V

    invoke-static {v3, v1, v2, v4, p1}, Landroidx/room/b0;->a(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
