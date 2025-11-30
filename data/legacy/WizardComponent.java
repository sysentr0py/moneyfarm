package com.moneyfarm.data.legacy;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.domain.KeyEnum;
import io.sentry.SentryLockReason;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: WizardComponent.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0003DEFBh\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001d\b\u0002\u0010\u0004\u001a\u0017\u0012\u0004\u0012\u00020\u0006\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0007\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fBk\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\b\u0010/\u001a\u0004\u0018\u00010\u0006J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u001e\u00101\u001a\u0017\u0012\u0004\u0012\u00020\u0006\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0007\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003Jo\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u001d\b\u0002\u0010\u0004\u001a\u0017\u0012\u0004\u0012\u00020\u0006\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0007\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00032\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0011HÖ\u0001J\t\u0010;\u001a\u00020\u0006HÖ\u0001J%\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0001¢\u0006\u0002\bCR \u0010\u0002\u001a\u0004\u0018\u00010\u00038GX\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0019\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R9\u0010\u0004\u001a\u0017\u0012\u0004\u0012\u00020\u0006\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0007\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010!R$\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010$R\u001e\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010!R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00068GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0016\u001a\u0004\b(\u0010!R\u0011\u0010)\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0013\u0010+\u001a\u0004\u0018\u00010,8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006G"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardComponent;", "", "mIsMandatory", "", Message.JsonKeys.PARAMS, "", "", "Lkotlinx/serialization/Contextual;", "id", "dependsOn", "", "Lcom/moneyfarm/data/legacy/WizardDependency;", "title", "mType", "<init>", "(Ljava/lang/Boolean;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Boolean;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMIsMandatory$annotations", "()V", "getMIsMandatory", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getParams$annotations", "getParams", "()Ljava/util/Map;", "setParams", "(Ljava/util/Map;)V", "getId$annotations", "getId", "()Ljava/lang/String;", "getDependsOn$annotations", "getDependsOn", "()Ljava/util/List;", "getTitle$annotations", "getTitle", "getMType$annotations", "getMType", "isMandatory", "()Z", "type", "Lcom/moneyfarm/data/legacy/WizardComponent$Type;", "getType", "()Lcom/moneyfarm/data/legacy/WizardComponent$Type;", "debugType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/data/legacy/WizardComponent;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "Type", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class WizardComponent {

    @SerializedName("dependsOn")
    private final List<WizardDependency> dependsOn;

    @SerializedName("id")
    private final String id;

    @SerializedName("isMandatory")
    private final Boolean mIsMandatory;

    @SerializedName("type")
    private final String mType;

    @SerializedName(Message.JsonKeys.PARAMS)
    private Map<String, ? extends Object> params;

    @SerializedName("title")
    private final String title;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.WizardComponent$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = WizardComponent._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.WizardComponent$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = WizardComponent._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null};

    public WizardComponent() {
        this((Boolean) null, (Map) null, (String) null, (List) null, (String) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(new ContextualSerializer(Reflection.getOrCreateKotlinClass(Object.class), null, new KSerializer[0])));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(WizardDependency$$serializer.INSTANCE);
    }

    public static /* synthetic */ WizardComponent copy$default(WizardComponent wizardComponent, Boolean bool, Map map, String str, List list, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = wizardComponent.mIsMandatory;
        }
        if ((i & 2) != 0) {
            map = wizardComponent.params;
        }
        if ((i & 4) != 0) {
            str = wizardComponent.id;
        }
        if ((i & 8) != 0) {
            list = wizardComponent.dependsOn;
        }
        if ((i & 16) != 0) {
            str2 = wizardComponent.title;
        }
        if ((i & 32) != 0) {
            str3 = wizardComponent.mType;
        }
        String str4 = str2;
        String str5 = str3;
        return wizardComponent.copy(bool, map, str, list, str4, str5);
    }

    @SerialName("dependsOn")
    public static /* synthetic */ void getDependsOn$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("isMandatory")
    public static /* synthetic */ void getMIsMandatory$annotations() {
    }

    @SerialName("type")
    public static /* synthetic */ void getMType$annotations() {
    }

    @SerialName(Message.JsonKeys.PARAMS)
    public static /* synthetic */ void getParams$annotations() {
    }

    @SerialName("title")
    public static /* synthetic */ void getTitle$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getMIsMandatory() {
        return this.mIsMandatory;
    }

    public final Map<String, Object> component2() {
        return this.params;
    }

    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<WizardDependency> component4() {
        return this.dependsOn;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component6, reason: from getter */
    public final String getMType() {
        return this.mType;
    }

    public final WizardComponent copy(Boolean mIsMandatory, Map<String, ? extends Object> params, String id, List<WizardDependency> dependsOn, String title, String mType) {
        return new WizardComponent(mIsMandatory, params, id, dependsOn, title, mType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WizardComponent)) {
            return false;
        }
        WizardComponent wizardComponent = (WizardComponent) other;
        return Intrinsics.areEqual(this.mIsMandatory, wizardComponent.mIsMandatory) && Intrinsics.areEqual(this.params, wizardComponent.params) && Intrinsics.areEqual(this.id, wizardComponent.id) && Intrinsics.areEqual(this.dependsOn, wizardComponent.dependsOn) && Intrinsics.areEqual(this.title, wizardComponent.title) && Intrinsics.areEqual(this.mType, wizardComponent.mType);
    }

    public int hashCode() {
        Boolean bool = this.mIsMandatory;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Map<String, ? extends Object> map = this.params;
        int hashCode2 = (hashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.id;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<WizardDependency> list = this.dependsOn;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.title;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mType;
        return hashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "WizardComponent(mIsMandatory=" + this.mIsMandatory + ", params=" + this.params + ", id=" + this.id + ", dependsOn=" + this.dependsOn + ", title=" + this.title + ", mType=" + this.mType + ")";
    }

    public /* synthetic */ WizardComponent(int i, Boolean bool, Map map, String str, List list, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.mIsMandatory = null;
        } else {
            this.mIsMandatory = bool;
        }
        if ((i & 2) == 0) {
            this.params = null;
        } else {
            this.params = map;
        }
        if ((i & 4) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 8) == 0) {
            this.dependsOn = null;
        } else {
            this.dependsOn = list;
        }
        if ((i & 16) == 0) {
            this.title = null;
        } else {
            this.title = str2;
        }
        if ((i & 32) == 0) {
            this.mType = null;
        } else {
            this.mType = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(WizardComponent self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.mIsMandatory != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, BooleanSerializer.INSTANCE, self.mIsMandatory);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.params != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.params);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.dependsOn != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.dependsOn);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.title != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.title);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.mType == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.mType);
    }

    public WizardComponent(Boolean bool, Map<String, ? extends Object> map, String str, List<WizardDependency> list, String str2, String str3) {
        this.mIsMandatory = bool;
        this.params = map;
        this.id = str;
        this.dependsOn = list;
        this.title = str2;
        this.mType = str3;
    }

    public /* synthetic */ WizardComponent(Boolean bool, Map map, String str, List list, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : map, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3);
    }

    public final Boolean getMIsMandatory() {
        return this.mIsMandatory;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final void setParams(Map<String, ? extends Object> map) {
        this.params = map;
    }

    public final String getId() {
        return this.id;
    }

    public final List<WizardDependency> getDependsOn() {
        return this.dependsOn;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getMType() {
        return this.mType;
    }

    /* compiled from: WizardComponent.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardComponent$Companion;", "", "<init>", "()V", "getGroupHeader", "Lcom/moneyfarm/data/legacy/WizardComponent;", "title", "", "subtitle", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WizardComponent> serializer() {
            return WizardComponent$$serializer.INSTANCE;
        }

        public final WizardComponent getGroupHeader(String title, String subtitle) {
            return new WizardComponent((Boolean) null, MapsKt.mutableMapOf(TuplesKt.to("subtitle", subtitle)), (String) null, (List) null, title, Type.GroupHeader.getKey(), 13, (DefaultConstructorMarker) null);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: WizardComponent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b1\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4¨\u00065"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardComponent$Type;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ActionChoice", "Address", "Alert", "BirthPlace", "Boolean", "Citizenships", "ContactLinks", "ContractSignature", HttpHeaders.DATE, "DateTimeDisplay", "DirectDebitTransferConfirm", "DisplayValue", "DocumentReader", "DownloadLink", "Fees", "GroupHeader", "Iban", "InformationBox", "Level", "MultiDocumentReader", "MultiSelect", "Name", "Numeric", "OnfidoKyc", "OTP", "Paragraph", "PendingActivationPoller", "PhoneAppointment", "PhoneNumber", "PipBeneficiaries", "PipCreationFeedback", "PortfolioAmount", "PortfolioOverview", "PortfolioRecommendationPreview", "ProductIntroductory", "QuestionnaireResults", "SingleSelect", "StepChoice", "SummaryMedia", "SummaryTimeline", "TaxCountry", "Text", "ThemesSelect", "Upload", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final String key;
        public static final Type ActionChoice = new Type("ActionChoice", 0, "actionChoice");
        public static final Type Address = new Type("Address", 1, SentryLockReason.JsonKeys.ADDRESS);
        public static final Type Alert = new Type("Alert", 2, "alert");
        public static final Type BirthPlace = new Type("BirthPlace", 3, "birthPlace");
        public static final Type Boolean = new Type("Boolean", 4, TypedValues.Custom.S_BOOLEAN);
        public static final Type Citizenships = new Type("Citizenships", 5, "citizenships");
        public static final Type ContactLinks = new Type("ContactLinks", 6, "contactLinks");
        public static final Type ContractSignature = new Type("ContractSignature", 7, "contractSignature");
        public static final Type Date = new Type(HttpHeaders.DATE, 8, StringLookupFactory.KEY_DATE);
        public static final Type DateTimeDisplay = new Type("DateTimeDisplay", 9, "dateTimeDisplay");
        public static final Type DirectDebitTransferConfirm = new Type("DirectDebitTransferConfirm", 10, "directDebitTransferConfirm");
        public static final Type DisplayValue = new Type("DisplayValue", 11, "displayValue");
        public static final Type DocumentReader = new Type("DocumentReader", 12, "documentReader");
        public static final Type DownloadLink = new Type("DownloadLink", 13, "downloadLink");
        public static final Type Fees = new Type("Fees", 14, "fees");
        public static final Type GroupHeader = new Type("GroupHeader", 15, "groupHeader");
        public static final Type Iban = new Type("Iban", 16, "iban");
        public static final Type InformationBox = new Type("InformationBox", 17, "informationBox");
        public static final Type Level = new Type("Level", 18, "level");
        public static final Type MultiDocumentReader = new Type("MultiDocumentReader", 19, "multiDocumentReader");
        public static final Type MultiSelect = new Type("MultiSelect", 20, "multiSelect");
        public static final Type Name = new Type("Name", 21, "name");
        public static final Type Numeric = new Type("Numeric", 22, "numeric");
        public static final Type OnfidoKyc = new Type("OnfidoKyc", 23, "onfidoKyc");
        public static final Type OTP = new Type("OTP", 24, "otp");
        public static final Type Paragraph = new Type("Paragraph", 25, "paragraph");
        public static final Type PendingActivationPoller = new Type("PendingActivationPoller", 26, "pendingActivationPoller");
        public static final Type PhoneAppointment = new Type("PhoneAppointment", 27, "phoneAppointment");
        public static final Type PhoneNumber = new Type("PhoneNumber", 28, HintConstants.AUTOFILL_HINT_PHONE_NUMBER);
        public static final Type PipBeneficiaries = new Type("PipBeneficiaries", 29, "pipBeneficiaries");
        public static final Type PipCreationFeedback = new Type("PipCreationFeedback", 30, "pipCreationFeedback");
        public static final Type PortfolioAmount = new Type("PortfolioAmount", 31, "portfolioAmount");
        public static final Type PortfolioOverview = new Type("PortfolioOverview", 32, "portfolioOverview");
        public static final Type PortfolioRecommendationPreview = new Type("PortfolioRecommendationPreview", 33, "portfolioRecommendationPreview");
        public static final Type ProductIntroductory = new Type("ProductIntroductory", 34, "productIntroductory");
        public static final Type QuestionnaireResults = new Type("QuestionnaireResults", 35, "questionnaireResults");
        public static final Type SingleSelect = new Type("SingleSelect", 36, "singleSelect");
        public static final Type StepChoice = new Type("StepChoice", 37, "stepChoice");
        public static final Type SummaryMedia = new Type("SummaryMedia", 38, "summaryMedia");
        public static final Type SummaryTimeline = new Type("SummaryTimeline", 39, "summaryTimeline");
        public static final Type TaxCountry = new Type("TaxCountry", 40, "taxCountry");
        public static final Type Text = new Type("Text", 41, "text");
        public static final Type ThemesSelect = new Type("ThemesSelect", 42, "themesSelect");
        public static final Type Upload = new Type("Upload", 43, "upload");

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{ActionChoice, Address, Alert, BirthPlace, Boolean, Citizenships, ContactLinks, ContractSignature, Date, DateTimeDisplay, DirectDebitTransferConfirm, DisplayValue, DocumentReader, DownloadLink, Fees, GroupHeader, Iban, InformationBox, Level, MultiDocumentReader, MultiSelect, Name, Numeric, OnfidoKyc, OTP, Paragraph, PendingActivationPoller, PhoneAppointment, PhoneNumber, PipBeneficiaries, PipCreationFeedback, PortfolioAmount, PortfolioOverview, PortfolioRecommendationPreview, ProductIntroductory, QuestionnaireResults, SingleSelect, StepChoice, SummaryMedia, SummaryTimeline, TaxCountry, Text, ThemesSelect, Upload};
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

        private Type(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final boolean isMandatory() {
        Boolean bool = this.mIsMandatory;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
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

    public final String debugType() {
        return this.mType;
    }
}
