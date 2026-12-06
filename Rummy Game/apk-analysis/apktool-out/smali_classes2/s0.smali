.class public final Ls0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static b:Ls0;


# instance fields
.field private final a:Ljava/util/WeakHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/WeakHashMap<",
            "Ljava/lang/Object;",
            "Lcom/amazon/identity/auth/device/a/b/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v0, p0, Ls0;->a:Ljava/util/WeakHashMap;

    return-void
.end method

.method public static declared-synchronized a()Ls0;
    .locals 2

    const-class v0, Ls0;

    monitor-enter v0

    :try_start_0
    sget-object v1, Ls0;->b:Ls0;

    if-nez v1, :cond_0

    new-instance v1, Ls0;

    invoke-direct {v1}, Ls0;-><init>()V

    sput-object v1, Ls0;->b:Ls0;

    :cond_0
    sget-object v1, Ls0;->b:Ls0;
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
.method public b(Ljava/lang/Object;)Lcom/amazon/identity/auth/device/a/b/a;
    .locals 1

    iget-object v0, p0, Ls0;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/amazon/identity/auth/device/a/b/a;

    return-object p1
.end method

.method public c(Ljava/lang/Object;Lcom/amazon/identity/auth/device/a/b/a;)V
    .locals 1

    iget-object v0, p0, Ls0;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v0, p1, p2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
