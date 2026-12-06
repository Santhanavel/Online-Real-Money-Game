.class final Lcom/facebook/react/uimanager/r0$e;
.super Lcom/facebook/react/uimanager/r0$y;
.source "UIViewOperationQueue.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/uimanager/r0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "e"
.end annotation


# instance fields
.field private final b:Lcom/facebook/react/uimanager/g0;

.field private final c:Ljava/lang/String;

.field private final d:Lcom/facebook/react/uimanager/y;

.field final synthetic e:Lcom/facebook/react/uimanager/r0;


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/r0;Lcom/facebook/react/uimanager/g0;ILjava/lang/String;Lcom/facebook/react/uimanager/y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/uimanager/r0$e;->e:Lcom/facebook/react/uimanager/r0;

    .line 2
    invoke-direct {p0, p1, p3}, Lcom/facebook/react/uimanager/r0$y;-><init>(Lcom/facebook/react/uimanager/r0;I)V

    .line 3
    iput-object p2, p0, Lcom/facebook/react/uimanager/r0$e;->b:Lcom/facebook/react/uimanager/g0;

    .line 4
    iput-object p4, p0, Lcom/facebook/react/uimanager/r0$e;->c:Ljava/lang/String;

    .line 5
    iput-object p5, p0, Lcom/facebook/react/uimanager/r0$e;->d:Lcom/facebook/react/uimanager/y;

    .line 6
    iget p1, p0, Lcom/facebook/react/uimanager/r0$y;->a:I

    const-wide/16 p2, 0x0

    const-string p4, "createView"

    invoke-static {p2, p3, p4, p1}, Lcom/facebook/systrace/Systrace;->j(JLjava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public G()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/facebook/react/uimanager/r0$y;->a:I

    const-wide/16 v1, 0x0

    const-string v3, "createView"

    invoke-static {v1, v2, v3, v0}, Lcom/facebook/systrace/Systrace;->d(JLjava/lang/String;I)V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/r0$e;->e:Lcom/facebook/react/uimanager/r0;

    invoke-static {v0}, Lcom/facebook/react/uimanager/r0;->a(Lcom/facebook/react/uimanager/r0;)Lcom/facebook/react/uimanager/l;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/react/uimanager/r0$e;->b:Lcom/facebook/react/uimanager/g0;

    iget v2, p0, Lcom/facebook/react/uimanager/r0$y;->a:I

    iget-object v3, p0, Lcom/facebook/react/uimanager/r0$e;->c:Ljava/lang/String;

    iget-object v4, p0, Lcom/facebook/react/uimanager/r0$e;->d:Lcom/facebook/react/uimanager/y;

    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/facebook/react/uimanager/l;->j(Lcom/facebook/react/uimanager/g0;ILjava/lang/String;Lcom/facebook/react/uimanager/y;)V

    return-void
.end method
