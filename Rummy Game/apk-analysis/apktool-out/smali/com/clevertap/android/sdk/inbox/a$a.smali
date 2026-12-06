.class Lcom/clevertap/android/sdk/inbox/a$a;
.super Ljava/lang/Object;
.source "CTCarouselImageViewHolder.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inbox/a;->P(Lcom/clevertap/android/sdk/inbox/i;Lcom/clevertap/android/sdk/inbox/h;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/inbox/h;

.field final synthetic b:Lcom/clevertap/android/sdk/inbox/h;

.field final synthetic c:I

.field final synthetic d:Lcom/clevertap/android/sdk/inbox/a;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inbox/a;Lcom/clevertap/android/sdk/inbox/h;Lcom/clevertap/android/sdk/inbox/h;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/a$a;->d:Lcom/clevertap/android/sdk/inbox/a;

    iput-object p2, p0, Lcom/clevertap/android/sdk/inbox/a$a;->a:Lcom/clevertap/android/sdk/inbox/h;

    iput-object p3, p0, Lcom/clevertap/android/sdk/inbox/a$a;->b:Lcom/clevertap/android/sdk/inbox/h;

    iput p4, p0, Lcom/clevertap/android/sdk/inbox/a$a;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/a$a;->a:Lcom/clevertap/android/sdk/inbox/h;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v1, Lcom/clevertap/android/sdk/inbox/a$a$a;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/inbox/a$a$a;-><init>(Lcom/clevertap/android/sdk/inbox/a$a;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
