package com.clevertap.android.sdk.inbox;

/* JADX INFO: loaded from: classes.dex */
enum CTInboxMessageType {
    SimpleMessage("simple"),
    IconMessage("message-icon"),
    CarouselMessage("carousel"),
    CarouselImageMessage("carousel-image");

    private final String inboxMessageType;

    CTInboxMessageType(String str) {
        this.inboxMessageType = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    static CTInboxMessageType fromString(String str) {
        byte b2;
        switch (str) {
            case "carousel-image":
                b2 = 3;
                break;
            case "message-icon":
                b2 = 1;
                break;
            case "simple":
                b2 = 0;
                break;
            case "carousel":
                b2 = 2;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            return SimpleMessage;
        }
        if (b2 == 1) {
            return IconMessage;
        }
        if (b2 == 2) {
            return CarouselMessage;
        }
        if (b2 != 3) {
            return null;
        }
        return CarouselImageMessage;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.inboxMessageType;
    }
}
