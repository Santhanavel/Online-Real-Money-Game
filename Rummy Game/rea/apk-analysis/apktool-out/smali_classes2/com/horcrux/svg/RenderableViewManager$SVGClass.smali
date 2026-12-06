.class final enum Lcom/horcrux/svg/RenderableViewManager$SVGClass;
.super Ljava/lang/Enum;
.source "RenderableViewManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/horcrux/svg/RenderableViewManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401a
    name = "SVGClass"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/horcrux/svg/RenderableViewManager$SVGClass;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGCircle:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGClipPath:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGDefs:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGEllipse:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGForeignObject:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGGroup:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGImage:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGLine:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGLinearGradient:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGMarker:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGMask:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGPath:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGPattern:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGRadialGradient:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGRect:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGSymbol:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGTSpan:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGText:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGTextPath:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

.field public static final enum RNSVGUse:Lcom/horcrux/svg/RenderableViewManager$SVGClass;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGGroup"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGGroup:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 2
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGPath"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGPath:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 3
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGText"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGText:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 4
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGTSpan"

    const/4 v5, 0x3

    invoke-direct {v0, v1, v5}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGTSpan:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 5
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGTextPath"

    const/4 v6, 0x4

    invoke-direct {v0, v1, v6}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGTextPath:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 6
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGImage"

    const/4 v7, 0x5

    invoke-direct {v0, v1, v7}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGImage:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 7
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGCircle"

    const/4 v8, 0x6

    invoke-direct {v0, v1, v8}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGCircle:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 8
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGEllipse"

    const/4 v9, 0x7

    invoke-direct {v0, v1, v9}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGEllipse:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 9
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGLine"

    const/16 v10, 0x8

    invoke-direct {v0, v1, v10}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGLine:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 10
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGRect"

    const/16 v11, 0x9

    invoke-direct {v0, v1, v11}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGRect:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 11
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGClipPath"

    const/16 v12, 0xa

    invoke-direct {v0, v1, v12}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGClipPath:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 12
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGDefs"

    const/16 v13, 0xb

    invoke-direct {v0, v1, v13}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGDefs:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 13
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGUse"

    const/16 v14, 0xc

    invoke-direct {v0, v1, v14}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGUse:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 14
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGSymbol"

    const/16 v15, 0xd

    invoke-direct {v0, v1, v15}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGSymbol:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 15
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGLinearGradient"

    const/16 v15, 0xe

    invoke-direct {v0, v1, v15}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGLinearGradient:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 16
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGRadialGradient"

    const/16 v15, 0xf

    invoke-direct {v0, v1, v15}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGRadialGradient:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 17
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGPattern"

    const/16 v15, 0x10

    invoke-direct {v0, v1, v15}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGPattern:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 18
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGMask"

    const/16 v15, 0x11

    invoke-direct {v0, v1, v15}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGMask:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 19
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGMarker"

    const/16 v15, 0x12

    invoke-direct {v0, v1, v15}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGMarker:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 20
    new-instance v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const-string v1, "RNSVGForeignObject"

    const/16 v15, 0x13

    invoke-direct {v0, v1, v15}, Lcom/horcrux/svg/RenderableViewManager$SVGClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGForeignObject:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const/16 v1, 0x14

    new-array v1, v1, [Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    .line 21
    sget-object v16, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGGroup:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v16, v1, v2

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGPath:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v3

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGText:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v4

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGTSpan:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v5

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGTextPath:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v6

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGImage:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v7

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGCircle:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v8

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGEllipse:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v9

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGLine:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v10

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGRect:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v11

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGClipPath:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v12

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGDefs:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v13

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGUse:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    aput-object v2, v1, v14

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGSymbol:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const/16 v3, 0xd

    aput-object v2, v1, v3

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGLinearGradient:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const/16 v3, 0xe

    aput-object v2, v1, v3

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGRadialGradient:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const/16 v3, 0xf

    aput-object v2, v1, v3

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGPattern:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const/16 v3, 0x10

    aput-object v2, v1, v3

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGMask:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const/16 v3, 0x11

    aput-object v2, v1, v3

    sget-object v2, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGMarker:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    const/16 v3, 0x12

    aput-object v2, v1, v3

    aput-object v0, v1, v15

    sput-object v1, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->$VALUES:[Lcom/horcrux/svg/RenderableViewManager$SVGClass;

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

.method public static valueOf(Ljava/lang/String;)Lcom/horcrux/svg/RenderableViewManager$SVGClass;
    .locals 1

    .line 1
    const-class v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    return-object p0
.end method

.method public static values()[Lcom/horcrux/svg/RenderableViewManager$SVGClass;
    .locals 1

    .line 1
    sget-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->$VALUES:[Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    invoke-virtual {v0}, [Lcom/horcrux/svg/RenderableViewManager$SVGClass;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    return-object v0
.end method
