.class public final Lp1/c/a/c/a/c;
.super Ljava/lang/Object;


# static fields
.field private static c:Lp1/c/a/c/a/c;


# instance fields
.field private final a:Lp1/c/a/c/a/b;

.field private final b:Lp1/c/a/c/a/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lp1/c/a/c/a/c;

    invoke-direct {v0}, Lp1/c/a/c/a/c;-><init>()V

    .line 2
    const-class v1, Lp1/c/a/c/a/c;

    monitor-enter v1

    .line 3
    :try_start_0
    sput-object v0, Lp1/c/a/c/a/c;->c:Lp1/c/a/c/a/c;

    .line 4
    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lp1/c/a/c/a/b;

    invoke-direct {v0}, Lp1/c/a/c/a/b;-><init>()V

    iput-object v0, p0, Lp1/c/a/c/a/c;->a:Lp1/c/a/c/a/b;

    .line 3
    new-instance v0, Lp1/c/a/c/a/e;

    invoke-direct {v0}, Lp1/c/a/c/a/e;-><init>()V

    iput-object v0, p0, Lp1/c/a/c/a/c;->b:Lp1/c/a/c/a/e;

    return-void
.end method

.method public static a()Lp1/c/a/c/a/b;
    .locals 1

    .line 1
    invoke-static {}, Lp1/c/a/c/a/c;->b()Lp1/c/a/c/a/c;

    move-result-object v0

    iget-object v0, v0, Lp1/c/a/c/a/c;->a:Lp1/c/a/c/a/b;

    return-object v0
.end method

.method private static b()Lp1/c/a/c/a/c;
    .locals 2

    .line 1
    const-class v0, Lp1/c/a/c/a/c;

    monitor-enter v0

    .line 2
    :try_start_0
    sget-object v1, Lp1/c/a/c/a/c;->c:Lp1/c/a/c/a/c;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public static c()Lp1/c/a/c/a/e;
    .locals 1

    .line 1
    invoke-static {}, Lp1/c/a/c/a/c;->b()Lp1/c/a/c/a/c;

    move-result-object v0

    iget-object v0, v0, Lp1/c/a/c/a/c;->b:Lp1/c/a/c/a/e;

    return-object v0
.end method
