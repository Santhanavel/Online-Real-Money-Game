.class public Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->b(Lin/juspay/juspayppsafemode/c/b;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;


# direct methods
.method public constructor <init>(Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$b;->a:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$b;->a:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;

    .line 1
    iget-object v1, v0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->g:Ljava/lang/String;

    .line 2
    invoke-virtual {v0, v1}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Ljava/lang/String;)V

    return-void
.end method
