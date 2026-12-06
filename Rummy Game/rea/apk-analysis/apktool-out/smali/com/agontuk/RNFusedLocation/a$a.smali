.class Lcom/agontuk/RNFusedLocation/a$a;
.super Lcom/google/android/gms/location/b;
.source "FusedLocationProvider.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/agontuk/RNFusedLocation/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/agontuk/RNFusedLocation/a;


# direct methods
.method constructor <init>(Lcom/agontuk/RNFusedLocation/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/agontuk/RNFusedLocation/a$a;->a:Lcom/agontuk/RNFusedLocation/a;

    invoke-direct {p0}, Lcom/google/android/gms/location/b;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/google/android/gms/location/LocationAvailability;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/location/LocationAvailability;->G()Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/agontuk/RNFusedLocation/a$a;->a:Lcom/agontuk/RNFusedLocation/a;

    .line 2
    invoke-static {p1}, Lcom/agontuk/RNFusedLocation/a;->n(Lcom/agontuk/RNFusedLocation/a;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p1

    invoke-static {p1}, Lcom/agontuk/RNFusedLocation/f;->f(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/agontuk/RNFusedLocation/a$a;->a:Lcom/agontuk/RNFusedLocation/a;

    invoke-static {p1}, Lcom/agontuk/RNFusedLocation/a;->e(Lcom/agontuk/RNFusedLocation/a;)Lcom/agontuk/RNFusedLocation/b;

    move-result-object p1

    sget-object v0, Lcom/agontuk/RNFusedLocation/LocationError;->POSITION_UNAVAILABLE:Lcom/agontuk/RNFusedLocation/LocationError;

    const-string v1, "Unable to retrieve location."

    invoke-interface {p1, v0, v1}, Lcom/agontuk/RNFusedLocation/b;->a(Lcom/agontuk/RNFusedLocation/LocationError;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public b(Lcom/google/android/gms/location/LocationResult;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/agontuk/RNFusedLocation/a$a;->a:Lcom/agontuk/RNFusedLocation/a;

    invoke-static {v0}, Lcom/agontuk/RNFusedLocation/a;->e(Lcom/agontuk/RNFusedLocation/a;)Lcom/agontuk/RNFusedLocation/b;

    move-result-object v0

    invoke-virtual {p1}, Lcom/google/android/gms/location/LocationResult;->G()Landroid/location/Location;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/agontuk/RNFusedLocation/b;->b(Landroid/location/Location;)V

    .line 2
    iget-object p1, p0, Lcom/agontuk/RNFusedLocation/a$a;->a:Lcom/agontuk/RNFusedLocation/a;

    invoke-static {p1}, Lcom/agontuk/RNFusedLocation/a;->f(Lcom/agontuk/RNFusedLocation/a;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/agontuk/RNFusedLocation/a$a;->a:Lcom/agontuk/RNFusedLocation/a;

    invoke-static {p1}, Lcom/agontuk/RNFusedLocation/a;->k(Lcom/agontuk/RNFusedLocation/a;)Landroid/os/Handler;

    move-result-object p1

    iget-object v0, p0, Lcom/agontuk/RNFusedLocation/a$a;->a:Lcom/agontuk/RNFusedLocation/a;

    invoke-static {v0}, Lcom/agontuk/RNFusedLocation/a;->j(Lcom/agontuk/RNFusedLocation/a;)Ljava/lang/Runnable;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 4
    iget-object p1, p0, Lcom/agontuk/RNFusedLocation/a$a;->a:Lcom/agontuk/RNFusedLocation/a;

    invoke-static {p1}, Lcom/agontuk/RNFusedLocation/a;->m(Lcom/agontuk/RNFusedLocation/a;)Lcom/google/android/gms/location/a;

    move-result-object p1

    iget-object v0, p0, Lcom/agontuk/RNFusedLocation/a$a;->a:Lcom/agontuk/RNFusedLocation/a;

    invoke-static {v0}, Lcom/agontuk/RNFusedLocation/a;->l(Lcom/agontuk/RNFusedLocation/a;)Lcom/google/android/gms/location/b;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/google/android/gms/location/a;->v(Lcom/google/android/gms/location/b;)Lcom/google/android/gms/tasks/Task;

    :cond_0
    return-void
.end method
