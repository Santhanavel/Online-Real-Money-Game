.class Lcom/reactnativecommunity/asyncstorage/f$a;
.super Ljava/lang/Object;
.source "SerialExecutor.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/reactnativecommunity/asyncstorage/f;->execute(Ljava/lang/Runnable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/Runnable;

.field final synthetic b:Lcom/reactnativecommunity/asyncstorage/f;


# direct methods
.method constructor <init>(Lcom/reactnativecommunity/asyncstorage/f;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/reactnativecommunity/asyncstorage/f$a;->b:Lcom/reactnativecommunity/asyncstorage/f;

    iput-object p2, p0, Lcom/reactnativecommunity/asyncstorage/f$a;->a:Ljava/lang/Runnable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/reactnativecommunity/asyncstorage/f$a;->a:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    iget-object v0, p0, Lcom/reactnativecommunity/asyncstorage/f$a;->b:Lcom/reactnativecommunity/asyncstorage/f;

    invoke-virtual {v0}, Lcom/reactnativecommunity/asyncstorage/f;->a()V

    return-void

    :catchall_0
    move-exception v0

    iget-object v1, p0, Lcom/reactnativecommunity/asyncstorage/f$a;->b:Lcom/reactnativecommunity/asyncstorage/f;

    invoke-virtual {v1}, Lcom/reactnativecommunity/asyncstorage/f;->a()V

    .line 3
    throw v0
.end method
