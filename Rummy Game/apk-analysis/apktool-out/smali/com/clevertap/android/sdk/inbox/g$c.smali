.class Lcom/clevertap/android/sdk/inbox/g$c;
.super Ljava/lang/Object;
.source "CTInboxController.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inbox/g;->a(Ljava/lang/String;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Lcom/clevertap/android/sdk/inbox/g;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inbox/g;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/g$c;->b:Lcom/clevertap/android/sdk/inbox/g;

    iput-object p2, p0, Lcom/clevertap/android/sdk/inbox/g$c;->a:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/g$c;->b:Lcom/clevertap/android/sdk/inbox/g;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inbox/g;->f(Lcom/clevertap/android/sdk/inbox/g;)Lcom/clevertap/android/sdk/db/DBAdapter;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/inbox/g$c;->a:Ljava/lang/String;

    iget-object v2, p0, Lcom/clevertap/android/sdk/inbox/g$c;->b:Lcom/clevertap/android/sdk/inbox/g;

    invoke-static {v2}, Lcom/clevertap/android/sdk/inbox/g;->e(Lcom/clevertap/android/sdk/inbox/g;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/db/DBAdapter;->w(Ljava/lang/String;Ljava/lang/String;)Z

    const/4 v0, 0x0

    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/inbox/g$c;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
