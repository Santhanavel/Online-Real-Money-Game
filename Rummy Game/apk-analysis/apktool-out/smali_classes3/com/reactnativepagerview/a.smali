.class public final synthetic Lcom/reactnativepagerview/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/viewpager2/a/f;

.field public final synthetic b:Lcom/reactnativepagerview/PagerViewViewManager;

.field public final synthetic c:Lcom/reactnativepagerview/e;


# direct methods
.method public synthetic constructor <init>(Landroidx/viewpager2/a/f;Lcom/reactnativepagerview/PagerViewViewManager;Lcom/reactnativepagerview/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/reactnativepagerview/a;->a:Landroidx/viewpager2/a/f;

    iput-object p2, p0, Lcom/reactnativepagerview/a;->b:Lcom/reactnativepagerview/PagerViewViewManager;

    iput-object p3, p0, Lcom/reactnativepagerview/a;->c:Lcom/reactnativepagerview/e;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lcom/reactnativepagerview/a;->a:Landroidx/viewpager2/a/f;

    iget-object v1, p0, Lcom/reactnativepagerview/a;->b:Lcom/reactnativepagerview/PagerViewViewManager;

    iget-object v2, p0, Lcom/reactnativepagerview/a;->c:Lcom/reactnativepagerview/e;

    invoke-static {v0, v1, v2}, Lcom/reactnativepagerview/PagerViewViewManager;->a(Landroidx/viewpager2/a/f;Lcom/reactnativepagerview/PagerViewViewManager;Lcom/reactnativepagerview/e;)V

    return-void
.end method
