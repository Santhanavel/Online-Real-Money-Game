.class public final Llive/hms/video/services/HMSScreenCaptureService$a;
.super Landroid/os/Binder;
.source "HMSScreenCaptureService.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/services/HMSScreenCaptureService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/services/HMSScreenCaptureService;


# direct methods
.method public constructor <init>(Llive/hms/video/services/HMSScreenCaptureService;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/services/HMSScreenCaptureService$a;->a:Llive/hms/video/services/HMSScreenCaptureService;

    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/services/HMSScreenCaptureService;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService$a;->a:Llive/hms/video/services/HMSScreenCaptureService;

    return-object v0
.end method
