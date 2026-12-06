.class public Lp1/b/d/b/f;
.super Lp1/b/d/b/b;
.source "UiThreadImmediateExecutorService.java"


# static fields
.field private static b:Lp1/b/d/b/f;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-direct {p0, v0}, Lp1/b/d/b/b;-><init>(Landroid/os/Handler;)V

    return-void
.end method

.method public static g()Lp1/b/d/b/f;
    .locals 1

    .line 1
    sget-object v0, Lp1/b/d/b/f;->b:Lp1/b/d/b/f;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lp1/b/d/b/f;

    invoke-direct {v0}, Lp1/b/d/b/f;-><init>()V

    sput-object v0, Lp1/b/d/b/f;->b:Lp1/b/d/b/f;

    .line 3
    :cond_0
    sget-object v0, Lp1/b/d/b/f;->b:Lp1/b/d/b/f;

    return-object v0
.end method


# virtual methods
.method public execute(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lp1/b/d/b/b;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    goto :goto_0

    .line 3
    :cond_0
    invoke-super {p0, p1}, Lp1/b/d/b/b;->execute(Ljava/lang/Runnable;)V

    :goto_0
    return-void
.end method
