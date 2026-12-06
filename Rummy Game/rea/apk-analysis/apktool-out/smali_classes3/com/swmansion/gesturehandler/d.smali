.class public final synthetic Lcom/swmansion/gesturehandler/d;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/swmansion/gesturehandler/m;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/gesturehandler/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/gesturehandler/d;->a:Lcom/swmansion/gesturehandler/m;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lcom/swmansion/gesturehandler/d;->a:Lcom/swmansion/gesturehandler/m;

    invoke-static {v0}, Lcom/swmansion/gesturehandler/m;->K0(Lcom/swmansion/gesturehandler/m;)V

    return-void
.end method
