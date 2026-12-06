.class public final Lkotlin/y/j$a;
.super Ljava/lang/Object;
.source "Iterables.kt"

# interfaces
.implements Ljava/lang/Iterable;
.implements Lkotlin/u/d/c0/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlin/y/j;->c(Lkotlin/y/d;)Ljava/lang/Iterable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "TT;>;",
        "Lkotlin/u/d/c0/a;"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlin/y/d;


# direct methods
.method public constructor <init>(Lkotlin/y/d;)V
    .locals 0

    iput-object p1, p0, Lkotlin/y/j$a;->a:Lkotlin/y/d;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lkotlin/y/j$a;->a:Lkotlin/y/d;

    invoke-interface {v0}, Lkotlin/y/d;->iterator()Ljava/util/Iterator;

    move-result-object v0

    return-object v0
.end method
