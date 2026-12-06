.class public Lcom/facebook/drawee/backends/pipeline/h/a;
.super Ljava/lang/Object;
.source "DebugOverlayImageOriginColor.java"


# static fields
.field private static final a:Landroid/util/SparseIntArray;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Landroid/util/SparseIntArray;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Landroid/util/SparseIntArray;-><init>(I)V

    sput-object v0, Lcom/facebook/drawee/backends/pipeline/h/a;->a:Landroid/util/SparseIntArray;

    const/4 v2, 0x1

    const v3, -0x777778

    .line 2
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    .line 3
    sget-object v0, Lcom/facebook/drawee/backends/pipeline/h/a;->a:Landroid/util/SparseIntArray;

    const/4 v2, 0x2

    const/high16 v3, -0x10000

    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    .line 4
    sget-object v0, Lcom/facebook/drawee/backends/pipeline/h/a;->a:Landroid/util/SparseIntArray;

    const/4 v2, 0x3

    const/16 v3, -0x100

    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    .line 5
    sget-object v0, Lcom/facebook/drawee/backends/pipeline/h/a;->a:Landroid/util/SparseIntArray;

    const/4 v2, 0x4

    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    .line 6
    sget-object v0, Lcom/facebook/drawee/backends/pipeline/h/a;->a:Landroid/util/SparseIntArray;

    const/4 v2, 0x5

    const v3, -0xff0100

    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    .line 7
    sget-object v0, Lcom/facebook/drawee/backends/pipeline/h/a;->a:Landroid/util/SparseIntArray;

    const/4 v2, 0x6

    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    .line 8
    sget-object v0, Lcom/facebook/drawee/backends/pipeline/h/a;->a:Landroid/util/SparseIntArray;

    invoke-virtual {v0, v1, v3}, Landroid/util/SparseIntArray;->append(II)V

    return-void
.end method

.method public static a(I)I
    .locals 2

    .line 1
    sget-object v0, Lcom/facebook/drawee/backends/pipeline/h/a;->a:Landroid/util/SparseIntArray;

    const/4 v1, -0x1

    invoke-virtual {v0, p0, v1}, Landroid/util/SparseIntArray;->get(II)I

    move-result p0

    return p0
.end method
