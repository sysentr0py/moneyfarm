package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: CorporateAction.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002FGBa\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011Bu\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jm\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u0013HÖ\u0001J\t\u0010=\u001a\u00020\u0005HÖ\u0001J%\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0001¢\u0006\u0002\bER\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001dR\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\"R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010%R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010(R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010\u0018\u001a\u0004\b*\u0010\u001dR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u001dR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010\u0018\u001a\u0004\b.\u0010\u001d¨\u0006H"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/CorporateAction;", "", "eventType", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionEventType;", "id", "", "instrumentId", "status", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionStatus;", "corporateActionType", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionType;", "decisionStatus", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionDecisionStatus;", "exDate", "effectiveDate", "payDate", "<init>", "(Lcom/moneyfarm/data/publicApi/instruments/CorporateActionEventType;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionStatus;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionType;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionDecisionStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/instruments/CorporateActionEventType;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionStatus;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionType;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionDecisionStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEventType$annotations", "()V", "getEventType", "()Lcom/moneyfarm/data/publicApi/instruments/CorporateActionEventType;", "getId$annotations", "getId", "()Ljava/lang/String;", "getInstrumentId$annotations", "getInstrumentId", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/instruments/CorporateActionStatus;", "getCorporateActionType$annotations", "getCorporateActionType", "()Lcom/moneyfarm/data/publicApi/instruments/CorporateActionType;", "getDecisionStatus$annotations", "getDecisionStatus", "()Lcom/moneyfarm/data/publicApi/instruments/CorporateActionDecisionStatus;", "getExDate$annotations", "getExDate", "getEffectiveDate$annotations", "getEffectiveDate", "getPayDate$annotations", "getPayDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class CorporateAction {

    @SerializedName("corporateActionType")
    private final CorporateActionType corporateActionType;

    @SerializedName("decisionStatus")
    private final CorporateActionDecisionStatus decisionStatus;

    @SerializedName("effectiveDate")
    private final String effectiveDate;

    @SerializedName("eventType")
    private final CorporateActionEventType eventType;

    @SerializedName("exDate")
    private final String exDate;

    @SerializedName("id")
    private final String id;

    @SerializedName("instrumentId")
    private final String instrumentId;

    @SerializedName("payDate")
    private final String payDate;

    @SerializedName("status")
    private final CorporateActionStatus status;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateAction$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = CorporateAction._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateAction$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = CorporateAction._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateAction$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = CorporateAction._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateAction$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = CorporateAction._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.CorporateActionEventType", CorporateActionEventType.values(), new String[]{"maturity", "partial-maturity", "early-maturity", "call-on-intermediate-security", "consent", "disclosure", "dividend-reinvestment", "repurchase-offer", "dividend-option", "conversion", "exchange", "extra-ordinary-general-meeting", "warrant-exercise", "annual-general-meeting", "ordinary-general-meeting", "tender-offer", "intermediate-security-distribution", "stock-split", "reverse-stock-split", "merger", "capital-increase", "delisting", "bonus-issue"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.CorporateActionStatus", CorporateActionStatus.values(), new String[]{"upcoming", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "complete"}, new Annotation[][]{null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.CorporateActionType", CorporateActionType.values(), new String[]{"mandatory", "voluntary"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.CorporateActionDecisionStatus", CorporateActionDecisionStatus.values(), new String[]{"approved", "cancelled", "completed", "confirmed", "preliminary", "withdrawn"}, new Annotation[][]{null, null, null, null, null, null}, null);
    }

    public static /* synthetic */ CorporateAction copy$default(CorporateAction corporateAction, CorporateActionEventType corporateActionEventType, String str, String str2, CorporateActionStatus corporateActionStatus, CorporateActionType corporateActionType, CorporateActionDecisionStatus corporateActionDecisionStatus, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            corporateActionEventType = corporateAction.eventType;
        }
        if ((i & 2) != 0) {
            str = corporateAction.id;
        }
        if ((i & 4) != 0) {
            str2 = corporateAction.instrumentId;
        }
        if ((i & 8) != 0) {
            corporateActionStatus = corporateAction.status;
        }
        if ((i & 16) != 0) {
            corporateActionType = corporateAction.corporateActionType;
        }
        if ((i & 32) != 0) {
            corporateActionDecisionStatus = corporateAction.decisionStatus;
        }
        if ((i & 64) != 0) {
            str3 = corporateAction.exDate;
        }
        if ((i & 128) != 0) {
            str4 = corporateAction.effectiveDate;
        }
        if ((i & 256) != 0) {
            str5 = corporateAction.payDate;
        }
        String str6 = str4;
        String str7 = str5;
        CorporateActionDecisionStatus corporateActionDecisionStatus2 = corporateActionDecisionStatus;
        String str8 = str3;
        CorporateActionType corporateActionType2 = corporateActionType;
        String str9 = str2;
        return corporateAction.copy(corporateActionEventType, str, str9, corporateActionStatus, corporateActionType2, corporateActionDecisionStatus2, str8, str6, str7);
    }

    @SerialName("corporateActionType")
    public static /* synthetic */ void getCorporateActionType$annotations() {
    }

    @SerialName("decisionStatus")
    public static /* synthetic */ void getDecisionStatus$annotations() {
    }

    @SerialName("effectiveDate")
    public static /* synthetic */ void getEffectiveDate$annotations() {
    }

    @SerialName("eventType")
    public static /* synthetic */ void getEventType$annotations() {
    }

    @SerialName("exDate")
    public static /* synthetic */ void getExDate$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("instrumentId")
    public static /* synthetic */ void getInstrumentId$annotations() {
    }

    @SerialName("payDate")
    public static /* synthetic */ void getPayDate$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final CorporateActionEventType getEventType() {
        return this.eventType;
    }

    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component4, reason: from getter */
    public final CorporateActionStatus getStatus() {
        return this.status;
    }

    /* renamed from: component5, reason: from getter */
    public final CorporateActionType getCorporateActionType() {
        return this.corporateActionType;
    }

    /* renamed from: component6, reason: from getter */
    public final CorporateActionDecisionStatus getDecisionStatus() {
        return this.decisionStatus;
    }

    /* renamed from: component7, reason: from getter */
    public final String getExDate() {
        return this.exDate;
    }

    /* renamed from: component8, reason: from getter */
    public final String getEffectiveDate() {
        return this.effectiveDate;
    }

    /* renamed from: component9, reason: from getter */
    public final String getPayDate() {
        return this.payDate;
    }

    public final CorporateAction copy(CorporateActionEventType eventType, String id, String instrumentId, CorporateActionStatus status, CorporateActionType corporateActionType, CorporateActionDecisionStatus decisionStatus, String exDate, String effectiveDate, String payDate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(corporateActionType, "corporateActionType");
        return new CorporateAction(eventType, id, instrumentId, status, corporateActionType, decisionStatus, exDate, effectiveDate, payDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporateAction)) {
            return false;
        }
        CorporateAction corporateAction = (CorporateAction) other;
        return this.eventType == corporateAction.eventType && Intrinsics.areEqual(this.id, corporateAction.id) && Intrinsics.areEqual(this.instrumentId, corporateAction.instrumentId) && this.status == corporateAction.status && this.corporateActionType == corporateAction.corporateActionType && this.decisionStatus == corporateAction.decisionStatus && Intrinsics.areEqual(this.exDate, corporateAction.exDate) && Intrinsics.areEqual(this.effectiveDate, corporateAction.effectiveDate) && Intrinsics.areEqual(this.payDate, corporateAction.payDate);
    }

    public int hashCode() {
        CorporateActionEventType corporateActionEventType = this.eventType;
        int hashCode = (((((((((corporateActionEventType == null ? 0 : corporateActionEventType.hashCode()) * 31) + this.id.hashCode()) * 31) + this.instrumentId.hashCode()) * 31) + this.status.hashCode()) * 31) + this.corporateActionType.hashCode()) * 31;
        CorporateActionDecisionStatus corporateActionDecisionStatus = this.decisionStatus;
        int hashCode2 = (hashCode + (corporateActionDecisionStatus == null ? 0 : corporateActionDecisionStatus.hashCode())) * 31;
        String str = this.exDate;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.effectiveDate;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payDate;
        return hashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CorporateAction(eventType=" + this.eventType + ", id=" + this.id + ", instrumentId=" + this.instrumentId + ", status=" + this.status + ", corporateActionType=" + this.corporateActionType + ", decisionStatus=" + this.decisionStatus + ", exDate=" + this.exDate + ", effectiveDate=" + this.effectiveDate + ", payDate=" + this.payDate + ")";
    }

    /* compiled from: CorporateAction.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/CorporateAction$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateAction;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CorporateAction> serializer() {
            return CorporateAction$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CorporateAction(int i, CorporateActionEventType corporateActionEventType, String str, String str2, CorporateActionStatus corporateActionStatus, CorporateActionType corporateActionType, CorporateActionDecisionStatus corporateActionDecisionStatus, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, CorporateAction$$serializer.INSTANCE.getDescriptor());
        }
        this.eventType = corporateActionEventType;
        this.id = str;
        this.instrumentId = str2;
        this.status = corporateActionStatus;
        this.corporateActionType = corporateActionType;
        if ((i & 32) == 0) {
            this.decisionStatus = null;
        } else {
            this.decisionStatus = corporateActionDecisionStatus;
        }
        if ((i & 64) == 0) {
            this.exDate = null;
        } else {
            this.exDate = str3;
        }
        if ((i & 128) == 0) {
            this.effectiveDate = null;
        } else {
            this.effectiveDate = str4;
        }
        if ((i & 256) == 0) {
            this.payDate = null;
        } else {
            this.payDate = str5;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(CorporateAction self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.eventType);
        output.encodeStringElement(serialDesc, 1, self.id);
        output.encodeStringElement(serialDesc, 2, self.instrumentId);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.status);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.corporateActionType);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.decisionStatus != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.decisionStatus);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.exDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.exDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.effectiveDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.effectiveDate);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.payDate == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.payDate);
    }

    public CorporateAction(CorporateActionEventType corporateActionEventType, String id, String instrumentId, CorporateActionStatus status, CorporateActionType corporateActionType, CorporateActionDecisionStatus corporateActionDecisionStatus, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(corporateActionType, "corporateActionType");
        this.eventType = corporateActionEventType;
        this.id = id;
        this.instrumentId = instrumentId;
        this.status = status;
        this.corporateActionType = corporateActionType;
        this.decisionStatus = corporateActionDecisionStatus;
        this.exDate = str;
        this.effectiveDate = str2;
        this.payDate = str3;
    }

    public /* synthetic */ CorporateAction(CorporateActionEventType corporateActionEventType, String str, String str2, CorporateActionStatus corporateActionStatus, CorporateActionType corporateActionType, CorporateActionDecisionStatus corporateActionDecisionStatus, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(corporateActionEventType, str, str2, corporateActionStatus, corporateActionType, (i & 32) != 0 ? null : corporateActionDecisionStatus, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5);
    }

    public final CorporateActionEventType getEventType() {
        return this.eventType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final CorporateActionStatus getStatus() {
        return this.status;
    }

    public final CorporateActionType getCorporateActionType() {
        return this.corporateActionType;
    }

    public final CorporateActionDecisionStatus getDecisionStatus() {
        return this.decisionStatus;
    }

    public final String getExDate() {
        return this.exDate;
    }

    public final String getEffectiveDate() {
        return this.effectiveDate;
    }

    public final String getPayDate() {
        return this.payDate;
    }
}
