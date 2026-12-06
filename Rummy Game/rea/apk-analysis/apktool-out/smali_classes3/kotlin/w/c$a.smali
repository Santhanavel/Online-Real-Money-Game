.class public final Lkotlin/w/c$a;
.super Lkotlin/w/c;
.source "Random.kt"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlin/w/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkotlin/w/c;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Lkotlin/w/c$a;-><init>()V

    return-void
.end method


# virtual methods
.method public b()I
    .locals 1

    .line 1
    invoke-static {}, Lkotlin/w/c;->a()Lkotlin/w/c;

    move-result-object v0

    invoke-virtual {v0}, Lkotlin/w/c;->b()I

    move-result v0

    return v0
.end method

.method public c(I)I
    .locals 1

    .line 1
    invoke-static {}, Lkotlin/w/c;->a()Lkotlin/w/c;

    move-result-object v0

    invoke-virtual {v0, p1}, Lkotlin/w/c;->c(I)I

    move-result p1

    return p1
.end method
