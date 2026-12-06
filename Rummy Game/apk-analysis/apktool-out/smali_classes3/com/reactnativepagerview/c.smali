.class public final synthetic Lcom/reactnativepagerview/c;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Landroidx/viewpager2/a/f$k;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/viewpager2/a/f;


# direct methods
.method public synthetic constructor <init>(ILandroidx/viewpager2/a/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/reactnativepagerview/c;->a:I

    iput-object p2, p0, Lcom/reactnativepagerview/c;->b:Landroidx/viewpager2/a/f;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;F)V
    .locals 2

    iget v0, p0, Lcom/reactnativepagerview/c;->a:I

    iget-object v1, p0, Lcom/reactnativepagerview/c;->b:Landroidx/viewpager2/a/f;

    invoke-static {v0, v1, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->c(ILandroidx/viewpager2/a/f;Landroid/view/View;F)V

    return-void
.end method
