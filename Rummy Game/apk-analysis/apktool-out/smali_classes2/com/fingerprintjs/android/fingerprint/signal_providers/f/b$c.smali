.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b$c;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
.source "DeviceIdRawData.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->f()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic c:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V
    .locals 7

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b$c;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    const/4 v1, 0x3

    const/4 v2, 0x0

    const-string v4, "mediaDrm"

    const-string v5, "Media DRM"

    move-object v0, p0

    move-object v3, p2

    move-object v6, p3

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/fingerprintjs/android/fingerprint/signal_providers/a;-><init>(ILjava/lang/Integer;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b$c;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    invoke-static {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->c(Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    return-object v0
.end method
