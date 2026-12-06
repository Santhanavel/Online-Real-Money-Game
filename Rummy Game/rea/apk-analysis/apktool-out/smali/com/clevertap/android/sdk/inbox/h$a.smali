.class Lcom/clevertap/android/sdk/inbox/h$a;
.super Ljava/lang/Object;
.source "CTInboxListViewFragment.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inbox/h;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/inbox/h;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inbox/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/h$a;->a:Lcom/clevertap/android/sdk/inbox/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/h$a;->a:Lcom/clevertap/android/sdk/inbox/h;

    iget-object v0, v0, Lcom/clevertap/android/sdk/inbox/h;->e:Lcom/clevertap/android/sdk/customviews/a;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/customviews/a;->g()V

    return-void
.end method
