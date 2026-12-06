.class public final Lcom/google/android/gms/internal/measurement/eb;
.super Ljava/util/AbstractList;
.source "com.google.android.gms:play-services-measurement-base@@21.0.0"

# interfaces
.implements Ljava/util/RandomAccess;
.implements Lcom/google/android/gms/internal/measurement/e9;


# instance fields
.field private final a:Lcom/google/android/gms/internal/measurement/e9;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/measurement/e9;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractList;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/eb;->a:Lcom/google/android/gms/internal/measurement/e9;

    return-void
.end method

.method static bridge synthetic a(Lcom/google/android/gms/internal/measurement/eb;)Lcom/google/android/gms/internal/measurement/e9;
    .locals 0

    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/eb;->a:Lcom/google/android/gms/internal/measurement/e9;

    return-object p0
.end method


# virtual methods
.method public final N(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/eb;->a:Lcom/google/android/gms/internal/measurement/e9;

    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/measurement/e9;->N(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final Y(Lcom/google/android/gms/internal/measurement/w7;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final f()Lcom/google/android/gms/internal/measurement/e9;
    .locals 0

    return-object p0
.end method

.method public final g()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/eb;->a:Lcom/google/android/gms/internal/measurement/e9;

    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/e9;->g()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic get(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/eb;->a:Lcom/google/android/gms/internal/measurement/e9;

    check-cast v0, Lcom/google/android/gms/internal/measurement/d9;

    .line 1
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/measurement/d9;->b(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/db;

    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/measurement/db;-><init>(Lcom/google/android/gms/internal/measurement/eb;)V

    return-object v0
.end method

.method public final listIterator(I)Ljava/util/ListIterator;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/cb;

    invoke-direct {v0, p0, p1}, Lcom/google/android/gms/internal/measurement/cb;-><init>(Lcom/google/android/gms/internal/measurement/eb;I)V

    return-object v0
.end method

.method public final size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/eb;->a:Lcom/google/android/gms/internal/measurement/e9;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method
