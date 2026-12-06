.class final Lkotlin/t/g$a$a;
.super Lkotlin/u/d/m;
.source "CoroutineContext.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlin/t/g$a;->a(Lkotlin/t/g;Lkotlin/t/g;)Lkotlin/t/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/p<",
        "Lkotlin/t/g;",
        "Lkotlin/t/g$b;",
        "Lkotlin/t/g;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lkotlin/t/g$a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lkotlin/t/g$a$a;

    invoke-direct {v0}, Lkotlin/t/g$a$a;-><init>()V

    sput-object v0, Lkotlin/t/g$a$a;->a:Lkotlin/t/g$a$a;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    invoke-direct {p0, v0}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/t/g;Lkotlin/t/g$b;)Lkotlin/t/g;
    .locals 3

    const-string v0, "acc"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "element"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-interface {p2}, Lkotlin/t/g$b;->getKey()Lkotlin/t/g$c;

    move-result-object v0

    invoke-interface {p1, v0}, Lkotlin/t/g;->minusKey(Lkotlin/t/g$c;)Lkotlin/t/g;

    move-result-object p1

    .line 2
    sget-object v0, Lkotlin/t/h;->a:Lkotlin/t/h;

    if-ne p1, v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    sget-object v0, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    invoke-interface {p1, v0}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object v0

    check-cast v0, Lkotlin/t/e;

    if-nez v0, :cond_1

    .line 4
    new-instance v0, Lkotlin/t/c;

    invoke-direct {v0, p1, p2}, Lkotlin/t/c;-><init>(Lkotlin/t/g;Lkotlin/t/g$b;)V

    move-object p2, v0

    goto :goto_0

    .line 5
    :cond_1
    sget-object v1, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    invoke-interface {p1, v1}, Lkotlin/t/g;->minusKey(Lkotlin/t/g$c;)Lkotlin/t/g;

    move-result-object p1

    .line 6
    sget-object v1, Lkotlin/t/h;->a:Lkotlin/t/h;

    if-ne p1, v1, :cond_2

    new-instance p1, Lkotlin/t/c;

    invoke-direct {p1, p2, v0}, Lkotlin/t/c;-><init>(Lkotlin/t/g;Lkotlin/t/g$b;)V

    move-object p2, p1

    goto :goto_0

    .line 7
    :cond_2
    new-instance v1, Lkotlin/t/c;

    new-instance v2, Lkotlin/t/c;

    invoke-direct {v2, p1, p2}, Lkotlin/t/c;-><init>(Lkotlin/t/g;Lkotlin/t/g$b;)V

    invoke-direct {v1, v2, v0}, Lkotlin/t/c;-><init>(Lkotlin/t/g;Lkotlin/t/g$b;)V

    move-object p2, v1

    :goto_0
    return-object p2
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/t/g;

    check-cast p2, Lkotlin/t/g$b;

    invoke-virtual {p0, p1, p2}, Lkotlin/t/g$a$a;->a(Lkotlin/t/g;Lkotlin/t/g$b;)Lkotlin/t/g;

    move-result-object p1

    return-object p1
.end method
