.class public final Llive/hms/video/sdk/models/j;
.super Ljava/lang/Object;
.source "HMSMessageRecipient.kt"


# instance fields
.field private a:Llive/hms/video/sdk/models/l;

.field private b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;"
        }
    .end annotation
.end field

.field private c:Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;


# direct methods
.method public constructor <init>(Llive/hms/video/sdk/models/l;Ljava/util/List;Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/l;",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;",
            "Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;",
            ")V"
        }
    .end annotation

    const-string v0, "recipientRoles"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "recipientType"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/models/j;->a:Llive/hms/video/sdk/models/l;

    .line 3
    iput-object p2, p0, Llive/hms/video/sdk/models/j;->b:Ljava/util/List;

    .line 4
    iput-object p3, p0, Llive/hms/video/sdk/models/j;->c:Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;

    return-void
.end method

.method public synthetic constructor <init>(Llive/hms/video/sdk/models/l;Ljava/util/List;Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;ILkotlin/u/d/g;)V
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    .line 5
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    .line 6
    sget-object p3, Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;->BROADCAST:Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;

    .line 7
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Llive/hms/video/sdk/models/j;-><init>(Llive/hms/video/sdk/models/l;Ljava/util/List;Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;)V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/sdk/models/l;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/j;->a:Llive/hms/video/sdk/models/l;

    return-object v0
.end method

.method public final b()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/j;->b:Ljava/util/List;

    return-object v0
.end method

.method public final c()Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/j;->c:Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;

    return-object v0
.end method

.method public final d(Llive/hms/video/sdk/models/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/j;->a:Llive/hms/video/sdk/models/l;

    return-void
.end method

.method public final e(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/j;->b:Ljava/util/List;

    return-void
.end method

.method public final f(Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/j;->c:Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;

    return-void
.end method
