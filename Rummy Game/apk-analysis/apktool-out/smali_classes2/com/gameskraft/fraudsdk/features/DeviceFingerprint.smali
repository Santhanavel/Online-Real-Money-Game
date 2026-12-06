.class public final Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;
.super Ljava/lang/Object;
.source "DeviceFingerprint.kt"


# instance fields
.field private context:Landroid/content/Context;

.field private deviceId:Ljava/lang/String;

.field private fingerprint:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "appContext"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;->context:Landroid/content/Context;

    return-void
.end method

.method public static final synthetic access$getDeviceId$p(Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;->deviceId:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getFingerprint$p(Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;->fingerprint:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$setDeviceId$p(Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;->deviceId:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$setFingerprint$p(Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;->fingerprint:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final getFingerprint(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/t/i;

    invoke-static {p1}, Lkotlin/coroutines/intrinsics/a;->c(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object v1

    invoke-direct {v0, v1}, Lkotlin/t/i;-><init>(Lkotlin/t/d;)V

    .line 2
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;->context:Landroid/content/Context;

    new-instance v2, Lcom/fingerprintjs/android/fingerprint/c;

    const/4 v3, 0x3

    const/4 v4, 0x0

    const/4 v5, 0x2

    invoke-direct {v2, v3, v4, v5, v4}, Lcom/fingerprintjs/android/fingerprint/c;-><init>(ILcom/fingerprintjs/android/fingerprint/j/b/a;ILkotlin/u/d/g;)V

    invoke-static {v1, v2}, Lcom/fingerprintjs/android/fingerprint/g;->w(Landroid/content/Context;Lcom/fingerprintjs/android/fingerprint/c;)Lcom/fingerprintjs/android/fingerprint/f;

    move-result-object v1

    .line 3
    new-instance v2, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint$getFingerprint$2$1;

    invoke-direct {v2, p0, v1, v0}, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint$getFingerprint$2$1;-><init>(Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;Lcom/fingerprintjs/android/fingerprint/f;Lkotlin/t/d;)V

    invoke-interface {v1, v2}, Lcom/fingerprintjs/android/fingerprint/f;->a(Lkotlin/u/c/l;)V

    .line 4
    invoke-virtual {v0}, Lkotlin/t/i;->a()Ljava/lang/Object;

    move-result-object v0

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_0

    invoke-static {p1}, Lkotlin/t/j/a/h;->c(Lkotlin/t/d;)V

    :cond_0
    return-object v0
.end method
