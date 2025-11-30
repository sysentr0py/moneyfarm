package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.publicApi.InvestmentTypeKt;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.router.AppRoute;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebBreadcrumbEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: Wizard.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0005+,-./B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nBE\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J7\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\fHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018¨\u00060"}, d2 = {"Lcom/moneyfarm/data/legacy/Wizard;", "", RRWebBreadcrumbEvent.EVENT_TAG, "", "Lcom/moneyfarm/data/legacy/WizardBreadcrumb;", "flows", "Lcom/moneyfarm/data/legacy/WizardFlow;", "start", "Lcom/moneyfarm/data/legacy/WizardEntryPoint;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/legacy/WizardEntryPoint;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lcom/moneyfarm/data/legacy/WizardEntryPoint;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBreadcrumb$annotations", "()V", "getBreadcrumb", "()Ljava/util/List;", "getFlows$annotations", "getFlows", "getStart$annotations", "getStart", "()Lcom/moneyfarm/data/legacy/WizardEntryPoint;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "Type", "ParamsStrategy", "ParamResolver", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class Wizard {

    @SerializedName(RRWebBreadcrumbEvent.EVENT_TAG)
    private final List<WizardBreadcrumb> breadcrumb;

    @SerializedName("flows")
    private final List<WizardFlow> flows;

    @SerializedName("start")
    private final WizardEntryPoint start;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.Wizard$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Wizard._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.Wizard$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = Wizard._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null};

    /* compiled from: Wizard.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0001H&¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/data/legacy/Wizard$ParamResolver;", "", "resolve", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface ParamResolver {
        Object resolve();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(WizardBreadcrumb$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(WizardFlow$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Wizard copy$default(Wizard wizard, List list, List list2, WizardEntryPoint wizardEntryPoint, int i, Object obj) {
        if ((i & 1) != 0) {
            list = wizard.breadcrumb;
        }
        if ((i & 2) != 0) {
            list2 = wizard.flows;
        }
        if ((i & 4) != 0) {
            wizardEntryPoint = wizard.start;
        }
        return wizard.copy(list, list2, wizardEntryPoint);
    }

    @SerialName(RRWebBreadcrumbEvent.EVENT_TAG)
    public static /* synthetic */ void getBreadcrumb$annotations() {
    }

    @Deprecated(message = "This field will no longer be supported. Don't rely on this field, is still alive for the pipDDMigrationFuture migration")
    @SerialName("flows")
    public static /* synthetic */ void getFlows$annotations() {
    }

    @SerialName("start")
    public static /* synthetic */ void getStart$annotations() {
    }

    public final List<WizardBreadcrumb> component1() {
        return this.breadcrumb;
    }

    public final List<WizardFlow> component2() {
        return this.flows;
    }

    /* renamed from: component3, reason: from getter */
    public final WizardEntryPoint getStart() {
        return this.start;
    }

    public final Wizard copy(List<WizardBreadcrumb> breadcrumb, List<WizardFlow> flows, WizardEntryPoint start) {
        Intrinsics.checkNotNullParameter(breadcrumb, "breadcrumb");
        return new Wizard(breadcrumb, flows, start);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Wizard)) {
            return false;
        }
        Wizard wizard = (Wizard) other;
        return Intrinsics.areEqual(this.breadcrumb, wizard.breadcrumb) && Intrinsics.areEqual(this.flows, wizard.flows) && Intrinsics.areEqual(this.start, wizard.start);
    }

    public int hashCode() {
        int hashCode = this.breadcrumb.hashCode() * 31;
        List<WizardFlow> list = this.flows;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        WizardEntryPoint wizardEntryPoint = this.start;
        return hashCode2 + (wizardEntryPoint != null ? wizardEntryPoint.hashCode() : 0);
    }

    public String toString() {
        return "Wizard(breadcrumb=" + this.breadcrumb + ", flows=" + this.flows + ", start=" + this.start + ")";
    }

    public /* synthetic */ Wizard(int i, List list, List list2, WizardEntryPoint wizardEntryPoint, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, Wizard$$serializer.INSTANCE.getDescriptor());
        }
        this.breadcrumb = list;
        this.flows = list2;
        this.start = wizardEntryPoint;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(Wizard self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.breadcrumb);
        output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.flows);
        output.encodeNullableSerializableElement(serialDesc, 2, WizardEntryPoint$$serializer.INSTANCE, self.start);
    }

    public Wizard(List<WizardBreadcrumb> breadcrumb, List<WizardFlow> list, WizardEntryPoint wizardEntryPoint) {
        Intrinsics.checkNotNullParameter(breadcrumb, "breadcrumb");
        this.breadcrumb = breadcrumb;
        this.flows = list;
        this.start = wizardEntryPoint;
    }

    public final List<WizardBreadcrumb> getBreadcrumb() {
        return this.breadcrumb;
    }

    public final List<WizardFlow> getFlows() {
        return this.flows;
    }

    public final WizardEntryPoint getStart() {
        return this.start;
    }

    /* compiled from: Wizard.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/legacy/Wizard$Companion;", "", "<init>", "()V", "urlWithParams", "", "url", Message.JsonKeys.PARAMS, "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/Wizard;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<Wizard> serializer() {
            return Wizard$$serializer.INSTANCE;
        }

        public final String urlWithParams(String url, Map<String, ? extends Object> params) {
            LinkedHashMap emptyMap;
            if (url == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List split$default = StringsKt.split$default((CharSequence) url, new String[]{"?"}, false, 0, 6, (Object) null);
            String str = (String) CollectionsKt.getOrNull(split$default, 1);
            if (str != null) {
                Iterator it = StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    List split$default2 = StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                    if (split$default2.size() == 2) {
                        linkedHashMap.put(split$default2.get(0), split$default2.get(1));
                    }
                }
            }
            if (params == null) {
                emptyMap = MapsKt.emptyMap();
            } else {
                emptyMap = new LinkedHashMap(MapsKt.mapCapacity(params.size()));
                Iterator<T> it2 = params.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    emptyMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            linkedHashMap.putAll(emptyMap);
            String str2 = (String) split$default.get(0);
            if (linkedHashMap.isEmpty()) {
                return str2;
            }
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append((String) entry2.getKey());
                sb.append("=");
                sb.append((String) entry2.getValue());
            }
            return str2 + "?" + ((Object) sb);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Wizard.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010$\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \"2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\"B\u001d\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010 R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006#"}, d2 = {"Lcom/moneyfarm/data/legacy/Wizard$Type;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "version", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V", "getKey", "()Ljava/lang/String;", "getVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "AddBankAccount", "AddFunds", "Disinvestment", "InitialFunding", "JisaBeneficiaryUpdate", "OnBoarding", "PersonalDetailsUpdate", "PIP", "PortfolioCreation", "ShareInvesting", "TransferJISA", "TransferSipp", "Withdrawal", "IdentificationDocumentUpdate", "PensionMiniJourney", "CreateSipp", "RemoteShowcase", "getQueryParams", "", "queryParams", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final class Type implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final Type PortfolioCreation;
        public static final Type RemoteShowcase;
        private final String key;
        private final Integer version;
        public static final Type AddBankAccount = new Type("AddBankAccount", 0, "addBankAccount", null, 2, null);
        public static final Type AddFunds = new Type("AddFunds", 1, "addFunds", null, 2, null);
        public static final Type Disinvestment = new Type("Disinvestment", 2, "disinvestment", null, 2, null);
        public static final Type InitialFunding = new Type("InitialFunding", 3, "initialFunding", null, 2, null);
        public static final Type JisaBeneficiaryUpdate = new Type("JisaBeneficiaryUpdate", 4, "jisaBeneficiaryUpdate", null, 2, null);
        public static final Type OnBoarding = new Type("OnBoarding", 5, "onboarding", 3);
        public static final Type PersonalDetailsUpdate = new Type("PersonalDetailsUpdate", 6, "personalDetailsUpdate", null, 2, null);
        public static final Type PIP = new Type("PIP", 7, InvestmentTypeKt.PIP_KEY, null, 2, null);
        public static final Type ShareInvesting = new Type("ShareInvesting", 9, AppRoute.ModalRouteContactUs.CALL_REASON_XO, null, 2, null);
        public static final Type TransferJISA = new Type("TransferJISA", 10, "transferJisa", null, 2, null);
        public static final Type TransferSipp = new Type("TransferSipp", 11, "transferSipp", null, 2, null);
        public static final Type Withdrawal = new Type("Withdrawal", 12, "withdrawal", null, 2, null);
        public static final Type IdentificationDocumentUpdate = new Type("IdentificationDocumentUpdate", 13, "identificationDocumentUpdate", null, 2, null);
        public static final Type PensionMiniJourney = new Type("PensionMiniJourney", 14, "pension-fct", null, 2, null == true ? 1 : 0);
        public static final Type CreateSipp = new Type("CreateSipp", 15, "create-sipp", null, 2, null);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{AddBankAccount, AddFunds, Disinvestment, InitialFunding, JisaBeneficiaryUpdate, OnBoarding, PersonalDetailsUpdate, PIP, PortfolioCreation, ShareInvesting, TransferJISA, TransferSipp, Withdrawal, IdentificationDocumentUpdate, PensionMiniJourney, CreateSipp, RemoteShowcase};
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

        /* compiled from: Wizard.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/Wizard$Type$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/Wizard$Type;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Type.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Type> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.moneyfarm.data.legacy.Wizard.Type", values());
        }

        private Type(String str, int i, String str2, Integer num) {
            this.key = str2;
            this.version = num;
        }

        /* synthetic */ Type(String str, int i, String str2, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, str2, (i2 & 2) != 0 ? null : num);
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        public final Integer getVersion() {
            return this.version;
        }

        /* JADX WARN: Multi-variable type inference failed */
        static {
            DefaultConstructorMarker defaultConstructorMarker = null;
            PortfolioCreation = new Type("PortfolioCreation", 8, "portfolioCreation", null, 2, defaultConstructorMarker);
            RemoteShowcase = new Type("RemoteShowcase", 16, "remoteShowcase", null, 2, defaultConstructorMarker);
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
            INSTANCE = new Companion(null);
            $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.Wizard$Type$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _init_$_anonymous_;
                    _init_$_anonymous_ = Wizard.Type._init_$_anonymous_();
                    return _init_$_anonymous_;
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Map getQueryParams$default(Type type, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getQueryParams");
            }
            if ((i & 1) != 0) {
                map = null;
            }
            return type.getQueryParams(map);
        }

        public final Map<String, String> getQueryParams(Map<String, String> queryParams) {
            LinkedHashMap linkedHashMap;
            if (queryParams == null || (linkedHashMap = MapsKt.toMutableMap(queryParams)) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            Integer num = this.version;
            if (num != null) {
                linkedHashMap.put("version", String.valueOf(num.intValue()));
            }
            return linkedHashMap;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Wizard.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \u000b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/legacy/Wizard$ParamsStrategy;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Add", "Replace", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final class ParamsStrategy implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ParamsStrategy[] $VALUES;
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final String key;
        public static final ParamsStrategy Add = new ParamsStrategy("Add", 0, "add");
        public static final ParamsStrategy Replace = new ParamsStrategy("Replace", 1, "replace");

        private static final /* synthetic */ ParamsStrategy[] $values() {
            return new ParamsStrategy[]{Add, Replace};
        }

        public static EnumEntries<ParamsStrategy> getEntries() {
            return $ENTRIES;
        }

        public static ParamsStrategy valueOf(String str) {
            return (ParamsStrategy) Enum.valueOf(ParamsStrategy.class, str);
        }

        public static ParamsStrategy[] values() {
            return (ParamsStrategy[]) $VALUES.clone();
        }

        /* compiled from: Wizard.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/Wizard$ParamsStrategy$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/Wizard$ParamsStrategy;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) ParamsStrategy.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<ParamsStrategy> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.moneyfarm.data.legacy.Wizard.ParamsStrategy", values());
        }

        private ParamsStrategy(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            ParamsStrategy[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
            INSTANCE = new Companion(null);
            $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.Wizard$ParamsStrategy$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _init_$_anonymous_;
                    _init_$_anonymous_ = Wizard.ParamsStrategy._init_$_anonymous_();
                    return _init_$_anonymous_;
                }
            });
        }
    }
}
