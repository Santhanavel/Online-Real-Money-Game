.class Landroidx/loader/a/b$c;
.super Landroidx/lifecycle/y;
.source "LoaderManagerImpl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/loader/a/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "c"
.end annotation


# static fields
.field private static final e:Landroidx/lifecycle/z$b;


# instance fields
.field private c:Lu/b/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lu/b/h<",
            "Landroidx/loader/a/b$a;",
            ">;"
        }
    .end annotation
.end field

.field private d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/loader/a/b$c$a;

    invoke-direct {v0}, Landroidx/loader/a/b$c$a;-><init>()V

    sput-object v0, Landroidx/loader/a/b$c;->e:Landroidx/lifecycle/z$b;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/y;-><init>()V

    .line 2
    new-instance v0, Lu/b/h;

    invoke-direct {v0}, Lu/b/h;-><init>()V

    iput-object v0, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Landroidx/loader/a/b$c;->d:Z

    return-void
.end method

.method static h(Landroidx/lifecycle/a0;)Landroidx/loader/a/b$c;
    .locals 2

    .line 1
    new-instance v0, Landroidx/lifecycle/z;

    sget-object v1, Landroidx/loader/a/b$c;->e:Landroidx/lifecycle/z$b;

    invoke-direct {v0, p0, v1}, Landroidx/lifecycle/z;-><init>(Landroidx/lifecycle/a0;Landroidx/lifecycle/z$b;)V

    const-class p0, Landroidx/loader/a/b$c;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/z;->a(Ljava/lang/Class;)Landroidx/lifecycle/y;

    move-result-object p0

    check-cast p0, Landroidx/loader/a/b$c;

    return-object p0
.end method


# virtual methods
.method protected d()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/y;->d()V

    .line 2
    iget-object v0, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    invoke-virtual {v0}, Lu/b/h;->j()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 3
    iget-object v2, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    invoke-virtual {v2, v1}, Lu/b/h;->k(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/loader/a/b$a;

    const/4 v3, 0x1

    .line 4
    invoke-virtual {v2, v3}, Landroidx/loader/a/b$a;->o(Z)Landroidx/loader/content/c;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    invoke-virtual {v0}, Lu/b/h;->b()V

    return-void
.end method

.method public f(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    invoke-virtual {v0}, Lu/b/h;->j()I

    move-result v0

    if-lez v0, :cond_0

    .line 2
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v0, "Loaders:"

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    .line 4
    :goto_0
    iget-object v2, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    invoke-virtual {v2}, Lu/b/h;->j()I

    move-result v2

    if-ge v1, v2, :cond_0

    .line 5
    iget-object v2, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    invoke-virtual {v2, v1}, Lu/b/h;->k(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/loader/a/b$a;

    .line 6
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v3, "  #"

    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-object v3, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    invoke-virtual {v3, v1}, Lu/b/h;->h(I)I

    move-result v3

    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(I)V

    const-string v3, ": "

    .line 7
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {v2}, Landroidx/loader/a/b$a;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v2, v0, p2, p3, p4}, Landroidx/loader/a/b$a;->p(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method g()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Landroidx/loader/a/b$c;->d:Z

    return-void
.end method

.method i(I)Landroidx/loader/a/b$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I)",
            "Landroidx/loader/a/b$a<",
            "TD;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    invoke-virtual {v0, p1}, Lu/b/h;->e(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/loader/a/b$a;

    return-object p1
.end method

.method j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/loader/a/b$c;->d:Z

    return v0
.end method

.method k()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    invoke-virtual {v0}, Lu/b/h;->j()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 2
    iget-object v2, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    invoke-virtual {v2, v1}, Lu/b/h;->k(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/loader/a/b$a;

    .line 3
    invoke-virtual {v2}, Landroidx/loader/a/b$a;->r()V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method l(ILandroidx/loader/a/b$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/loader/a/b$c;->c:Lu/b/h;

    invoke-virtual {v0, p1, p2}, Lu/b/h;->i(ILjava/lang/Object;)V

    return-void
.end method

.method m()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/loader/a/b$c;->d:Z

    return-void
.end method
