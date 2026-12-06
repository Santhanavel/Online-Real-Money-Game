.class public Lkotlin/x/a;
.super Ljava/lang/Object;
.source "Progressions.kt"

# interfaces
.implements Ljava/lang/Iterable;
.implements Lkotlin/u/d/c0/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "Ljava/lang/Character;",
        ">;",
        "Lkotlin/u/d/c0/a;"
    }
.end annotation


# instance fields
.field private final a:C

.field private final b:C

.field private final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(CCI)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p3, :cond_1

    const/high16 v0, -0x80000000

    if-eq p3, v0, :cond_0

    .line 2
    iput-char p1, p0, Lkotlin/x/a;->a:C

    .line 3
    invoke-static {p1, p2, p3}, Lkotlin/internal/c;->b(III)I

    move-result p1

    int-to-char p1, p1

    iput-char p1, p0, Lkotlin/x/a;->b:C

    .line 4
    iput p3, p0, Lkotlin/x/a;->c:I

    return-void

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Step must be greater than Int.MIN_VALUE to avoid overflow on negation."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Step must be non-zero."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a()C
    .locals 1

    .line 1
    iget-char v0, p0, Lkotlin/x/a;->a:C

    return v0
.end method

.method public final b()C
    .locals 1

    .line 1
    iget-char v0, p0, Lkotlin/x/a;->b:C

    return v0
.end method

.method public d()Lkotlin/collections/l;
    .locals 4

    .line 1
    new-instance v0, Lkotlin/x/b;

    iget-char v1, p0, Lkotlin/x/a;->a:C

    iget-char v2, p0, Lkotlin/x/a;->b:C

    iget v3, p0, Lkotlin/x/a;->c:I

    invoke-direct {v0, v1, v2, v3}, Lkotlin/x/b;-><init>(CCI)V

    return-object v0
.end method

.method public bridge synthetic iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlin/x/a;->d()Lkotlin/collections/l;

    move-result-object v0

    return-object v0
.end method
