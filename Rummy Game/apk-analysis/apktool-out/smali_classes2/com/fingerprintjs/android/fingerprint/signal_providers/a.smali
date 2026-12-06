.class public abstract Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/d;
.source "Signal.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/d<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final b:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;


# direct methods
.method public constructor <init>(ILjava/lang/Integer;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Integer;",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "TT;)V"
        }
    .end annotation

    const-string p1, "stabilityLevel"

    invoke-static {p3, p1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "name"

    invoke-static {p4, p1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "displayName"

    invoke-static {p5, p1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p4, p6}, Lcom/fingerprintjs/android/fingerprint/signal_providers/d;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    iput-object p3, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    return-void
.end method


# virtual methods
.method public final b()Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    return-object v0
.end method

.method public abstract toString()Ljava/lang/String;
.end method
