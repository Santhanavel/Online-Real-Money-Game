.class Lcom/dropShadow/c/a$b;
.super Landroid/os/CountDownTimer;
.source "DropShadowListener.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/dropShadow/c/a;->d(Lcom/facebook/react/uimanager/events/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/dropShadow/c/a;


# direct methods
.method constructor <init>(Lcom/dropShadow/c/a;JJ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/dropShadow/c/a$b;->a:Lcom/dropShadow/c/a;

    invoke-direct {p0, p2, p3, p4, p5}, Landroid/os/CountDownTimer;-><init>(JJ)V

    return-void
.end method


# virtual methods
.method public onFinish()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/dropShadow/c/a$b;->a:Lcom/dropShadow/c/a;

    invoke-static {v0}, Lcom/dropShadow/c/a;->c(Lcom/dropShadow/c/a;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/dropShadow/b/a;

    invoke-virtual {v1}, Lcom/dropShadow/b/a;->invalidate()V

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/dropShadow/c/a$b;->a:Lcom/dropShadow/c/a;

    invoke-static {v0}, Lcom/dropShadow/c/a;->c(Lcom/dropShadow/c/a;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->clear()V

    return-void
.end method

.method public onTick(J)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/dropShadow/c/a$b;->a:Lcom/dropShadow/c/a;

    invoke-static {p1}, Lcom/dropShadow/c/a;->c(Lcom/dropShadow/c/a;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/dropShadow/b/a;

    invoke-virtual {p2}, Lcom/dropShadow/b/a;->invalidate()V

    goto :goto_0

    :cond_0
    return-void
.end method
