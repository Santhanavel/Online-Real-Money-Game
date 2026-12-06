.class final Lcom/swmansion/rnscreens/ScreenFragment$c;
.super Ljava/lang/Object;
.source "ScreenFragment.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/ScreenFragment;->p(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/rnscreens/ScreenFragment;

.field final synthetic b:Z


# direct methods
.method constructor <init>(Lcom/swmansion/rnscreens/ScreenFragment;Z)V
    .locals 0

    iput-object p1, p0, Lcom/swmansion/rnscreens/ScreenFragment$c;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    iput-boolean p2, p0, Lcom/swmansion/rnscreens/ScreenFragment$c;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment$c;->b:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment$c;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    invoke-static {v0}, Lcom/swmansion/rnscreens/ScreenFragment;->e(Lcom/swmansion/rnscreens/ScreenFragment;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment$c;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    invoke-static {v0}, Lcom/swmansion/rnscreens/ScreenFragment;->f(Lcom/swmansion/rnscreens/ScreenFragment;)V

    :goto_0
    return-void
.end method
