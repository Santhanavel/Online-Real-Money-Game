.class Lcom/clevertap/android/sdk/l$a;
.super Ljava/lang/Object;
.source "CallbackManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/l;->b()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/l;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/l$a;->a:Lcom/clevertap/android/sdk/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l$a;->a:Lcom/clevertap/android/sdk/l;

    invoke-static {v0}, Lcom/clevertap/android/sdk/l;->y(Lcom/clevertap/android/sdk/l;)Lcom/clevertap/android/sdk/h;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/l$a;->a:Lcom/clevertap/android/sdk/l;

    invoke-static {v0}, Lcom/clevertap/android/sdk/l;->y(Lcom/clevertap/android/sdk/l;)Lcom/clevertap/android/sdk/h;

    move-result-object v0

    invoke-interface {v0}, Lcom/clevertap/android/sdk/h;->inboxMessagesDidUpdate()V

    :cond_0
    return-void
.end method
