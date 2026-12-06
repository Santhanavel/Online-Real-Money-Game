.class Lcom/gameskraft/rummyculture/MainActivity$1;
.super Ljava/lang/Object;
.source "MainActivity.java"

# interfaces
.implements Lcom/facebook/react/k$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/gameskraft/rummyculture/MainActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/gameskraft/rummyculture/MainActivity;


# direct methods
.method constructor <init>(Lcom/gameskraft/rummyculture/MainActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/rummyculture/MainActivity$1;->this$0:Lcom/gameskraft/rummyculture/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onReactContextInitialized(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    .line 1
    sput-object p1, Lcom/gameskraft/rummyculture/MainActivity;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    .line 2
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "here-"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v0, Lcom/gameskraft/rummyculture/MainActivity;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "NOTCH => "

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method
