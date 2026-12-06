.class public final enum Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;
.super Ljava/lang/Enum;
.source "SearchBarView.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/swmansion/rnscreens/SearchBarView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "SearchBarAutoCapitalize"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

.field public static final enum CHARACTERS:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

.field public static final enum NONE:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

.field public static final enum SENTENCES:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

.field public static final enum WORDS:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v0, 0x4

    new-array v0, v0, [Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    new-instance v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    const-string v2, "NONE"

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;->NONE:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    aput-object v1, v0, v3

    new-instance v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    const-string v2, "WORDS"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;->WORDS:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    aput-object v1, v0, v3

    new-instance v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    const-string v2, "SENTENCES"

    const/4 v3, 0x2

    invoke-direct {v1, v2, v3}, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;->SENTENCES:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    aput-object v1, v0, v3

    new-instance v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    const-string v2, "CHARACTERS"

    const/4 v3, 0x3

    invoke-direct {v1, v2, v3}, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;->CHARACTERS:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    aput-object v1, v0, v3

    sput-object v0, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;->$VALUES:[Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;
    .locals 1

    const-class v0, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    return-object p0
.end method

.method public static values()[Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;
    .locals 1

    sget-object v0, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;->$VALUES:[Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    invoke-virtual {v0}, [Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    return-object v0
.end method
