.class Lcom/clevertap/android/sdk/task/i$a;
.super Ljava/lang/Object;
.source "SuccessExecutable.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/task/i;->a(Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Lcom/clevertap/android/sdk/task/i;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/task/i;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/task/i$a;->b:Lcom/clevertap/android/sdk/task/i;

    iput-object p2, p0, Lcom/clevertap/android/sdk/task/i$a;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/task/i$a;->b:Lcom/clevertap/android/sdk/task/i;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/i;->b(Lcom/clevertap/android/sdk/task/i;)Lcom/clevertap/android/sdk/task/g;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/task/i$a;->a:Ljava/lang/Object;

    invoke-interface {v0, v1}, Lcom/clevertap/android/sdk/task/g;->onSuccess(Ljava/lang/Object;)V

    return-void
.end method
