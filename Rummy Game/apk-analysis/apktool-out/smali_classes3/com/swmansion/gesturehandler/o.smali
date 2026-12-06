.class public final Lcom/swmansion/gesturehandler/o;
.super Lcom/swmansion/gesturehandler/GestureHandler;
.source "NativeViewGestureHandler.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/gesturehandler/o$b;,
        Lcom/swmansion/gesturehandler/o$d;,
        Lcom/swmansion/gesturehandler/o$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/swmansion/gesturehandler/GestureHandler<",
        "Lcom/swmansion/gesturehandler/o;",
        ">;"
    }
.end annotation


# static fields
.field public static final O:Lcom/swmansion/gesturehandler/o$b;

.field private static final P:Lcom/swmansion/gesturehandler/o$a;


# instance fields
.field private L:Z

.field private M:Z

.field private N:Lcom/swmansion/gesturehandler/o$d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/swmansion/gesturehandler/o$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/swmansion/gesturehandler/o$b;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/swmansion/gesturehandler/o;->O:Lcom/swmansion/gesturehandler/o$b;

    .line 1
    new-instance v0, Lcom/swmansion/gesturehandler/o$a;

    invoke-direct {v0}, Lcom/swmansion/gesturehandler/o$a;-><init>()V

    sput-object v0, Lcom/swmansion/gesturehandler/o;->P:Lcom/swmansion/gesturehandler/o$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;-><init>()V

    .line 2
    sget-object v0, Lcom/swmansion/gesturehandler/o;->P:Lcom/swmansion/gesturehandler/o$a;

    iput-object v0, p0, Lcom/swmansion/gesturehandler/o;->N:Lcom/swmansion/gesturehandler/o$d;

    const/4 v0, 0x1

    .line 3
    invoke-virtual {p0, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->y0(Z)Lcom/swmansion/gesturehandler/GestureHandler;

    return-void
.end method


# virtual methods
.method public B0(Lcom/swmansion/gesturehandler/GestureHandler;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)Z"
        }
    .end annotation

    const-string v0, "handler"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean p1, p0, Lcom/swmansion/gesturehandler/o;->M:Z

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public C0(Lcom/swmansion/gesturehandler/GestureHandler;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)Z"
        }
    .end annotation

    const-string v0, "handler"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-super {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->C0(Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_4

    iget-object v0, p0, Lcom/swmansion/gesturehandler/o;->N:Lcom/swmansion/gesturehandler/o$d;

    invoke-interface {v0, p1}, Lcom/swmansion/gesturehandler/o$d;->b(Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    .line 2
    :cond_0
    instance-of v0, p1, Lcom/swmansion/gesturehandler/o;

    const/4 v2, 0x0

    const/4 v3, 0x4

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v0

    if-ne v0, v3, :cond_1

    move-object v0, p1

    check-cast v0, Lcom/swmansion/gesturehandler/o;

    iget-boolean v0, v0, Lcom/swmansion/gesturehandler/o;->M:Z

    if-eqz v0, :cond_1

    return v2

    .line 4
    :cond_1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/o;->M:Z

    xor-int/2addr v0, v1

    .line 5
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v4

    .line 6
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v5

    if-ne v5, v3, :cond_2

    if-ne v4, v3, :cond_2

    if-eqz v0, :cond_2

    goto :goto_0

    .line 7
    :cond_2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v4

    if-ne v4, v3, :cond_3

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/swmansion/gesturehandler/o;->N:Lcom/swmansion/gesturehandler/o$d;

    invoke-interface {v0}, Lcom/swmansion/gesturehandler/o$d;->a()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->O()I

    move-result p1

    if-lez p1, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    const/4 v1, 0x0

    :cond_4
    :goto_1
    return v1
.end method

.method public final J0(Z)Lcom/swmansion/gesturehandler/o;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/o;->M:Z

    return-object p0
.end method

.method public final K0(Z)Lcom/swmansion/gesturehandler/o;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/o;->L:Z

    return-object p0
.end method

.method protected d0()V
    .locals 8

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x3

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-wide v0, v2

    .line 2
    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    const/4 v1, 0x3

    .line 3
    invoke-virtual {v0, v1}, Landroid/view/MotionEvent;->setAction(I)V

    .line 4
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->R()Landroid/view/View;

    move-result-object v1

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    return-void
.end method

.method protected e0(Landroid/view/MotionEvent;)V
    .locals 4

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->R()Landroid/view/View;

    move-result-object v0

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-ne v1, v3, :cond_2

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 4
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v1

    if-ne v1, v2, :cond_1

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->isPressed()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    .line 6
    :cond_1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->z()V

    .line 7
    iget-object v0, p0, Lcom/swmansion/gesturehandler/o;->N:Lcom/swmansion/gesturehandler/o$d;

    invoke-interface {v0, p1}, Lcom/swmansion/gesturehandler/o$d;->f(Landroid/view/MotionEvent;)V

    goto :goto_1

    .line 8
    :cond_2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v1

    if-eqz v1, :cond_4

    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v1

    if-ne v1, v2, :cond_3

    goto :goto_0

    .line 9
    :cond_3
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v1

    const/4 v2, 0x4

    if-ne v1, v2, :cond_9

    .line 10
    invoke-virtual {v0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    goto :goto_1

    .line 11
    :cond_4
    :goto_0
    iget-boolean v1, p0, Lcom/swmansion/gesturehandler/o;->L:Z

    if-eqz v1, :cond_5

    .line 12
    sget-object v1, Lcom/swmansion/gesturehandler/o;->O:Lcom/swmansion/gesturehandler/o$b;

    invoke-static {v1, v0, p1}, Lcom/swmansion/gesturehandler/o$b;->a(Lcom/swmansion/gesturehandler/o$b;Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 14
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    goto :goto_1

    .line 15
    :cond_5
    sget-object v1, Lcom/swmansion/gesturehandler/o;->O:Lcom/swmansion/gesturehandler/o$b;

    invoke-static {v1, v0, p1}, Lcom/swmansion/gesturehandler/o$b;->a(Lcom/swmansion/gesturehandler/o$b;Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result v1

    if-eqz v1, :cond_6

    .line 16
    invoke-virtual {v0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 17
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    goto :goto_1

    .line 18
    :cond_6
    iget-object v0, p0, Lcom/swmansion/gesturehandler/o;->N:Lcom/swmansion/gesturehandler/o$d;

    invoke-interface {v0}, Lcom/swmansion/gesturehandler/o$d;->d()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 19
    iget-object v0, p0, Lcom/swmansion/gesturehandler/o;->N:Lcom/swmansion/gesturehandler/o$d;

    invoke-interface {v0, p1}, Lcom/swmansion/gesturehandler/o$d;->e(Landroid/view/MotionEvent;)V

    goto :goto_1

    .line 20
    :cond_7
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result p1

    if-eq p1, v2, :cond_9

    .line 21
    iget-object p1, p0, Lcom/swmansion/gesturehandler/o;->N:Lcom/swmansion/gesturehandler/o$d;

    invoke-interface {p1}, Lcom/swmansion/gesturehandler/o$d;->c()Z

    move-result p1

    if-eqz p1, :cond_8

    .line 22
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->n()V

    goto :goto_1

    .line 23
    :cond_8
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->o()V

    :cond_9
    :goto_1
    return-void
.end method

.method protected f0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->R()Landroid/view/View;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lcom/swmansion/gesturehandler/o$d;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/swmansion/gesturehandler/o$d;

    iput-object v0, p0, Lcom/swmansion/gesturehandler/o;->N:Lcom/swmansion/gesturehandler/o$d;

    goto :goto_0

    .line 3
    :cond_0
    instance-of v1, v0, Lcom/facebook/react/views/textinput/ReactEditText;

    if-eqz v1, :cond_1

    new-instance v1, Lcom/swmansion/gesturehandler/o$c;

    check-cast v0, Lcom/facebook/react/views/textinput/ReactEditText;

    invoke-direct {v1, p0, v0}, Lcom/swmansion/gesturehandler/o$c;-><init>(Lcom/swmansion/gesturehandler/o;Lcom/facebook/react/views/textinput/ReactEditText;)V

    iput-object v1, p0, Lcom/swmansion/gesturehandler/o;->N:Lcom/swmansion/gesturehandler/o$d;

    :cond_1
    :goto_0
    return-void
.end method

.method protected g0()V
    .locals 1

    .line 1
    sget-object v0, Lcom/swmansion/gesturehandler/o;->P:Lcom/swmansion/gesturehandler/o$a;

    iput-object v0, p0, Lcom/swmansion/gesturehandler/o;->N:Lcom/swmansion/gesturehandler/o$d;

    return-void
.end method

.method public k0()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->k0()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/swmansion/gesturehandler/o;->L:Z

    .line 3
    iput-boolean v0, p0, Lcom/swmansion/gesturehandler/o;->M:Z

    return-void
.end method
