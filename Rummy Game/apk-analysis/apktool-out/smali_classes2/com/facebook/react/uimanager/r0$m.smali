.class final Lcom/facebook/react/uimanager/r0$m;
.super Lcom/facebook/react/uimanager/r0$y;
.source "UIViewOperationQueue.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/uimanager/r0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "m"
.end annotation


# instance fields
.field private final b:[I

.field private final c:[Lcom/facebook/react/uimanager/s0;

.field private final d:[I

.field final synthetic e:Lcom/facebook/react/uimanager/r0;


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/r0;I[I[Lcom/facebook/react/uimanager/s0;[I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/uimanager/r0$m;->e:Lcom/facebook/react/uimanager/r0;

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/uimanager/r0$y;-><init>(Lcom/facebook/react/uimanager/r0;I)V

    .line 3
    iput-object p3, p0, Lcom/facebook/react/uimanager/r0$m;->b:[I

    .line 4
    iput-object p4, p0, Lcom/facebook/react/uimanager/r0$m;->c:[Lcom/facebook/react/uimanager/s0;

    .line 5
    iput-object p5, p0, Lcom/facebook/react/uimanager/r0$m;->d:[I

    return-void
.end method


# virtual methods
.method public G()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/r0$m;->e:Lcom/facebook/react/uimanager/r0;

    invoke-static {v0}, Lcom/facebook/react/uimanager/r0;->a(Lcom/facebook/react/uimanager/r0;)Lcom/facebook/react/uimanager/l;

    move-result-object v0

    iget v1, p0, Lcom/facebook/react/uimanager/r0$y;->a:I

    iget-object v2, p0, Lcom/facebook/react/uimanager/r0$m;->b:[I

    iget-object v3, p0, Lcom/facebook/react/uimanager/r0$m;->c:[Lcom/facebook/react/uimanager/s0;

    iget-object v4, p0, Lcom/facebook/react/uimanager/r0$m;->d:[I

    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/facebook/react/uimanager/l;->r(I[I[Lcom/facebook/react/uimanager/s0;[I)V

    return-void
.end method
