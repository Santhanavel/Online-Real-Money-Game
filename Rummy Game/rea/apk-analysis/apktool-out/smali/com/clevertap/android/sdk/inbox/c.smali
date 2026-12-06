.class public Lcom/clevertap/android/sdk/inbox/c;
.super Landroidx/viewpager/widget/a;
.source "CTCarouselViewPagerAdapter.java"


# instance fields
.field private final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Landroid/content/Context;

.field private final e:Lcom/clevertap/android/sdk/inbox/i;

.field private f:Landroid/view/LayoutInflater;

.field private final g:Landroid/widget/LinearLayout$LayoutParams;

.field private final h:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/clevertap/android/sdk/inbox/h;",
            ">;"
        }
    .end annotation
.end field

.field private final i:I

.field private j:Landroid/view/View;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/inbox/h;Lcom/clevertap/android/sdk/inbox/i;Landroid/widget/LinearLayout$LayoutParams;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/viewpager/widget/a;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/c;->d:Landroid/content/Context;

    .line 3
    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/c;->h:Ljava/lang/ref/WeakReference;

    .line 4
    invoke-virtual {p3}, Lcom/clevertap/android/sdk/inbox/i;->b()Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/c;->c:Ljava/util/ArrayList;

    .line 5
    iput-object p4, p0, Lcom/clevertap/android/sdk/inbox/c;->g:Landroid/widget/LinearLayout$LayoutParams;

    .line 6
    iput-object p3, p0, Lcom/clevertap/android/sdk/inbox/c;->e:Lcom/clevertap/android/sdk/inbox/i;

    .line 7
    iput p5, p0, Lcom/clevertap/android/sdk/inbox/c;->i:I

    return-void
.end method

.method static synthetic t(Lcom/clevertap/android/sdk/inbox/c;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/clevertap/android/sdk/inbox/c;->i:I

    return p0
.end method


# virtual methods
.method public a(Landroid/view/ViewGroup;ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p3, Landroid/view/View;

    .line 2
    invoke-virtual {p1, p3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    return-void
.end method

.method public d()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/c;->c:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public h(Landroid/view/ViewGroup;I)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/c;->d:Landroid/content/Context;

    const-string v1, "layout_inflater"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/LayoutInflater;

    iput-object v0, p0, Lcom/clevertap/android/sdk/inbox/c;->f:Landroid/view/LayoutInflater;

    .line 2
    sget v1, Lcom/clevertap/android/sdk/R$layout;->inbox_carousel_image_layout:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/clevertap/android/sdk/inbox/c;->j:Landroid/view/View;

    .line 3
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/c;->e:Lcom/clevertap/android/sdk/inbox/i;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/inbox/i;->g()Ljava/lang/String;

    move-result-object v0

    const-string v1, "l"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/c;->j:Landroid/view/View;

    sget v1, Lcom/clevertap/android/sdk/R$id;->imageView:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    .line 5
    iget-object v1, p0, Lcom/clevertap/android/sdk/inbox/c;->j:Landroid/view/View;

    invoke-virtual {p0, v0, v1, p2, p1}, Lcom/clevertap/android/sdk/inbox/c;->u(Landroid/widget/ImageView;Landroid/view/View;ILandroid/view/ViewGroup;)V

    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/c;->e:Lcom/clevertap/android/sdk/inbox/i;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/inbox/i;->g()Ljava/lang/String;

    move-result-object v0

    const-string v1, "p"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 7
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/c;->j:Landroid/view/View;

    sget v1, Lcom/clevertap/android/sdk/R$id;->squareImageView:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    .line 8
    iget-object v1, p0, Lcom/clevertap/android/sdk/inbox/c;->j:Landroid/view/View;

    invoke-virtual {p0, v0, v1, p2, p1}, Lcom/clevertap/android/sdk/inbox/c;->u(Landroid/widget/ImageView;Landroid/view/View;ILandroid/view/ViewGroup;)V
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "CleverTap SDK requires Glide dependency. Please refer CleverTap Documentation for more info"

    .line 9
    invoke-static {p1}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    .line 10
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/inbox/c;->j:Landroid/view/View;

    return-object p1
.end method

.method public i(Landroid/view/View;Ljava/lang/Object;)Z
    .locals 0

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method u(Landroid/widget/ImageView;Landroid/view/View;ILandroid/view/ViewGroup;)V
    .locals 4

    const-string v0, "ct_image"

    const/4 v1, 0x0

    .line 1
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/widget/ImageView;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lcom/bumptech/glide/c;->C(Landroid/content/Context;)Lcom/bumptech/glide/h;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/inbox/c;->c:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/bumptech/glide/h;->load(Ljava/lang/String;)Lcom/bumptech/glide/g;

    move-result-object v1

    new-instance v2, Lcom/bumptech/glide/request/g;

    invoke-direct {v2}, Lcom/bumptech/glide/request/g;-><init>()V

    iget-object v3, p0, Lcom/clevertap/android/sdk/inbox/c;->d:Landroid/content/Context;

    .line 4
    invoke-static {v3, v0}, Lcom/clevertap/android/sdk/j0;->q(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    invoke-virtual {v2, v3}, Lcom/bumptech/glide/request/a;->placeholder(I)Lcom/bumptech/glide/request/a;

    move-result-object v2

    check-cast v2, Lcom/bumptech/glide/request/g;

    iget-object v3, p0, Lcom/clevertap/android/sdk/inbox/c;->d:Landroid/content/Context;

    .line 5
    invoke-static {v3, v0}, Lcom/clevertap/android/sdk/j0;->q(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    invoke-virtual {v2, v0}, Lcom/bumptech/glide/request/a;->error(I)Lcom/bumptech/glide/request/a;

    move-result-object v0

    .line 6
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/g;->apply(Lcom/bumptech/glide/request/a;)Lcom/bumptech/glide/g;

    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/g;->into(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/j/k;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string v0, "CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info"

    .line 8
    invoke-static {v0}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    .line 9
    invoke-virtual {p1}, Landroid/widget/ImageView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/bumptech/glide/c;->C(Landroid/content/Context;)Lcom/bumptech/glide/h;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/inbox/c;->c:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/bumptech/glide/h;->load(Ljava/lang/String;)Lcom/bumptech/glide/g;

    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/g;->into(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/j/k;

    .line 12
    :goto_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/inbox/c;->g:Landroid/widget/LinearLayout$LayoutParams;

    invoke-virtual {p4, p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 13
    new-instance p1, Lcom/clevertap/android/sdk/inbox/c$a;

    invoke-direct {p1, p0, p3}, Lcom/clevertap/android/sdk/inbox/c$a;-><init>(Lcom/clevertap/android/sdk/inbox/c;I)V

    invoke-virtual {p2, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method v()Lcom/clevertap/android/sdk/inbox/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/c;->h:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/inbox/h;

    return-object v0
.end method
