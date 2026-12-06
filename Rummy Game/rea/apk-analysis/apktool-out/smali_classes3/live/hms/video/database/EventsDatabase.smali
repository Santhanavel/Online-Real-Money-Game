.class public abstract Llive/hms/video/database/EventsDatabase;
.super Landroidx/room/RoomDatabase;
.source "EventsDatabase.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/database/EventsDatabase$a;
    }
.end annotation


# static fields
.field public static final n:Llive/hms/video/database/EventsDatabase$a;

.field private static volatile o:Llive/hms/video/database/EventsDatabase;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Llive/hms/video/database/EventsDatabase$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Llive/hms/video/database/EventsDatabase$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Llive/hms/video/database/EventsDatabase;->n:Llive/hms/video/database/EventsDatabase$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/room/RoomDatabase;-><init>()V

    return-void
.end method

.method public static final synthetic A()Llive/hms/video/database/EventsDatabase;
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/database/EventsDatabase;->o:Llive/hms/video/database/EventsDatabase;

    return-object v0
.end method

.method public static final synthetic B(Llive/hms/video/database/EventsDatabase;)V
    .locals 0

    .line 1
    sput-object p0, Llive/hms/video/database/EventsDatabase;->o:Llive/hms/video/database/EventsDatabase;

    return-void
.end method


# virtual methods
.method public abstract C()Llive/hms/video/database/c/a;
.end method
