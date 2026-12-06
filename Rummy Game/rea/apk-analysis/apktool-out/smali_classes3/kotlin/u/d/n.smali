.class public abstract Lkotlin/u/d/n;
.super Lkotlin/u/d/p;
.source "MutablePropertyReference1.java"

# interfaces
.implements Lkotlin/reflect/e;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lkotlin/u/d/p;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method protected d()Lkotlin/reflect/a;
    .locals 0

    .line 1
    invoke-static {p0}, Lkotlin/u/d/y;->d(Lkotlin/u/d/n;)Lkotlin/reflect/e;

    return-object p0
.end method

.method public f()Lkotlin/reflect/g$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlin/u/d/t;->k()Lkotlin/reflect/h;

    move-result-object v0

    check-cast v0, Lkotlin/reflect/e;

    invoke-interface {v0}, Lkotlin/reflect/g;->f()Lkotlin/reflect/g$a;

    move-result-object v0

    return-object v0
.end method

.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lkotlin/reflect/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
