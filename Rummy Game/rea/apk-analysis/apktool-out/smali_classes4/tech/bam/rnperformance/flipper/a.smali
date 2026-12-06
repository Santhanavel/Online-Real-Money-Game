.class public final synthetic Ltech/bam/rnperformance/flipper/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ltech/bam/rnperformance/flipper/FlipperPerformancePluginModule;

.field public final synthetic b:Lcom/facebook/react/bridge/Promise;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ltech/bam/rnperformance/flipper/FlipperPerformancePluginModule;Lcom/facebook/react/bridge/Promise;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ltech/bam/rnperformance/flipper/a;->a:Ltech/bam/rnperformance/flipper/FlipperPerformancePluginModule;

    iput-object p2, p0, Ltech/bam/rnperformance/flipper/a;->b:Lcom/facebook/react/bridge/Promise;

    iput p3, p0, Ltech/bam/rnperformance/flipper/a;->c:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Ltech/bam/rnperformance/flipper/a;->a:Ltech/bam/rnperformance/flipper/FlipperPerformancePluginModule;

    iget-object v1, p0, Ltech/bam/rnperformance/flipper/a;->b:Lcom/facebook/react/bridge/Promise;

    iget v2, p0, Ltech/bam/rnperformance/flipper/a;->c:I

    invoke-virtual {v0, v1, v2}, Ltech/bam/rnperformance/flipper/FlipperPerformancePluginModule;->a(Lcom/facebook/react/bridge/Promise;I)V

    return-void
.end method
