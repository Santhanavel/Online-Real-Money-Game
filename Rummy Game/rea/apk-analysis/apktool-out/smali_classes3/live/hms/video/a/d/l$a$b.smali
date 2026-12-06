.class public final Llive/hms/video/a/d/l$a$b;
.super Llive/hms/video/a/d/l$a;
.source "WebrtcStats.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/a/d/l$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/a/d/l$a$b$a;
    }
.end annotation


# static fields
.field public static final h:Llive/hms/video/a/d/l$a$b$a;


# instance fields
.field private final a:Ljava/lang/Double;

.field private final b:Ljava/math/BigInteger;

.field private final c:Llive/hms/video/media/settings/f;

.field private final d:Ljava/lang/Number;

.field private final e:Ljava/lang/String;

.field private final f:Ljava/lang/Double;

.field private final g:Ljava/lang/Long;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Llive/hms/video/a/d/l$a$b$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Llive/hms/video/a/d/l$a$b$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Llive/hms/video/a/d/l$a$b;->h:Llive/hms/video/a/d/l$a$b$a;

    return-void
.end method

.method private constructor <init>(Ljava/lang/Double;Ljava/math/BigInteger;Llive/hms/video/media/settings/f;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/a/d/l$a;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/a/d/l$a$b;->a:Ljava/lang/Double;

    .line 3
    iput-object p2, p0, Llive/hms/video/a/d/l$a$b;->b:Ljava/math/BigInteger;

    .line 4
    iput-object p3, p0, Llive/hms/video/a/d/l$a$b;->c:Llive/hms/video/media/settings/f;

    .line 5
    iput-object p4, p0, Llive/hms/video/a/d/l$a$b;->d:Ljava/lang/Number;

    .line 6
    iput-object p5, p0, Llive/hms/video/a/d/l$a$b;->e:Ljava/lang/String;

    .line 7
    iput-object p6, p0, Llive/hms/video/a/d/l$a$b;->f:Ljava/lang/Double;

    .line 8
    iput-object p7, p0, Llive/hms/video/a/d/l$a$b;->g:Ljava/lang/Long;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Double;Ljava/math/BigInteger;Llive/hms/video/media/settings/f;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct/range {p0 .. p7}, Llive/hms/video/a/d/l$a$b;-><init>(Ljava/lang/Double;Ljava/math/BigInteger;Llive/hms/video/media/settings/f;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;)V

    return-void
.end method


# virtual methods
.method public a()Ljava/math/BigInteger;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/l$a$b;->b:Ljava/math/BigInteger;

    return-object v0
.end method

.method public b()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/l$a$b;->f:Ljava/lang/Double;

    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/l$a$b;->e:Ljava/lang/String;

    return-object v0
.end method

.method public final d()Ljava/lang/Number;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/l$a$b;->d:Ljava/lang/Number;

    return-object v0
.end method

.method public final e()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/l$a$b;->g:Ljava/lang/Long;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/a/d/l$a$b;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/a/d/l$a$b;

    iget-object v1, p0, Llive/hms/video/a/d/l$a$b;->a:Ljava/lang/Double;

    iget-object v3, p1, Llive/hms/video/a/d/l$a$b;->a:Ljava/lang/Double;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->a()Ljava/math/BigInteger;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/a/d/l$a$b;->a()Ljava/math/BigInteger;

    move-result-object v3

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Llive/hms/video/a/d/l$a$b;->c:Llive/hms/video/media/settings/f;

    iget-object v3, p1, Llive/hms/video/a/d/l$a$b;->c:Llive/hms/video/media/settings/f;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Llive/hms/video/a/d/l$a$b;->d:Ljava/lang/Number;

    iget-object v3, p1, Llive/hms/video/a/d/l$a$b;->d:Ljava/lang/Number;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/a/d/l$a$b;->c()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->b()Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/a/d/l$a$b;->b()Ljava/lang/Double;

    move-result-object v3

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Llive/hms/video/a/d/l$a$b;->g:Ljava/lang/Long;

    iget-object p1, p1, Llive/hms/video/a/d/l$a$b;->g:Ljava/lang/Long;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    return v2

    :cond_8
    return v0
.end method

.method public final f()Llive/hms/video/media/settings/f;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/l$a$b;->c:Llive/hms/video/media/settings/f;

    return-object v0
.end method

.method public final g()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/l$a$b;->a:Ljava/lang/Double;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Llive/hms/video/a/d/l$a$b;->a:Ljava/lang/Double;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->a()Ljava/math/BigInteger;

    move-result-object v2

    if-nez v2, :cond_1

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->a()Ljava/math/BigInteger;

    move-result-object v2

    invoke-virtual {v2}, Ljava/math/BigInteger;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Llive/hms/video/a/d/l$a$b;->c:Llive/hms/video/media/settings/f;

    if-nez v2, :cond_2

    const/4 v2, 0x0

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Llive/hms/video/media/settings/f;->hashCode()I

    move-result v2

    :goto_2
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Llive/hms/video/a/d/l$a$b;->d:Ljava/lang/Number;

    if-nez v2, :cond_3

    const/4 v2, 0x0

    goto :goto_3

    :cond_3
    invoke-virtual {v2}, Ljava/lang/Number;->hashCode()I

    move-result v2

    :goto_3
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->c()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_4

    const/4 v2, 0x0

    goto :goto_4

    :cond_4
    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->c()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_4
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->b()Ljava/lang/Double;

    move-result-object v2

    if-nez v2, :cond_5

    const/4 v2, 0x0

    goto :goto_5

    :cond_5
    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->b()Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_5
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Llive/hms/video/a/d/l$a$b;->g:Ljava/lang/Long;

    if-nez v2, :cond_6

    goto :goto_6

    :cond_6
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_6
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "LocalVideo(roundTripTime="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/a/d/l$a$b;->a:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", bytesTransported="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->a()Ljava/math/BigInteger;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", resolution="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/a/d/l$a$b;->c:Llive/hms/video/media/settings/f;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", frameRate="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/a/d/l$a$b;->d:Ljava/lang/Number;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", trackIdentifier="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", remoteTimestamp="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/a/d/l$a$b;->b()Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", packetsSent="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/a/d/l$a$b;->g:Ljava/lang/Long;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
