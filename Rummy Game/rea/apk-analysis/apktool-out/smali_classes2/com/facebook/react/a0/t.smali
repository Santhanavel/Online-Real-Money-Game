.class public Lcom/facebook/react/a0/t;
.super Lcom/facebook/react/uimanager/a;
.source "RNSScreenStackHeaderConfigManagerDelegate.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroid/view/View;",
        "U::",
        "Lcom/facebook/react/uimanager/b<",
        "TT;>;:",
        "Lcom/facebook/react/a0/u<",
        "TT;>;>",
        "Lcom/facebook/react/uimanager/a<",
        "TT;TU;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/a;-><init>(Lcom/facebook/react/uimanager/b;)V

    return-void
.end method


# virtual methods
.method public b(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v1, 0x0

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "topInsetEnabled"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x17

    goto/16 :goto_1

    :sswitch_1
    const-string v0, "largeTitle"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x8

    goto/16 :goto_1

    :sswitch_2
    const-string v0, "largeTitleHideShadow"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0xd

    goto/16 :goto_1

    :sswitch_3
    const-string v0, "titleFontSize"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x12

    goto/16 :goto_1

    :sswitch_4
    const-string v0, "backTitle"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto/16 :goto_1

    :sswitch_5
    const-string v0, "backgroundColor"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto/16 :goto_1

    :sswitch_6
    const-string v0, "hideBackButton"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x16

    goto/16 :goto_1

    :sswitch_7
    const-string v0, "largeTitleFontWeight"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0xb

    goto/16 :goto_1

    :sswitch_8
    const-string v0, "hideShadow"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x7

    goto/16 :goto_1

    :sswitch_9
    const-string v0, "backTitleFontFamily"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    goto/16 :goto_1

    :sswitch_a
    const-string v0, "backTitleFontSize"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x3

    goto/16 :goto_1

    :sswitch_b
    const-string v0, "title"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x10

    goto/16 :goto_1

    :sswitch_c
    const-string v0, "color"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto/16 :goto_1

    :sswitch_d
    const-string v0, "largeTitleFontFamily"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x9

    goto/16 :goto_1

    :sswitch_e
    const-string v0, "backButtonInCustomView"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x18

    goto/16 :goto_1

    :sswitch_f
    const-string v0, "largeTitleBackgroundColor"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0xc

    goto/16 :goto_1

    :sswitch_10
    const-string v0, "direction"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x5

    goto :goto_1

    :sswitch_11
    const-string v0, "largeTitleFontSize"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0xa

    goto :goto_1

    :sswitch_12
    const-string v0, "hidden"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x6

    goto :goto_1

    :sswitch_13
    const-string v0, "titleFontWeight"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x13

    goto :goto_1

    :sswitch_14
    const-string v0, "disableBackButtonMenu"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x15

    goto :goto_1

    :sswitch_15
    const-string v0, "titleFontFamily"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x11

    goto :goto_1

    :sswitch_16
    const-string v0, "largeTitleColor"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0xe

    goto :goto_1

    :sswitch_17
    const-string v0, "titleColor"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x14

    goto :goto_1

    :sswitch_18
    const-string v0, "translucent"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0xf

    goto :goto_1

    :cond_0
    :goto_0
    const/4 v0, -0x1

    :goto_1
    const/4 v2, 0x0

    packed-switch v0, :pswitch_data_0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/a;->b(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_15

    .line 3
    :pswitch_0
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_1

    goto :goto_2

    :cond_1
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_2
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setBackButtonInCustomView(Landroid/view/View;Z)V

    goto/16 :goto_15

    .line 4
    :pswitch_1
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_2

    goto :goto_3

    :cond_2
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_3
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setTopInsetEnabled(Landroid/view/View;Z)V

    goto/16 :goto_15

    .line 5
    :pswitch_2
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_3

    goto :goto_4

    :cond_3
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_4
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setHideBackButton(Landroid/view/View;Z)V

    goto/16 :goto_15

    .line 6
    :pswitch_3
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_4

    goto :goto_5

    :cond_4
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_5
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setDisableBackButtonMenu(Landroid/view/View;Z)V

    goto/16 :goto_15

    .line 7
    :pswitch_4
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Lcom/facebook/react/a0/u;->setTitleColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_15

    .line 8
    :pswitch_5
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_5

    goto :goto_6

    :cond_5
    move-object v2, p3

    check-cast v2, Ljava/lang/String;

    :goto_6
    invoke-interface {p2, p1, v2}, Lcom/facebook/react/a0/u;->setTitleFontWeight(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_15

    .line 9
    :pswitch_6
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_6

    goto :goto_7

    :cond_6
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v1

    :goto_7
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setTitleFontSize(Landroid/view/View;I)V

    goto/16 :goto_15

    .line 10
    :pswitch_7
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_7

    goto :goto_8

    :cond_7
    move-object v2, p3

    check-cast v2, Ljava/lang/String;

    :goto_8
    invoke-interface {p2, p1, v2}, Lcom/facebook/react/a0/u;->setTitleFontFamily(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_15

    .line 11
    :pswitch_8
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_8

    goto :goto_9

    :cond_8
    move-object v2, p3

    check-cast v2, Ljava/lang/String;

    :goto_9
    invoke-interface {p2, p1, v2}, Lcom/facebook/react/a0/u;->setTitle(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_15

    .line 12
    :pswitch_9
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_9

    goto :goto_a

    :cond_9
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_a
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setTranslucent(Landroid/view/View;Z)V

    goto/16 :goto_15

    .line 13
    :pswitch_a
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Lcom/facebook/react/a0/u;->setLargeTitleColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_15

    .line 14
    :pswitch_b
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_a

    goto :goto_b

    :cond_a
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_b
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setLargeTitleHideShadow(Landroid/view/View;Z)V

    goto/16 :goto_15

    .line 15
    :pswitch_c
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Lcom/facebook/react/a0/u;->setLargeTitleBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_15

    .line 16
    :pswitch_d
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_b

    goto :goto_c

    :cond_b
    move-object v2, p3

    check-cast v2, Ljava/lang/String;

    :goto_c
    invoke-interface {p2, p1, v2}, Lcom/facebook/react/a0/u;->setLargeTitleFontWeight(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_15

    .line 17
    :pswitch_e
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_c

    goto :goto_d

    :cond_c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v1

    :goto_d
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setLargeTitleFontSize(Landroid/view/View;I)V

    goto/16 :goto_15

    .line 18
    :pswitch_f
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_d

    goto :goto_e

    :cond_d
    move-object v2, p3

    check-cast v2, Ljava/lang/String;

    :goto_e
    invoke-interface {p2, p1, v2}, Lcom/facebook/react/a0/u;->setLargeTitleFontFamily(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_15

    .line 19
    :pswitch_10
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_e

    goto :goto_f

    :cond_e
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_f
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setLargeTitle(Landroid/view/View;Z)V

    goto/16 :goto_15

    .line 20
    :pswitch_11
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_f

    goto :goto_10

    :cond_f
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_10
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setHideShadow(Landroid/view/View;Z)V

    goto/16 :goto_15

    .line 21
    :pswitch_12
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_10

    goto :goto_11

    :cond_10
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_11
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setHidden(Landroid/view/View;Z)V

    goto :goto_15

    .line 22
    :pswitch_13
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    check-cast p3, Ljava/lang/String;

    invoke-interface {p2, p1, p3}, Lcom/facebook/react/a0/u;->setDirection(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_15

    .line 23
    :pswitch_14
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Lcom/facebook/react/a0/u;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto :goto_15

    .line 24
    :pswitch_15
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_11

    goto :goto_12

    :cond_11
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v1

    :goto_12
    invoke-interface {p2, p1, v1}, Lcom/facebook/react/a0/u;->setBackTitleFontSize(Landroid/view/View;I)V

    goto :goto_15

    .line 25
    :pswitch_16
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_12

    goto :goto_13

    :cond_12
    move-object v2, p3

    check-cast v2, Ljava/lang/String;

    :goto_13
    invoke-interface {p2, p1, v2}, Lcom/facebook/react/a0/u;->setBackTitleFontFamily(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_15

    .line 26
    :pswitch_17
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    if-nez p3, :cond_13

    goto :goto_14

    :cond_13
    move-object v2, p3

    check-cast v2, Ljava/lang/String;

    :goto_14
    invoke-interface {p2, p1, v2}, Lcom/facebook/react/a0/u;->setBackTitle(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_15

    .line 27
    :pswitch_18
    iget-object p2, p0, Lcom/facebook/react/uimanager/a;->a:Lcom/facebook/react/uimanager/b;

    check-cast p2, Lcom/facebook/react/a0/u;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Lcom/facebook/react/a0/u;->setBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    :goto_15
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x6ca400a7 -> :sswitch_18
        -0x6b402c15 -> :sswitch_17
        -0x69c7227a -> :sswitch_16
        -0x663e72f5 -> :sswitch_15
        -0x59a25300 -> :sswitch_14
        -0x49058be1 -> :sswitch_13
        -0x48916256 -> :sswitch_12
        -0x413de413 -> :sswitch_11
        -0x395ff881 -> :sswitch_10
        -0x17336ac8 -> :sswitch_f
        -0x85931ac -> :sswitch_e
        0x54c50 -> :sswitch_d
        0x5a72f63 -> :sswitch_c
        0x6942258 -> :sswitch_b
        0xaf5e9c1 -> :sswitch_a
        0xe7cf524 -> :sswitch_9
        0x143bc902 -> :sswitch_8
        0x1d3e3364 -> :sswitch_7
        0x3dea1ddb -> :sswitch_6
        0x4cb7f6d5 -> :sswitch_5
        0x4ef525b1 -> :sswitch_4
        0x5a7d4f68 -> :sswitch_3
        0x5d4078bf -> :sswitch_2
        0x78fc43dd -> :sswitch_1
        0x7d247559 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
