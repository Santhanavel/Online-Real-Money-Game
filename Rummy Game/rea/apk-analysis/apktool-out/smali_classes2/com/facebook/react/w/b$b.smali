.class Lcom/facebook/react/w/b$b;
.super Ljava/lang/Object;
.source "HeadlessJsTaskContext.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/w/b;->j(IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:Lcom/facebook/react/w/b;


# direct methods
.method constructor <init>(Lcom/facebook/react/w/b;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/w/b$b;->b:Lcom/facebook/react/w/b;

    iput p2, p0, Lcom/facebook/react/w/b$b;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/w/b$b;->b:Lcom/facebook/react/w/b;

    iget v1, p0, Lcom/facebook/react/w/b$b;->a:I

    invoke-virtual {v0, v1}, Lcom/facebook/react/w/b;->c(I)V

    return-void
.end method
