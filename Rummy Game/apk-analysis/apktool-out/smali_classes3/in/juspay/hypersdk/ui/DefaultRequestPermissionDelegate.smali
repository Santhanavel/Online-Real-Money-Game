.class public Lin/juspay/hypersdk/ui/DefaultRequestPermissionDelegate;
.super Ljava/lang/Object;

# interfaces
.implements Lin/juspay/hypersdk/ui/RequestPermissionDelegate;


# instance fields
.field private final fragment:Lin/juspay/hypersdk/HyperFragment;


# direct methods
.method public constructor <init>(Lin/juspay/hypersdk/HyperFragment;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lin/juspay/hypersdk/ui/DefaultRequestPermissionDelegate;->fragment:Lin/juspay/hypersdk/HyperFragment;

    return-void
.end method


# virtual methods
.method public requestPermission([Ljava/lang/String;I)V
    .locals 1

    iget-object v0, p0, Lin/juspay/hypersdk/ui/DefaultRequestPermissionDelegate;->fragment:Lin/juspay/hypersdk/HyperFragment;

    invoke-virtual {v0, p1, p2}, Landroidx/fragment/app/Fragment;->requestPermissions([Ljava/lang/String;I)V

    return-void
.end method
