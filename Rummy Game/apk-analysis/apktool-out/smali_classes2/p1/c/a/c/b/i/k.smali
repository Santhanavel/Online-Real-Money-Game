.class final Lp1/c/a/c/b/i/k;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-location@@18.0.0"

# interfaces
.implements Lcom/google/android/gms/common/api/internal/j$b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/google/android/gms/common/api/internal/j$b<",
        "Lcom/google/android/gms/location/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/gms/location/LocationResult;


# direct methods
.method constructor <init>(Lp1/c/a/c/b/i/m;Lcom/google/android/gms/location/LocationResult;)V
    .locals 0

    iput-object p2, p0, Lp1/c/a/c/b/i/k;->a:Lcom/google/android/gms/location/LocationResult;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/google/android/gms/location/b;

    iget-object v0, p0, Lp1/c/a/c/b/i/k;->a:Lcom/google/android/gms/location/LocationResult;

    .line 2
    invoke-virtual {p1, v0}, Lcom/google/android/gms/location/b;->b(Lcom/google/android/gms/location/LocationResult;)V

    return-void
.end method

.method public final b()V
    .locals 0

    return-void
.end method
