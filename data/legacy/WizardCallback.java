package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.JsonAny;
import com.moneyfarm.data.JsonAnySerializer;
import com.moneyfarm.data.legacy.Wizard;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: WizardCallback.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002ABB\\\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012#\b\u0002\u0010\u0006\u001a\u001d\u0012\u0017\u0012\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\t0\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rBa\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J-\u0010#\u001a\u0004\u0018\u00010\u00012#\u0010$\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0006\u0012\u0004\u0018\u00010\u00010%J7\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u00012#\u0010$\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0002J;\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010-2#\u0010$\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0007J/\u0010.\u001a\u0004\u0018\u00010\u00012#\u0010$\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0007J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J$\u00102\u001a\u001d\u0012\u0017\u0012\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\t0\b\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000bHÆ\u0003J^\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032#\b\u0002\u0010\u0006\u001a\u001d\u0012\u0017\u0012\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\t0\b\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u00105\u001a\u00020*2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u000fHÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001J%\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0001¢\u0006\u0002\b@R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R7\u0010\u0006\u001a\u001d\u0012\u0017\u0012\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\t0\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010 R\u0013\u0010!\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0016¨\u0006C"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardCallback;", "", "id", "", "url", "mMethod", Message.JsonKeys.PARAMS, "", "", "Lkotlinx/serialization/Contextual;", SentryLogEvent.JsonKeys.BODY, "Lcom/moneyfarm/data/JsonAny;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/data/JsonAny;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/data/JsonAny;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getUrl$annotations", "getUrl", "getMMethod$annotations", "getMMethod", "getParams$annotations", "getParams", "()Ljava/util/List;", "getBody$annotations", "getBody", "()Lcom/moneyfarm/data/JsonAny;", "method", "getMethod", "getPayload", "getValue", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "key", "notInStorage", "", "param", "getPayloadFromParams", "", "getPayloadFromBody", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class WizardCallback {

    @SerializedName(SentryLogEvent.JsonKeys.BODY)
    private final JsonAny body;

    @SerializedName("id")
    private final String id;

    @SerializedName("method")
    private final String mMethod;

    @SerializedName(Message.JsonKeys.PARAMS)
    private final List<Map<String, Object>> params;

    @SerializedName("url")
    private final String url;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.WizardCallback$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = WizardCallback._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null};

    public WizardCallback() {
        this((String) null, (String) null, (String) null, (List) null, (JsonAny) null, 31, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(new LinkedHashMapSerializer(StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(new ContextualSerializer(Reflection.getOrCreateKotlinClass(Object.class), null, new KSerializer[0]))));
    }

    public static /* synthetic */ WizardCallback copy$default(WizardCallback wizardCallback, String str, String str2, String str3, List list, JsonAny jsonAny, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wizardCallback.id;
        }
        if ((i & 2) != 0) {
            str2 = wizardCallback.url;
        }
        if ((i & 4) != 0) {
            str3 = wizardCallback.mMethod;
        }
        if ((i & 8) != 0) {
            list = wizardCallback.params;
        }
        if ((i & 16) != 0) {
            jsonAny = wizardCallback.body;
        }
        JsonAny jsonAny2 = jsonAny;
        String str4 = str3;
        return wizardCallback.copy(str, str2, str4, list, jsonAny2);
    }

    @SerialName(SentryLogEvent.JsonKeys.BODY)
    public static /* synthetic */ void getBody$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("method")
    public static /* synthetic */ void getMMethod$annotations() {
    }

    @SerialName(Message.JsonKeys.PARAMS)
    public static /* synthetic */ void getParams$annotations() {
    }

    @SerialName("url")
    public static /* synthetic */ void getUrl$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMMethod() {
        return this.mMethod;
    }

    public final List<Map<String, Object>> component4() {
        return this.params;
    }

    /* renamed from: component5, reason: from getter */
    public final JsonAny getBody() {
        return this.body;
    }

    public final WizardCallback copy(String id, String url, String mMethod, List<? extends Map<String, ? extends Object>> params, JsonAny body) {
        return new WizardCallback(id, url, mMethod, params, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WizardCallback)) {
            return false;
        }
        WizardCallback wizardCallback = (WizardCallback) other;
        return Intrinsics.areEqual(this.id, wizardCallback.id) && Intrinsics.areEqual(this.url, wizardCallback.url) && Intrinsics.areEqual(this.mMethod, wizardCallback.mMethod) && Intrinsics.areEqual(this.params, wizardCallback.params) && Intrinsics.areEqual(this.body, wizardCallback.body);
    }

    public int hashCode() {
        String str = this.id;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mMethod;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Map<String, Object>> list = this.params;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        JsonAny jsonAny = this.body;
        return hashCode4 + (jsonAny != null ? jsonAny.hashCode() : 0);
    }

    public String toString() {
        return "WizardCallback(id=" + this.id + ", url=" + this.url + ", mMethod=" + this.mMethod + ", params=" + this.params + ", body=" + this.body + ")";
    }

    /* compiled from: WizardCallback.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardCallback$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/WizardCallback;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WizardCallback> serializer() {
            return WizardCallback$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WizardCallback(int i, String str, String str2, String str3, List list, JsonAny jsonAny, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.url = null;
        } else {
            this.url = str2;
        }
        if ((i & 4) == 0) {
            this.mMethod = null;
        } else {
            this.mMethod = str3;
        }
        if ((i & 8) == 0) {
            this.params = null;
        } else {
            this.params = list;
        }
        if ((i & 16) == 0) {
            this.body = null;
        } else {
            this.body = jsonAny;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(WizardCallback self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.url != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.url);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.mMethod != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.mMethod);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.params != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.params);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.body == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, JsonAnySerializer.INSTANCE, self.body);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WizardCallback(String str, String str2, String str3, List<? extends Map<String, ? extends Object>> list, JsonAny jsonAny) {
        this.id = str;
        this.url = str2;
        this.mMethod = str3;
        this.params = list;
        this.body = jsonAny;
    }

    public /* synthetic */ WizardCallback(String str, String str2, String str3, List list, JsonAny jsonAny, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : jsonAny);
    }

    public final String getId() {
        return this.id;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getMMethod() {
        return this.mMethod;
    }

    public final List<Map<String, Object>> getParams() {
        return this.params;
    }

    public final JsonAny getBody() {
        return this.body;
    }

    public final String getMethod() {
        String str = this.mMethod;
        if (str == null) {
            return null;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final Object getPayload(Function1<? super String, ? extends Object> getValue) {
        Intrinsics.checkNotNullParameter(getValue, "getValue");
        JsonAny jsonAny = this.body;
        if ((jsonAny != null ? jsonAny.getValue() : null) != null) {
            return getPayloadFromBody(getValue);
        }
        if (this.params != null) {
            return getPayloadFromParams(getValue);
        }
        return null;
    }

    private final boolean notInStorage(Object param, Function1<? super String, ? extends Object> getValue) {
        Regex regex;
        if (!(param instanceof String)) {
            return false;
        }
        regex = WizardCallbackKt.storageKey;
        return regex.matches((CharSequence) param) && getValue.invoke(param) == null;
    }

    private static final Map<String, Object> getPayloadFromParams$getMap(WizardCallback wizardCallback, Function1<? super String, ? extends Object> function1, List<?> list) {
        Object obj;
        Regex regex;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list == null) {
            list = null;
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                Object obj2 = map.get("name");
                String str = obj2 instanceof String ? (String) obj2 : null;
                if (str != null && (obj = map.get("param")) != null && !wizardCallback.notInStorage(obj, function1)) {
                    if (obj instanceof List) {
                        if (!((Collection) obj).isEmpty()) {
                            Iterable iterable = (Iterable) obj;
                            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                Iterator it2 = iterable.iterator();
                                while (it2.hasNext()) {
                                    if (!(it2.next() instanceof Map)) {
                                        break;
                                    }
                                }
                            }
                            obj = getPayloadFromParams$getMap(wizardCallback, function1, (List) obj);
                        }
                    } else if (obj instanceof String) {
                        regex = WizardCallbackKt.storageKey;
                        if (regex.matches((CharSequence) obj)) {
                            Object invoke = function1.invoke(obj);
                            obj = invoke instanceof Wizard.ParamResolver ? ((Wizard.ParamResolver) invoke).resolve() : function1.invoke(obj);
                        }
                    }
                    linkedHashMap.put(str, obj);
                }
            }
        }
        return linkedHashMap;
    }

    public final Map<String, Object> getPayloadFromParams(Function1<? super String, ? extends Object> getValue) {
        Intrinsics.checkNotNullParameter(getValue, "getValue");
        return getPayloadFromParams$getMap(this, getValue, this.params);
    }

    private static final Object getPayloadFromBody$getEntry(Function1<? super String, ? extends Object> function1, WizardCallback wizardCallback, Object obj) {
        Regex regex;
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof List)) {
            if (!(obj instanceof Map)) {
                if (obj instanceof String) {
                    regex = WizardCallbackKt.storageKey;
                    if (regex.matches((CharSequence) obj)) {
                        Object invoke = function1.invoke(obj);
                        if (invoke instanceof Wizard.ParamResolver) {
                            return ((Wizard.ParamResolver) invoke).resolve();
                        }
                        return function1.invoke(obj);
                    }
                }
                return obj;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                if (!wizardCallback.notInStorage(entry.getValue(), function1)) {
                    linkedHashMap.put(entry.getKey(), getPayloadFromBody$getEntry(function1, wizardCallback, entry.getValue()));
                }
            }
            return linkedHashMap;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (!wizardCallback.notInStorage(obj2, function1)) {
                arrayList.add(getPayloadFromBody$getEntry(function1, wizardCallback, obj2));
            }
        }
        return arrayList;
    }

    public final Object getPayloadFromBody(Function1<? super String, ? extends Object> getValue) {
        Intrinsics.checkNotNullParameter(getValue, "getValue");
        JsonAny jsonAny = this.body;
        return getPayloadFromBody$getEntry(getValue, this, jsonAny != null ? jsonAny.getValue() : null);
    }
}
