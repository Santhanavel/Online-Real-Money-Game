.class Lcom/clevertap/android/sdk/inbox/n$a;
.super Ljava/lang/Object;
.source "CTSimpleMessageViewHolder.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inbox/n;->P(Lcom/clevertap/android/sdk/inbox/i;Lcom/clevertap/android/sdk/inbox/h;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:Lcom/clevertap/android/sdk/inbox/n;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inbox/n;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/n$a;->b:Lcom/clevertap/android/sdk/inbox/n;

    iput p2, p0, Lcom/clevertap/android/sdk/inbox/n$a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/n$a;->b:Lcom/clevertap/android/sdk/inbox/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/inbox/e;->S()Lcom/clevertap/android/sdk/inbox/h;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    if-nez v1, :cond_0

    return-void

    .line 3
    :cond_0
    new-instance v2, Lcom/clevertap/android/sdk/inbox/n$a$a;

    invoke-direct {v2, p0, v0}, Lcom/clevertap/android/sdk/inbox/n$a$a;-><init>(Lcom/clevertap/android/sdk/inbox/n$a;Lcom/clevertap/android/sdk/inbox/h;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_1
    return-void
.end method
