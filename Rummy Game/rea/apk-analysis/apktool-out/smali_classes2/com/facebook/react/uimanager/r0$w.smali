.class final Lcom/facebook/react/uimanager/r0$w;
.super Lcom/facebook/react/uimanager/r0$y;
.source "UIViewOperationQueue.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/uimanager/r0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "w"
.end annotation


# instance fields
.field private final b:Lcom/facebook/react/uimanager/y;

.field final synthetic c:Lcom/facebook/react/uimanager/r0;


# direct methods
.method private constructor <init>(Lcom/facebook/react/uimanager/r0;ILcom/facebook/react/uimanager/y;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/facebook/react/uimanager/r0$w;->c:Lcom/facebook/react/uimanager/r0;

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/uimanager/r0$y;-><init>(Lcom/facebook/react/uimanager/r0;I)V

    .line 4
    iput-object p3, p0, Lcom/facebook/react/uimanager/r0$w;->b:Lcom/facebook/react/uimanager/y;

    return-void
.end method

.method synthetic constructor <init>(Lcom/facebook/react/uimanager/r0;ILcom/facebook/react/uimanager/y;Lcom/facebook/react/uimanager/r0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/r0$w;-><init>(Lcom/facebook/react/uimanager/r0;ILcom/facebook/react/uimanager/y;)V

    return-void
.end method


# virtual methods
.method public G()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/r0$w;->c:Lcom/facebook/react/uimanager/r0;

    invoke-static {v0}, Lcom/facebook/react/uimanager/r0;->a(Lcom/facebook/react/uimanager/r0;)Lcom/facebook/react/uimanager/l;

    move-result-object v0

    iget v1, p0, Lcom/facebook/react/uimanager/r0$y;->a:I

    iget-object v2, p0, Lcom/facebook/react/uimanager/r0$w;->b:Lcom/facebook/react/uimanager/y;

    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/uimanager/l;->E(ILcom/facebook/react/uimanager/y;)V

    return-void
.end method
