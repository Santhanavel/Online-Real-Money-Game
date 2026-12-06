.class Lcom/gameskraft/rummyculture/BackgroundTimerModule$2;
.super Ljava/lang/Object;
.source "BackgroundTimerModule.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/gameskraft/rummyculture/BackgroundTimerModule;->start(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/gameskraft/rummyculture/BackgroundTimerModule;


# direct methods
.method constructor <init>(Lcom/gameskraft/rummyculture/BackgroundTimerModule;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule$2;->this$0:Lcom/gameskraft/rummyculture/BackgroundTimerModule;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule$2;->this$0:Lcom/gameskraft/rummyculture/BackgroundTimerModule;

    invoke-static {v0}, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->access$100(Lcom/gameskraft/rummyculture/BackgroundTimerModule;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object v1

    const-string v2, "backgroundTimer"

    invoke-static {v0, v1, v2}, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->access$200(Lcom/gameskraft/rummyculture/BackgroundTimerModule;Lcom/facebook/react/bridge/ReactContext;Ljava/lang/String;)V

    return-void
.end method
