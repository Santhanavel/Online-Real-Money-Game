.class public final synthetic Lcom/swmansion/gesturehandler/f;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/swmansion/gesturehandler/x;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/gesturehandler/x;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/gesturehandler/f;->a:Lcom/swmansion/gesturehandler/x;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lcom/swmansion/gesturehandler/f;->a:Lcom/swmansion/gesturehandler/x;

    invoke-static {v0}, Lcom/swmansion/gesturehandler/x;->L0(Lcom/swmansion/gesturehandler/x;)V

    return-void
.end method
