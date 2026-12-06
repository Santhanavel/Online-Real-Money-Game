.class public final synthetic Lcom/swmansion/gesturehandler/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/swmansion/gesturehandler/h;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/gesturehandler/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/gesturehandler/a;->a:Lcom/swmansion/gesturehandler/h;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lcom/swmansion/gesturehandler/a;->a:Lcom/swmansion/gesturehandler/h;

    invoke-static {v0}, Lcom/swmansion/gesturehandler/h;->L0(Lcom/swmansion/gesturehandler/h;)V

    return-void
.end method
