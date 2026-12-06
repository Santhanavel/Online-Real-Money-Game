.class public Lcom/microsoft/appcenter/distribute/Distribute;
.super Lcom/microsoft/appcenter/a;
.source "Distribute.java"


# static fields
.field private static a:Lcom/microsoft/appcenter/distribute/Distribute;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/microsoft/appcenter/a;-><init>()V

    return-void
.end method

.method public static declared-synchronized getInstance()Lcom/microsoft/appcenter/distribute/Distribute;
    .locals 2

    const-class v0, Lcom/microsoft/appcenter/distribute/Distribute;

    monitor-enter v0

    .line 1
    :try_start_0
    sget-object v1, Lcom/microsoft/appcenter/distribute/Distribute;->a:Lcom/microsoft/appcenter/distribute/Distribute;

    if-nez v1, :cond_0

    .line 2
    new-instance v1, Lcom/microsoft/appcenter/distribute/Distribute;

    invoke-direct {v1}, Lcom/microsoft/appcenter/distribute/Distribute;-><init>()V

    sput-object v1, Lcom/microsoft/appcenter/distribute/Distribute;->a:Lcom/microsoft/appcenter/distribute/Distribute;

    .line 3
    :cond_0
    sget-object v1, Lcom/microsoft/appcenter/distribute/Distribute;->a:Lcom/microsoft/appcenter/distribute/Distribute;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method


# virtual methods
.method public declared-synchronized onActivityPaused(Landroid/app/Activity;)V
    .locals 0

    monitor-enter p0

    .line 1
    monitor-exit p0

    return-void
.end method

.method public declared-synchronized onActivityResumed(Landroid/app/Activity;)V
    .locals 0

    monitor-enter p0

    .line 1
    monitor-exit p0

    return-void
.end method
