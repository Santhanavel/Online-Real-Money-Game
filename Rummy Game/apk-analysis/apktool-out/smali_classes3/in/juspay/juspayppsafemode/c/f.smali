.class public Lin/juspay/juspayppsafemode/c/f;
.super Ljava/lang/Thread;
.source ""


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lin/juspay/juspayppsafemode/c/a;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public d:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lin/juspay/juspayppsafemode/c/a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lin/juspay/juspayppsafemode/c/f;->d:Z

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lin/juspay/juspayppsafemode/c/f;->a:Ljava/lang/ref/WeakReference;

    iput-object p1, p0, Lin/juspay/juspayppsafemode/c/f;->b:Ljava/lang/String;

    iput-object p2, p0, Lin/juspay/juspayppsafemode/c/f;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final varargs a([Ljava/lang/String;)Lin/juspay/juspayppsafemode/c/b;
    .locals 5

    :try_start_0
    new-instance v0, Lin/juspay/juspayppsafemode/c/g;

    invoke-direct {v0}, Lin/juspay/juspayppsafemode/c/g;-><init>()V

    new-instance v1, Ljava/net/URL;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lin/juspay/juspayppsafemode/GlobalConstants;->getBaseURL()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "/order/payment-status"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v3, "order_id"

    const/4 v4, 0x0

    :try_start_1
    aget-object v4, p1, v4

    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    const-string v3, "merchant_id"

    const/4 v4, 0x1

    :try_start_2
    aget-object p1, p1, v4

    invoke-interface {v2, v3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Lin/juspay/juspayppsafemode/c/g;->a(Ljava/net/URL;Ljava/util/Map;)Lin/juspay/juspayppsafemode/c/b;

    move-result-object p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    const-string v0, "OrderStatusAPIPoller"

    const-string v1, "Exception while calling OrderStatus API"

    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 p1, 0x0

    return-object p1
.end method

.method public run()V
    .locals 4

    :cond_0
    const-wide/16 v0, 0x1388

    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/String;

    iget-object v1, p0, Lin/juspay/juspayppsafemode/c/f;->b:Ljava/lang/String;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget-object v1, p0, Lin/juspay/juspayppsafemode/c/f;->c:Ljava/lang/String;

    const/4 v3, 0x1

    aput-object v1, v0, v3

    invoke-virtual {p0, v0}, Lin/juspay/juspayppsafemode/c/f;->a([Ljava/lang/String;)Lin/juspay/juspayppsafemode/c/b;

    move-result-object v0

    .line 1
    iget-object v1, p0, Lin/juspay/juspayppsafemode/c/f;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lin/juspay/juspayppsafemode/c/a;

    if-nez v1, :cond_1

    iput-boolean v3, p0, Lin/juspay/juspayppsafemode/c/f;->d:Z

    goto :goto_0

    :cond_1
    invoke-interface {v1, v0}, Lin/juspay/juspayppsafemode/c/a;->a(Lin/juspay/juspayppsafemode/c/b;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lin/juspay/juspayppsafemode/c/f;->d:Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    if-nez v0, :cond_2

    const/4 v2, 0x1

    :cond_2
    :goto_0
    if-nez v2, :cond_0

    goto :goto_1

    :catch_0
    move-exception v0

    const-string v1, "OrderStatusAPIPoller"

    const-string v2, "OrderStatus Poller API is already interrupted"

    .line 2
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_1
    return-void
.end method
