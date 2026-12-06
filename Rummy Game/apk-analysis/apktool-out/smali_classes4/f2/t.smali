.class public final Lf2/t;
.super Lkotlin/collections/b;
.source "Options.kt"

# interfaces
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf2/t$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/collections/b<",
        "Lf2/i;",
        ">;",
        "Ljava/util/RandomAccess;"
    }
.end annotation


# static fields
.field public static final d:Lf2/t$a;


# instance fields
.field private final b:[Lf2/i;

.field private final c:[I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lf2/t$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lf2/t$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lf2/t;->d:Lf2/t$a;

    return-void
.end method

.method private constructor <init>([Lf2/i;[I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lkotlin/collections/b;-><init>()V

    iput-object p1, p0, Lf2/t;->b:[Lf2/i;

    iput-object p2, p0, Lf2/t;->c:[I

    return-void
.end method

.method public synthetic constructor <init>([Lf2/i;[ILkotlin/u/d/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lf2/t;-><init>([Lf2/i;[I)V

    return-void
.end method

.method public static final varargs k([Lf2/i;)Lf2/t;
    .locals 1

    sget-object v0, Lf2/t;->d:Lf2/t$a;

    invoke-virtual {v0, p0}, Lf2/t$a;->d([Lf2/i;)Lf2/t;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/t;->b:[Lf2/i;

    array-length v0, v0

    return v0
.end method

.method public bridge b(Lf2/i;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lkotlin/collections/a;->contains(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lf2/i;

    if-eqz v0, :cond_0

    check-cast p1, Lf2/i;

    invoke-virtual {p0, p1}, Lf2/t;->b(Lf2/i;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public d(I)Lf2/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/t;->b:[Lf2/i;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public final e()[Lf2/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/t;->b:[Lf2/i;

    return-object v0
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lf2/t;->d(I)Lf2/i;

    move-result-object p1

    return-object p1
.end method

.method public final h()[I
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/t;->c:[I

    return-object v0
.end method

.method public bridge i(Lf2/i;)I
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lkotlin/collections/b;->indexOf(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public final bridge indexOf(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lf2/i;

    if-eqz v0, :cond_0

    check-cast p1, Lf2/i;

    invoke-virtual {p0, p1}, Lf2/t;->i(Lf2/i;)I

    move-result p1

    return p1

    :cond_0
    const/4 p1, -0x1

    return p1
.end method

.method public bridge j(Lf2/i;)I
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lkotlin/collections/b;->lastIndexOf(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public final bridge lastIndexOf(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lf2/i;

    if-eqz v0, :cond_0

    check-cast p1, Lf2/i;

    invoke-virtual {p0, p1}, Lf2/t;->j(Lf2/i;)I

    move-result p1

    return p1

    :cond_0
    const/4 p1, -0x1

    return p1
.end method
