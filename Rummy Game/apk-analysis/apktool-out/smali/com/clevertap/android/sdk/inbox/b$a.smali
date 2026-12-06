.class Lcom/clevertap/android/sdk/inbox/b$a;
.super Ljava/lang/Object;
.source "CTCarouselMessageViewHolder.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inbox/b;->P(Lcom/clevertap/android/sdk/inbox/i;Lcom/clevertap/android/sdk/inbox/h;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/inbox/h;

.field final synthetic b:Lcom/clevertap/android/sdk/inbox/i;

.field final synthetic c:Lcom/clevertap/android/sdk/inbox/h;

.field final synthetic d:I

.field final synthetic e:Lcom/clevertap/android/sdk/inbox/b;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inbox/b;Lcom/clevertap/android/sdk/inbox/h;Lcom/clevertap/android/sdk/inbox/i;Lcom/clevertap/android/sdk/inbox/h;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/b$a;->e:Lcom/clevertap/android/sdk/inbox/b;

    iput-object p2, p0, Lcom/clevertap/android/sdk/inbox/b$a;->a:Lcom/clevertap/android/sdk/inbox/h;

    iput-object p3, p0, Lcom/clevertap/android/sdk/inbox/b$a;->b:Lcom/clevertap/android/sdk/inbox/i;

    iput-object p4, p0, Lcom/clevertap/android/sdk/inbox/b$a;->c:Lcom/clevertap/android/sdk/inbox/h;

    iput p5, p0, Lcom/clevertap/android/sdk/inbox/b$a;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/b$a;->a:Lcom/clevertap/android/sdk/inbox/h;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v1, Lcom/clevertap/android/sdk/inbox/b$a$a;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/inbox/b$a$a;-><init>(Lcom/clevertap/android/sdk/inbox/b$a;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
