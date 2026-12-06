.class final Lcom/gameskraft/fraudsdk/features/DeviceFingerprint$getFingerprint$2$1$1;
.super Lkotlin/u/d/m;
.source "DeviceFingerprint.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/gameskraft/fraudsdk/features/DeviceFingerprint$getFingerprint$2$1;->invoke(Lcom/fingerprintjs/android/fingerprint/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/l<",
        "Lcom/fingerprintjs/android/fingerprint/d;",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic $continuation:Lkotlin/t/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/t/d<",
            "Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;


# direct methods
.method constructor <init>(Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;",
            "Lkotlin/t/d<",
            "-",
            "Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint$getFingerprint$2$1$1;->this$0:Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;

    iput-object p2, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint$getFingerprint$2$1$1;->$continuation:Lkotlin/t/d;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/fingerprintjs/android/fingerprint/d;

    invoke-virtual {p0, p1}, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint$getFingerprint$2$1$1;->invoke(Lcom/fingerprintjs/android/fingerprint/d;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final invoke(Lcom/fingerprintjs/android/fingerprint/d;)V
    .locals 3

    const-string v0, "result"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint$getFingerprint$2$1$1;->this$0:Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;

    invoke-virtual {p1}, Lcom/fingerprintjs/android/fingerprint/d;->a()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;->access$setDeviceId$p(Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint$getFingerprint$2$1$1;->$continuation:Lkotlin/t/d;

    sget-object v0, Lkotlin/l;->a:Lkotlin/l$a;

    new-instance v0, Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint$getFingerprint$2$1$1;->this$0:Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;

    invoke-static {v1}, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;->access$getFingerprint$p(Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint$getFingerprint$2$1$1;->this$0:Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;

    invoke-static {v2}, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;->access$getDeviceId$p(Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p1, v0}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
