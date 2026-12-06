package com.clevertap.android.sdk.validation;

/* JADX INFO: compiled from: ValidationResultFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static b a(int i) {
        return b(i, -1, new String[0]);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:57:0x027a  */
    /* JADX WARN: Code duplicated, block: B:59:0x027e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0282  */
    /* JADX WARN: Code duplicated, block: B:62:0x0283  */
    /* JADX WARN: Code duplicated, block: B:63:0x0287 A[Catch: Exception -> 0x02a4, TryCatch #0 {Exception -> 0x02a4, blocks: (B:13:0x002b, B:14:0x003f, B:17:0x0059, B:19:0x005e, B:20:0x007c, B:21:0x009f, B:22:0x00b9, B:24:0x00be, B:25:0x00dd, B:33:0x010e, B:34:0x0123, B:37:0x013c, B:39:0x0141, B:40:0x0156, B:41:0x0170, B:42:0x0185, B:45:0x01b7, B:46:0x01d1, B:48:0x01f4, B:49:0x020e, B:55:0x0230, B:56:0x0250, B:63:0x0287), top: B:69:0x0019 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0287, please report this as an issue */
    public static b b(int i, int i2, String... strArr) {
        String str;
        b bVar = new b();
        bVar.d(i);
        String str2 = "";
        if (i != 531) {
            try {
                switch (i) {
                    case 510:
                        if (i2 != 11) {
                            str = strArr[0] + "... exceeds the limit of " + strArr[1] + " characters. Trimmed";
                            str2 = str;
                        } else if (i2 != 14) {
                            str = "Event Name is null";
                            str2 = str;
                        }
                        break;
                    case 511:
                        if (i2 == 7) {
                            str = "For event " + strArr[0] + ": Property value for property " + strArr[1] + " wasn't a primitive (" + strArr[2] + ")";
                        } else if (i2 == 15) {
                            str = "An item's object value for key " + strArr[0] + " wasn't a primitive (" + strArr[1] + ")";
                        }
                        str2 = str;
                        break;
                    case 512:
                        if (i2 != 25) {
                            switch (i2) {
                                case 1:
                                    str = "Invalid multi value for key " + strArr[0] + ", profile multi value operation aborted.";
                                    break;
                                case 2:
                                    str = "Profile push key is empty";
                                    break;
                                case 3:
                                    str = "Object value wasn't a primitive (" + strArr[0] + ") for profile field " + strArr[1];
                                    break;
                                case 4:
                                    str = "Device country code not available and profile phone: " + strArr[0] + " does not appear to start with country code";
                                    break;
                                case 5:
                                    str = "Invalid phone number";
                                    break;
                                case 6:
                                    str = "Key is empty, profile removeValueForKey aborted.";
                                    break;
                                case 7:
                                    str = "For event \"" + strArr[0] + "\": Property value for property " + strArr[1] + " wasn't a primitive (" + strArr[2] + ")";
                                    break;
                                case 8:
                                    str = "Unable to render notification, channelId is required but not provided in the notification payload: " + strArr[0];
                                    break;
                                case 9:
                                    str = "Unable to render notification, channelId: " + strArr[0] + " not registered by the app.";
                                    break;
                                case 10:
                                    str = "Recording of Notification Viewed is disabled in the CleverTap Dashboard for notification payload: " + strArr[0];
                                    break;
                            }
                        } else {
                            str = "Increment/Decrement value for profile key " + strArr[0] + ", cannot be zero or negative";
                        }
                        str2 = str;
                        break;
                    case 513:
                        if (i2 == 16) {
                            str = strArr[0] + " is a restricted event name. Last event aborted.";
                        } else if (i2 == 17) {
                            str = strArr[0] + " is a discarded event name. Last event aborted.";
                        }
                        str2 = str;
                        break;
                    case 514:
                        switch (i2) {
                            case 18:
                                str = "CLEVERTAP_USE_CUSTOM_ID has been specified in the AndroidManifest.xml/Instance Configuration. CleverTap SDK will create a fallback device ID";
                                str2 = str;
                                break;
                            case 19:
                                str = "CLEVERTAP_USE_CUSTOM_ID has not been specified in the AndroidManifest.xml. Custom CleverTap ID passed will not be used.";
                                str2 = str;
                                break;
                            case 20:
                                str = "CleverTap ID - " + strArr[0] + " already exists. Unable to set custom CleverTap ID - " + strArr[1];
                                str2 = str;
                                break;
                            case 21:
                                str = "Attempted to set invalid custom CleverTap ID - " + strArr[0] + ", falling back to default error CleverTap ID - " + strArr[1];
                                str2 = str;
                                break;
                        }
                        break;
                    default:
                        switch (i) {
                            case 520:
                                if (i2 != 11) {
                                    str = strArr[0] + "... exceeds the limit of " + strArr[1] + " characters. Trimmed";
                                    str2 = str;
                                } else if (i2 != 14) {
                                    str = "Event Name is null";
                                    str2 = str;
                                }
                                break;
                            case 521:
                                switch (i2) {
                                    case 11:
                                        str = strArr[0] + "... exceeds the limit of " + strArr[1] + " characters. Trimmed";
                                        str2 = str;
                                        break;
                                    case 12:
                                        str = "Multi value property for key " + strArr[0] + " exceeds the limit of " + strArr[1] + " items. Trimmed";
                                        str2 = str;
                                        break;
                                    case 13:
                                        str = "Invalid user profile property array count - " + strArr[0] + " max is - " + strArr[1];
                                        str2 = str;
                                        break;
                                }
                                break;
                            case 522:
                                str2 = "Charged event contained more than 50 items.";
                                break;
                            case 523:
                                if (i2 == 23) {
                                    str = "Invalid multi-value property key " + strArr[0];
                                } else if (i2 == 24) {
                                    str = strArr[0] + "... is a restricted key for multi-value properties. Operation aborted.";
                                }
                                str2 = str;
                                break;
                        }
                        break;
                }
            } catch (Exception unused) {
            }
        } else {
            str2 = "Profile Identifiers mismatch with the previously saved ones";
        }
        bVar.e(str2);
        return bVar;
    }
}
