package io.invertase.firebase.messaging;

import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.v0;
import com.xiaomi.mipush.sdk.Constants;
import io.invertase.firebase.common.UniversalFirebasePreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ReactNativeFirebaseMessagingStoreImpl implements ReactNativeFirebaseMessagingStore {
    private static final int MAX_SIZE_NOTIFICATIONS = 100;
    private static final String S_KEY_ALL_NOTIFICATION_IDS = "all_notification_ids";
    private final String DELIMITER = Constants.ACCEPT_TIME_SEPARATOR_SP;

    private List<String> convertToArray(String str) {
        return new ArrayList(Arrays.asList(str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
    }

    private String removeRemoteMessage(String str, String str2) {
        return str2.replace(str + Constants.ACCEPT_TIME_SEPARATOR_SP, "");
    }

    @Override // io.invertase.firebase.messaging.ReactNativeFirebaseMessagingStore
    public void clearFirebaseMessage(String str) {
        UniversalFirebasePreferences sharedInstance = UniversalFirebasePreferences.getSharedInstance();
        sharedInstance.remove(str);
        String stringValue = sharedInstance.getStringValue(S_KEY_ALL_NOTIFICATION_IDS, "");
        if (stringValue.isEmpty()) {
            return;
        }
        sharedInstance.setStringValue(S_KEY_ALL_NOTIFICATION_IDS, removeRemoteMessage(str, stringValue));
    }

    @Override // io.invertase.firebase.messaging.ReactNativeFirebaseMessagingStore
    @Deprecated
    public v0 getFirebaseMessage(String str) {
        WritableMap firebaseMessageMap = getFirebaseMessageMap(str);
        if (firebaseMessageMap != null) {
            return ReactNativeFirebaseMessagingSerializer.remoteMessageFromReadableMap(firebaseMessageMap);
        }
        return null;
    }

    @Override // io.invertase.firebase.messaging.ReactNativeFirebaseMessagingStore
    public WritableMap getFirebaseMessageMap(String str) {
        String stringValue = UniversalFirebasePreferences.getSharedInstance().getStringValue(str, null);
        if (stringValue != null) {
            try {
                WritableMap writableMapJsonToReact = JsonConvert.jsonToReact(new JSONObject(stringValue));
                writableMapJsonToReact.putString("to", str);
                return writableMapJsonToReact;
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    @Override // io.invertase.firebase.messaging.ReactNativeFirebaseMessagingStore
    public void storeFirebaseMessage(v0 v0Var) {
        try {
            String string = JsonConvert.reactToJSON(ReactNativeFirebaseMessagingSerializer.remoteMessageToWritableMap(v0Var)).toString();
            UniversalFirebasePreferences sharedInstance = UniversalFirebasePreferences.getSharedInstance();
            sharedInstance.setStringValue(v0Var.T(), string);
            String strRemoveRemoteMessage = sharedInstance.getStringValue(S_KEY_ALL_NOTIFICATION_IDS, "") + v0Var.T() + Constants.ACCEPT_TIME_SEPARATOR_SP;
            List<String> listConvertToArray = convertToArray(strRemoveRemoteMessage);
            if (listConvertToArray.size() > 100) {
                String str = listConvertToArray.get(0);
                sharedInstance.remove(str);
                strRemoveRemoteMessage = removeRemoteMessage(str, strRemoveRemoteMessage);
            }
            sharedInstance.setStringValue(S_KEY_ALL_NOTIFICATION_IDS, strRemoveRemoteMessage);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
