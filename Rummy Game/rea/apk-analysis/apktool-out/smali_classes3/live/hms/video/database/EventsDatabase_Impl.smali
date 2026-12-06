.class public final Llive/hms/video/database/EventsDatabase_Impl;
.super Llive/hms/video/database/EventsDatabase;
.source "EventsDatabase_Impl.java"


# instance fields
.field private volatile p:Llive/hms/video/database/c/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/database/EventsDatabase;-><init>()V

    return-void
.end method

.method static synthetic D(Llive/hms/video/database/EventsDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method static synthetic E(Llive/hms/video/database/EventsDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method static synthetic F(Llive/hms/video/database/EventsDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method static synthetic G(Llive/hms/video/database/EventsDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method static synthetic H(Llive/hms/video/database/EventsDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method static synthetic I(Llive/hms/video/database/EventsDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method static synthetic J(Llive/hms/video/database/EventsDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method static synthetic K(Llive/hms/video/database/EventsDatabase_Impl;Lu/g/a/b;)Lu/g/a/b;
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/room/RoomDatabase;->a:Lu/g/a/b;

    return-object p1
.end method

.method static synthetic L(Llive/hms/video/database/EventsDatabase_Impl;Lu/g/a/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/room/RoomDatabase;->r(Lu/g/a/b;)V

    return-void
.end method

.method static synthetic M(Llive/hms/video/database/EventsDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method static synthetic N(Llive/hms/video/database/EventsDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method


# virtual methods
.method public C()Llive/hms/video/database/c/a;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/database/EventsDatabase_Impl;->p:Llive/hms/video/database/c/a;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Llive/hms/video/database/EventsDatabase_Impl;->p:Llive/hms/video/database/c/a;

    return-object v0

    .line 3
    :cond_0
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object v0, p0, Llive/hms/video/database/EventsDatabase_Impl;->p:Llive/hms/video/database/c/a;

    if-nez v0, :cond_1

    .line 5
    new-instance v0, Llive/hms/video/database/c/b;

    invoke-direct {v0, p0}, Llive/hms/video/database/c/b;-><init>(Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Llive/hms/video/database/EventsDatabase_Impl;->p:Llive/hms/video/database/c/a;

    .line 6
    :cond_1
    iget-object v0, p0, Llive/hms/video/database/EventsDatabase_Impl;->p:Llive/hms/video/database/c/a;

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method protected e()Landroidx/room/k0;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/HashMap;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 2
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 3
    new-instance v1, Landroidx/room/k0;

    const-string v3, "analytics_table"

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, p0, v0, v2, v3}, Landroidx/room/k0;-><init>(Landroidx/room/RoomDatabase;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V

    return-object v1
.end method

.method protected f(Landroidx/room/d0;)Lu/g/a/c;
    .locals 4

    .line 1
    new-instance v0, Landroidx/room/t0;

    new-instance v1, Llive/hms/video/database/EventsDatabase_Impl$a;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Llive/hms/video/database/EventsDatabase_Impl$a;-><init>(Llive/hms/video/database/EventsDatabase_Impl;I)V

    const-string v2, "22415fa455187bb2a7e668843b3b44b2"

    const-string v3, "bb57058224f21505b8f1f37f94c87981"

    invoke-direct {v0, p1, v1, v2, v3}, Landroidx/room/t0;-><init>(Landroidx/room/d0;Landroidx/room/t0$a;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v1, p1, Landroidx/room/d0;->b:Landroid/content/Context;

    invoke-static {v1}, Lu/g/a/c$b;->a(Landroid/content/Context;)Lu/g/a/c$b$a;

    move-result-object v1

    iget-object v2, p1, Landroidx/room/d0;->c:Ljava/lang/String;

    .line 3
    invoke-virtual {v1, v2}, Lu/g/a/c$b$a;->c(Ljava/lang/String;)Lu/g/a/c$b$a;

    .line 4
    invoke-virtual {v1, v0}, Lu/g/a/c$b$a;->b(Lu/g/a/c$a;)Lu/g/a/c$b$a;

    .line 5
    invoke-virtual {v1}, Lu/g/a/c$b$a;->a()Lu/g/a/c$b;

    move-result-object v0

    .line 6
    iget-object p1, p1, Landroidx/room/d0;->a:Lu/g/a/c$c;

    invoke-interface {p1, v0}, Lu/g/a/c$c;->a(Lu/g/a/c$b;)Lu/g/a/c;

    move-result-object p1

    return-object p1
.end method

.method protected l()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 2
    const-class v1, Llive/hms/video/database/c/a;

    invoke-static {}, Llive/hms/video/database/c/b;->i()Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method
