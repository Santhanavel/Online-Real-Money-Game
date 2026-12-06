.class public Ltech/bam/rnperformance/flipper/FlipperPerformancePluginModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "FlipperPerformancePluginModule.java"


# annotations
.annotation runtime Lcom/facebook/react/x/a/a;
    name = "FlipperPerformancePlugin"
.end annotation


# static fields
.field public static final NAME:Ljava/lang/String; = "FlipperPerformancePlugin"


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    return-void
.end method

.method private fibonacci(I)I
    .locals 2

    const/4 v0, 0x1

    if-ge p1, v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    if-gt p1, v1, :cond_1

    goto :goto_0

    :cond_1
    add-int/lit8 v0, p1, -0x1

    .line 1
    invoke-direct {p0, v0}, Ltech/bam/rnperformance/flipper/FlipperPerformancePluginModule;->fibonacci(I)I

    move-result v0

    sub-int/2addr p1, v1

    invoke-direct {p0, p1}, Ltech/bam/rnperformance/flipper/FlipperPerformancePluginModule;->fibonacci(I)I

    move-result p1

    add-int/2addr v0, p1

    :goto_0
    return v0
.end method


# virtual methods
.method public synthetic a(Lcom/facebook/react/bridge/Promise;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Ltech/bam/rnperformance/flipper/FlipperPerformancePluginModule;->fibonacci(I)I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "FlipperPerformancePlugin"

    return-object v0
.end method

.method public killUIThread(ILcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Handler;

    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    new-instance v1, Ltech/bam/rnperformance/flipper/a;

    invoke-direct {v1, p0, p2, p1}, Ltech/bam/rnperformance/flipper/a;-><init>(Ltech/bam/rnperformance/flipper/FlipperPerformancePluginModule;Lcom/facebook/react/bridge/Promise;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
