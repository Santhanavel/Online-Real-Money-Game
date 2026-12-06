.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$b;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
.source "HardwareFingerprintRawData.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->b()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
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
.field final synthetic c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V
    .locals 7

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    const/4 v1, 0x2

    const/4 v2, 0x0

    const-string v4, "batteryFullCapacity"

    const-string v5, "Battery full capacity"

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
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->g()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
