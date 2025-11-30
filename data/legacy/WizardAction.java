package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.domain.KeyEnum;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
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

/* compiled from: WizardAction.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 U2\u00020\u0001:\u0003UVWB¨\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u001d\b\u0002\u0010\u000b\u001a\u0017\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0006\u0012\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0014B£\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0006\u0012\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0013\u0010\u0019J\b\u0010<\u001a\u0004\u0018\u00010\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010?\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001e\u0010C\u001a\u0017\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\r\u0018\u00010\fHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0006HÆ\u0003J\u0013\u0010F\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0006HÆ\u0003Jª\u0001\u0010G\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u001d\b\u0002\u0010\u000b\u001a\u0017\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00062\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0006HÆ\u0001J\u0013\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020\u0016HÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001J%\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u00002\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020SH\u0001¢\u0006\u0002\bTR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR&\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001dR\u001e\u0010\t\u001a\u0004\u0018\u00010\u00038GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\u001dR\u001e\u0010\n\u001a\u0004\u0018\u00010\u00038GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u001dR9\u0010\u000b\u001a\u0017\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u00038GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u001dR$\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010\u001b\u001a\u0004\b1\u0010\"R&\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b2\u0010\u001b\u001a\u0004\b3\u0010\"R\u0013\u00104\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0013\u00108\u001a\u0004\u0018\u0001098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006X"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardAction;", "", "id", "", "title", "callbacks", "", "Lcom/moneyfarm/data/legacy/WizardCallback;", AnalyticsPropertyKeys.STEP, "url", "mParamsStrategy", Message.JsonKeys.PARAMS, "", "Lkotlinx/serialization/Contextual;", "mType", "dependsOn", "Lcom/moneyfarm/data/legacy/WizardDependency;", "events", "Lcom/moneyfarm/data/legacy/WizardEvent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getTitle$annotations", "getTitle", "getCallbacks$annotations", "getCallbacks", "()Ljava/util/List;", "getStep$annotations", "getStep", "getUrl$annotations", "getUrl", "getMParamsStrategy$annotations", "getMParamsStrategy", "getParams$annotations", "getParams", "()Ljava/util/Map;", "setParams", "(Ljava/util/Map;)V", "getMType$annotations", "getMType", "getDependsOn$annotations", "getDependsOn", "getEvents$annotations", "getEvents", "paramsStrategy", "Lcom/moneyfarm/data/legacy/Wizard$ParamsStrategy;", "getParamsStrategy", "()Lcom/moneyfarm/data/legacy/Wizard$ParamsStrategy;", "type", "Lcom/moneyfarm/data/legacy/WizardAction$Type;", "getType", "()Lcom/moneyfarm/data/legacy/WizardAction$Type;", "urlWithParams", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "Type", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class WizardAction {

    @SerializedName("callbacks")
    private final List<WizardCallback> callbacks;

    @SerializedName("dependsOn")
    private final List<WizardDependency> dependsOn;

    @SerializedName("events")
    private final List<WizardEvent> events;

    @SerializedName("id")
    private final String id;

    @SerializedName("paramsStrategy")
    private final String mParamsStrategy;

    @SerializedName("type")
    private final String mType;

    @SerializedName(Message.JsonKeys.PARAMS)
    private Map<String, ? extends Object> params;

    @SerializedName(AnalyticsPropertyKeys.STEP)
    private final String step;

    @SerializedName("title")
    private final String title;

    @SerializedName("url")
    private final String url;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.WizardAction$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = WizardAction._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.WizardAction$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = WizardAction._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.WizardAction$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = WizardAction._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.WizardAction$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = WizardAction._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    })};

    public WizardAction() {
        this((String) null, (String) null, (List) null, (String) null, (String) null, (String) null, (Map) null, (String) null, (List) null, (List) null, 1023, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(BuiltinSerializersKt.getNullable(WizardCallback$$serializer.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(new ContextualSerializer(Reflection.getOrCreateKotlinClass(Object.class), null, new KSerializer[0])));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(WizardDependency$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(BuiltinSerializersKt.getNullable(WizardEvent$$serializer.INSTANCE));
    }

    public static /* synthetic */ WizardAction copy$default(WizardAction wizardAction, String str, String str2, List list, String str3, String str4, String str5, Map map, String str6, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wizardAction.id;
        }
        if ((i & 2) != 0) {
            str2 = wizardAction.title;
        }
        if ((i & 4) != 0) {
            list = wizardAction.callbacks;
        }
        if ((i & 8) != 0) {
            str3 = wizardAction.step;
        }
        if ((i & 16) != 0) {
            str4 = wizardAction.url;
        }
        if ((i & 32) != 0) {
            str5 = wizardAction.mParamsStrategy;
        }
        if ((i & 64) != 0) {
            map = wizardAction.params;
        }
        if ((i & 128) != 0) {
            str6 = wizardAction.mType;
        }
        if ((i & 256) != 0) {
            list2 = wizardAction.dependsOn;
        }
        if ((i & 512) != 0) {
            list3 = wizardAction.events;
        }
        List list4 = list2;
        List list5 = list3;
        Map map2 = map;
        String str7 = str6;
        String str8 = str4;
        String str9 = str5;
        return wizardAction.copy(str, str2, list, str3, str8, str9, map2, str7, list4, list5);
    }

    @SerialName("callbacks")
    public static /* synthetic */ void getCallbacks$annotations() {
    }

    @SerialName("dependsOn")
    public static /* synthetic */ void getDependsOn$annotations() {
    }

    @SerialName("events")
    public static /* synthetic */ void getEvents$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("paramsStrategy")
    public static /* synthetic */ void getMParamsStrategy$annotations() {
    }

    @SerialName("type")
    public static /* synthetic */ void getMType$annotations() {
    }

    @SerialName(Message.JsonKeys.PARAMS)
    public static /* synthetic */ void getParams$annotations() {
    }

    @SerialName(AnalyticsPropertyKeys.STEP)
    public static /* synthetic */ void getStep$annotations() {
    }

    @SerialName("title")
    public static /* synthetic */ void getTitle$annotations() {
    }

    @SerialName("url")
    public static /* synthetic */ void getUrl$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<WizardEvent> component10() {
        return this.events;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<WizardCallback> component3() {
        return this.callbacks;
    }

    /* renamed from: component4, reason: from getter */
    public final String getStep() {
        return this.step;
    }

    /* renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component6, reason: from getter */
    public final String getMParamsStrategy() {
        return this.mParamsStrategy;
    }

    public final Map<String, Object> component7() {
        return this.params;
    }

    /* renamed from: component8, reason: from getter */
    public final String getMType() {
        return this.mType;
    }

    public final List<WizardDependency> component9() {
        return this.dependsOn;
    }

    public final WizardAction copy(String id, String title, List<WizardCallback> callbacks, String step, String url, String mParamsStrategy, Map<String, ? extends Object> params, String mType, List<WizardDependency> dependsOn, List<WizardEvent> events) {
        return new WizardAction(id, title, callbacks, step, url, mParamsStrategy, params, mType, dependsOn, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WizardAction)) {
            return false;
        }
        WizardAction wizardAction = (WizardAction) other;
        return Intrinsics.areEqual(this.id, wizardAction.id) && Intrinsics.areEqual(this.title, wizardAction.title) && Intrinsics.areEqual(this.callbacks, wizardAction.callbacks) && Intrinsics.areEqual(this.step, wizardAction.step) && Intrinsics.areEqual(this.url, wizardAction.url) && Intrinsics.areEqual(this.mParamsStrategy, wizardAction.mParamsStrategy) && Intrinsics.areEqual(this.params, wizardAction.params) && Intrinsics.areEqual(this.mType, wizardAction.mType) && Intrinsics.areEqual(this.dependsOn, wizardAction.dependsOn) && Intrinsics.areEqual(this.events, wizardAction.events);
    }

    public int hashCode() {
        String str = this.id;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<WizardCallback> list = this.callbacks;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.step;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mParamsStrategy;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, ? extends Object> map = this.params;
        int hashCode7 = (hashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        String str6 = this.mType;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<WizardDependency> list2 = this.dependsOn;
        int hashCode9 = (hashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<WizardEvent> list3 = this.events;
        return hashCode9 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "WizardAction(id=" + this.id + ", title=" + this.title + ", callbacks=" + this.callbacks + ", step=" + this.step + ", url=" + this.url + ", mParamsStrategy=" + this.mParamsStrategy + ", params=" + this.params + ", mType=" + this.mType + ", dependsOn=" + this.dependsOn + ", events=" + this.events + ")";
    }

    public /* synthetic */ WizardAction(int i, String str, String str2, List list, String str3, String str4, String str5, Map map, String str6, List list2, List list3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.title = null;
        } else {
            this.title = str2;
        }
        if ((i & 4) == 0) {
            this.callbacks = null;
        } else {
            this.callbacks = list;
        }
        if ((i & 8) == 0) {
            this.step = null;
        } else {
            this.step = str3;
        }
        if ((i & 16) == 0) {
            this.url = null;
        } else {
            this.url = str4;
        }
        if ((i & 32) == 0) {
            this.mParamsStrategy = null;
        } else {
            this.mParamsStrategy = str5;
        }
        if ((i & 64) == 0) {
            this.params = null;
        } else {
            this.params = map;
        }
        if ((i & 128) == 0) {
            this.mType = null;
        } else {
            this.mType = str6;
        }
        if ((i & 256) == 0) {
            this.dependsOn = null;
        } else {
            this.dependsOn = list2;
        }
        if ((i & 512) == 0) {
            this.events = null;
        } else {
            this.events = list3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(WizardAction self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.title != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.title);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.callbacks != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.callbacks);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.step != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.step);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.url != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.url);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.mParamsStrategy != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.mParamsStrategy);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.params != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.params);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.mType != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.mType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.dependsOn != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.dependsOn);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 9) && self.events == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.events);
    }

    public WizardAction(String str, String str2, List<WizardCallback> list, String str3, String str4, String str5, Map<String, ? extends Object> map, String str6, List<WizardDependency> list2, List<WizardEvent> list3) {
        this.id = str;
        this.title = str2;
        this.callbacks = list;
        this.step = str3;
        this.url = str4;
        this.mParamsStrategy = str5;
        this.params = map;
        this.mType = str6;
        this.dependsOn = list2;
        this.events = list3;
    }

    public /* synthetic */ WizardAction(String str, String str2, List list, String str3, String str4, String str5, Map map, String str6, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : map, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : list2, (i & 512) != 0 ? null : list3);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<WizardCallback> getCallbacks() {
        return this.callbacks;
    }

    public final String getStep() {
        return this.step;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getMParamsStrategy() {
        return this.mParamsStrategy;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final void setParams(Map<String, ? extends Object> map) {
        this.params = map;
    }

    public final String getMType() {
        return this.mType;
    }

    public final List<WizardDependency> getDependsOn() {
        return this.dependsOn;
    }

    public final List<WizardEvent> getEvents() {
        return this.events;
    }

    /* compiled from: WizardAction.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardAction$Companion;", "", "<init>", "()V", "basePrimary", "Lcom/moneyfarm/data/legacy/WizardAction;", "title", "", "baseSecondary", "basePrevious", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WizardAction> serializer() {
            return WizardAction$$serializer.INSTANCE;
        }

        public static /* synthetic */ WizardAction basePrimary$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.basePrimary(str);
        }

        public final WizardAction basePrimary(String title) {
            return new WizardAction((String) null, title, (List) null, (String) null, (String) null, (String) null, (Map) null, Type.Primary.getKey(), (List) null, (List) null, 893, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ WizardAction baseSecondary$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.baseSecondary(str);
        }

        public final WizardAction baseSecondary(String title) {
            return new WizardAction((String) null, title, (List) null, (String) null, (String) null, (String) null, (Map) null, Type.Secondary.getKey(), (List) null, (List) null, 893, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ WizardAction basePrevious$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.basePrevious(str);
        }

        public final WizardAction basePrevious(String title) {
            return new WizardAction((String) null, title, (List) null, (String) null, (String) null, (String) null, (Map) null, Type.Previous.getKey(), (List) null, (List) null, 893, (DefaultConstructorMarker) null);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: WizardAction.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardAction$Type;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "weight", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getKey", "()Ljava/lang/String;", "getWeight", "()I", "Primary", "Secondary", "Previous", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final String key;
        private final int weight;
        public static final Type Primary = new Type("Primary", 0, "primary", 0);
        public static final Type Secondary = new Type("Secondary", 1, "secondary", 1);
        public static final Type Previous = new Type("Previous", 2, "previous", 2);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Primary, Secondary, Previous};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        private Type(String str, int i, String str2, int i2) {
            this.key = str2;
            this.weight = i2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        public final int getWeight() {
            return this.weight;
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final Wizard.ParamsStrategy getParamsStrategy() {
        Wizard.ParamsStrategy paramsStrategy;
        String str = this.mParamsStrategy;
        Wizard.ParamsStrategy[] values = Wizard.ParamsStrategy.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                paramsStrategy = null;
                break;
            }
            paramsStrategy = values[i];
            Wizard.ParamsStrategy paramsStrategy2 = paramsStrategy;
            if (str != null && StringsKt.equals(str, paramsStrategy2.getKey(), true)) {
                break;
            }
            i++;
        }
        return paramsStrategy;
    }

    public final Type getType() {
        Type type;
        String str = this.mType;
        Type[] values = Type.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                type = null;
                break;
            }
            type = values[i];
            Type type2 = type;
            if (str != null && StringsKt.equals(str, type2.getKey(), true)) {
                break;
            }
            i++;
        }
        return type;
    }

    public final String urlWithParams() {
        return Wizard.INSTANCE.urlWithParams(this.url, this.params);
    }
}
