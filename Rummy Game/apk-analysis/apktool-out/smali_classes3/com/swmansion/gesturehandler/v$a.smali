.class public final Lcom/swmansion/gesturehandler/v$a;
.super Ljava/lang/Object;
.source "RotationGestureHandler.kt"

# interfaces
.implements Lcom/swmansion/gesturehandler/u$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/gesturehandler/v;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/gesturehandler/v;


# direct methods
.method constructor <init>(Lcom/swmansion/gesturehandler/v;)V
    .locals 0

    iput-object p1, p0, Lcom/swmansion/gesturehandler/v$a;->a:Lcom/swmansion/gesturehandler/v;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/swmansion/gesturehandler/u;)V
    .locals 1

    const-string v0, "detector"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p1, p0, Lcom/swmansion/gesturehandler/v$a;->a:Lcom/swmansion/gesturehandler/v;

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->z()V

    return-void
.end method

.method public b(Lcom/swmansion/gesturehandler/u;)Z
    .locals 7

    const-string v0, "detector"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/v$a;->a:Lcom/swmansion/gesturehandler/v;

    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/v;->N0()D

    move-result-wide v0

    .line 2
    iget-object v2, p0, Lcom/swmansion/gesturehandler/v$a;->a:Lcom/swmansion/gesturehandler/v;

    invoke-virtual {v2}, Lcom/swmansion/gesturehandler/v;->N0()D

    move-result-wide v3

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/u;->d()D

    move-result-wide v5

    add-double/2addr v3, v5

    invoke-static {v2, v3, v4}, Lcom/swmansion/gesturehandler/v;->J0(Lcom/swmansion/gesturehandler/v;D)V

    .line 3
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/u;->e()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long p1, v2, v4

    if-lez p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/swmansion/gesturehandler/v$a;->a:Lcom/swmansion/gesturehandler/v;

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/v;->N0()D

    move-result-wide v4

    sub-double/2addr v4, v0

    long-to-double v0, v2

    div-double/2addr v4, v0

    invoke-static {p1, v4, v5}, Lcom/swmansion/gesturehandler/v;->K0(Lcom/swmansion/gesturehandler/v;D)V

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/swmansion/gesturehandler/v$a;->a:Lcom/swmansion/gesturehandler/v;

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/v;->N0()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    move-result-wide v0

    const-wide v2, 0x3fb657184ae74487L    # 0.08726646259971647

    cmpl-double p1, v0, v2

    if-ltz p1, :cond_1

    iget-object p1, p0, Lcom/swmansion/gesturehandler/v$a;->a:Lcom/swmansion/gesturehandler/v;

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result p1

    const/4 v0, 0x2

    if-ne p1, v0, :cond_1

    .line 6
    iget-object p1, p0, Lcom/swmansion/gesturehandler/v$a;->a:Lcom/swmansion/gesturehandler/v;

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    :cond_1
    const/4 p1, 0x1

    return p1
.end method

.method public c(Lcom/swmansion/gesturehandler/u;)Z
    .locals 1

    const-string v0, "detector"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method
