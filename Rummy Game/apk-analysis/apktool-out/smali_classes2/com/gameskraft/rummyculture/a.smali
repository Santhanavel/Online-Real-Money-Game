.class public final synthetic Lcom/gameskraft/rummyculture/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/gameskraft/rummyculture/RNSystemNavigation;

.field public final synthetic b:Lcom/facebook/react/bridge/Promise;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/gameskraft/rummyculture/RNSystemNavigation;Lcom/facebook/react/bridge/Promise;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/gameskraft/rummyculture/a;->a:Lcom/gameskraft/rummyculture/RNSystemNavigation;

    iput-object p2, p0, Lcom/gameskraft/rummyculture/a;->b:Lcom/facebook/react/bridge/Promise;

    iput p3, p0, Lcom/gameskraft/rummyculture/a;->c:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lcom/gameskraft/rummyculture/a;->a:Lcom/gameskraft/rummyculture/RNSystemNavigation;

    iget-object v1, p0, Lcom/gameskraft/rummyculture/a;->b:Lcom/facebook/react/bridge/Promise;

    iget v2, p0, Lcom/gameskraft/rummyculture/a;->c:I

    invoke-virtual {v0, v1, v2}, Lcom/gameskraft/rummyculture/RNSystemNavigation;->a(Lcom/facebook/react/bridge/Promise;I)V

    return-void
.end method
