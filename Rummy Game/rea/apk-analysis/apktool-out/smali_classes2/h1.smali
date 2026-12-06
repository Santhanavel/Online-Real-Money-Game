.class public abstract Lh1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ljava/lang/String; = "h1"

.field private static b:Lcom/amazon/identity/auth/device/api/authorization/Region;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lcom/amazon/identity/auth/device/api/authorization/Region;->AUTO:Lcom/amazon/identity/auth/device/api/authorization/Region;

    sput-object v0, Lh1;->b:Lcom/amazon/identity/auth/device/api/authorization/Region;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static declared-synchronized a()Lcom/amazon/identity/auth/device/api/authorization/Region;
    .locals 2

    const-class v0, Lh1;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lh1;->b:Lcom/amazon/identity/auth/device/api/authorization/Region;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public static b()Lz;
    .locals 1

    sget-object v0, Lz;->c:Lz;

    return-object v0
.end method

.method public static declared-synchronized c(Lcom/amazon/identity/auth/device/api/authorization/Region;)V
    .locals 3

    const-class v0, Lh1;

    monitor-enter v0

    :try_start_0
    sput-object p0, Lh1;->b:Lcom/amazon/identity/auth/device/api/authorization/Region;

    sget-object p0, Lh1;->a:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "App Region overwritten : "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v2, Lh1;->b:Lcom/amazon/identity/auth/device/api/authorization/Region;

    invoke-virtual {v2}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static d(Lz;)V
    .locals 0

    return-void
.end method

.method public static e()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
