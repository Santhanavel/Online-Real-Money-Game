.class public Lin/juspay/hypersdk/ui/DefaultActivityLaunchDelegate;
.super Ljava/lang/Object;

# interfaces
.implements Lin/juspay/hypersdk/ui/ActivityLaunchDelegate;


# instance fields
.field private fragment:Lin/juspay/hypersdk/HyperFragment;


# direct methods
.method public constructor <init>(Lin/juspay/hypersdk/HyperFragment;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lin/juspay/hypersdk/ui/DefaultActivityLaunchDelegate;->fragment:Lin/juspay/hypersdk/HyperFragment;

    return-void
.end method


# virtual methods
.method public startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 2

    iget-object v0, p0, Lin/juspay/hypersdk/ui/DefaultActivityLaunchDelegate;->fragment:Lin/juspay/hypersdk/HyperFragment;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, p2, p3, v1}, Lin/juspay/hypersdk/HyperFragment;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;Z)V

    return-void
.end method
