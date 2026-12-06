.class public abstract enum Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;
.super Ljava/lang/Enum;
.source "SearchBarView.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/swmansion/rnscreens/SearchBarView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "SearchBarInputTypes"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$TEXT;,
        Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$PHONE;,
        Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$NUMBER;,
        Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$EMAIL;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

.field public static final enum EMAIL:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

.field public static final enum NUMBER:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

.field public static final enum PHONE:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

.field public static final enum TEXT:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v0, 0x4

    new-array v0, v0, [Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    new-instance v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$TEXT;

    const-string v2, "TEXT"

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$TEXT;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;->TEXT:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    aput-object v1, v0, v3

    new-instance v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$PHONE;

    const-string v2, "PHONE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$PHONE;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;->PHONE:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    aput-object v1, v0, v3

    new-instance v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$NUMBER;

    const-string v2, "NUMBER"

    const/4 v3, 0x2

    invoke-direct {v1, v2, v3}, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$NUMBER;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;->NUMBER:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    aput-object v1, v0, v3

    new-instance v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$EMAIL;

    const-string v2, "EMAIL"

    const/4 v3, 0x3

    invoke-direct {v1, v2, v3}, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes$EMAIL;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;->EMAIL:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    aput-object v1, v0, v3

    sput-object v0, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;->$VALUES:[Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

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

.method public synthetic constructor <init>(Ljava/lang/String;ILkotlin/u/d/g;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;
    .locals 1

    const-class v0, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    return-object p0
.end method

.method public static values()[Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;
    .locals 1

    sget-object v0, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;->$VALUES:[Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    invoke-virtual {v0}, [Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    return-object v0
.end method


# virtual methods
.method public abstract toAndroidInputType(Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;)I
.end method
