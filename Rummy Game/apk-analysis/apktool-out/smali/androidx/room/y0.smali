.class public final Landroidx/room/y0;
.super Ljava/lang/Object;
.source "RoomDatabase.kt"

# interfaces
.implements Lkotlin/t/g$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/room/y0$a;
    }
.end annotation


# static fields
.field public static final b:Landroidx/room/y0$a;


# instance fields
.field private final a:Lkotlin/t/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/room/y0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/room/y0$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Landroidx/room/y0;->b:Landroidx/room/y0$a;

    return-void
.end method


# virtual methods
.method public final d()Lkotlin/t/e;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/y0;->a:Lkotlin/t/e;

    return-object v0
.end method

.method public fold(Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lkotlin/u/c/p<",
            "-TR;-",
            "Lkotlin/t/g$b;",
            "+TR;>;)TR;"
        }
    .end annotation

    const-string v0, "operation"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p0, p1, p2}, Lkotlin/t/g$b$a;->a(Lkotlin/t/g$b;Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public get(Lkotlin/t/g$c;)Lkotlin/t/g$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lkotlin/t/g$b;",
            ">(",
            "Lkotlin/t/g$c<",
            "TE;>;)TE;"
        }
    .end annotation

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p0, p1}, Lkotlin/t/g$b$a;->b(Lkotlin/t/g$b;Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object p1

    return-object p1
.end method

.method public getKey()Lkotlin/t/g$c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/t/g$c<",
            "Landroidx/room/y0;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/room/y0;->b:Landroidx/room/y0$a;

    return-object v0
.end method

.method public minusKey(Lkotlin/t/g$c;)Lkotlin/t/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/g$c<",
            "*>;)",
            "Lkotlin/t/g;"
        }
    .end annotation

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p0, p1}, Lkotlin/t/g$b$a;->c(Lkotlin/t/g$b;Lkotlin/t/g$c;)Lkotlin/t/g;

    move-result-object p1

    return-object p1
.end method

.method public plus(Lkotlin/t/g;)Lkotlin/t/g;
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p0, p1}, Lkotlin/t/g$b$a;->d(Lkotlin/t/g$b;Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p1

    return-object p1
.end method
