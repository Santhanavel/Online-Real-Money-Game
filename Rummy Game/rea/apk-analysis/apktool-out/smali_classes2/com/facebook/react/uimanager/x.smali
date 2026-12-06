.class public Lcom/facebook/react/uimanager/x;
.super Ljava/lang/Object;
.source "ReactShadowNodeImpl.java"

# interfaces
.implements Lcom/facebook/react/uimanager/w;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/facebook/react/uimanager/w<",
        "Lcom/facebook/react/uimanager/x;",
        ">;"
    }
.end annotation


# static fields
.field private static final sYogaConfig:Lcom/facebook/yoga/b;


# instance fields
.field private mChildren:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/facebook/react/uimanager/x;",
            ">;"
        }
    .end annotation
.end field

.field private final mDefaultPadding:Lcom/facebook/react/uimanager/e0;

.field private mHeightMeasureSpec:Ljava/lang/Integer;

.field private mIsLayoutOnly:Z

.field private mLayoutParent:Lcom/facebook/react/uimanager/x;

.field private mNativeChildren:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/facebook/react/uimanager/x;",
            ">;"
        }
    .end annotation
.end field

.field private mNativeParent:Lcom/facebook/react/uimanager/x;

.field private mNodeUpdated:Z

.field private final mPadding:[F

.field private final mPaddingIsPercent:[Z

.field private mParent:Lcom/facebook/react/uimanager/x;

.field private mReactTag:I

.field private mRootTag:I

.field private mScreenHeight:I

.field private mScreenWidth:I

.field private mScreenX:I

.field private mScreenY:I

.field private mShouldNotifyOnLayout:Z

.field private mThemedContext:Lcom/facebook/react/uimanager/g0;

.field private mTotalNativeChildren:I

.field private mViewClassName:Ljava/lang/String;

.field private mWidthMeasureSpec:Ljava/lang/Integer;

.field private mYogaNode:Lcom/facebook/yoga/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/facebook/react/uimanager/z;->a()Lcom/facebook/yoga/b;

    move-result-object v0

    sput-object v0, Lcom/facebook/react/uimanager/x;->sYogaConfig:Lcom/facebook/yoga/b;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/facebook/react/uimanager/x;->mNodeUpdated:Z

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    const/16 v0, 0x9

    new-array v1, v0, [F

    .line 4
    iput-object v1, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    new-array v0, v0, [Z

    .line 5
    iput-object v0, p0, Lcom/facebook/react/uimanager/x;->mPaddingIsPercent:[Z

    .line 6
    new-instance v0, Lcom/facebook/react/uimanager/e0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/facebook/react/uimanager/e0;-><init>(F)V

    iput-object v0, p0, Lcom/facebook/react/uimanager/x;->mDefaultPadding:Lcom/facebook/react/uimanager/e0;

    .line 7
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->isVirtual()Z

    move-result v0

    if-nez v0, :cond_1

    .line 8
    invoke-static {}, Lcom/facebook/react/uimanager/a1;->a()Lcom/facebook/react/common/a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/common/a;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/yoga/i;

    if-nez v0, :cond_0

    .line 9
    sget-object v0, Lcom/facebook/react/uimanager/x;->sYogaConfig:Lcom/facebook/yoga/b;

    invoke-static {v0}, Lcom/facebook/yoga/j;->a(Lcom/facebook/yoga/b;)Lcom/facebook/yoga/i;

    move-result-object v0

    :cond_0
    iput-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    .line 10
    invoke-virtual {v0, p0}, Lcom/facebook/yoga/i;->A(Ljava/lang/Object;)V

    .line 11
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    const/high16 v1, 0x7fc00000    # Float.NaN

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    :goto_0
    return-void
.end method

.method private getHierarchyInfoWithIndentation(Ljava/lang/StringBuilder;I)V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p2, :cond_0

    const-string v2, "  "

    .line 1
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    const-string v1, "<"

    .line 2
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " view=\'"

    .line 4
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getViewClass()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' tag="

    .line 6
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getReactTag()I

    move-result v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 8
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    if-eqz v1, :cond_1

    const-string v1, " layout=\'x:"

    .line 9
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getScreenX()I

    move-result v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " y:"

    .line 11
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getScreenY()I

    move-result v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " w:"

    .line 13
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getLayoutWidth()F

    move-result v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, " h:"

    .line 15
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getLayoutHeight()F

    move-result v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, "\'"

    .line 17
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    const-string v1, "(virtual node)"

    .line 18
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    const-string v1, ">\n"

    .line 19
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getChildCount()I

    move-result v1

    if-nez v1, :cond_2

    return-void

    .line 21
    :cond_2
    :goto_2
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_3

    .line 22
    invoke-virtual {p0, v0}, Lcom/facebook/react/uimanager/x;->getChildAt(I)Lcom/facebook/react/uimanager/x;

    move-result-object v1

    add-int/lit8 v2, p2, 0x1

    invoke-direct {v1, p1, v2}, Lcom/facebook/react/uimanager/x;->getHierarchyInfoWithIndentation(Ljava/lang/StringBuilder;I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_3
    return-void
.end method

.method private getTotalNativeNodeContributionToParent()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    .line 2
    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->NONE:Lcom/facebook/react/uimanager/NativeKind;

    const/4 v2, 0x1

    if-ne v0, v1, :cond_0

    iget v2, p0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    goto :goto_0

    :cond_0
    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->LEAF:Lcom/facebook/react/uimanager/NativeKind;

    if-ne v0, v1, :cond_1

    iget v0, p0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    add-int/2addr v2, v0

    :cond_1
    :goto_0
    return v2
.end method

.method private updateNativeChildrenCountInParent(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->PARENT:Lcom/facebook/react/uimanager/NativeKind;

    if-eq v0, v1, :cond_1

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_1

    .line 3
    iget v1, v0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    add-int/2addr v1, p1

    iput v1, v0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    .line 4
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/x;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v1

    sget-object v2, Lcom/facebook/react/uimanager/NativeKind;->PARENT:Lcom/facebook/react/uimanager/NativeKind;

    if-ne v1, v2, :cond_0

    goto :goto_1

    .line 5
    :cond_0
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/x;->getParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method private updatePadding()V
    .locals 4

    const/4 v0, 0x0

    :goto_0
    const/16 v1, 0x8

    if-gt v0, v1, :cond_6

    if-eqz v0, :cond_3

    const/4 v2, 0x2

    if-eq v0, v2, :cond_3

    const/4 v2, 0x4

    if-eq v0, v2, :cond_3

    const/4 v2, 0x5

    if-ne v0, v2, :cond_0

    goto :goto_2

    :cond_0
    const/4 v2, 0x1

    if-eq v0, v2, :cond_2

    const/4 v2, 0x3

    if-ne v0, v2, :cond_1

    goto :goto_1

    .line 1
    :cond_1
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    aget v1, v1, v0

    invoke-static {v1}, Lcom/facebook/yoga/f;->a(F)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 2
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {v0}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/react/uimanager/x;->mDefaultPadding:Lcom/facebook/react/uimanager/e0;

    invoke-virtual {v3, v0}, Lcom/facebook/react/uimanager/e0;->b(I)F

    move-result v3

    invoke-virtual {v1, v2, v3}, Lcom/facebook/yoga/i;->h0(Lcom/facebook/yoga/YogaEdge;F)V

    goto/16 :goto_3

    .line 3
    :cond_2
    :goto_1
    iget-object v2, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    aget v2, v2, v0

    invoke-static {v2}, Lcom/facebook/yoga/f;->a(F)Z

    move-result v2

    if-eqz v2, :cond_4

    iget-object v2, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    const/4 v3, 0x7

    aget v2, v2, v3

    .line 4
    invoke-static {v2}, Lcom/facebook/yoga/f;->a(F)Z

    move-result v2

    if-eqz v2, :cond_4

    iget-object v2, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    aget v1, v2, v1

    .line 5
    invoke-static {v1}, Lcom/facebook/yoga/f;->a(F)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 6
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {v0}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/react/uimanager/x;->mDefaultPadding:Lcom/facebook/react/uimanager/e0;

    invoke-virtual {v3, v0}, Lcom/facebook/react/uimanager/e0;->b(I)F

    move-result v3

    invoke-virtual {v1, v2, v3}, Lcom/facebook/yoga/i;->h0(Lcom/facebook/yoga/YogaEdge;F)V

    goto :goto_3

    .line 7
    :cond_3
    :goto_2
    iget-object v2, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    aget v2, v2, v0

    invoke-static {v2}, Lcom/facebook/yoga/f;->a(F)Z

    move-result v2

    if-eqz v2, :cond_4

    iget-object v2, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    const/4 v3, 0x6

    aget v2, v2, v3

    .line 8
    invoke-static {v2}, Lcom/facebook/yoga/f;->a(F)Z

    move-result v2

    if-eqz v2, :cond_4

    iget-object v2, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    aget v1, v2, v1

    .line 9
    invoke-static {v1}, Lcom/facebook/yoga/f;->a(F)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 10
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {v0}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/react/uimanager/x;->mDefaultPadding:Lcom/facebook/react/uimanager/e0;

    invoke-virtual {v3, v0}, Lcom/facebook/react/uimanager/e0;->b(I)F

    move-result v3

    invoke-virtual {v1, v2, v3}, Lcom/facebook/yoga/i;->h0(Lcom/facebook/yoga/YogaEdge;F)V

    goto :goto_3

    .line 11
    :cond_4
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mPaddingIsPercent:[Z

    aget-boolean v1, v1, v0

    if-eqz v1, :cond_5

    .line 12
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {v0}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    aget v3, v3, v0

    invoke-virtual {v1, v2, v3}, Lcom/facebook/yoga/i;->k0(Lcom/facebook/yoga/YogaEdge;F)V

    goto :goto_3

    .line 13
    :cond_5
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {v0}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    aget v3, v3, v0

    invoke-virtual {v1, v2, v3}, Lcom/facebook/yoga/i;->h0(Lcom/facebook/yoga/YogaEdge;F)V

    :goto_3
    add-int/lit8 v0, v0, 0x1

    goto/16 :goto_0

    :cond_6
    return-void
.end method


# virtual methods
.method public bridge synthetic addChildAt(Lcom/facebook/react/uimanager/w;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/uimanager/x;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/uimanager/x;->addChildAt(Lcom/facebook/react/uimanager/x;I)V

    return-void
.end method

.method public addChildAt(Lcom/facebook/react/uimanager/x;I)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mChildren:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Lcom/facebook/react/uimanager/x;->mChildren:Ljava/util/ArrayList;

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mChildren:Ljava/util/ArrayList;

    invoke-virtual {v0, p2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 5
    iput-object p0, p1, Lcom/facebook/react/uimanager/x;->mParent:Lcom/facebook/react/uimanager/x;

    .line 6
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->isYogaLeafNode()Z

    move-result v0

    if-nez v0, :cond_2

    .line 7
    iget-object v0, p1, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    if-eqz v0, :cond_1

    .line 8
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v1, v0, p2}, Lcom/facebook/yoga/i;->a(Lcom/facebook/yoga/i;I)V

    goto :goto_0

    .line 9
    :cond_1
    new-instance p2, Ljava/lang/RuntimeException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Cannot add a child that doesn\'t have a YogaNode to a parent without a measure function! (Trying to add a \'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    invoke-virtual {p1}, Lcom/facebook/react/uimanager/x;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\' to a \'"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\')"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 12
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->markUpdated()V

    .line 13
    invoke-direct {p1}, Lcom/facebook/react/uimanager/x;->getTotalNativeNodeContributionToParent()I

    move-result p1

    .line 14
    iget p2, p0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    add-int/2addr p2, p1

    iput p2, p0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    .line 15
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/x;->updateNativeChildrenCountInParent(I)V

    return-void
.end method

.method public bridge synthetic addNativeChildAt(Lcom/facebook/react/uimanager/w;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/uimanager/x;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/uimanager/x;->addNativeChildAt(Lcom/facebook/react/uimanager/x;I)V

    return-void
.end method

.method public final addNativeChildAt(Lcom/facebook/react/uimanager/x;I)V
    .locals 4

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->PARENT:Lcom/facebook/react/uimanager/NativeKind;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Lcom/facebook/infer/annotation/a;->a(Z)V

    .line 3
    invoke-virtual {p1}, Lcom/facebook/react/uimanager/x;->getNativeKind()Lcom/facebook/react/uimanager/NativeKind;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/uimanager/NativeKind;->NONE:Lcom/facebook/react/uimanager/NativeKind;

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    :goto_1
    invoke-static {v2}, Lcom/facebook/infer/annotation/a;->a(Z)V

    .line 4
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeChildren:Ljava/util/ArrayList;

    if-nez v0, :cond_2

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeChildren:Ljava/util/ArrayList;

    .line 6
    :cond_2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeChildren:Ljava/util/ArrayList;

    invoke-virtual {v0, p2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 7
    iput-object p0, p1, Lcom/facebook/react/uimanager/x;->mNativeParent:Lcom/facebook/react/uimanager/x;

    return-void
.end method

.method public calculateLayout()V
    .locals 1

    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 1
    invoke-virtual {p0, v0, v0}, Lcom/facebook/react/uimanager/x;->calculateLayout(FF)V

    return-void
.end method

.method public calculateLayout(FF)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1, p2}, Lcom/facebook/yoga/i;->b(FF)V

    return-void
.end method

.method public calculateLayoutOnChildren()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/facebook/react/uimanager/w;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->isVirtualAnchor()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mChildren:Ljava/util/ArrayList;

    :goto_0
    return-object v0
.end method

.method public dirty()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->isVirtual()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->c()V

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/uimanager/x;->dirty()V

    :cond_1
    :goto_0
    return-void
.end method

.method public dispatchUpdates(FFLcom/facebook/react/uimanager/r0;Lcom/facebook/react/uimanager/m;)Z
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/uimanager/x;->mNodeUpdated:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0, p3}, Lcom/facebook/react/uimanager/x;->onCollectExtraUpdates(Lcom/facebook/react/uimanager/r0;)V

    .line 3
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->hasNewLayout()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    .line 4
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getLayoutX()F

    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getLayoutY()F

    move-result v2

    add-float/2addr p1, v0

    .line 6
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result v3

    add-float/2addr p2, v2

    .line 7
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result v4

    .line 8
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getLayoutWidth()F

    move-result v5

    add-float/2addr p1, v5

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    .line 9
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getLayoutHeight()F

    move-result v5

    add-float/2addr p2, v5

    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p2

    .line 10
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    .line 11
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    sub-int/2addr p1, v3

    sub-int/2addr p2, v4

    .line 12
    iget v3, p0, Lcom/facebook/react/uimanager/x;->mScreenX:I

    if-ne v0, v3, :cond_1

    iget v3, p0, Lcom/facebook/react/uimanager/x;->mScreenY:I

    if-ne v2, v3, :cond_1

    iget v3, p0, Lcom/facebook/react/uimanager/x;->mScreenWidth:I

    if-ne p1, v3, :cond_1

    iget v3, p0, Lcom/facebook/react/uimanager/x;->mScreenHeight:I

    if-eq p2, v3, :cond_2

    :cond_1
    const/4 v1, 0x1

    .line 13
    :cond_2
    iput v0, p0, Lcom/facebook/react/uimanager/x;->mScreenX:I

    .line 14
    iput v2, p0, Lcom/facebook/react/uimanager/x;->mScreenY:I

    .line 15
    iput p1, p0, Lcom/facebook/react/uimanager/x;->mScreenWidth:I

    .line 16
    iput p2, p0, Lcom/facebook/react/uimanager/x;->mScreenHeight:I

    if-eqz v1, :cond_4

    if-eqz p4, :cond_3

    .line 17
    invoke-virtual {p4, p0}, Lcom/facebook/react/uimanager/m;->l(Lcom/facebook/react/uimanager/w;)V

    goto :goto_0

    .line 18
    :cond_3
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getParent()Lcom/facebook/react/uimanager/x;

    move-result-object p1

    invoke-virtual {p1}, Lcom/facebook/react/uimanager/x;->getReactTag()I

    move-result v3

    .line 19
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getReactTag()I

    move-result v4

    .line 20
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getScreenX()I

    move-result v5

    .line 21
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getScreenY()I

    move-result v6

    .line 22
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getScreenWidth()I

    move-result v7

    .line 23
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getScreenHeight()I

    move-result v8

    move-object v2, p3

    .line 24
    invoke-virtual/range {v2 .. v8}, Lcom/facebook/react/uimanager/r0;->S(IIIIII)V

    :cond_4
    :goto_0
    return v1
.end method

.method public dispose()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/facebook/yoga/i;->s()V

    .line 3
    invoke-static {}, Lcom/facebook/react/uimanager/a1;->a()Lcom/facebook/react/common/a;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, v1}, Lcom/facebook/react/common/a;->a(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method public bridge synthetic getChildAt(I)Lcom/facebook/react/uimanager/w;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/x;->getChildAt(I)Lcom/facebook/react/uimanager/x;

    move-result-object p1

    return-object p1
.end method

.method public final getChildAt(I)Lcom/facebook/react/uimanager/x;
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mChildren:Ljava/util/ArrayList;

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/uimanager/x;

    return-object p1

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Index "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " out of bounds: node has no children"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final getChildCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mChildren:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_0
    return v0
.end method

.method public getFlex()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->d()F

    move-result v0

    return v0
.end method

.method public getHeightMeasureSpec()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mHeightMeasureSpec:Ljava/lang/Integer;

    return-object v0
.end method

.method public getHierarchyInfo()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, v0, v1}, Lcom/facebook/react/uimanager/x;->getHierarchyInfoWithIndentation(Ljava/lang/StringBuilder;I)V

    .line 3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getLayoutDirection()Lcom/facebook/yoga/YogaDirection;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->f()Lcom/facebook/yoga/YogaDirection;

    move-result-object v0

    return-object v0
.end method

.method public final getLayoutHeight()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->g()F

    move-result v0

    return v0
.end method

.method public bridge synthetic getLayoutParent()Lcom/facebook/react/uimanager/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getLayoutParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    return-object v0
.end method

.method public final getLayoutParent()Lcom/facebook/react/uimanager/x;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mLayoutParent:Lcom/facebook/react/uimanager/x;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getNativeParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method public final getLayoutWidth()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->i()F

    move-result v0

    return v0
.end method

.method public final getLayoutX()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->j()F

    move-result v0

    return v0
.end method

.method public final getLayoutY()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->k()F

    move-result v0

    return v0
.end method

.method public final getNativeChildCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeChildren:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_0
    return v0
.end method

.method public getNativeKind()Lcom/facebook/react/uimanager/NativeKind;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->isVirtual()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->isLayoutOnly()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->hoistNativeChildren()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lcom/facebook/react/uimanager/NativeKind;->LEAF:Lcom/facebook/react/uimanager/NativeKind;

    goto :goto_1

    :cond_1
    sget-object v0, Lcom/facebook/react/uimanager/NativeKind;->PARENT:Lcom/facebook/react/uimanager/NativeKind;

    goto :goto_1

    .line 3
    :cond_2
    :goto_0
    sget-object v0, Lcom/facebook/react/uimanager/NativeKind;->NONE:Lcom/facebook/react/uimanager/NativeKind;

    :goto_1
    return-object v0
.end method

.method public bridge synthetic getNativeOffsetForChild(Lcom/facebook/react/uimanager/w;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/uimanager/x;

    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/x;->getNativeOffsetForChild(Lcom/facebook/react/uimanager/x;)I

    move-result p1

    return p1
.end method

.method public final getNativeOffsetForChild(Lcom/facebook/react/uimanager/x;)I
    .locals 4

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getChildCount()I

    move-result v3

    if-ge v1, v3, :cond_1

    .line 3
    invoke-virtual {p0, v1}, Lcom/facebook/react/uimanager/x;->getChildAt(I)Lcom/facebook/react/uimanager/x;

    move-result-object v3

    if-ne p1, v3, :cond_0

    const/4 v0, 0x1

    goto :goto_1

    .line 4
    :cond_0
    invoke-direct {v3}, Lcom/facebook/react/uimanager/x;->getTotalNativeNodeContributionToParent()I

    move-result v3

    add-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    return v2

    .line 5
    :cond_2
    new-instance v0, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Child "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    invoke-virtual {p1}, Lcom/facebook/react/uimanager/x;->getReactTag()I

    move-result p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " was not a child of "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p0, Lcom/facebook/react/uimanager/x;->mReactTag:I

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public bridge synthetic getNativeParent()Lcom/facebook/react/uimanager/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getNativeParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    return-object v0
.end method

.method public final getNativeParent()Lcom/facebook/react/uimanager/x;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeParent:Lcom/facebook/react/uimanager/x;

    return-object v0
.end method

.method public final getPadding(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {p1}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->h(Lcom/facebook/yoga/YogaEdge;)F

    move-result p1

    return p1
.end method

.method public bridge synthetic getParent()Lcom/facebook/react/uimanager/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    return-object v0
.end method

.method public final getParent()Lcom/facebook/react/uimanager/x;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mParent:Lcom/facebook/react/uimanager/x;

    return-object v0
.end method

.method public final getReactTag()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/uimanager/x;->mReactTag:I

    return v0
.end method

.method public final getRootTag()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/uimanager/x;->mRootTag:I

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Lcom/facebook/infer/annotation/a;->a(Z)V

    .line 2
    iget v0, p0, Lcom/facebook/react/uimanager/x;->mRootTag:I

    return v0
.end method

.method public getScreenHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/uimanager/x;->mScreenHeight:I

    return v0
.end method

.method public getScreenWidth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/uimanager/x;->mScreenWidth:I

    return v0
.end method

.method public getScreenX()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/uimanager/x;->mScreenX:I

    return v0
.end method

.method public getScreenY()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/uimanager/x;->mScreenY:I

    return v0
.end method

.method public final getStyleHeight()Lcom/facebook/yoga/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->e()Lcom/facebook/yoga/l;

    move-result-object v0

    return-object v0
.end method

.method public final getStylePadding(I)Lcom/facebook/yoga/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {p1}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->l(Lcom/facebook/yoga/YogaEdge;)Lcom/facebook/yoga/l;

    move-result-object p1

    return-object p1
.end method

.method public final getStyleWidth()Lcom/facebook/yoga/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->m()Lcom/facebook/yoga/l;

    move-result-object v0

    return-object v0
.end method

.method public final getThemedContext()Lcom/facebook/react/uimanager/g0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mThemedContext:Lcom/facebook/react/uimanager/g0;

    invoke-static {v0}, Lcom/facebook/infer/annotation/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/g0;

    return-object v0
.end method

.method public final getTotalNativeChildren()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    return v0
.end method

.method public final getViewClass()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mViewClassName:Ljava/lang/String;

    invoke-static {v0}, Lcom/facebook/infer/annotation/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public getWidthMeasureSpec()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mWidthMeasureSpec:Ljava/lang/Integer;

    return-object v0
.end method

.method public final hasNewLayout()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->n()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final hasUnseenUpdates()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/uimanager/x;->mNodeUpdated:Z

    return v0
.end method

.method public final hasUpdates()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/uimanager/x;->mNodeUpdated:Z

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->hasNewLayout()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->isDirty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public hoistNativeChildren()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public bridge synthetic indexOf(Lcom/facebook/react/uimanager/w;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/uimanager/x;

    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/x;->indexOf(Lcom/facebook/react/uimanager/x;)I

    move-result p1

    return p1
.end method

.method public final indexOf(Lcom/facebook/react/uimanager/x;)I
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mChildren:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    const/4 p1, -0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result p1

    :goto_0
    return p1
.end method

.method public bridge synthetic indexOfNativeChild(Lcom/facebook/react/uimanager/w;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/uimanager/x;

    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/x;->indexOfNativeChild(Lcom/facebook/react/uimanager/x;)I

    move-result p1

    return p1
.end method

.method public final indexOfNativeChild(Lcom/facebook/react/uimanager/x;)I
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeChildren:Ljava/util/ArrayList;

    invoke-static {v0}, Lcom/facebook/infer/annotation/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeChildren:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic isDescendantOf(Lcom/facebook/react/uimanager/w;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/uimanager/x;

    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/x;->isDescendantOf(Lcom/facebook/react/uimanager/x;)Z

    move-result p1

    return p1
.end method

.method public isDescendantOf(Lcom/facebook/react/uimanager/x;)Z
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_1

    if-ne v0, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_1

    .line 3
    :cond_0
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/x;->getParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method

.method public final isDirty()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final isLayoutOnly()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/uimanager/x;->mIsLayoutOnly:Z

    return v0
.end method

.method public isMeasureDefined()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->p()Z

    move-result v0

    return v0
.end method

.method public isVirtual()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isVirtualAnchor()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isYogaLeafNode()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->isMeasureDefined()Z

    move-result v0

    return v0
.end method

.method public final markLayoutSeen()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/facebook/yoga/i;->q()V

    :cond_0
    return-void
.end method

.method public final markUpdateSeen()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Lcom/facebook/react/uimanager/x;->mNodeUpdated:Z

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->hasNewLayout()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->markLayoutSeen()V

    :cond_0
    return-void
.end method

.method public markUpdated()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/uimanager/x;->mNodeUpdated:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/facebook/react/uimanager/x;->mNodeUpdated:Z

    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/x;->markUpdated()V

    :cond_1
    return-void
.end method

.method public onAfterUpdateTransaction()V
    .locals 0

    return-void
.end method

.method public onBeforeLayout(Lcom/facebook/react/uimanager/m;)V
    .locals 0

    return-void
.end method

.method public onCollectExtraUpdates(Lcom/facebook/react/uimanager/r0;)V
    .locals 0

    return-void
.end method

.method public final removeAllNativeChildren()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeChildren:Ljava/util/ArrayList;

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_0

    .line 3
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mNativeChildren:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/uimanager/x;

    const/4 v2, 0x0

    iput-object v2, v1, Lcom/facebook/react/uimanager/x;->mNativeParent:Lcom/facebook/react/uimanager/x;

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeChildren:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    :cond_1
    return-void
.end method

.method public removeAndDisposeAllChildren()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getChildCount()I

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getChildCount()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    :goto_0
    if-ltz v1, :cond_2

    .line 3
    iget-object v2, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    if-eqz v2, :cond_1

    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->isYogaLeafNode()Z

    move-result v2

    if-nez v2, :cond_1

    .line 4
    iget-object v2, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v2, v1}, Lcom/facebook/yoga/i;->r(I)Lcom/facebook/yoga/i;

    .line 5
    :cond_1
    invoke-virtual {p0, v1}, Lcom/facebook/react/uimanager/x;->getChildAt(I)Lcom/facebook/react/uimanager/x;

    move-result-object v2

    const/4 v3, 0x0

    .line 6
    iput-object v3, v2, Lcom/facebook/react/uimanager/x;->mParent:Lcom/facebook/react/uimanager/x;

    .line 7
    invoke-direct {v2}, Lcom/facebook/react/uimanager/x;->getTotalNativeNodeContributionToParent()I

    move-result v3

    add-int/2addr v0, v3

    .line 8
    invoke-virtual {v2}, Lcom/facebook/react/uimanager/x;->dispose()V

    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    .line 9
    :cond_2
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mChildren:Ljava/util/ArrayList;

    invoke-static {v1}, Lcom/facebook/infer/annotation/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 10
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->markUpdated()V

    .line 11
    iget v1, p0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    sub-int/2addr v1, v0

    iput v1, p0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    neg-int v0, v0

    .line 12
    invoke-direct {p0, v0}, Lcom/facebook/react/uimanager/x;->updateNativeChildrenCountInParent(I)V

    return-void
.end method

.method public bridge synthetic removeChildAt(I)Lcom/facebook/react/uimanager/w;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/x;->removeChildAt(I)Lcom/facebook/react/uimanager/x;

    move-result-object p1

    return-object p1
.end method

.method public removeChildAt(I)Lcom/facebook/react/uimanager/x;
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mChildren:Ljava/util/ArrayList;

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/x;

    const/4 v1, 0x0

    .line 4
    iput-object v1, v0, Lcom/facebook/react/uimanager/x;->mParent:Lcom/facebook/react/uimanager/x;

    .line 5
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->isYogaLeafNode()Z

    move-result v1

    if-nez v1, :cond_0

    .line 6
    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v1, p1}, Lcom/facebook/yoga/i;->r(I)Lcom/facebook/yoga/i;

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->markUpdated()V

    .line 8
    invoke-direct {v0}, Lcom/facebook/react/uimanager/x;->getTotalNativeNodeContributionToParent()I

    move-result p1

    .line 9
    iget v1, p0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    sub-int/2addr v1, p1

    iput v1, p0, Lcom/facebook/react/uimanager/x;->mTotalNativeChildren:I

    neg-int p1, p1

    .line 10
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/x;->updateNativeChildrenCountInParent(I)V

    return-object v0

    .line 11
    :cond_1
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Index "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " out of bounds: node has no children"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public bridge synthetic removeNativeChildAt(I)Lcom/facebook/react/uimanager/w;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/x;->removeNativeChildAt(I)Lcom/facebook/react/uimanager/x;

    move-result-object p1

    return-object p1
.end method

.method public final removeNativeChildAt(I)Lcom/facebook/react/uimanager/x;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeChildren:Ljava/util/ArrayList;

    invoke-static {v0}, Lcom/facebook/infer/annotation/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeChildren:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/uimanager/x;

    const/4 v0, 0x0

    .line 4
    iput-object v0, p1, Lcom/facebook/react/uimanager/x;->mNativeParent:Lcom/facebook/react/uimanager/x;

    return-object p1
.end method

.method public setAlignContent(Lcom/facebook/yoga/YogaAlign;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->t(Lcom/facebook/yoga/YogaAlign;)V

    return-void
.end method

.method public setAlignItems(Lcom/facebook/yoga/YogaAlign;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->u(Lcom/facebook/yoga/YogaAlign;)V

    return-void
.end method

.method public setAlignSelf(Lcom/facebook/yoga/YogaAlign;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->v(Lcom/facebook/yoga/YogaAlign;)V

    return-void
.end method

.method public setBaselineFunction(Lcom/facebook/yoga/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->y(Lcom/facebook/yoga/a;)V

    return-void
.end method

.method public setBorder(IF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {p1}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, Lcom/facebook/yoga/i;->z(Lcom/facebook/yoga/YogaEdge;F)V

    return-void
.end method

.method public setDefaultPadding(IF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mDefaultPadding:Lcom/facebook/react/uimanager/e0;

    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/e0;->d(IF)Z

    .line 2
    invoke-direct {p0}, Lcom/facebook/react/uimanager/x;->updatePadding()V

    return-void
.end method

.method public setDisplay(Lcom/facebook/yoga/YogaDisplay;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->C(Lcom/facebook/yoga/YogaDisplay;)V

    return-void
.end method

.method public setFlex(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->D(F)V

    return-void
.end method

.method public setFlexBasis(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->E(F)V

    return-void
.end method

.method public setFlexBasisAuto()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->I()V

    return-void
.end method

.method public setFlexBasisPercent(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->J(F)V

    return-void
.end method

.method public setFlexDirection(Lcom/facebook/yoga/YogaFlexDirection;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->K(Lcom/facebook/yoga/YogaFlexDirection;)V

    return-void
.end method

.method public setFlexGrow(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->M(F)V

    return-void
.end method

.method public setFlexShrink(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->N(F)V

    return-void
.end method

.method public setFlexWrap(Lcom/facebook/yoga/YogaWrap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->s0(Lcom/facebook/yoga/YogaWrap;)V

    return-void
.end method

.method public final setIsLayoutOnly(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getParent()Lcom/facebook/react/uimanager/x;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v3, "Must remove from no opt parent first"

    invoke-static {v0, v3}, Lcom/facebook/infer/annotation/a;->b(ZLjava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mNativeParent:Lcom/facebook/react/uimanager/x;

    if-nez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v3, "Must remove from native parent first"

    invoke-static {v0, v3}, Lcom/facebook/infer/annotation/a;->b(ZLjava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getNativeChildCount()I

    move-result v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    :goto_2
    const-string v0, "Must remove all native children first"

    invoke-static {v1, v0}, Lcom/facebook/infer/annotation/a;->b(ZLjava/lang/String;)V

    .line 4
    iput-boolean p1, p0, Lcom/facebook/react/uimanager/x;->mIsLayoutOnly:Z

    return-void
.end method

.method public setJustifyContent(Lcom/facebook/yoga/YogaJustify;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->R(Lcom/facebook/yoga/YogaJustify;)V

    return-void
.end method

.method public setLayoutDirection(Lcom/facebook/yoga/YogaDirection;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->B(Lcom/facebook/yoga/YogaDirection;)V

    return-void
.end method

.method public bridge synthetic setLayoutParent(Lcom/facebook/react/uimanager/w;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/uimanager/x;

    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/x;->setLayoutParent(Lcom/facebook/react/uimanager/x;)V

    return-void
.end method

.method public final setLayoutParent(Lcom/facebook/react/uimanager/x;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/facebook/react/uimanager/x;->mLayoutParent:Lcom/facebook/react/uimanager/x;

    return-void
.end method

.method public setLocalData(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public setMargin(IF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {p1}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, Lcom/facebook/yoga/i;->S(Lcom/facebook/yoga/YogaEdge;F)V

    return-void
.end method

.method public setMarginAuto(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {p1}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->U(Lcom/facebook/yoga/YogaEdge;)V

    return-void
.end method

.method public setMarginPercent(IF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {p1}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, Lcom/facebook/yoga/i;->V(Lcom/facebook/yoga/YogaEdge;F)V

    return-void
.end method

.method public setMeasureFunction(Lcom/facebook/yoga/g;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->b0(Lcom/facebook/yoga/g;)V

    return-void
.end method

.method public setMeasureSpecs(II)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lcom/facebook/react/uimanager/x;->mWidthMeasureSpec:Ljava/lang/Integer;

    .line 2
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lcom/facebook/react/uimanager/x;->mHeightMeasureSpec:Ljava/lang/Integer;

    return-void
.end method

.method public setOverflow(Lcom/facebook/yoga/YogaOverflow;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->g0(Lcom/facebook/yoga/YogaOverflow;)V

    return-void
.end method

.method public setPadding(IF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    aput p2, v0, p1

    .line 2
    iget-object p2, p0, Lcom/facebook/react/uimanager/x;->mPaddingIsPercent:[Z

    const/4 v0, 0x0

    aput-boolean v0, p2, p1

    .line 3
    invoke-direct {p0}, Lcom/facebook/react/uimanager/x;->updatePadding()V

    return-void
.end method

.method public setPaddingPercent(IF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mPadding:[F

    aput p2, v0, p1

    .line 2
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mPaddingIsPercent:[Z

    invoke-static {p2}, Lcom/facebook/yoga/f;->a(F)Z

    move-result p2

    xor-int/lit8 p2, p2, 0x1

    aput-boolean p2, v0, p1

    .line 3
    invoke-direct {p0}, Lcom/facebook/react/uimanager/x;->updatePadding()V

    return-void
.end method

.method public setPosition(IF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {p1}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, Lcom/facebook/yoga/i;->l0(Lcom/facebook/yoga/YogaEdge;F)V

    return-void
.end method

.method public setPositionPercent(IF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-static {p1}, Lcom/facebook/yoga/YogaEdge;->fromInt(I)Lcom/facebook/yoga/YogaEdge;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, Lcom/facebook/yoga/i;->n0(Lcom/facebook/yoga/YogaEdge;F)V

    return-void
.end method

.method public setPositionType(Lcom/facebook/yoga/YogaPositionType;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->o0(Lcom/facebook/yoga/YogaPositionType;)V

    return-void
.end method

.method public setReactTag(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/facebook/react/uimanager/x;->mReactTag:I

    return-void
.end method

.method public final setRootTag(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/facebook/react/uimanager/x;->mRootTag:I

    return-void
.end method

.method public setShouldNotifyOnLayout(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/react/uimanager/x;->mShouldNotifyOnLayout:Z

    return-void
.end method

.method public setStyleAspectRatio(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->x(F)V

    return-void
.end method

.method public setStyleHeight(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->O(F)V

    return-void
.end method

.method public setStyleHeightAuto()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->P()V

    return-void
.end method

.method public setStyleHeightPercent(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->Q(F)V

    return-void
.end method

.method public setStyleMaxHeight(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->W(F)V

    return-void
.end method

.method public setStyleMaxHeightPercent(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->X(F)V

    return-void
.end method

.method public setStyleMaxWidth(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->Y(F)V

    return-void
.end method

.method public setStyleMaxWidthPercent(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->Z(F)V

    return-void
.end method

.method public setStyleMinHeight(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->c0(F)V

    return-void
.end method

.method public setStyleMinHeightPercent(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->d0(F)V

    return-void
.end method

.method public setStyleMinWidth(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->e0(F)V

    return-void
.end method

.method public setStyleMinWidthPercent(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->f0(F)V

    return-void
.end method

.method public setStyleWidth(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->p0(F)V

    return-void
.end method

.method public setStyleWidthAuto()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0}, Lcom/facebook/yoga/i;->q0()V

    return-void
.end method

.method public setStyleWidthPercent(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/x;->mYogaNode:Lcom/facebook/yoga/i;

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/i;->r0(F)V

    return-void
.end method

.method public setThemedContext(Lcom/facebook/react/uimanager/g0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/uimanager/x;->mThemedContext:Lcom/facebook/react/uimanager/g0;

    return-void
.end method

.method public final setViewClassName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/uimanager/x;->mViewClassName:Ljava/lang/String;

    return-void
.end method

.method public final shouldNotifyOnLayout()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/uimanager/x;->mShouldNotifyOnLayout:Z

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "["

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/facebook/react/uimanager/x;->mViewClassName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getReactTag()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final updateProperties(Lcom/facebook/react/uimanager/y;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/react/uimanager/v0;->f(Lcom/facebook/react/uimanager/w;Lcom/facebook/react/uimanager/y;)V

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->onAfterUpdateTransaction()V

    return-void
.end method
