.class Lin/juspay/services/HyperServices$4;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/services/HyperServices;->process(Landroidx/fragment/app/FragmentActivity;Landroid/view/ViewGroup;Lorg/json/JSONObject;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/fragment/app/FragmentActivity;

.field final synthetic b:Landroid/view/ViewGroup;

.field final synthetic c:Lorg/json/JSONObject;

.field final synthetic d:Lin/juspay/services/HyperServices;


# direct methods
.method constructor <init>(Lin/juspay/services/HyperServices;Landroidx/fragment/app/FragmentActivity;Landroid/view/ViewGroup;Lorg/json/JSONObject;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/services/HyperServices$4;->d:Lin/juspay/services/HyperServices;

    iput-object p2, p0, Lin/juspay/services/HyperServices$4;->a:Landroidx/fragment/app/FragmentActivity;

    iput-object p3, p0, Lin/juspay/services/HyperServices$4;->b:Landroid/view/ViewGroup;

    iput-object p4, p0, Lin/juspay/services/HyperServices$4;->c:Lorg/json/JSONObject;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    iget-object v0, p0, Lin/juspay/services/HyperServices$4;->d:Lin/juspay/services/HyperServices;

    invoke-static {v0}, Lin/juspay/services/HyperServices;->access$100(Lin/juspay/services/HyperServices;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lin/juspay/services/HyperServices$4;->d:Lin/juspay/services/HyperServices;

    invoke-virtual {v0}, Lin/juspay/services/HyperServices;->getJuspayServices()Lin/juspay/hypersdk/core/JuspayServices;

    move-result-object v0

    iget-object v1, p0, Lin/juspay/services/HyperServices$4;->a:Landroidx/fragment/app/FragmentActivity;

    iget-object v2, p0, Lin/juspay/services/HyperServices$4;->d:Lin/juspay/services/HyperServices;

    iget-object v3, v2, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    if-eq v1, v3, :cond_0

    const-string v1, "info"

    const-string v3, "process"

    const-string v4, "activity_changed"

    const-string v5, "true"

    invoke-static {v2, v1, v3, v4, v5}, Lin/juspay/services/HyperServices;->access$200(Lin/juspay/services/HyperServices;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    iget-object v1, p0, Lin/juspay/services/HyperServices$4;->a:Landroidx/fragment/app/FragmentActivity;

    iget-object v2, p0, Lin/juspay/services/HyperServices$4;->d:Lin/juspay/services/HyperServices;

    iget-object v3, v2, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    if-ne v1, v3, :cond_1

    iget-object v3, v2, Lin/juspay/services/HyperServices;->container:Landroid/view/ViewGroup;

    iget-object v4, p0, Lin/juspay/services/HyperServices$4;->b:Landroid/view/ViewGroup;

    if-eq v3, v4, :cond_2

    iput-object v4, v2, Lin/juspay/services/HyperServices;->container:Landroid/view/ViewGroup;

    iget-object v2, v2, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    invoke-virtual {v2, v1, v4}, Lin/juspay/hypersdk/HyperFragment;->setContainerAndActivity(Landroid/app/Activity;Landroid/view/ViewGroup;)V

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lin/juspay/services/HyperServices$4;->b:Landroid/view/ViewGroup;

    iput-object v1, v2, Lin/juspay/services/HyperServices;->container:Landroid/view/ViewGroup;

    invoke-static {v2}, Lin/juspay/services/HyperServices;->access$300(Lin/juspay/services/HyperServices;)V

    iget-object v1, p0, Lin/juspay/services/HyperServices$4;->d:Lin/juspay/services/HyperServices;

    iget-object v2, p0, Lin/juspay/services/HyperServices$4;->a:Landroidx/fragment/app/FragmentActivity;

    iput-object v2, v1, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    invoke-static {v1, v2}, Lin/juspay/services/HyperServices;->access$500(Lin/juspay/services/HyperServices;Landroidx/fragment/app/FragmentActivity;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lin/juspay/services/HyperServices;->access$402(Lin/juspay/services/HyperServices;Ljava/lang/String;)Ljava/lang/String;

    iget-object v1, p0, Lin/juspay/services/HyperServices$4;->d:Lin/juspay/services/HyperServices;

    iget-object v2, v1, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    iget-object v3, p0, Lin/juspay/services/HyperServices$4;->a:Landroidx/fragment/app/FragmentActivity;

    iget-object v1, v1, Lin/juspay/services/HyperServices;->container:Landroid/view/ViewGroup;

    invoke-virtual {v2, v3, v1}, Lin/juspay/hypersdk/HyperFragment;->setContainerAndActivity(Landroid/app/Activity;Landroid/view/ViewGroup;)V

    iget-object v1, p0, Lin/juspay/services/HyperServices$4;->d:Lin/juspay/services/HyperServices;

    invoke-static {v1}, Lin/juspay/services/HyperServices;->access$600(Lin/juspay/services/HyperServices;)V

    if-eqz v0, :cond_2

    :goto_0
    iget-object v1, p0, Lin/juspay/services/HyperServices$4;->d:Lin/juspay/services/HyperServices;

    iget-object v1, v1, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, v1}, Lin/juspay/hypersdk/core/JuspayServices;->updateActivity(Landroid/app/Activity;)V

    :cond_2
    iget-object v0, p0, Lin/juspay/services/HyperServices$4;->d:Lin/juspay/services/HyperServices;

    iget-object v1, p0, Lin/juspay/services/HyperServices$4;->c:Lorg/json/JSONObject;

    invoke-virtual {v0, v1}, Lin/juspay/services/HyperServices;->process(Lorg/json/JSONObject;)V

    return-void

    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "initiate() must be called before calling process()"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
