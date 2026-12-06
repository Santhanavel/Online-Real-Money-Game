.class Lcom/facebook/react/uimanager/k0$a;
.super Ljava/lang/Object;
.source "UIImplementation.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/uimanager/k0;->J(Landroid/view/View;ILcom/facebook/react/uimanager/g0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/uimanager/w;

.field final synthetic b:Lcom/facebook/react/uimanager/k0;


# direct methods
.method constructor <init>(Lcom/facebook/react/uimanager/k0;Lcom/facebook/react/uimanager/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/uimanager/k0$a;->b:Lcom/facebook/react/uimanager/k0;

    iput-object p2, p0, Lcom/facebook/react/uimanager/k0$a;->a:Lcom/facebook/react/uimanager/w;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/k0$a;->b:Lcom/facebook/react/uimanager/k0;

    iget-object v0, v0, Lcom/facebook/react/uimanager/k0;->d:Lcom/facebook/react/uimanager/d0;

    iget-object v1, p0, Lcom/facebook/react/uimanager/k0$a;->a:Lcom/facebook/react/uimanager/w;

    invoke-virtual {v0, v1}, Lcom/facebook/react/uimanager/d0;->b(Lcom/facebook/react/uimanager/w;)V

    return-void
.end method
