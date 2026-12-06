.class Lcom/clevertap/android/sdk/inbox/b;
.super Lcom/clevertap/android/sdk/inbox/e;
.source "CTCarouselMessageViewHolder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/clevertap/android/sdk/inbox/b$b;
    }
.end annotation


# instance fields
.field private final J:Landroid/widget/RelativeLayout;

.field private final K:Lcom/clevertap/android/sdk/inbox/CTCarouselViewPager;

.field private final L:Landroid/widget/ImageView;

.field private M:Landroid/widget/ImageView;

.field private final N:Landroid/widget/LinearLayout;

.field private final O:Landroid/widget/TextView;

.field private final P:Landroid/widget/TextView;

.field private final Q:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/inbox/e;-><init>(Landroid/view/View;)V

    .line 2
    sget v0, Lcom/clevertap/android/sdk/R$id;->image_carousel_viewpager:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/inbox/CTCarouselViewPager;

    iput-object v0, p0, Lcom/clevertap/android/sdk/inbox/b;->K:Lcom/clevertap/android/sdk/inbox/CTCarouselViewPager;

    .line 3
    sget v0, Lcom/clevertap/android/sdk/R$id;->sliderDots:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, Lcom/clevertap/android/sdk/inbox/b;->N:Landroid/widget/LinearLayout;

    .line 4
    sget v0, Lcom/clevertap/android/sdk/R$id;->messageTitle:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lcom/clevertap/android/sdk/inbox/b;->O:Landroid/widget/TextView;

    .line 5
    sget v0, Lcom/clevertap/android/sdk/R$id;->messageText:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lcom/clevertap/android/sdk/inbox/b;->P:Landroid/widget/TextView;

    .line 6
    sget v0, Lcom/clevertap/android/sdk/R$id;->timestamp:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lcom/clevertap/android/sdk/inbox/b;->Q:Landroid/widget/TextView;

    .line 7
    sget v0, Lcom/clevertap/android/sdk/R$id;->read_circle:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/clevertap/android/sdk/inbox/b;->L:Landroid/widget/ImageView;

    .line 8
    sget v0, Lcom/clevertap/android/sdk/R$id;->body_linear_layout:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/RelativeLayout;

    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/b;->J:Landroid/widget/RelativeLayout;

    return-void
.end method

.method static synthetic Z(Lcom/clevertap/android/sdk/inbox/b;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/inbox/b;->O:Landroid/widget/TextView;

    return-object p0
.end method

.method static synthetic a0(Lcom/clevertap/android/sdk/inbox/b;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/inbox/b;->P:Landroid/widget/TextView;

    return-object p0
.end method

.method static synthetic b0(Lcom/clevertap/android/sdk/inbox/b;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/inbox/b;->M:Landroid/widget/ImageView;

    return-object p0
.end method

.method static synthetic c0(Lcom/clevertap/android/sdk/inbox/b;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/inbox/b;->L:Landroid/widget/ImageView;

    return-object p0
.end method


# virtual methods
.method P(Lcom/clevertap/android/sdk/inbox/i;Lcom/clevertap/android/sdk/inbox/h;I)V
    .locals 14

    move-object v6, p0

    .line 1
    invoke-super/range {p0 .. p3}, Lcom/clevertap/android/sdk/inbox/e;->P(Lcom/clevertap/android/sdk/inbox/i;Lcom/clevertap/android/sdk/inbox/h;I)V

    .line 2
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/inbox/e;->S()Lcom/clevertap/android/sdk/inbox/h;

    move-result-object v7

    .line 3
    invoke-virtual/range {p2 .. p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 4
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/i;->e()Ljava/util/ArrayList;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/clevertap/android/sdk/inbox/k;

    .line 5
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->O:Landroid/widget/TextView;

    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 6
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->P:Landroid/widget/TextView;

    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 7
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->O:Landroid/widget/TextView;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inbox/k;->p()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->O:Landroid/widget/TextView;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inbox/k;->q()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 9
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->P:Landroid/widget/TextView;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inbox/k;->m()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->P:Landroid/widget/TextView;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inbox/k;->n()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 11
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/i;->k()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 12
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->L:Landroid/widget/ImageView;

    const/16 v4, 0x8

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_0

    .line 13
    :cond_0
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->L:Landroid/widget/ImageView;

    invoke-virtual {v3, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 14
    :goto_0
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->Q:Landroid/widget/TextView;

    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 15
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/i;->d()J

    move-result-wide v3

    invoke-virtual {p0, v3, v4}, Lcom/clevertap/android/sdk/inbox/e;->O(J)Ljava/lang/String;

    move-result-object v3

    .line 16
    iget-object v4, v6, Lcom/clevertap/android/sdk/inbox/b;->Q:Landroid/widget/TextView;

    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->Q:Landroid/widget/TextView;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inbox/k;->q()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 18
    iget-object v1, v6, Lcom/clevertap/android/sdk/inbox/b;->J:Landroid/widget/RelativeLayout;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/i;->a()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/widget/RelativeLayout;->setBackgroundColor(I)V

    .line 19
    iget-object v1, v6, Lcom/clevertap/android/sdk/inbox/b;->K:Lcom/clevertap/android/sdk/inbox/CTCarouselViewPager;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    move-object v12, v1

    check-cast v12, Landroid/widget/LinearLayout$LayoutParams;

    .line 20
    new-instance v1, Lcom/clevertap/android/sdk/inbox/c;

    move-object v8, v1

    move-object v9, v0

    move-object/from16 v10, p2

    move-object v11, p1

    move/from16 v13, p3

    invoke-direct/range {v8 .. v13}, Lcom/clevertap/android/sdk/inbox/c;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/inbox/h;Lcom/clevertap/android/sdk/inbox/i;Landroid/widget/LinearLayout$LayoutParams;I)V

    .line 21
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->K:Lcom/clevertap/android/sdk/inbox/CTCarouselViewPager;

    invoke-virtual {v3, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Landroidx/viewpager/widget/a;)V

    .line 22
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/i;->e()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    .line 23
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->N:Landroid/widget/LinearLayout;

    invoke-virtual {v3}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v3

    if-lez v3, :cond_1

    .line 24
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->N:Landroid/widget/LinearLayout;

    invoke-virtual {v3}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 25
    :cond_1
    new-array v4, v1, [Landroid/widget/ImageView;

    .line 26
    iget-object v3, v6, Lcom/clevertap/android/sdk/inbox/b;->N:Landroid/widget/LinearLayout;

    invoke-virtual {p0, v4, v1, v0, v3}, Lcom/clevertap/android/sdk/inbox/e;->X([Landroid/widget/ImageView;ILandroid/content/Context;Landroid/widget/LinearLayout;)V

    .line 27
    aget-object v1, v4, v2

    .line 28
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v2, Lcom/clevertap/android/sdk/R$drawable;->ct_selected_dot:I

    const/4 v3, 0x0

    invoke-static {v0, v2, v3}, Landroidx/core/content/f/f;->e(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 29
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 30
    new-instance v8, Lcom/clevertap/android/sdk/inbox/b$b;

    .line 31
    invoke-virtual/range {p2 .. p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    move-object v0, v8

    move-object v1, p0

    move-object v3, p0

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Lcom/clevertap/android/sdk/inbox/b$b;-><init>(Lcom/clevertap/android/sdk/inbox/b;Landroid/content/Context;Lcom/clevertap/android/sdk/inbox/b;[Landroid/widget/ImageView;Lcom/clevertap/android/sdk/inbox/i;)V

    .line 32
    iget-object v0, v6, Lcom/clevertap/android/sdk/inbox/b;->K:Lcom/clevertap/android/sdk/inbox/CTCarouselViewPager;

    invoke-virtual {v0, v8}, Landroidx/viewpager/widget/ViewPager;->c(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 33
    iget-object v8, v6, Lcom/clevertap/android/sdk/inbox/b;->J:Landroid/widget/RelativeLayout;

    new-instance v9, Lcom/clevertap/android/sdk/inbox/f;

    const/4 v3, 0x0

    iget-object v5, v6, Lcom/clevertap/android/sdk/inbox/b;->K:Lcom/clevertap/android/sdk/inbox/CTCarouselViewPager;

    move-object v0, v9

    move/from16 v1, p3

    move-object v2, p1

    move-object v4, v7

    invoke-direct/range {v0 .. v5}, Lcom/clevertap/android/sdk/inbox/f;-><init>(ILcom/clevertap/android/sdk/inbox/i;Ljava/lang/String;Lcom/clevertap/android/sdk/inbox/h;Landroidx/viewpager/widget/ViewPager;)V

    invoke-virtual {v8, v9}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    new-instance v8, Lcom/clevertap/android/sdk/inbox/b$a;

    move-object v0, v8

    move-object v1, p0

    move-object/from16 v2, p2

    move-object v3, p1

    move/from16 v5, p3

    invoke-direct/range {v0 .. v5}, Lcom/clevertap/android/sdk/inbox/b$a;-><init>(Lcom/clevertap/android/sdk/inbox/b;Lcom/clevertap/android/sdk/inbox/h;Lcom/clevertap/android/sdk/inbox/i;Lcom/clevertap/android/sdk/inbox/h;I)V

    .line 35
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    const-wide/16 v1, 0x7d0

    .line 36
    invoke-virtual {v0, v8, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
