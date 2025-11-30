package com.moneyfarm.core.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: JSON.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/utils/JSON;", "", "<init>", "()V", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class JSON {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: JSON.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\"\u0010\u000e\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u0005J\"\u0010\u0010\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u0011J\"\u0010\u0012\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\rJ&\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\tJ&\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ$\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u0014\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ&\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bJ\u001a\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/core/utils/JSON$Companion;", "", "<init>", "()V", "failsCheck", "", "jsonObject", "Lorg/json/JSONObject;", "key", "", "jsonArray", "Lorg/json/JSONArray;", "index", "", "optBoolean", "fallback", "optDouble", "", "optInt", "optString", "optJSONObject", "optJSONArray", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final boolean failsCheck(JSONObject jsonObject, String key) {
            return jsonObject == null || key == null || jsonObject.isNull(key);
        }

        private final boolean failsCheck(JSONArray jsonArray, int index) {
            if (jsonArray == null || jsonArray.isNull(index)) {
                return true;
            }
            Object opt = jsonArray.opt(index);
            return (opt instanceof JSONObject ? (JSONObject) opt : null) == null;
        }

        public final boolean optBoolean(JSONObject jsonObject, String key, boolean fallback) {
            if (failsCheck(jsonObject, key)) {
                return fallback;
            }
            Intrinsics.checkNotNull(jsonObject);
            return jsonObject.optBoolean(key, fallback);
        }

        public final double optDouble(JSONObject jsonObject, String key, double fallback) {
            if (failsCheck(jsonObject, key)) {
                return fallback;
            }
            Intrinsics.checkNotNull(jsonObject);
            return jsonObject.optDouble(key, fallback);
        }

        public final int optInt(JSONObject jsonObject, String key, int fallback) {
            if (failsCheck(jsonObject, key)) {
                return fallback;
            }
            Intrinsics.checkNotNull(jsonObject);
            return jsonObject.optInt(key, fallback);
        }

        public final String optString(JSONObject jsonObject, String key, String fallback) {
            if (failsCheck(jsonObject, key)) {
                return fallback;
            }
            if (fallback != null) {
                Intrinsics.checkNotNull(jsonObject);
                return jsonObject.optString(key, fallback);
            }
            Intrinsics.checkNotNull(jsonObject);
            return jsonObject.optString(key);
        }

        public final JSONObject optJSONObject(JSONObject jsonObject, String key, JSONObject fallback) {
            if (failsCheck(jsonObject, key)) {
                return fallback;
            }
            Intrinsics.checkNotNull(jsonObject);
            return jsonObject.optJSONObject(key);
        }

        public final JSONObject optJSONObject(JSONObject jsonObject, String key) {
            JSONObject optJSONObject = optJSONObject(jsonObject, key, new JSONObject());
            Intrinsics.checkNotNull(optJSONObject);
            return optJSONObject;
        }

        public final JSONObject optJSONObject(JSONArray jsonArray, int index, JSONObject fallback) {
            if (failsCheck(jsonArray, index)) {
                return fallback;
            }
            Intrinsics.checkNotNull(jsonArray);
            return jsonArray.getJSONObject(index);
        }

        public final JSONObject optJSONObject(JSONArray jsonArray, int index) {
            JSONObject optJSONObject = optJSONObject(jsonArray, index, new JSONObject());
            Intrinsics.checkNotNull(optJSONObject);
            return optJSONObject;
        }

        public final JSONArray optJSONArray(JSONObject jsonObject, String key, JSONArray fallback) {
            if (failsCheck(jsonObject, key)) {
                return fallback;
            }
            Intrinsics.checkNotNull(jsonObject);
            return jsonObject.optJSONArray(key);
        }

        public final JSONArray optJSONArray(JSONObject jsonObject, String key) {
            JSONArray optJSONArray = optJSONArray(jsonObject, key, new JSONArray());
            Intrinsics.checkNotNull(optJSONArray);
            return optJSONArray;
        }
    }
}
