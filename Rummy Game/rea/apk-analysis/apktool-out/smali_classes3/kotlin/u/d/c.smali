.class public abstract Lkotlin/u/d/c;
.super Ljava/lang/Object;
.source "CallableReference.java"

# interfaces
.implements Lkotlin/reflect/a;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlin/u/d/c$a;
    }
.end annotation


# static fields
.field public static final g:Ljava/lang/Object;


# instance fields
.field private transient a:Lkotlin/reflect/a;

.field protected final b:Ljava/lang/Object;

.field private final c:Ljava/lang/Class;

.field private final d:Ljava/lang/String;

.field private final e:Ljava/lang/String;

.field private final f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lkotlin/u/d/c$a;->a()Lkotlin/u/d/c$a;

    move-result-object v0

    sput-object v0, Lkotlin/u/d/c;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lkotlin/u/d/c;->g:Ljava/lang/Object;

    invoke-direct {p0, v0}, Lkotlin/u/d/c;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method protected constructor <init>(Ljava/lang/Object;)V
    .locals 6

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    .line 2
    invoke-direct/range {v0 .. v5}, Lkotlin/u/d/c;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method protected constructor <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lkotlin/u/d/c;->b:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, Lkotlin/u/d/c;->c:Ljava/lang/Class;

    .line 6
    iput-object p3, p0, Lkotlin/u/d/c;->d:Ljava/lang/String;

    .line 7
    iput-object p4, p0, Lkotlin/u/d/c;->e:Ljava/lang/String;

    .line 8
    iput-boolean p5, p0, Lkotlin/u/d/c;->f:Z

    return-void
.end method


# virtual methods
.method public varargs a([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlin/u/d/c;->i()Lkotlin/reflect/a;

    move-result-object v0

    invoke-interface {v0, p1}, Lkotlin/reflect/a;->a([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public b()Lkotlin/reflect/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlin/u/d/c;->a:Lkotlin/reflect/a;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lkotlin/u/d/c;->d()Lkotlin/reflect/a;

    move-result-object v0

    .line 3
    iput-object v0, p0, Lkotlin/u/d/c;->a:Lkotlin/reflect/a;

    :cond_0
    return-object v0
.end method

.method protected abstract d()Lkotlin/reflect/a;
.end method

.method public g()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlin/u/d/c;->b:Ljava/lang/Object;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlin/u/d/c;->d:Ljava/lang/String;

    return-object v0
.end method

.method public h()Lkotlin/reflect/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lkotlin/u/d/c;->c:Ljava/lang/Class;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-boolean v1, p0, Lkotlin/u/d/c;->f:Z

    if-eqz v1, :cond_1

    invoke-static {v0}, Lkotlin/u/d/y;->c(Ljava/lang/Class;)Lkotlin/reflect/c;

    move-result-object v0

    goto :goto_0

    :cond_1
    invoke-static {v0}, Lkotlin/u/d/y;->b(Ljava/lang/Class;)Lkotlin/reflect/b;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method protected i()Lkotlin/reflect/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlin/u/d/c;->b()Lkotlin/reflect/a;

    move-result-object v0

    if-eq v0, p0, :cond_0

    return-object v0

    .line 2
    :cond_0
    new-instance v0, Lkotlin/u/b;

    invoke-direct {v0}, Lkotlin/u/b;-><init>()V

    throw v0
.end method

.method public j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlin/u/d/c;->e:Ljava/lang/String;

    return-object v0
.end method
