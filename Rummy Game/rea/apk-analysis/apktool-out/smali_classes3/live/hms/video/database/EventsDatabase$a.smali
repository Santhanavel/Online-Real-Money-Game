.class public final Llive/hms/video/database/EventsDatabase$a;
.super Ljava/lang/Object;
.source "EventsDatabase.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/database/EventsDatabase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Llive/hms/video/database/EventsDatabase$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)Llive/hms/video/database/EventsDatabase;
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Llive/hms/video/database/EventsDatabase;->A()Llive/hms/video/database/EventsDatabase;

    move-result-object v0

    if-nez v0, :cond_0

    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    const-class v0, Llive/hms/video/database/EventsDatabase;

    const-string v1, "analytics_table"

    .line 4
    invoke-static {p1, v0, v1}, Landroidx/room/r0;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Landroidx/room/RoomDatabase$a;

    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroidx/room/RoomDatabase$a;->d()Landroidx/room/RoomDatabase;

    move-result-object p1

    check-cast p1, Llive/hms/video/database/EventsDatabase;

    .line 6
    invoke-static {p1}, Llive/hms/video/database/EventsDatabase;->B(Llive/hms/video/database/EventsDatabase;)V

    .line 7
    invoke-static {}, Llive/hms/video/database/EventsDatabase;->A()Llive/hms/video/database/EventsDatabase;

    move-result-object p1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1

    :cond_0
    return-object v0
.end method
