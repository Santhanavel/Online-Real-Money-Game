.class public final Lcom/google/android/gms/common/api/internal/k2;
.super Lp1/c/a/c/e/b/d;
.source "com.google.android.gms:play-services-base@@18.0.1"

# interfaces
.implements Lcom/google/android/gms/common/api/d$b;
.implements Lcom/google/android/gms/common/api/d$c;


# static fields
.field private static final h:Lcom/google/android/gms/common/api/a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/common/api/a$a<",
            "+",
            "Lp1/c/a/c/e/g;",
            "Lp1/c/a/c/e/a;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroid/os/Handler;

.field private final c:Lcom/google/android/gms/common/api/a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/common/api/a$a<",
            "+",
            "Lp1/c/a/c/e/g;",
            "Lp1/c/a/c/e/a;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/google/android/gms/common/api/Scope;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Lcom/google/android/gms/common/internal/e;

.field private f:Lp1/c/a/c/e/g;

.field private g:Lcom/google/android/gms/common/api/internal/j2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lp1/c/a/c/e/f;->c:Lcom/google/android/gms/common/api/a$a;

    sput-object v0, Lcom/google/android/gms/common/api/internal/k2;->h:Lcom/google/android/gms/common/api/a$a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;Lcom/google/android/gms/common/internal/e;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/common/api/internal/k2;->h:Lcom/google/android/gms/common/api/a$a;

    invoke-direct {p0}, Lp1/c/a/c/e/b/d;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/common/api/internal/k2;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/google/android/gms/common/api/internal/k2;->b:Landroid/os/Handler;

    const-string p1, "ClientSettings must not be null"

    .line 2
    invoke-static {p3, p1}, Lcom/google/android/gms/common/internal/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object p1, p3

    check-cast p1, Lcom/google/android/gms/common/internal/e;

    iput-object p1, p0, Lcom/google/android/gms/common/api/internal/k2;->e:Lcom/google/android/gms/common/internal/e;

    invoke-virtual {p3}, Lcom/google/android/gms/common/internal/e;->g()Ljava/util/Set;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/common/api/internal/k2;->d:Ljava/util/Set;

    iput-object v0, p0, Lcom/google/android/gms/common/api/internal/k2;->c:Lcom/google/android/gms/common/api/a$a;

    return-void
.end method

.method static bridge synthetic Y0(Lcom/google/android/gms/common/api/internal/k2;Lp1/c/a/c/e/b/l;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lp1/c/a/c/e/b/l;->G()Lcom/google/android/gms/common/b;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/google/android/gms/common/b;->a0()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 3
    invoke-virtual {p1}, Lp1/c/a/c/e/b/l;->H()Lcom/google/android/gms/common/internal/x0;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/gms/common/internal/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p1, Lcom/google/android/gms/common/internal/x0;

    .line 4
    invoke-virtual {p1}, Lcom/google/android/gms/common/internal/x0;->G()Lcom/google/android/gms/common/b;

    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/gms/common/b;->a0()Z

    move-result v1

    if-nez v1, :cond_0

    .line 6
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    new-instance v1, Ljava/lang/Exception;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "Sign-in succeeded with resolve account failure: "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "SignInCoordinator"

    invoke-static {v2, p1, v1}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object p1, p0, Lcom/google/android/gms/common/api/internal/k2;->g:Lcom/google/android/gms/common/api/internal/j2;

    .line 7
    invoke-interface {p1, v0}, Lcom/google/android/gms/common/api/internal/j2;->b(Lcom/google/android/gms/common/b;)V

    iget-object p0, p0, Lcom/google/android/gms/common/api/internal/k2;->f:Lp1/c/a/c/e/g;

    .line 8
    invoke-interface {p0}, Lcom/google/android/gms/common/api/a$f;->b()V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/k2;->g:Lcom/google/android/gms/common/api/internal/j2;

    .line 9
    invoke-virtual {p1}, Lcom/google/android/gms/common/internal/x0;->H()Lcom/google/android/gms/common/internal/k;

    move-result-object p1

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/k2;->d:Ljava/util/Set;

    invoke-interface {v0, p1, v1}, Lcom/google/android/gms/common/api/internal/j2;->c(Lcom/google/android/gms/common/internal/k;Ljava/util/Set;)V

    goto :goto_0

    .line 10
    :cond_1
    iget-object p1, p0, Lcom/google/android/gms/common/api/internal/k2;->g:Lcom/google/android/gms/common/api/internal/j2;

    .line 11
    invoke-interface {p1, v0}, Lcom/google/android/gms/common/api/internal/j2;->b(Lcom/google/android/gms/common/b;)V

    .line 12
    :goto_0
    iget-object p0, p0, Lcom/google/android/gms/common/api/internal/k2;->f:Lp1/c/a/c/e/g;

    .line 13
    invoke-interface {p0}, Lcom/google/android/gms/common/api/a$f;->b()V

    return-void
.end method

.method static bridge synthetic x0(Lcom/google/android/gms/common/api/internal/k2;)Lcom/google/android/gms/common/api/internal/j2;
    .locals 0

    iget-object p0, p0, Lcom/google/android/gms/common/api/internal/k2;->g:Lcom/google/android/gms/common/api/internal/j2;

    return-object p0
.end method


# virtual methods
.method public final U(Lp1/c/a/c/e/b/l;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/k2;->b:Landroid/os/Handler;

    new-instance v1, Lcom/google/android/gms/common/api/internal/i2;

    invoke-direct {v1, p0, p1}, Lcom/google/android/gms/common/api/internal/i2;-><init>(Lcom/google/android/gms/common/api/internal/k2;Lp1/c/a/c/e/b/l;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final c1(Lcom/google/android/gms/common/api/internal/j2;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/k2;->f:Lp1/c/a/c/e/g;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/google/android/gms/common/api/a$f;->b()V

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/k2;->e:Lcom/google/android/gms/common/internal/e;

    .line 2
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/internal/e;->l(Ljava/lang/Integer;)V

    iget-object v2, p0, Lcom/google/android/gms/common/api/internal/k2;->c:Lcom/google/android/gms/common/api/a$a;

    iget-object v3, p0, Lcom/google/android/gms/common/api/internal/k2;->a:Landroid/content/Context;

    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/k2;->b:Landroid/os/Handler;

    .line 3
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v4

    iget-object v5, p0, Lcom/google/android/gms/common/api/internal/k2;->e:Lcom/google/android/gms/common/internal/e;

    .line 4
    invoke-virtual {v5}, Lcom/google/android/gms/common/internal/e;->h()Lp1/c/a/c/e/a;

    move-result-object v6

    move-object v7, p0

    move-object v8, p0

    .line 5
    invoke-virtual/range {v2 .. v8}, Lcom/google/android/gms/common/api/a$a;->c(Landroid/content/Context;Landroid/os/Looper;Lcom/google/android/gms/common/internal/e;Ljava/lang/Object;Lcom/google/android/gms/common/api/d$b;Lcom/google/android/gms/common/api/d$c;)Lcom/google/android/gms/common/api/a$f;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/common/api/internal/k2;->f:Lp1/c/a/c/e/g;

    iput-object p1, p0, Lcom/google/android/gms/common/api/internal/k2;->g:Lcom/google/android/gms/common/api/internal/j2;

    iget-object p1, p0, Lcom/google/android/gms/common/api/internal/k2;->d:Ljava/util/Set;

    if-eqz p1, :cond_2

    .line 6
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    .line 7
    :cond_1
    iget-object p1, p0, Lcom/google/android/gms/common/api/internal/k2;->f:Lp1/c/a/c/e/g;

    .line 8
    invoke-interface {p1}, Lp1/c/a/c/e/g;->t()V

    return-void

    .line 9
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/google/android/gms/common/api/internal/k2;->b:Landroid/os/Handler;

    new-instance v0, Lcom/google/android/gms/common/api/internal/h2;

    invoke-direct {v0, p0}, Lcom/google/android/gms/common/api/internal/h2;-><init>(Lcom/google/android/gms/common/api/internal/k2;)V

    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final f1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/k2;->f:Lp1/c/a/c/e/g;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/google/android/gms/common/api/a$f;->b()V

    :cond_0
    return-void
.end method

.method public final j(I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/google/android/gms/common/api/internal/k2;->f:Lp1/c/a/c/e/g;

    invoke-interface {p1}, Lcom/google/android/gms/common/api/a$f;->b()V

    return-void
.end method

.method public final k(Lcom/google/android/gms/common/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/k2;->g:Lcom/google/android/gms/common/api/internal/j2;

    invoke-interface {v0, p1}, Lcom/google/android/gms/common/api/internal/j2;->b(Lcom/google/android/gms/common/b;)V

    return-void
.end method

.method public final m(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/google/android/gms/common/api/internal/k2;->f:Lp1/c/a/c/e/g;

    invoke-interface {p1, p0}, Lp1/c/a/c/e/g;->l(Lp1/c/a/c/e/b/f;)V

    return-void
.end method
