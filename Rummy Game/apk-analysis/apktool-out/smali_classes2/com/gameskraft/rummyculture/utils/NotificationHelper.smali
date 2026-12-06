.class public Lcom/gameskraft/rummyculture/utils/NotificationHelper;
.super Ljava/lang/Object;
.source "NotificationHelper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gameskraft/rummyculture/utils/NotificationHelper$DBHelper;
    }
.end annotation


# static fields
.field private static DATABASE_NAME:Ljava/lang/String; = "customnotifs.db"

.field private static DATABASE_VERSION:I = 0x1

.field private static TABLE_PT:Ljava/lang/String; = "customnotifs"

.field private static TABLE_PT_COLUMN_ID:Ljava/lang/String; = "id"

.field private static TABLE_PT_COLUMN_PTID:Ljava/lang/String; = "pt_id"

.field private static notificationHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper;


# instance fields
.field private EXECUTOR_THREAD_ID:J

.field private dbHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper$DBHelper;

.field private es:Ljava/util/concurrent/ExecutorService;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    .line 2
    iput-wide v0, p0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->EXECUTOR_THREAD_ID:J

    const/4 v0, 0x1

    .line 3
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    iput-object v0, p0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->es:Ljava/util/concurrent/ExecutorService;

    .line 4
    new-instance v0, Lcom/gameskraft/rummyculture/utils/NotificationHelper$DBHelper;

    invoke-direct {v0, p0, p1}, Lcom/gameskraft/rummyculture/utils/NotificationHelper$DBHelper;-><init>(Lcom/gameskraft/rummyculture/utils/NotificationHelper;Landroid/content/Context;)V

    iput-object v0, p0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->dbHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper$DBHelper;

    return-void
.end method

.method static synthetic access$002(Lcom/gameskraft/rummyculture/utils/NotificationHelper;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->EXECUTOR_THREAD_ID:J

    return-wide p1
.end method

.method static synthetic access$100()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->DATABASE_NAME:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$200()I
    .locals 1

    .line 1
    sget v0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->DATABASE_VERSION:I

    return v0
.end method

.method static synthetic access$300()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->TABLE_PT:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$400()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->TABLE_PT_COLUMN_ID:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$500()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->TABLE_PT_COLUMN_PTID:Ljava/lang/String;

    return-object v0
.end method

.method public static getInstance(Landroid/content/Context;)Lcom/gameskraft/rummyculture/utils/NotificationHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->notificationHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;

    invoke-direct {v0, p0}, Lcom/gameskraft/rummyculture/utils/NotificationHelper;-><init>(Landroid/content/Context;)V

    sput-object v0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->notificationHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper;

    .line 3
    :cond_0
    sget-object p0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->notificationHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper;

    return-object p0
.end method


# virtual methods
.method public isNotificationPresent(Landroid/os/Bundle;)Z
    .locals 1

    const-string v0, "wzrk_pid"

    .line 1
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 2
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->dbHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper$DBHelper;

    invoke-virtual {v0, p1}, Lcom/gameskraft/rummyculture/utils/NotificationHelper$DBHelper;->isNotificationPresentInDB(Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public postAsyncSafely(Ljava/lang/String;Ljava/lang/Runnable;)V
    .locals 5

    .line 1
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->EXECUTOR_THREAD_ID:J

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 2
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    goto :goto_1

    .line 3
    :cond_1
    iget-object v0, p0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->es:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lcom/gameskraft/rummyculture/utils/NotificationHelper$1;

    invoke-direct {v1, p0, p2, p1}, Lcom/gameskraft/rummyculture/utils/NotificationHelper$1;-><init>(Lcom/gameskraft/rummyculture/utils/NotificationHelper;Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    const-string p1, "NotificationHelper"

    const-string p2, "Failed to submit task to the executor service"

    .line 4
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    return-void
.end method

.method public saveNotification(Landroid/os/Bundle;)V
    .locals 1

    const-string v0, "wzrk_pid"

    .line 1
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 2
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->dbHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper$DBHelper;

    invoke-virtual {v0, p1}, Lcom/gameskraft/rummyculture/utils/NotificationHelper$DBHelper;->savePT(Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void
.end method
