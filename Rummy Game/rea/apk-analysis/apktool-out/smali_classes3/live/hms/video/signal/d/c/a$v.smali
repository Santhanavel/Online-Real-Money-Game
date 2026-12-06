.class public final Llive/hms/video/signal/d/c/a$v;
.super Llive/hms/video/signal/d/c/a;
.source "HMSParams.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/signal/d/c/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "v"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/signal/d/c/a$v$a;
    }
.end annotation


# static fields
.field public static final d:Llive/hms/video/signal/d/c/a$v$a;


# instance fields
.field private final b:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "target"
    .end annotation
.end field

.field private final c:Llive/hms/video/connection/models/b;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "candidate"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Llive/hms/video/signal/d/c/a$v$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Llive/hms/video/signal/d/c/a$v$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Llive/hms/video/signal/d/c/a$v;->d:Llive/hms/video/signal/d/c/a$v$a;

    return-void
.end method

.method public constructor <init>(ILlive/hms/video/connection/models/b;)V
    .locals 1

    const-string v0, "candidate"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Llive/hms/video/signal/d/c/a;-><init>(Lkotlin/u/d/g;)V

    .line 2
    iput p1, p0, Llive/hms/video/signal/d/c/a$v;->b:I

    .line 3
    iput-object p2, p0, Llive/hms/video/signal/d/c/a$v;->c:Llive/hms/video/connection/models/b;

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/connection/models/c;
    .locals 4

    .line 1
    new-instance v0, Llive/hms/video/connection/models/c;

    iget-object v1, p0, Llive/hms/video/signal/d/c/a$v;->c:Llive/hms/video/connection/models/b;

    sget-object v2, Llive/hms/video/connection/models/HMSConnectionRole;->Companion:Llive/hms/video/connection/models/HMSConnectionRole$a;

    iget v3, p0, Llive/hms/video/signal/d/c/a$v;->b:I

    invoke-virtual {v2, v3}, Llive/hms/video/connection/models/HMSConnectionRole$a;->a(I)Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Llive/hms/video/connection/models/c;-><init>(Llive/hms/video/connection/models/b;Llive/hms/video/connection/models/HMSConnectionRole;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/signal/d/c/a$v;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/signal/d/c/a$v;

    iget v1, p0, Llive/hms/video/signal/d/c/a$v;->b:I

    iget v3, p1, Llive/hms/video/signal/d/c/a$v;->b:I

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Llive/hms/video/signal/d/c/a$v;->c:Llive/hms/video/connection/models/b;

    iget-object p1, p1, Llive/hms/video/signal/d/c/a$v;->c:Llive/hms/video/connection/models/b;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public hashCode()I
    .locals 2

    iget v0, p0, Llive/hms/video/signal/d/c/a$v;->b:I

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/signal/d/c/a$v;->c:Llive/hms/video/connection/models/b;

    invoke-virtual {v1}, Llive/hms/video/connection/models/b;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Trickle(target="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Llive/hms/video/signal/d/c/a$v;->b:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", candidate="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/signal/d/c/a$v;->c:Llive/hms/video/connection/models/b;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
