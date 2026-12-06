.class public final synthetic Lcom/swmansion/gesturehandler/react/b;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/swmansion/gesturehandler/GestureHandler;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/gesturehandler/GestureHandler;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/gesturehandler/react/b;->a:Lcom/swmansion/gesturehandler/GestureHandler;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lcom/swmansion/gesturehandler/react/b;->a:Lcom/swmansion/gesturehandler/GestureHandler;

    invoke-static {v0}, Lcom/swmansion/gesturehandler/react/g;->i(Lcom/swmansion/gesturehandler/GestureHandler;)V

    return-void
.end method
