.class Lcom/facebook/react/k$f$a;
.super Ljava/lang/Object;
.source "ReactInstanceManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/k$f;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/k$f;


# direct methods
.method constructor <init>(Lcom/facebook/react/k$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/k$f$a;->a:Lcom/facebook/react/k$f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/k$f$a;->a:Lcom/facebook/react/k$f;

    iget-object v0, v0, Lcom/facebook/react/k$f;->b:Lcom/facebook/react/k;

    invoke-static {v0}, Lcom/facebook/react/k;->e(Lcom/facebook/react/k;)Lcom/facebook/react/k$k;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/react/k$f$a;->a:Lcom/facebook/react/k$f;

    iget-object v0, v0, Lcom/facebook/react/k$f;->b:Lcom/facebook/react/k;

    invoke-static {v0}, Lcom/facebook/react/k;->e(Lcom/facebook/react/k;)Lcom/facebook/react/k$k;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/facebook/react/k;->g(Lcom/facebook/react/k;Lcom/facebook/react/k$k;)V

    .line 3
    iget-object v0, p0, Lcom/facebook/react/k$f$a;->a:Lcom/facebook/react/k$f;

    iget-object v0, v0, Lcom/facebook/react/k$f;->b:Lcom/facebook/react/k;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/facebook/react/k;->f(Lcom/facebook/react/k;Lcom/facebook/react/k$k;)Lcom/facebook/react/k$k;

    :cond_0
    return-void
.end method
