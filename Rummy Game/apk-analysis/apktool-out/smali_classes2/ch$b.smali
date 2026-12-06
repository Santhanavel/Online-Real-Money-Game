.class public final enum Lch$b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lch$b;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum A:Lch$b;

.field public static final enum a:Lch$b;

.field private static final synthetic a:[Lch$b;

.field public static final enum b:Lch$b;

.field public static final enum c:Lch$b;

.field public static final enum d:Lch$b;

.field public static final enum e:Lch$b;

.field public static final enum f:Lch$b;

.field public static final enum g:Lch$b;

.field public static final enum h:Lch$b;

.field public static final enum i:Lch$b;

.field public static final enum j:Lch$b;

.field public static final enum k:Lch$b;

.field public static final enum l:Lch$b;

.field public static final enum m:Lch$b;

.field public static final enum n:Lch$b;

.field public static final enum o:Lch$b;

.field public static final enum p:Lch$b;

.field public static final enum q:Lch$b;

.field public static final enum r:Lch$b;

.field public static final enum s:Lch$b;

.field public static final enum t:Lch$b;

.field public static final enum u:Lch$b;

.field public static final enum v:Lch$b;

.field public static final enum w:Lch$b;

.field public static final enum x:Lch$b;

.field public static final enum y:Lch$b;

.field public static final enum z:Lch$b;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    new-instance v0, Lch$b;

    const-string v1, "TOKEN"

    const/4 v2, 0x0

    const-string v3, "com.amazon.identity.auth.device.authorization.token"

    invoke-direct {v0, v1, v2, v3}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->a:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "AUTHORIZATION_CODE"

    const/4 v3, 0x1

    const-string v4, "com.amazon.identity.auth.device.authorization.authorizationCode"

    invoke-direct {v0, v1, v3, v4}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->b:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "DIRECTED_ID"

    const/4 v4, 0x2

    const-string v5, "com.amazon.identity.auth.device.authorization.directedId"

    invoke-direct {v0, v1, v4, v5}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->c:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "DEVICE_ID"

    const/4 v5, 0x3

    const-string v6, "com.amazon.identity.auth.device.authorization.deviceId"

    invoke-direct {v0, v1, v5, v6}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->d:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "APP_ID"

    const/4 v6, 0x4

    const-string v7, "com.amazon.identity.auth.device.authorization.appId"

    invoke-direct {v0, v1, v6, v7}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->e:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "CAUSE_ID"

    const/4 v7, 0x5

    const-string v8, "com.amazon.identity.auth.device.authorization.causeId"

    invoke-direct {v0, v1, v7, v8}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->f:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "REJECTED_SCOPE_LIST"

    const/4 v8, 0x6

    const-string v9, "com.amazon.identity.auth.device.authorization.ungrantedScopes"

    invoke-direct {v0, v1, v8, v9}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->g:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "AUTHORIZE"

    const/4 v9, 0x7

    const-string v10, "com.amazon.identity.auth.device.authorization.authorize"

    invoke-direct {v0, v1, v9, v10}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->h:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "CLIENT_ID"

    const/16 v10, 0x8

    const-string v11, "com.amazon.identity.auth.device.authorization.clietId"

    invoke-direct {v0, v1, v10, v11}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->i:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "REDIRECT_URI"

    const/16 v11, 0x9

    const-string v12, "com.amazon.identity.auth.device.authorization.redirectURI"

    invoke-direct {v0, v1, v11, v12}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->j:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "ON_CANCEL_TYPE"

    const/16 v12, 0xa

    const-string v13, "com.amazon.identity.auth.device.authorization.onCancelType"

    invoke-direct {v0, v1, v12, v13}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->k:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "ON_CANCEL_DESCRIPTION"

    const/16 v13, 0xb

    const-string v14, "com.amazon.identity.auth.device.authorization.onCancelDescription"

    invoke-direct {v0, v1, v13, v14}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->l:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "BROWSER_AUTHORIZATION"

    const/16 v14, 0xc

    const-string v15, "com.amazon.identity.auth.device.authorization.useBrowserForAuthorization"

    invoke-direct {v0, v1, v14, v15}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->m:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "PROFILE"

    const/16 v15, 0xd

    const-string v14, "com.amazon.identity.auth.device.authorization.profile"

    invoke-direct {v0, v1, v15, v14}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->n:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "FUTURE"

    const/16 v14, 0xe

    const-string v15, "com.amazon.identity.auth.device.authorization.future.type"

    invoke-direct {v0, v1, v14, v15}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->o:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "NO_SERVICE"

    const/16 v15, 0xf

    const-string v14, "com.amazon.identity.auth.device.authorization.noService"

    invoke-direct {v0, v1, v15, v14}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->p:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "SCOPE_DATA"

    const/16 v14, 0x10

    const-string v15, "com.amazon.identity.auth.device.authorization.scope_data"

    invoke-direct {v0, v1, v14, v15}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->q:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "CODE_CHALLENGE"

    const/16 v15, 0x11

    const-string v14, "com.amazon.identity.auth.device.authorization.code_challenge"

    invoke-direct {v0, v1, v15, v14}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->r:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "CODE_CHALLENGE_METHOD"

    const/16 v14, 0x12

    const-string v15, "com.amazon.identity.auth.device.authorization.code_challenge_method"

    invoke-direct {v0, v1, v14, v15}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->s:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "GET_AUTH_CODE"

    const/16 v15, 0x13

    const-string v14, "com.amazon.identity.auth.device.authorization.return_auth_code"

    invoke-direct {v0, v1, v15, v14}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->t:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "SANDBOX"

    const/16 v14, 0x14

    const-string v15, "com.amazon.identity.auth.device.authorization.sandbox"

    invoke-direct {v0, v1, v14, v15}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->u:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "CHECK_API_KEY"

    const/16 v15, 0x15

    const-string v14, "com.amazon.identity.auth.device.authorization.checkAPIKey"

    invoke-direct {v0, v1, v15, v14}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->v:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "EXTRA_URL_PARAMS"

    const/16 v14, 0x16

    const-string v15, "com.amazon.identity.auth.device.authorization.extraUrlParameters"

    invoke-direct {v0, v1, v14, v15}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->w:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "RETURN_CODE"

    const/16 v14, 0x17

    const-string v15, "com.amazon.identity.auth.device.authorization.returnCode"

    invoke-direct {v0, v1, v14, v15}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->x:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "MINIMUM_TOKEN_LIFETIME"

    const/16 v14, 0x18

    const-string v15, "com.amazon.identity.auth.device.authorization.minTokenLifetime"

    invoke-direct {v0, v1, v14, v15}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->y:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "SDK_VERSION"

    const/16 v14, 0x19

    const-string v15, "com.amazon.identity.auth.device.authorization.sdkVersion"

    invoke-direct {v0, v1, v14, v15}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->z:Lch$b;

    new-instance v0, Lch$b;

    const-string v1, "SSO_VERSION"

    const/16 v14, 0x1a

    const-string v15, "com.amazon.identity.auth.device.authorization.ssoVersion"

    invoke-direct {v0, v1, v14, v15}, Lch$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$b;->A:Lch$b;

    const/16 v1, 0x1b

    new-array v1, v1, [Lch$b;

    sget-object v14, Lch$b;->a:Lch$b;

    aput-object v14, v1, v2

    sget-object v2, Lch$b;->b:Lch$b;

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->c:Lch$b;

    aput-object v2, v1, v4

    sget-object v2, Lch$b;->d:Lch$b;

    aput-object v2, v1, v5

    sget-object v2, Lch$b;->e:Lch$b;

    aput-object v2, v1, v6

    sget-object v2, Lch$b;->f:Lch$b;

    aput-object v2, v1, v7

    sget-object v2, Lch$b;->g:Lch$b;

    aput-object v2, v1, v8

    sget-object v2, Lch$b;->h:Lch$b;

    aput-object v2, v1, v9

    sget-object v2, Lch$b;->i:Lch$b;

    aput-object v2, v1, v10

    sget-object v2, Lch$b;->j:Lch$b;

    aput-object v2, v1, v11

    sget-object v2, Lch$b;->k:Lch$b;

    aput-object v2, v1, v12

    sget-object v2, Lch$b;->l:Lch$b;

    aput-object v2, v1, v13

    sget-object v2, Lch$b;->m:Lch$b;

    const/16 v3, 0xc

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->n:Lch$b;

    const/16 v3, 0xd

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->o:Lch$b;

    const/16 v3, 0xe

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->p:Lch$b;

    const/16 v3, 0xf

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->q:Lch$b;

    const/16 v3, 0x10

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->r:Lch$b;

    const/16 v3, 0x11

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->s:Lch$b;

    const/16 v3, 0x12

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->t:Lch$b;

    const/16 v3, 0x13

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->u:Lch$b;

    const/16 v3, 0x14

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->v:Lch$b;

    const/16 v3, 0x15

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->w:Lch$b;

    const/16 v3, 0x16

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->x:Lch$b;

    const/16 v3, 0x17

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->y:Lch$b;

    const/16 v3, 0x18

    aput-object v2, v1, v3

    sget-object v2, Lch$b;->z:Lch$b;

    const/16 v3, 0x19

    aput-object v2, v1, v3

    const/16 v2, 0x1a

    aput-object v0, v1, v2

    sput-object v1, Lch$b;->a:[Lch$b;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lch$b;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lch$b;
    .locals 1

    const-class v0, Lch$b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lch$b;

    return-object p0
.end method

.method public static values()[Lch$b;
    .locals 1

    sget-object v0, Lch$b;->a:[Lch$b;

    invoke-virtual {v0}, [Lch$b;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lch$b;

    return-object v0
.end method
