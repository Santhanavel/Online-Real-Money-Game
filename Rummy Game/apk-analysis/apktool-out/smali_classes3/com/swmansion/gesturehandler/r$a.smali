.class public final Lcom/swmansion/gesturehandler/r$a;
.super Ljava/lang/Object;
.source "PinchGestureHandler.kt"

# interfaces
.implements Lcom/swmansion/gesturehandler/w$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/gesturehandler/r;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/gesturehandler/r;


# direct methods
.method constructor <init>(Lcom/swmansion/gesturehandler/r;)V
    .locals 1

    iput-object p1, p0, Lcom/swmansion/gesturehandler/r$a;->a:Lcom/swmansion/gesturehandler/r;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iget-object p1, p0, Lcom/swmansion/gesturehandler/r$a;->a:Lcom/swmansion/gesturehandler/r;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->y0(Z)Lcom/swmansion/gesturehandler/GestureHandler;

    return-void
.end method


# virtual methods
.method public a(Lcom/swmansion/gesturehandler/w;)V
    .locals 1

    const-string v0, "detector"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/swmansion/gesturehandler/w;)Z
    .locals 1

    const-string v0, "detector"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/r$a;->a:Lcom/swmansion/gesturehandler/r;

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/w;->d()F

    move-result p1

    invoke-static {v0, p1}, Lcom/swmansion/gesturehandler/r;->M0(Lcom/swmansion/gesturehandler/r;F)V

    const/4 p1, 0x1

    return p1
.end method

.method public c(Lcom/swmansion/gesturehandler/w;)Z
    .locals 7

    const-string v0, "detector"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/r$a;->a:Lcom/swmansion/gesturehandler/r;

    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/r;->Q0()D

    move-result-wide v0

    .line 2
    iget-object v2, p0, Lcom/swmansion/gesturehandler/r$a;->a:Lcom/swmansion/gesturehandler/r;

    invoke-virtual {v2}, Lcom/swmansion/gesturehandler/r;->Q0()D

    move-result-wide v3

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/w;->g()F

    move-result v5

    float-to-double v5, v5

    mul-double v3, v3, v5

    invoke-static {v2, v3, v4}, Lcom/swmansion/gesturehandler/r;->L0(Lcom/swmansion/gesturehandler/r;D)V

    .line 3
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/w;->h()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-lez v6, :cond_0

    .line 4
    iget-object v4, p0, Lcom/swmansion/gesturehandler/r$a;->a:Lcom/swmansion/gesturehandler/r;

    invoke-virtual {v4}, Lcom/swmansion/gesturehandler/r;->Q0()D

    move-result-wide v5

    sub-double/2addr v5, v0

    long-to-double v0, v2

    div-double/2addr v5, v0

    invoke-static {v4, v5, v6}, Lcom/swmansion/gesturehandler/r;->N0(Lcom/swmansion/gesturehandler/r;D)V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/swmansion/gesturehandler/r$a;->a:Lcom/swmansion/gesturehandler/r;

    invoke-static {v0}, Lcom/swmansion/gesturehandler/r;->K0(Lcom/swmansion/gesturehandler/r;)F

    move-result v0

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/w;->d()F

    move-result p1

    sub-float/2addr v0, p1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget-object v0, p0, Lcom/swmansion/gesturehandler/r$a;->a:Lcom/swmansion/gesturehandler/r;

    invoke-static {v0}, Lcom/swmansion/gesturehandler/r;->J0(Lcom/swmansion/gesturehandler/r;)F

    move-result v0

    cmpl-float p1, p1, v0

    if-ltz p1, :cond_1

    .line 6
    iget-object p1, p0, Lcom/swmansion/gesturehandler/r$a;->a:Lcom/swmansion/gesturehandler/r;

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result p1

    const/4 v0, 0x2

    if-ne p1, v0, :cond_1

    .line 7
    iget-object p1, p0, Lcom/swmansion/gesturehandler/r$a;->a:Lcom/swmansion/gesturehandler/r;

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    :cond_1
    const/4 p1, 0x1

    return p1
.end method
