.class Lcom/agontuk/RNFusedLocation/c$a;
.super Ljava/lang/Object;
.source "LocationManagerProvider.java"

# interfaces
.implements Landroid/location/LocationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/agontuk/RNFusedLocation/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/agontuk/RNFusedLocation/c;


# direct methods
.method constructor <init>(Lcom/agontuk/RNFusedLocation/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/agontuk/RNFusedLocation/c$a;->a:Lcom/agontuk/RNFusedLocation/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onLocationChanged(Landroid/location/Location;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/agontuk/RNFusedLocation/c$a;->a:Lcom/agontuk/RNFusedLocation/c;

    invoke-static {v0}, Lcom/agontuk/RNFusedLocation/c;->e(Lcom/agontuk/RNFusedLocation/c;)Lcom/agontuk/RNFusedLocation/b;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/agontuk/RNFusedLocation/b;->b(Landroid/location/Location;)V

    .line 2
    iget-object p1, p0, Lcom/agontuk/RNFusedLocation/c$a;->a:Lcom/agontuk/RNFusedLocation/c;

    invoke-static {p1}, Lcom/agontuk/RNFusedLocation/c;->f(Lcom/agontuk/RNFusedLocation/c;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/agontuk/RNFusedLocation/c$a;->a:Lcom/agontuk/RNFusedLocation/c;

    invoke-static {p1}, Lcom/agontuk/RNFusedLocation/c;->h(Lcom/agontuk/RNFusedLocation/c;)Landroid/os/Handler;

    move-result-object p1

    iget-object v0, p0, Lcom/agontuk/RNFusedLocation/c$a;->a:Lcom/agontuk/RNFusedLocation/c;

    invoke-static {v0}, Lcom/agontuk/RNFusedLocation/c;->g(Lcom/agontuk/RNFusedLocation/c;)Ljava/lang/Runnable;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 4
    iget-object p1, p0, Lcom/agontuk/RNFusedLocation/c$a;->a:Lcom/agontuk/RNFusedLocation/c;

    invoke-virtual {p1}, Lcom/agontuk/RNFusedLocation/c;->a()V

    :cond_0
    return-void
.end method

.method public onProviderDisabled(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/agontuk/RNFusedLocation/c$a;->a:Lcom/agontuk/RNFusedLocation/c;

    invoke-static {p1}, Lcom/agontuk/RNFusedLocation/c;->e(Lcom/agontuk/RNFusedLocation/c;)Lcom/agontuk/RNFusedLocation/b;

    move-result-object p1

    sget-object v0, Lcom/agontuk/RNFusedLocation/LocationError;->POSITION_UNAVAILABLE:Lcom/agontuk/RNFusedLocation/LocationError;

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1}, Lcom/agontuk/RNFusedLocation/b;->a(Lcom/agontuk/RNFusedLocation/LocationError;Ljava/lang/String;)V

    return-void
.end method

.method public onProviderEnabled(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 0

    const/4 p3, 0x2

    if-ne p2, p3, :cond_0

    .line 1
    invoke-virtual {p0, p1}, Lcom/agontuk/RNFusedLocation/c$a;->onProviderEnabled(Ljava/lang/String;)V

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p0, p1}, Lcom/agontuk/RNFusedLocation/c$a;->onProviderDisabled(Ljava/lang/String;)V

    :goto_0
    return-void
.end method
