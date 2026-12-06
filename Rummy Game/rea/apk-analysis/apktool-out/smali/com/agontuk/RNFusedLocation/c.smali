.class public Lcom/agontuk/RNFusedLocation/c;
.super Ljava/lang/Object;
.source "LocationManagerProvider.java"

# interfaces
.implements Lcom/agontuk/RNFusedLocation/e;


# instance fields
.field private final a:Landroid/location/LocationManager;

.field private b:Lcom/agontuk/RNFusedLocation/b;

.field private c:Z

.field private final d:Landroid/location/LocationListener;

.field private final e:Landroid/os/Handler;

.field private final f:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/agontuk/RNFusedLocation/c;->c:Z

    .line 3
    new-instance v0, Lcom/agontuk/RNFusedLocation/c$a;

    invoke-direct {v0, p0}, Lcom/agontuk/RNFusedLocation/c$a;-><init>(Lcom/agontuk/RNFusedLocation/c;)V

    iput-object v0, p0, Lcom/agontuk/RNFusedLocation/c;->d:Landroid/location/LocationListener;

    .line 4
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/agontuk/RNFusedLocation/c;->e:Landroid/os/Handler;

    .line 5
    new-instance v0, Lcom/agontuk/RNFusedLocation/c$b;

    invoke-direct {v0, p0}, Lcom/agontuk/RNFusedLocation/c$b;-><init>(Lcom/agontuk/RNFusedLocation/c;)V

    iput-object v0, p0, Lcom/agontuk/RNFusedLocation/c;->f:Ljava/lang/Runnable;

    const-string v0, "location"

    .line 6
    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/location/LocationManager;

    iput-object p1, p0, Lcom/agontuk/RNFusedLocation/c;->a:Landroid/location/LocationManager;

    return-void
.end method

.method static synthetic e(Lcom/agontuk/RNFusedLocation/c;)Lcom/agontuk/RNFusedLocation/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/agontuk/RNFusedLocation/c;->b:Lcom/agontuk/RNFusedLocation/b;

    return-object p0
.end method

.method static synthetic f(Lcom/agontuk/RNFusedLocation/c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/agontuk/RNFusedLocation/c;->c:Z

    return p0
.end method

.method static synthetic g(Lcom/agontuk/RNFusedLocation/c;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/agontuk/RNFusedLocation/c;->f:Ljava/lang/Runnable;

    return-object p0
.end method

.method static synthetic h(Lcom/agontuk/RNFusedLocation/c;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/agontuk/RNFusedLocation/c;->e:Landroid/os/Handler;

    return-object p0
.end method

.method private i(Lcom/agontuk/RNFusedLocation/LocationAccuracy;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/agontuk/RNFusedLocation/c;->j(Lcom/agontuk/RNFusedLocation/LocationAccuracy;)Landroid/location/Criteria;

    move-result-object p1

    .line 2
    iget-object v0, p0, Lcom/agontuk/RNFusedLocation/c;->a:Landroid/location/LocationManager;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Landroid/location/LocationManager;->getBestProvider(Landroid/location/Criteria;Z)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_1

    .line 3
    iget-object p1, p0, Lcom/agontuk/RNFusedLocation/c;->a:Landroid/location/LocationManager;

    invoke-virtual {p1, v1}, Landroid/location/LocationManager;->getProviders(Z)Ljava/util/List;

    move-result-object p1

    .line 4
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :cond_1
    :goto_0
    return-object p1
.end method

.method private j(Lcom/agontuk/RNFusedLocation/LocationAccuracy;)Landroid/location/Criteria;
    .locals 5

    .line 1
    sget-object v0, Lcom/agontuk/RNFusedLocation/c$c;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x0

    const/4 v2, 0x3

    const/4 v3, 0x1

    const/4 v4, 0x2

    if-eq v0, v3, :cond_3

    if-eq v0, v4, :cond_2

    if-eq v0, v2, :cond_1

    const/4 v2, 0x4

    if-ne v0, v2, :cond_0

    const/4 v2, 0x0

    const/4 v3, 0x0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unexpected value: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    const/4 v1, 0x2

    const/4 v2, 0x1

    goto :goto_0

    :cond_2
    const/4 v1, 0x2

    const/4 v2, 0x2

    const/4 v3, 0x2

    goto :goto_0

    :cond_3
    const/4 v1, 0x1

    const/4 v3, 0x3

    .line 3
    :goto_0
    new-instance p1, Landroid/location/Criteria;

    invoke-direct {p1}, Landroid/location/Criteria;-><init>()V

    .line 4
    invoke-virtual {p1, v1}, Landroid/location/Criteria;->setAccuracy(I)V

    .line 5
    invoke-virtual {p1, v2}, Landroid/location/Criteria;->setBearingAccuracy(I)V

    .line 6
    invoke-virtual {p1, v2}, Landroid/location/Criteria;->setHorizontalAccuracy(I)V

    .line 7
    invoke-virtual {p1, v3}, Landroid/location/Criteria;->setPowerRequirement(I)V

    .line 8
    invoke-virtual {p1, v2}, Landroid/location/Criteria;->setSpeedAccuracy(I)V

    .line 9
    invoke-virtual {p1, v2}, Landroid/location/Criteria;->setVerticalAccuracy(I)V

    return-object p1
.end method

.method private k(Ljava/lang/String;JFJ)V
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/agontuk/RNFusedLocation/c;->a:Landroid/location/LocationManager;

    iget-object v5, p0, Lcom/agontuk/RNFusedLocation/c;->d:Landroid/location/LocationListener;

    .line 2
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v6

    move-object v1, p1

    move-wide v2, p2

    move v4, p4

    .line 3
    invoke-virtual/range {v0 .. v6}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V

    .line 4
    iget-boolean p1, p0, Lcom/agontuk/RNFusedLocation/c;->c:Z

    if-eqz p1, :cond_0

    const-wide/16 p1, 0x0

    cmp-long p3, p5, p1

    if-lez p3, :cond_0

    const-wide p1, 0x7fffffffffffffffL

    cmp-long p3, p5, p1

    if-eqz p3, :cond_0

    .line 5
    iget-object p1, p0, Lcom/agontuk/RNFusedLocation/c;->e:Landroid/os/Handler;

    iget-object p2, p0, Lcom/agontuk/RNFusedLocation/c;->f:Ljava/lang/Runnable;

    invoke-virtual {p1, p2, p5, p6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/agontuk/RNFusedLocation/c;->a:Landroid/location/LocationManager;

    iget-object v1, p0, Lcom/agontuk/RNFusedLocation/c;->d:Landroid/location/LocationListener;

    invoke-virtual {v0, v1}, Landroid/location/LocationManager;->removeUpdates(Landroid/location/LocationListener;)V

    return-void
.end method

.method public b(Lcom/agontuk/RNFusedLocation/d;Lcom/agontuk/RNFusedLocation/b;)V
    .locals 8

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Lcom/agontuk/RNFusedLocation/c;->c:Z

    .line 2
    iput-object p2, p0, Lcom/agontuk/RNFusedLocation/c;->b:Lcom/agontuk/RNFusedLocation/b;

    .line 3
    invoke-virtual {p1}, Lcom/agontuk/RNFusedLocation/d;->b()Lcom/agontuk/RNFusedLocation/LocationAccuracy;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/agontuk/RNFusedLocation/c;->i(Lcom/agontuk/RNFusedLocation/LocationAccuracy;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_0

    .line 4
    sget-object p1, Lcom/agontuk/RNFusedLocation/LocationError;->POSITION_UNAVAILABLE:Lcom/agontuk/RNFusedLocation/LocationError;

    const/4 v0, 0x0

    invoke-interface {p2, p1, v0}, Lcom/agontuk/RNFusedLocation/b;->a(Lcom/agontuk/RNFusedLocation/LocationError;Ljava/lang/String;)V

    return-void

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/agontuk/RNFusedLocation/d;->f()J

    move-result-wide v3

    .line 6
    invoke-virtual {p1}, Lcom/agontuk/RNFusedLocation/d;->d()F

    move-result v5

    .line 7
    invoke-virtual {p1}, Lcom/agontuk/RNFusedLocation/d;->h()J

    move-result-wide v6

    move-object v1, p0

    .line 8
    invoke-direct/range {v1 .. v7}, Lcom/agontuk/RNFusedLocation/c;->k(Ljava/lang/String;JFJ)V

    return-void
.end method

.method public c(II)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public d(Lcom/agontuk/RNFusedLocation/d;Lcom/agontuk/RNFusedLocation/b;)V
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/agontuk/RNFusedLocation/c;->c:Z

    .line 2
    iput-object p2, p0, Lcom/agontuk/RNFusedLocation/c;->b:Lcom/agontuk/RNFusedLocation/b;

    .line 3
    invoke-virtual {p1}, Lcom/agontuk/RNFusedLocation/d;->b()Lcom/agontuk/RNFusedLocation/LocationAccuracy;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/agontuk/RNFusedLocation/c;->i(Lcom/agontuk/RNFusedLocation/LocationAccuracy;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_0

    .line 4
    sget-object p1, Lcom/agontuk/RNFusedLocation/LocationError;->POSITION_UNAVAILABLE:Lcom/agontuk/RNFusedLocation/LocationError;

    const/4 v0, 0x0

    invoke-interface {p2, p1, v0}, Lcom/agontuk/RNFusedLocation/b;->a(Lcom/agontuk/RNFusedLocation/LocationError;Ljava/lang/String;)V

    return-void

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/agontuk/RNFusedLocation/c;->a:Landroid/location/LocationManager;

    invoke-virtual {v0, v2}, Landroid/location/LocationManager;->getLastKnownLocation(Ljava/lang/String;)Landroid/location/Location;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 6
    invoke-static {v0}, Lcom/agontuk/RNFusedLocation/f;->c(Landroid/location/Location;)J

    move-result-wide v3

    long-to-double v3, v3

    invoke-virtual {p1}, Lcom/agontuk/RNFusedLocation/d;->g()D

    move-result-wide v5

    cmpg-double v1, v3, v5

    if-gez v1, :cond_1

    const-string p1, "RNFusedLocation"

    const-string v1, "returning cached location."

    .line 7
    invoke-static {p1, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    invoke-interface {p2, v0}, Lcom/agontuk/RNFusedLocation/b;->b(Landroid/location/Location;)V

    return-void

    .line 9
    :cond_1
    invoke-virtual {p1}, Lcom/agontuk/RNFusedLocation/d;->f()J

    move-result-wide v3

    .line 10
    invoke-virtual {p1}, Lcom/agontuk/RNFusedLocation/d;->d()F

    move-result v5

    .line 11
    invoke-virtual {p1}, Lcom/agontuk/RNFusedLocation/d;->h()J

    move-result-wide v6

    move-object v1, p0

    .line 12
    invoke-direct/range {v1 .. v7}, Lcom/agontuk/RNFusedLocation/c;->k(Ljava/lang/String;JFJ)V

    return-void
.end method
