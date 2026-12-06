.class Lcom/facebook/drawee/backends/pipeline/i/j/a$a;
.super Landroid/os/Handler;
.source "ImagePerfControllerListener2.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/drawee/backends/pipeline/i/j/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field private final a:Lcom/facebook/drawee/backends/pipeline/i/h;


# direct methods
.method public constructor <init>(Landroid/os/Looper;Lcom/facebook/drawee/backends/pipeline/i/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    iput-object p2, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a$a;->a:Lcom/facebook/drawee/backends/pipeline/i/h;

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 3

    .line 1
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Lcom/facebook/drawee/backends/pipeline/i/i;

    .line 2
    iget v1, p1, Landroid/os/Message;->what:I

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a$a;->a:Lcom/facebook/drawee/backends/pipeline/i/h;

    iget p1, p1, Landroid/os/Message;->arg1:I

    invoke-interface {v1, v0, p1}, Lcom/facebook/drawee/backends/pipeline/i/h;->a(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    goto :goto_0

    .line 4
    :cond_1
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a$a;->a:Lcom/facebook/drawee/backends/pipeline/i/h;

    iget p1, p1, Landroid/os/Message;->arg1:I

    invoke-interface {v1, v0, p1}, Lcom/facebook/drawee/backends/pipeline/i/h;->b(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    :goto_0
    return-void
.end method
