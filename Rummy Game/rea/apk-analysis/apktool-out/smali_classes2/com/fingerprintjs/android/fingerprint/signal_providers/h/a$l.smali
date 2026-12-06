.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$l;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
.source "HardwareFingerprintRawData.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->x()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;J)V
    .locals 7

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$l;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    .line 1
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    const/4 v1, 0x1

    const/4 v2, 0x0

    const-string v4, "totalInternalStorageSpace"

    const-string v5, "Total internal storage space"

    move-object v0, p0

    move-object v3, p2

    .line 2
    invoke-direct/range {v0 .. v6}, Lcom/fingerprintjs/android/fingerprint/signal_providers/a;-><init>(ILjava/lang/Integer;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$l;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->p()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
