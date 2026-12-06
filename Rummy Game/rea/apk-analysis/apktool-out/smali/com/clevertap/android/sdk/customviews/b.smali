.class public Lcom/clevertap/android/sdk/customviews/b;
.super Landroidx/recyclerview/widget/RecyclerView$n;
.source "VerticalSpaceItemDecoration.java"


# instance fields
.field private final a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$n;-><init>()V

    .line 2
    iput p1, p0, Lcom/clevertap/android/sdk/customviews/b;->a:I

    return-void
.end method


# virtual methods
.method public e(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V
    .locals 0

    .line 1
    iget p2, p0, Lcom/clevertap/android/sdk/customviews/b;->a:I

    iput p2, p1, Landroid/graphics/Rect;->bottom:I

    return-void
.end method
