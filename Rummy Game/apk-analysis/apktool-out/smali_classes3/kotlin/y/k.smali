.class public final Lkotlin/y/k;
.super Ljava/lang/Object;
.source "Sequences.kt"

# interfaces
.implements Lkotlin/y/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlin/y/d<",
        "TR;>;"
    }
.end annotation


# instance fields
.field private final a:Lkotlin/y/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/y/d<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final b:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "TT;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/y/d;Lkotlin/u/c/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/y/d<",
            "+TT;>;",
            "Lkotlin/u/c/l<",
            "-TT;+TR;>;)V"
        }
    .end annotation

    const-string v0, "sequence"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "transformer"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lkotlin/y/k;->a:Lkotlin/y/d;

    iput-object p2, p0, Lkotlin/y/k;->b:Lkotlin/u/c/l;

    return-void
.end method

.method public static final synthetic b(Lkotlin/y/k;)Lkotlin/y/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lkotlin/y/k;->a:Lkotlin/y/d;

    return-object p0
.end method

.method public static final synthetic c(Lkotlin/y/k;)Lkotlin/u/c/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lkotlin/y/k;->b:Lkotlin/u/c/l;

    return-object p0
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TR;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/y/k$a;

    invoke-direct {v0, p0}, Lkotlin/y/k$a;-><init>(Lkotlin/y/k;)V

    return-object v0
.end method
