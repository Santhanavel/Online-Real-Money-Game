.class public final Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;
.super Lapp/notifee/core/database/NotifeeCoreDatabase;
.source "SourceFile"


# instance fields
.field public volatile q:Lc2$b/a/a/a/a/a/p;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lapp/notifee/core/database/NotifeeCoreDatabase;-><init>()V

    return-void
.end method

.method public static synthetic C(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;Lu/g/a/b;)Lu/g/a/b;
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/room/RoomDatabase;->a:Lu/g/a/b;

    return-object p1
.end method

.method public static synthetic D(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic E(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic F(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;Lu/g/a/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/room/RoomDatabase;->r(Lu/g/a/b;)V

    return-void
.end method

.method public static synthetic G(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic H(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic I(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic J(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic K(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic L(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic M(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/RoomDatabase;->h:Ljava/util/List;

    return-object p0
.end method


# virtual methods
.method public B()Lc2$b/a/a/a/a/a/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;->q:Lc2$b/a/a/a/a/a/p;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;->q:Lc2$b/a/a/a/a/a/p;

    return-object v0

    .line 3
    :cond_0
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object v0, p0, Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;->q:Lc2$b/a/a/a/a/a/p;

    if-nez v0, :cond_1

    .line 5
    new-instance v0, Lc2$b/a/a/a/a/a/q;

    invoke-direct {v0, p0}, Lc2$b/a/a/a/a/a/q;-><init>(Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;->q:Lc2$b/a/a/a/a/a/p;

    .line 6
    :cond_1
    iget-object v0, p0, Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;->q:Lc2$b/a/a/a/a/a/p;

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

.method public e()Landroidx/room/k0;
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

    const-string v3, "work_data"

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, p0, v0, v2, v3}, Landroidx/room/k0;-><init>(Landroidx/room/RoomDatabase;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V

    return-object v1
.end method

.method public f(Landroidx/room/d0;)Lu/g/a/c;
    .locals 4

    .line 1
    new-instance v0, Landroidx/room/t0;

    new-instance v1, Lapp/notifee/core/database/NotifeeCoreDatabase_Impl$a;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Lapp/notifee/core/database/NotifeeCoreDatabase_Impl$a;-><init>(Lapp/notifee/core/database/NotifeeCoreDatabase_Impl;I)V

    const-string v2, "24b2477514809255df232947ce7928c4"

    const-string v3, "1ddaa4b892e61b0f7010597ddc582ed3"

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

.method public l()Ljava/util/Map;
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
    const-class v1, Lc2$b/a/a/a/a/a/p;

    .line 3
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v2

    .line 4
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method
