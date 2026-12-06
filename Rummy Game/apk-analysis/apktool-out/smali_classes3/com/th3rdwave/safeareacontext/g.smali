.class public Lcom/th3rdwave/safeareacontext/g;
.super Ljava/lang/Object;
.source "SafeAreaViewLocalData.java"


# instance fields
.field private a:Lcom/th3rdwave/safeareacontext/a;

.field private b:Lcom/th3rdwave/safeareacontext/SafeAreaViewMode;

.field private c:Ljava/util/EnumSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/EnumSet<",
            "Lcom/th3rdwave/safeareacontext/SafeAreaViewEdges;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/th3rdwave/safeareacontext/a;Lcom/th3rdwave/safeareacontext/SafeAreaViewMode;Ljava/util/EnumSet;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/th3rdwave/safeareacontext/a;",
            "Lcom/th3rdwave/safeareacontext/SafeAreaViewMode;",
            "Ljava/util/EnumSet<",
            "Lcom/th3rdwave/safeareacontext/SafeAreaViewEdges;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/th3rdwave/safeareacontext/g;->a:Lcom/th3rdwave/safeareacontext/a;

    .line 3
    iput-object p2, p0, Lcom/th3rdwave/safeareacontext/g;->b:Lcom/th3rdwave/safeareacontext/SafeAreaViewMode;

    .line 4
    iput-object p3, p0, Lcom/th3rdwave/safeareacontext/g;->c:Ljava/util/EnumSet;

    return-void
.end method


# virtual methods
.method public a()Ljava/util/EnumSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/EnumSet<",
            "Lcom/th3rdwave/safeareacontext/SafeAreaViewEdges;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/th3rdwave/safeareacontext/g;->c:Ljava/util/EnumSet;

    return-object v0
.end method

.method public b()Lcom/th3rdwave/safeareacontext/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/th3rdwave/safeareacontext/g;->a:Lcom/th3rdwave/safeareacontext/a;

    return-object v0
.end method

.method public c()Lcom/th3rdwave/safeareacontext/SafeAreaViewMode;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/th3rdwave/safeareacontext/g;->b:Lcom/th3rdwave/safeareacontext/SafeAreaViewMode;

    return-object v0
.end method
