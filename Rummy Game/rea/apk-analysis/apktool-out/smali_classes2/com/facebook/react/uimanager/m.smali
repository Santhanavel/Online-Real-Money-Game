.class public Lcom/facebook/react/uimanager/m;
.super Ljava/lang/Object;
.source "NativeViewHierarchyOptimizer.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/uimanager/m$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/facebook/react/uimanager/r0;

.field private final b:Lcom/facebook/react/uimanager/d0;

.field private final c:Landroid/util/SparseBooleanArray;


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/r0;Lcom/facebook/react/uimanager/d0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroid/util/SparseBooleanArray;

    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object v0, p0, Lcom/facebook/react/uimanager/m;->c:Landroid/util/SparseBooleanArray;

    .line 3
    iput-object p1, p0, Lcom/facebook/react/uimanager/m;->a:Lcom/facebook/react/uimanager/r0;

    .line 4
    iput-object p2, p0, Lcom/facebook/react/uimanager/m;->b:Lcom/facebook/react/uimanager/d0;

    return-void
.end method

.method private a(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V
    .locals 7

    .line 1
    invoke-interface {p2}, Lcom/facebook/react/uimanager/w;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->PARENT:Lcom/facebook/react/uimanager/NativeKind;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Lcom/facebook/infer/annotation/a;->a(Z)V

    const/4 v0, 0x0

    .line 2
    :goto_1
    invoke-interface {p2}, Lcom/facebook/react/uimanager/w;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_3

    .line 3
    invoke-interface {p2, v0}, Lcom/facebook/react/uimanager/w;->getChildAt(I)Lcom/facebook/react/uimanager/w;

    move-result-object v1

    .line 4
    invoke-interface {v1}, Lcom/facebook/react/uimanager/w;->getNativeParent()Lcom/facebook/react/uimanager/w;

    move-result-object v4

    if-nez v4, :cond_1

    const/4 v4, 0x1

    goto :goto_2

    :cond_1
    const/4 v4, 0x0

    :goto_2
    invoke-static {v4}, Lcom/facebook/infer/annotation/a;->a(Z)V

    .line 5
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getNativeChildCount()I

    move-result v4

    .line 6
    invoke-interface {v1}, Lcom/facebook/react/uimanager/w;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v5

    sget-object v6, Lcom/facebook/react/uimanager/NativeKind;->NONE:Lcom/facebook/react/uimanager/NativeKind;

    if-ne v5, v6, :cond_2

    .line 7
    invoke-direct {p0, p1, v1, p3}, Lcom/facebook/react/uimanager/m;->d(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V

    goto :goto_3

    .line 8
    :cond_2
    invoke-direct {p0, p1, v1, p3}, Lcom/facebook/react/uimanager/m;->b(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V

    .line 9
    :goto_3
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getNativeChildCount()I

    move-result v1

    sub-int/2addr v1, v4

    add-int/2addr p3, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_3
    return-void
.end method

.method private b(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V
    .locals 6

    .line 1
    invoke-interface {p1, p2, p3}, Lcom/facebook/react/uimanager/w;->addNativeChildAt(Lcom/facebook/react/uimanager/w;I)V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/m;->a:Lcom/facebook/react/uimanager/r0;

    .line 3
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result v1

    const/4 v2, 0x1

    new-array v3, v2, [Lcom/facebook/react/uimanager/s0;

    new-instance v4, Lcom/facebook/react/uimanager/s0;

    .line 4
    invoke-interface {p2}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result v5

    invoke-direct {v4, v5, p3}, Lcom/facebook/react/uimanager/s0;-><init>(II)V

    const/4 v5, 0x0

    aput-object v4, v3, v5

    const/4 v4, 0x0

    .line 5
    invoke-virtual {v0, v1, v4, v3, v4}, Lcom/facebook/react/uimanager/r0;->I(I[I[Lcom/facebook/react/uimanager/s0;[I)V

    .line 6
    invoke-interface {p2}, Lcom/facebook/react/uimanager/w;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->PARENT:Lcom/facebook/react/uimanager/NativeKind;

    if-eq v0, v1, :cond_0

    add-int/2addr p3, v2

    .line 7
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/m;->a(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V

    :cond_0
    return-void
.end method

.method private c(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V
    .locals 3

    .line 1
    invoke-interface {p1, p3}, Lcom/facebook/react/uimanager/w;->getChildAt(I)Lcom/facebook/react/uimanager/w;

    move-result-object p3

    invoke-interface {p1, p3}, Lcom/facebook/react/uimanager/w;->getNativeOffsetForChild(Lcom/facebook/react/uimanager/w;)I

    move-result p3

    .line 2
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->PARENT:Lcom/facebook/react/uimanager/NativeKind;

    if-eq v0, v1, :cond_1

    .line 3
    invoke-direct {p0, p1, p3}, Lcom/facebook/react/uimanager/m;->s(Lcom/facebook/react/uimanager/w;I)Lcom/facebook/react/uimanager/m$a;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    .line 4
    :cond_0
    iget-object p3, p1, Lcom/facebook/react/uimanager/m$a;->a:Lcom/facebook/react/uimanager/w;

    .line 5
    iget p1, p1, Lcom/facebook/react/uimanager/m$a;->b:I

    move-object v2, p3

    move p3, p1

    move-object p1, v2

    .line 6
    :cond_1
    invoke-interface {p2}, Lcom/facebook/react/uimanager/w;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->NONE:Lcom/facebook/react/uimanager/NativeKind;

    if-eq v0, v1, :cond_2

    .line 7
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/m;->b(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V

    goto :goto_0

    .line 8
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/m;->d(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V

    :goto_0
    return-void
.end method

.method private d(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/m;->a(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V

    return-void
.end method

.method private e(Lcom/facebook/react/uimanager/w;)V
    .locals 5

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result v0

    .line 2
    iget-object v1, p0, Lcom/facebook/react/uimanager/m;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/facebook/react/uimanager/m;->c:Landroid/util/SparseBooleanArray;

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 4
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getParent()Lcom/facebook/react/uimanager/w;

    move-result-object v0

    .line 5
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getScreenX()I

    move-result v1

    .line 6
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getScreenY()I

    move-result v2

    :goto_0
    if-eqz v0, :cond_2

    .line 7
    invoke-interface {v0}, Lcom/facebook/react/uimanager/w;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v3

    sget-object v4, Lcom/facebook/react/uimanager/NativeKind;->PARENT:Lcom/facebook/react/uimanager/NativeKind;

    if-eq v3, v4, :cond_2

    .line 8
    invoke-interface {v0}, Lcom/facebook/react/uimanager/w;->isVirtual()Z

    move-result v3

    if-nez v3, :cond_1

    .line 9
    invoke-interface {v0}, Lcom/facebook/react/uimanager/w;->getLayoutX()F

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    add-int/2addr v1, v3

    .line 10
    invoke-interface {v0}, Lcom/facebook/react/uimanager/w;->getLayoutY()F

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    add-int/2addr v2, v3

    .line 11
    :cond_1
    invoke-interface {v0}, Lcom/facebook/react/uimanager/w;->getParent()Lcom/facebook/react/uimanager/w;

    move-result-object v0

    goto :goto_0

    .line 12
    :cond_2
    invoke-direct {p0, p1, v1, v2}, Lcom/facebook/react/uimanager/m;->f(Lcom/facebook/react/uimanager/w;II)V

    return-void
.end method

.method private f(Lcom/facebook/react/uimanager/w;II)V
    .locals 8

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->NONE:Lcom/facebook/react/uimanager/NativeKind;

    if-eq v0, v1, :cond_0

    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getNativeParent()Lcom/facebook/react/uimanager/w;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result v3

    .line 3
    iget-object v1, p0, Lcom/facebook/react/uimanager/m;->a:Lcom/facebook/react/uimanager/r0;

    .line 4
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getLayoutParent()Lcom/facebook/react/uimanager/w;

    move-result-object v0

    invoke-interface {v0}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result v2

    .line 5
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getScreenWidth()I

    move-result v6

    .line 6
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getScreenHeight()I

    move-result v7

    move v4, p2

    move v5, p3

    .line 7
    invoke-virtual/range {v1 .. v7}, Lcom/facebook/react/uimanager/r0;->S(IIIIII)V

    return-void

    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_2

    .line 9
    invoke-interface {p1, v0}, Lcom/facebook/react/uimanager/w;->getChildAt(I)Lcom/facebook/react/uimanager/w;

    move-result-object v1

    .line 10
    invoke-interface {v1}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result v2

    .line 11
    iget-object v3, p0, Lcom/facebook/react/uimanager/m;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {v3, v2}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_1

    .line 12
    :cond_1
    iget-object v3, p0, Lcom/facebook/react/uimanager/m;->c:Landroid/util/SparseBooleanArray;

    const/4 v4, 0x1

    invoke-virtual {v3, v2, v4}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 13
    invoke-interface {v1}, Lcom/facebook/react/uimanager/w;->getScreenX()I

    move-result v2

    .line 14
    invoke-interface {v1}, Lcom/facebook/react/uimanager/w;->getScreenY()I

    move-result v3

    add-int/2addr v2, p2

    add-int/2addr v3, p3

    .line 15
    invoke-direct {p0, v1, v2, v3}, Lcom/facebook/react/uimanager/m;->f(Lcom/facebook/react/uimanager/w;II)V

    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public static j(Lcom/facebook/react/uimanager/w;)V
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/facebook/react/uimanager/w;->removeAllNativeChildren()V

    return-void
.end method

.method private static n(Lcom/facebook/react/uimanager/y;)Z
    .locals 5

    const/4 v0, 0x1

    if-nez p0, :cond_0

    return v0

    :cond_0
    const-string v1, "collapsable"

    .line 1
    invoke-virtual {p0, v1}, Lcom/facebook/react/uimanager/y;->g(Ljava/lang/String;)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-virtual {p0, v1, v0}, Lcom/facebook/react/uimanager/y;->b(Ljava/lang/String;Z)Z

    move-result v1

    if-nez v1, :cond_1

    return v3

    .line 2
    :cond_1
    iget-object v1, p0, Lcom/facebook/react/uimanager/y;->a:Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v1

    .line 3
    :cond_2
    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v2

    if-eqz v2, :cond_3

    .line 4
    iget-object v2, p0, Lcom/facebook/react/uimanager/y;->a:Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Lcom/facebook/react/uimanager/z0;->a(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    return v3

    :cond_3
    return v0
.end method

.method private q(Lcom/facebook/react/uimanager/w;Z)V
    .locals 6

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->PARENT:Lcom/facebook/react/uimanager/NativeKind;

    const/4 v2, 0x1

    if-eq v0, v1, :cond_0

    .line 2
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getChildCount()I

    move-result v0

    sub-int/2addr v0, v2

    :goto_0
    if-ltz v0, :cond_0

    .line 3
    invoke-interface {p1, v0}, Lcom/facebook/react/uimanager/w;->getChildAt(I)Lcom/facebook/react/uimanager/w;

    move-result-object v1

    invoke-direct {p0, v1, p2}, Lcom/facebook/react/uimanager/m;->q(Lcom/facebook/react/uimanager/w;Z)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getNativeParent()Lcom/facebook/react/uimanager/w;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 5
    invoke-interface {v0, p1}, Lcom/facebook/react/uimanager/w;->indexOfNativeChild(Lcom/facebook/react/uimanager/w;)I

    move-result v1

    .line 6
    invoke-interface {v0, v1}, Lcom/facebook/react/uimanager/w;->removeNativeChildAt(I)Lcom/facebook/react/uimanager/w;

    .line 7
    iget-object v3, p0, Lcom/facebook/react/uimanager/m;->a:Lcom/facebook/react/uimanager/r0;

    .line 8
    invoke-interface {v0}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result v0

    new-array v4, v2, [I

    const/4 v5, 0x0

    aput v1, v4, v5

    const/4 v1, 0x0

    if-eqz p2, :cond_1

    new-array p2, v2, [I

    .line 9
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result p1

    aput p1, p2, v5

    goto :goto_1

    :cond_1
    move-object p2, v1

    .line 10
    :goto_1
    invoke-virtual {v3, v0, v4, v1, p2}, Lcom/facebook/react/uimanager/r0;->I(I[I[Lcom/facebook/react/uimanager/s0;[I)V

    :cond_2
    return-void
.end method

.method private r(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/y;)V
    .locals 7

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getParent()Lcom/facebook/react/uimanager/w;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 2
    invoke-interface {p1, v1}, Lcom/facebook/react/uimanager/w;->setIsLayoutOnly(Z)V

    return-void

    .line 3
    :cond_0
    invoke-interface {v0, p1}, Lcom/facebook/react/uimanager/w;->indexOf(Lcom/facebook/react/uimanager/w;)I

    move-result v2

    .line 4
    invoke-interface {v0, v2}, Lcom/facebook/react/uimanager/w;->removeChildAt(I)Lcom/facebook/react/uimanager/w;

    .line 5
    invoke-direct {p0, p1, v1}, Lcom/facebook/react/uimanager/m;->q(Lcom/facebook/react/uimanager/w;Z)V

    .line 6
    invoke-interface {p1, v1}, Lcom/facebook/react/uimanager/w;->setIsLayoutOnly(Z)V

    .line 7
    iget-object v3, p0, Lcom/facebook/react/uimanager/m;->a:Lcom/facebook/react/uimanager/r0;

    .line 8
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getThemedContext()Lcom/facebook/react/uimanager/g0;

    move-result-object v4

    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result v5

    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getViewClass()Ljava/lang/String;

    move-result-object v6

    .line 9
    invoke-virtual {v3, v4, v5, v6, p2}, Lcom/facebook/react/uimanager/r0;->C(Lcom/facebook/react/uimanager/g0;ILjava/lang/String;Lcom/facebook/react/uimanager/y;)V

    .line 10
    invoke-interface {v0, p1, v2}, Lcom/facebook/react/uimanager/w;->addChildAt(Lcom/facebook/react/uimanager/w;I)V

    .line 11
    invoke-direct {p0, v0, p1, v2}, Lcom/facebook/react/uimanager/m;->c(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V

    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getChildCount()I

    move-result v2

    if-ge v0, v2, :cond_1

    .line 13
    invoke-interface {p1, v0}, Lcom/facebook/react/uimanager/w;->getChildAt(I)Lcom/facebook/react/uimanager/w;

    move-result-object v2

    invoke-direct {p0, p1, v2, v0}, Lcom/facebook/react/uimanager/m;->c(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 14
    :cond_1
    sget-boolean v0, Lcom/facebook/react/v/a;->e:Z

    const/4 v2, 0x1

    if-eqz v0, :cond_3

    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Transitioning LayoutOnlyView - tag: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " - rootTag: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getRootTag()I

    move-result v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " - hasProps: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p2, :cond_2

    const/4 p2, 0x1

    goto :goto_1

    :cond_2
    const/4 p2, 0x0

    :goto_1
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p2, " - tagsWithLayout.size: "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Lcom/facebook/react/uimanager/m;->c:Landroid/util/SparseBooleanArray;

    .line 18
    invoke-virtual {p2}, Landroid/util/SparseBooleanArray;->size()I

    move-result p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "NativeViewHierarchyOptimizer"

    .line 19
    invoke-static {v0, p2}, Lp1/b/d/d/a;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    :cond_3
    iget-object p2, p0, Lcom/facebook/react/uimanager/m;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {p2}, Landroid/util/SparseBooleanArray;->size()I

    move-result p2

    if-nez p2, :cond_4

    goto :goto_2

    :cond_4
    const/4 v2, 0x0

    :goto_2
    invoke-static {v2}, Lcom/facebook/infer/annotation/a;->a(Z)V

    .line 21
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/m;->e(Lcom/facebook/react/uimanager/w;)V

    .line 22
    :goto_3
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getChildCount()I

    move-result p2

    if-ge v1, p2, :cond_5

    .line 23
    invoke-interface {p1, v1}, Lcom/facebook/react/uimanager/w;->getChildAt(I)Lcom/facebook/react/uimanager/w;

    move-result-object p2

    invoke-direct {p0, p2}, Lcom/facebook/react/uimanager/m;->e(Lcom/facebook/react/uimanager/w;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    .line 24
    :cond_5
    iget-object p1, p0, Lcom/facebook/react/uimanager/m;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clear()V

    return-void
.end method

.method private s(Lcom/facebook/react/uimanager/w;I)Lcom/facebook/react/uimanager/m$a;
    .locals 3

    .line 1
    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->PARENT:Lcom/facebook/react/uimanager/NativeKind;

    if-eq v0, v1, :cond_2

    .line 2
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getParent()Lcom/facebook/react/uimanager/w;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 3
    :cond_0
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v1

    sget-object v2, Lcom/facebook/react/uimanager/NativeKind;->LEAF:Lcom/facebook/react/uimanager/NativeKind;

    if-ne v1, v2, :cond_1

    const/4 v1, 0x1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    add-int/2addr p2, v1

    .line 4
    invoke-interface {v0, p1}, Lcom/facebook/react/uimanager/w;->getNativeOffsetForChild(Lcom/facebook/react/uimanager/w;)I

    move-result p1

    add-int/2addr p2, p1

    move-object p1, v0

    goto :goto_0

    .line 5
    :cond_2
    new-instance v0, Lcom/facebook/react/uimanager/m$a;

    invoke-direct {v0, p1, p2}, Lcom/facebook/react/uimanager/m$a;-><init>(Lcom/facebook/react/uimanager/w;I)V

    return-object v0
.end method


# virtual methods
.method public g(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/g0;Lcom/facebook/react/uimanager/y;)V
    .locals 2

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getViewClass()Ljava/lang/String;

    move-result-object v0

    const-string v1, "RCTView"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-static {p3}, Lcom/facebook/react/uimanager/m;->n(Lcom/facebook/react/uimanager/y;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 3
    :goto_0
    invoke-interface {p1, v0}, Lcom/facebook/react/uimanager/w;->setIsLayoutOnly(Z)V

    .line 4
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->NONE:Lcom/facebook/react/uimanager/NativeKind;

    if-eq v0, v1, :cond_1

    .line 5
    iget-object v0, p0, Lcom/facebook/react/uimanager/m;->a:Lcom/facebook/react/uimanager/r0;

    .line 6
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result v1

    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getViewClass()Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-virtual {v0, p2, v1, p1, p3}, Lcom/facebook/react/uimanager/r0;->C(Lcom/facebook/react/uimanager/g0;ILjava/lang/String;Lcom/facebook/react/uimanager/y;)V

    :cond_1
    return-void
.end method

.method public h(Lcom/facebook/react/uimanager/w;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->isLayoutOnly()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/uimanager/m;->r(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/y;)V

    :cond_0
    return-void
.end method

.method public i(Lcom/facebook/react/uimanager/w;[I[I[Lcom/facebook/react/uimanager/s0;[I)V
    .locals 4

    const/4 p2, 0x0

    const/4 v0, 0x0

    .line 1
    :goto_0
    array-length v1, p3

    if-ge v0, v1, :cond_2

    .line 2
    aget v1, p3, v0

    const/4 v2, 0x0

    .line 3
    :goto_1
    array-length v3, p5

    if-ge v2, v3, :cond_1

    .line 4
    aget v3, p5, v2

    if-ne v3, v1, :cond_0

    const/4 v2, 0x1

    goto :goto_2

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    .line 5
    :goto_2
    iget-object v3, p0, Lcom/facebook/react/uimanager/m;->b:Lcom/facebook/react/uimanager/d0;

    invoke-virtual {v3, v1}, Lcom/facebook/react/uimanager/d0;->c(I)Lcom/facebook/react/uimanager/w;

    move-result-object v1

    .line 6
    invoke-direct {p0, v1, v2}, Lcom/facebook/react/uimanager/m;->q(Lcom/facebook/react/uimanager/w;Z)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 7
    :cond_2
    :goto_3
    array-length p3, p4

    if-ge p2, p3, :cond_3

    .line 8
    aget-object p3, p4, p2

    .line 9
    iget-object p5, p0, Lcom/facebook/react/uimanager/m;->b:Lcom/facebook/react/uimanager/d0;

    iget v0, p3, Lcom/facebook/react/uimanager/s0;->a:I

    invoke-virtual {p5, v0}, Lcom/facebook/react/uimanager/d0;->c(I)Lcom/facebook/react/uimanager/w;

    move-result-object p5

    .line 10
    iget p3, p3, Lcom/facebook/react/uimanager/s0;->b:I

    invoke-direct {p0, p1, p5, p3}, Lcom/facebook/react/uimanager/m;->c(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V

    add-int/lit8 p2, p2, 0x1

    goto :goto_3

    :cond_3
    return-void
.end method

.method public k(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 3

    const/4 v0, 0x0

    .line 1
    :goto_0
    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    .line 2
    iget-object v1, p0, Lcom/facebook/react/uimanager/m;->b:Lcom/facebook/react/uimanager/d0;

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v2

    invoke-virtual {v1, v2}, Lcom/facebook/react/uimanager/d0;->c(I)Lcom/facebook/react/uimanager/w;

    move-result-object v1

    .line 3
    invoke-direct {p0, p1, v1, v0}, Lcom/facebook/react/uimanager/m;->c(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/w;I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public l(Lcom/facebook/react/uimanager/w;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/m;->e(Lcom/facebook/react/uimanager/w;)V

    return-void
.end method

.method public m(Lcom/facebook/react/uimanager/w;Ljava/lang/String;Lcom/facebook/react/uimanager/y;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->isLayoutOnly()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p3}, Lcom/facebook/react/uimanager/m;->n(Lcom/facebook/react/uimanager/y;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 2
    invoke-direct {p0, p1, p3}, Lcom/facebook/react/uimanager/m;->r(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/y;)V

    goto :goto_1

    .line 3
    :cond_1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->isLayoutOnly()Z

    move-result v0

    if-nez v0, :cond_2

    .line 4
    iget-object v0, p0, Lcom/facebook/react/uimanager/m;->a:Lcom/facebook/react/uimanager/r0;

    invoke-interface {p1}, Lcom/facebook/react/uimanager/w;->getReactTag()I

    move-result p1

    invoke-virtual {v0, p1, p2, p3}, Lcom/facebook/react/uimanager/r0;->T(ILjava/lang/String;Lcom/facebook/react/uimanager/y;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/m;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->clear()V

    return-void
.end method

.method p(Lcom/facebook/react/uimanager/w;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/facebook/react/uimanager/m;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clear()V

    return-void
.end method
