.class public final synthetic Lcom/swmansion/gesturehandler/e;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/swmansion/gesturehandler/q;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/gesturehandler/q;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/gesturehandler/e;->a:Lcom/swmansion/gesturehandler/q;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lcom/swmansion/gesturehandler/e;->a:Lcom/swmansion/gesturehandler/q;

    invoke-static {v0}, Lcom/swmansion/gesturehandler/q;->O0(Lcom/swmansion/gesturehandler/q;)V

    return-void
.end method
