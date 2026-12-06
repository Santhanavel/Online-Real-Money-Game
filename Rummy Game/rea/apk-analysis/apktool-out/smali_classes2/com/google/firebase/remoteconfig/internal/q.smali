.class public Lcom/google/firebase/remoteconfig/internal/q;
.super Ljava/lang/Object;
.source "FirebaseRemoteConfigInfoImpl.java"

# interfaces
.implements Lcom/google/firebase/remoteconfig/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/remoteconfig/internal/q$b;
    }
.end annotation


# instance fields
.field private final a:J

.field private final b:I

.field private final c:Lcom/google/firebase/remoteconfig/q;


# direct methods
.method private constructor <init>(JILcom/google/firebase/remoteconfig/q;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lcom/google/firebase/remoteconfig/internal/q;->a:J

    .line 4
    iput p3, p0, Lcom/google/firebase/remoteconfig/internal/q;->b:I

    .line 5
    iput-object p4, p0, Lcom/google/firebase/remoteconfig/internal/q;->c:Lcom/google/firebase/remoteconfig/q;

    return-void
.end method

.method synthetic constructor <init>(JILcom/google/firebase/remoteconfig/q;Lcom/google/firebase/remoteconfig/internal/q$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/google/firebase/remoteconfig/internal/q;-><init>(JILcom/google/firebase/remoteconfig/q;)V

    return-void
.end method

.method static d()Lcom/google/firebase/remoteconfig/internal/q$b;
    .locals 2

    .line 1
    new-instance v0, Lcom/google/firebase/remoteconfig/internal/q$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/google/firebase/remoteconfig/internal/q$b;-><init>(Lcom/google/firebase/remoteconfig/internal/q$a;)V

    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/firebase/remoteconfig/internal/q;->b:I

    return v0
.end method

.method public b()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/firebase/remoteconfig/internal/q;->a:J

    return-wide v0
.end method

.method public c()Lcom/google/firebase/remoteconfig/q;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/remoteconfig/internal/q;->c:Lcom/google/firebase/remoteconfig/q;

    return-object v0
.end method
