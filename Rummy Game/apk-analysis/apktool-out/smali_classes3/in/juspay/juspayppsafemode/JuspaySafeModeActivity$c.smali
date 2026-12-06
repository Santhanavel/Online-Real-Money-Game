.class public Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lin/juspay/juspayppsafemode/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->b(Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

.field public final synthetic b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;


# direct methods
.method public constructor <init>(Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;

    iput-object p2, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;->a:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lin/juspay/juspayppsafemode/c/b;)Z
    .locals 2

    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;

    new-instance v1, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c$a;

    invoke-direct {v1, p0, p1}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c$a;-><init>(Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;Lin/juspay/juspayppsafemode/c/b;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    const/4 p1, 0x0

    return p1
.end method
