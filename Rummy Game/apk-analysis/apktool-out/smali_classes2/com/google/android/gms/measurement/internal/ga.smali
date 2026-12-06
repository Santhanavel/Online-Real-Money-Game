.class Lcom/google/android/gms/measurement/internal/ga;
.super Lcom/google/android/gms/measurement/internal/k6;
.source "com.google.android.gms:play-services-measurement@@21.0.0"

# interfaces
.implements Lcom/google/android/gms/measurement/internal/m6;


# instance fields
.field protected final b:Lcom/google/android/gms/measurement/internal/ua;


# direct methods
.method constructor <init>(Lcom/google/android/gms/measurement/internal/ua;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/measurement/internal/ua;->a0()Lcom/google/android/gms/measurement/internal/q5;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/google/android/gms/measurement/internal/k6;-><init>(Lcom/google/android/gms/measurement/internal/q5;)V

    .line 2
    invoke-static {p1}, Lcom/google/android/gms/common/internal/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lcom/google/android/gms/measurement/internal/ga;->b:Lcom/google/android/gms/measurement/internal/ua;

    return-void
.end method
