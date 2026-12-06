.class Lcom/facebook/react/k$j;
.super Ljava/lang/Object;
.source "ReactInstanceManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/k;->o(Lcom/facebook/react/uimanager/u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:Lcom/facebook/react/uimanager/u;


# direct methods
.method constructor <init>(Lcom/facebook/react/k;ILcom/facebook/react/uimanager/u;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/facebook/react/k$j;->a:I

    iput-object p3, p0, Lcom/facebook/react/k$j;->b:Lcom/facebook/react/uimanager/u;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/facebook/react/k$j;->a:I

    const-wide/16 v1, 0x0

    const-string v3, "pre_rootView.onAttachedToReactInstance"

    invoke-static {v1, v2, v3, v0}, Lcom/facebook/systrace/Systrace;->e(JLjava/lang/String;I)V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/k$j;->b:Lcom/facebook/react/uimanager/u;

    const/16 v1, 0x65

    invoke-interface {v0, v1}, Lcom/facebook/react/uimanager/u;->a(I)V

    return-void
.end method
