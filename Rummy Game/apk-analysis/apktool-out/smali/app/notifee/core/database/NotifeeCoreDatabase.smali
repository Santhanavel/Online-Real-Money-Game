.class public abstract Lapp/notifee/core/database/NotifeeCoreDatabase;
.super Landroidx/room/RoomDatabase;
.source "SourceFile"


# static fields
.field public static volatile n:Lapp/notifee/core/database/NotifeeCoreDatabase;

.field public static final o:Ljava/util/concurrent/ExecutorService;

.field public static final p:Landroidx/room/a1/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    sput-object v0, Lapp/notifee/core/database/NotifeeCoreDatabase;->o:Ljava/util/concurrent/ExecutorService;

    .line 2
    new-instance v0, Lapp/notifee/core/database/NotifeeCoreDatabase$a;

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lapp/notifee/core/database/NotifeeCoreDatabase$a;-><init>(II)V

    sput-object v0, Lapp/notifee/core/database/NotifeeCoreDatabase;->p:Landroidx/room/a1/a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/room/RoomDatabase;-><init>()V

    return-void
.end method

.method public static A(Landroid/content/Context;)Lapp/notifee/core/database/NotifeeCoreDatabase;
    .locals 4

    .line 1
    const-class v0, Lapp/notifee/core/database/NotifeeCoreDatabase;

    sget-object v1, Lapp/notifee/core/database/NotifeeCoreDatabase;->n:Lapp/notifee/core/database/NotifeeCoreDatabase;

    if-nez v1, :cond_1

    .line 2
    monitor-enter v0

    .line 3
    :try_start_0
    sget-object v1, Lapp/notifee/core/database/NotifeeCoreDatabase;->n:Lapp/notifee/core/database/NotifeeCoreDatabase;

    if-nez v1, :cond_0

    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const-string v1, "notifee_core_database"

    .line 5
    invoke-static {p0, v0, v1}, Landroidx/room/r0;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Landroidx/room/RoomDatabase$a;

    move-result-object p0

    const/4 v1, 0x1

    new-array v1, v1, [Landroidx/room/a1/a;

    const/4 v2, 0x0

    sget-object v3, Lapp/notifee/core/database/NotifeeCoreDatabase;->p:Landroidx/room/a1/a;

    aput-object v3, v1, v2

    .line 6
    invoke-virtual {p0, v1}, Landroidx/room/RoomDatabase$a;->b([Landroidx/room/a1/a;)Landroidx/room/RoomDatabase$a;

    .line 7
    invoke-virtual {p0}, Landroidx/room/RoomDatabase$a;->d()Landroidx/room/RoomDatabase;

    move-result-object p0

    check-cast p0, Lapp/notifee/core/database/NotifeeCoreDatabase;

    sput-object p0, Lapp/notifee/core/database/NotifeeCoreDatabase;->n:Lapp/notifee/core/database/NotifeeCoreDatabase;

    .line 8
    :cond_0
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    .line 9
    :cond_1
    :goto_0
    sget-object p0, Lapp/notifee/core/database/NotifeeCoreDatabase;->n:Lapp/notifee/core/database/NotifeeCoreDatabase;

    return-object p0
.end method


# virtual methods
.method public abstract B()Lc2$b/a/a/a/a/a/p;
.end method
