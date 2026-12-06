.class final Lcom/swmansion/rnscreens/f$b;
.super Ljava/lang/Object;
.source "ScreenContainer.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/f;->l()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/rnscreens/f;


# direct methods
.method constructor <init>(Lcom/swmansion/rnscreens/f;)V
    .locals 0

    iput-object p1, p0, Lcom/swmansion/rnscreens/f$b;->a:Lcom/swmansion/rnscreens/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/f$b;->a:Lcom/swmansion/rnscreens/f;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/f;->n()V

    return-void
.end method
