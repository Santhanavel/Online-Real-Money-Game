.class Lcom/clevertap/android/sdk/inbox/c$a;
.super Ljava/lang/Object;
.source "CTCarouselViewPagerAdapter.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inbox/c;->u(Landroid/widget/ImageView;Landroid/view/View;ILandroid/view/ViewGroup;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:Lcom/clevertap/android/sdk/inbox/c;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inbox/c;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/c$a;->b:Lcom/clevertap/android/sdk/inbox/c;

    iput p2, p0, Lcom/clevertap/android/sdk/inbox/c$a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/clevertap/android/sdk/inbox/c$a;->b:Lcom/clevertap/android/sdk/inbox/c;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/c;->v()Lcom/clevertap/android/sdk/inbox/h;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/c$a;->b:Lcom/clevertap/android/sdk/inbox/c;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inbox/c;->t(Lcom/clevertap/android/sdk/inbox/c;)I

    move-result v0

    iget v1, p0, Lcom/clevertap/android/sdk/inbox/c$a;->a:I

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/inbox/h;->l(II)V

    :cond_0
    return-void
.end method
