package com.moneyfarm.data.publicApi.lifeinsurance;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceResponse;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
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
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: LifeInsuranceResponse.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u00066789:;B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rBM\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003JA\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u000fHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\"¨\u0006<"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse;", "", "id", "", "status", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Status;", "proposal", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Application;", "payment", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Payment;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Status;Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal;Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Application;Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Payment;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Status;Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal;Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Application;Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Payment;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Status;", "getProposal$annotations", "getProposal", "()Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal;", "getApplication$annotations", "getApplication", "()Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Application;", "getPayment$annotations", "getPayment", "()Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Payment;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Proposal", "Application", "Payment", "Status", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class LifeInsuranceResponse {

    @SerializedName(ProductIntroRoute.ProductIntroConfirmation.APPLICATION)
    private final Application application;

    @SerializedName("id")
    private final String id;

    @SerializedName("payment")
    private final Payment payment;

    @SerializedName("proposal")
    private final Proposal proposal;

    @SerializedName("status")
    private final Status status;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = LifeInsuranceResponse._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceResponse.Status", Status.values(), new String[]{"draft", "proposal-filled", "proposal-not-eligible", "proposal-eligible", "proposal-ready", "proposal-rejected", "application-draft", "application-ready-to-sign", "application-signed", "application-expired", "payment-created", "payment-completed", "converted", "cancelled"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null}, null);
    }

    public static /* synthetic */ LifeInsuranceResponse copy$default(LifeInsuranceResponse lifeInsuranceResponse, String str, Status status, Proposal proposal, Application application, Payment payment, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lifeInsuranceResponse.id;
        }
        if ((i & 2) != 0) {
            status = lifeInsuranceResponse.status;
        }
        if ((i & 4) != 0) {
            proposal = lifeInsuranceResponse.proposal;
        }
        if ((i & 8) != 0) {
            application = lifeInsuranceResponse.application;
        }
        if ((i & 16) != 0) {
            payment = lifeInsuranceResponse.payment;
        }
        Payment payment2 = payment;
        Proposal proposal2 = proposal;
        return lifeInsuranceResponse.copy(str, status, proposal2, application, payment2);
    }

    @SerialName(ProductIntroRoute.ProductIntroConfirmation.APPLICATION)
    public static /* synthetic */ void getApplication$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("payment")
    public static /* synthetic */ void getPayment$annotations() {
    }

    @SerialName("proposal")
    public static /* synthetic */ void getProposal$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component3, reason: from getter */
    public final Proposal getProposal() {
        return this.proposal;
    }

    /* renamed from: component4, reason: from getter */
    public final Application getApplication() {
        return this.application;
    }

    /* renamed from: component5, reason: from getter */
    public final Payment getPayment() {
        return this.payment;
    }

    public final LifeInsuranceResponse copy(String id, Status status, Proposal proposal, Application application, Payment payment) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        return new LifeInsuranceResponse(id, status, proposal, application, payment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LifeInsuranceResponse)) {
            return false;
        }
        LifeInsuranceResponse lifeInsuranceResponse = (LifeInsuranceResponse) other;
        return Intrinsics.areEqual(this.id, lifeInsuranceResponse.id) && this.status == lifeInsuranceResponse.status && Intrinsics.areEqual(this.proposal, lifeInsuranceResponse.proposal) && Intrinsics.areEqual(this.application, lifeInsuranceResponse.application) && Intrinsics.areEqual(this.payment, lifeInsuranceResponse.payment);
    }

    public int hashCode() {
        int hashCode = ((this.id.hashCode() * 31) + this.status.hashCode()) * 31;
        Proposal proposal = this.proposal;
        int hashCode2 = (hashCode + (proposal == null ? 0 : proposal.hashCode())) * 31;
        Application application = this.application;
        int hashCode3 = (hashCode2 + (application == null ? 0 : application.hashCode())) * 31;
        Payment payment = this.payment;
        return hashCode3 + (payment != null ? payment.hashCode() : 0);
    }

    public String toString() {
        return "LifeInsuranceResponse(id=" + this.id + ", status=" + this.status + ", proposal=" + this.proposal + ", application=" + this.application + ", payment=" + this.payment + ")";
    }

    /* compiled from: LifeInsuranceResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<LifeInsuranceResponse> serializer() {
            return LifeInsuranceResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ LifeInsuranceResponse(int i, String str, Status status, Proposal proposal, Application application, Payment payment, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, LifeInsuranceResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.status = status;
        this.proposal = proposal;
        this.application = application;
        this.payment = payment;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(LifeInsuranceResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.status);
        output.encodeNullableSerializableElement(serialDesc, 2, LifeInsuranceResponse$Proposal$$serializer.INSTANCE, self.proposal);
        output.encodeNullableSerializableElement(serialDesc, 3, LifeInsuranceResponse$Application$$serializer.INSTANCE, self.application);
        output.encodeNullableSerializableElement(serialDesc, 4, LifeInsuranceResponse$Payment$$serializer.INSTANCE, self.payment);
    }

    public LifeInsuranceResponse(String id, Status status, Proposal proposal, Application application, Payment payment) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.status = status;
        this.proposal = proposal;
        this.application = application;
        this.payment = payment;
    }

    public final String getId() {
        return this.id;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final Proposal getProposal() {
        return this.proposal;
    }

    public final Application getApplication() {
        return this.application;
    }

    public final Payment getPayment() {
        return this.payment;
    }

    /* compiled from: LifeInsuranceResponse.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 22\u00020\u0001:\u0003012B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ>\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\fHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u001c\u0012\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u001b¨\u00063"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal;", "", "investmentLineDocumentId", "", "policyType", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal$PolicyType;", "portfolioModelId", "contributionOneOffAmount", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal$PolicyType;Ljava/lang/String;Ljava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal$PolicyType;Ljava/lang/String;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvestmentLineDocumentId$annotations", "()V", "getInvestmentLineDocumentId", "()Ljava/lang/String;", "getPolicyType$annotations", "getPolicyType", "()Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal$PolicyType;", "getPortfolioModelId$annotations", "getPortfolioModelId", "getContributionOneOffAmount$annotations", "getContributionOneOffAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal$PolicyType;Ljava/lang/String;Ljava/lang/Double;)Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "PolicyType", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Proposal {

        @SerializedName("contributionOneOffAmount")
        private final Double contributionOneOffAmount;

        @SerializedName("investmentLineDocumentId")
        private final String investmentLineDocumentId;

        @SerializedName("policyType")
        private final PolicyType policyType;

        @SerializedName("portfolioModelId")
        private final String portfolioModelId;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceResponse$Proposal$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = LifeInsuranceResponse.Proposal._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null, null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceResponse.Proposal.PolicyType", PolicyType.values(), new String[]{"ramo-primo", "multiramo"}, new Annotation[][]{null, null}, null);
        }

        public static /* synthetic */ Proposal copy$default(Proposal proposal, String str, PolicyType policyType, String str2, Double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = proposal.investmentLineDocumentId;
            }
            if ((i & 2) != 0) {
                policyType = proposal.policyType;
            }
            if ((i & 4) != 0) {
                str2 = proposal.portfolioModelId;
            }
            if ((i & 8) != 0) {
                d = proposal.contributionOneOffAmount;
            }
            return proposal.copy(str, policyType, str2, d);
        }

        @SerialName("contributionOneOffAmount")
        public static /* synthetic */ void getContributionOneOffAmount$annotations() {
        }

        @SerialName("investmentLineDocumentId")
        public static /* synthetic */ void getInvestmentLineDocumentId$annotations() {
        }

        @SerialName("policyType")
        public static /* synthetic */ void getPolicyType$annotations() {
        }

        @SerialName("portfolioModelId")
        public static /* synthetic */ void getPortfolioModelId$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getInvestmentLineDocumentId() {
            return this.investmentLineDocumentId;
        }

        /* renamed from: component2, reason: from getter */
        public final PolicyType getPolicyType() {
            return this.policyType;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPortfolioModelId() {
            return this.portfolioModelId;
        }

        /* renamed from: component4, reason: from getter */
        public final Double getContributionOneOffAmount() {
            return this.contributionOneOffAmount;
        }

        public final Proposal copy(String investmentLineDocumentId, PolicyType policyType, String portfolioModelId, Double contributionOneOffAmount) {
            return new Proposal(investmentLineDocumentId, policyType, portfolioModelId, contributionOneOffAmount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Proposal)) {
                return false;
            }
            Proposal proposal = (Proposal) other;
            return Intrinsics.areEqual(this.investmentLineDocumentId, proposal.investmentLineDocumentId) && this.policyType == proposal.policyType && Intrinsics.areEqual(this.portfolioModelId, proposal.portfolioModelId) && Intrinsics.areEqual((Object) this.contributionOneOffAmount, (Object) proposal.contributionOneOffAmount);
        }

        public int hashCode() {
            String str = this.investmentLineDocumentId;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            PolicyType policyType = this.policyType;
            int hashCode2 = (hashCode + (policyType == null ? 0 : policyType.hashCode())) * 31;
            String str2 = this.portfolioModelId;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Double d = this.contributionOneOffAmount;
            return hashCode3 + (d != null ? d.hashCode() : 0);
        }

        public String toString() {
            return "Proposal(investmentLineDocumentId=" + this.investmentLineDocumentId + ", policyType=" + this.policyType + ", portfolioModelId=" + this.portfolioModelId + ", contributionOneOffAmount=" + this.contributionOneOffAmount + ")";
        }

        /* compiled from: LifeInsuranceResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Proposal> serializer() {
                return LifeInsuranceResponse$Proposal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Proposal(int i, String str, PolicyType policyType, String str2, Double d, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (i & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i, 15, LifeInsuranceResponse$Proposal$$serializer.INSTANCE.getDescriptor());
            }
            this.investmentLineDocumentId = str;
            this.policyType = policyType;
            this.portfolioModelId = str2;
            this.contributionOneOffAmount = d;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Proposal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.investmentLineDocumentId);
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.policyType);
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.portfolioModelId);
            output.encodeNullableSerializableElement(serialDesc, 3, DoubleSerializer.INSTANCE, self.contributionOneOffAmount);
        }

        public Proposal(String str, PolicyType policyType, String str2, Double d) {
            this.investmentLineDocumentId = str;
            this.policyType = policyType;
            this.portfolioModelId = str2;
            this.contributionOneOffAmount = d;
        }

        public final String getInvestmentLineDocumentId() {
            return this.investmentLineDocumentId;
        }

        public final PolicyType getPolicyType() {
            return this.policyType;
        }

        public final String getPortfolioModelId() {
            return this.portfolioModelId;
        }

        public final Double getContributionOneOffAmount() {
            return this.contributionOneOffAmount;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: LifeInsuranceResponse.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Proposal$PolicyType;", "", "<init>", "(Ljava/lang/String;I)V", "FirstBranch", "MultiBranch", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class PolicyType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ PolicyType[] $VALUES;

            @SerializedName("ramo-primo")
            @SerialName("ramo-primo")
            public static final PolicyType FirstBranch = new PolicyType("FirstBranch", 0);

            @SerializedName("multiramo")
            @SerialName("multiramo")
            public static final PolicyType MultiBranch = new PolicyType("MultiBranch", 1);

            private static final /* synthetic */ PolicyType[] $values() {
                return new PolicyType[]{FirstBranch, MultiBranch};
            }

            public static EnumEntries<PolicyType> getEntries() {
                return $ENTRIES;
            }

            public static PolicyType valueOf(String str) {
                return (PolicyType) Enum.valueOf(PolicyType.class, str);
            }

            public static PolicyType[] values() {
                return (PolicyType[]) $VALUES.clone();
            }

            private PolicyType(String str, int i) {
            }

            static {
                PolicyType[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }

    /* compiled from: LifeInsuranceResponse.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006$"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Application;", "", "signatureUrl", "", "expirationDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSignatureUrl$annotations", "()V", "getSignatureUrl", "()Ljava/lang/String;", "getExpirationDate$annotations", "getExpirationDate", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Application {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("expirationDate")
        private final String expirationDate;

        @SerializedName("signatureUrl")
        private final String signatureUrl;

        public static /* synthetic */ Application copy$default(Application application, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = application.signatureUrl;
            }
            if ((i & 2) != 0) {
                str2 = application.expirationDate;
            }
            return application.copy(str, str2);
        }

        @SerialName("expirationDate")
        public static /* synthetic */ void getExpirationDate$annotations() {
        }

        @SerialName("signatureUrl")
        public static /* synthetic */ void getSignatureUrl$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getSignatureUrl() {
            return this.signatureUrl;
        }

        /* renamed from: component2, reason: from getter */
        public final String getExpirationDate() {
            return this.expirationDate;
        }

        public final Application copy(String signatureUrl, String expirationDate) {
            return new Application(signatureUrl, expirationDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Application)) {
                return false;
            }
            Application application = (Application) other;
            return Intrinsics.areEqual(this.signatureUrl, application.signatureUrl) && Intrinsics.areEqual(this.expirationDate, application.expirationDate);
        }

        public int hashCode() {
            String str = this.signatureUrl;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.expirationDate;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Application(signatureUrl=" + this.signatureUrl + ", expirationDate=" + this.expirationDate + ")";
        }

        /* compiled from: LifeInsuranceResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Application$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Application;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Application> serializer() {
                return LifeInsuranceResponse$Application$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Application(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, LifeInsuranceResponse$Application$$serializer.INSTANCE.getDescriptor());
            }
            this.signatureUrl = str;
            this.expirationDate = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Application self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.signatureUrl);
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.expirationDate);
        }

        public Application(String str, String str2) {
            this.signatureUrl = str;
            this.expirationDate = str2;
        }

        public final String getSignatureUrl() {
            return this.signatureUrl;
        }

        public final String getExpirationDate() {
            return this.expirationDate;
        }
    }

    /* compiled from: LifeInsuranceResponse.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\nHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0015\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011¨\u0006,"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Payment;", "", "bankAccountId", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", TypedValues.Custom.S_REFERENCE, "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBankAccountId$annotations", "()V", "getBankAccountId", "()Ljava/lang/String;", "getAmount$annotations", "getAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getReference$annotations", "getReference", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Payment;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Payment {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        private final Double amount;

        @SerializedName("bankAccountId")
        private final String bankAccountId;

        @SerializedName(TypedValues.Custom.S_REFERENCE)
        private final String reference;

        public static /* synthetic */ Payment copy$default(Payment payment, String str, Double d, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = payment.bankAccountId;
            }
            if ((i & 2) != 0) {
                d = payment.amount;
            }
            if ((i & 4) != 0) {
                str2 = payment.reference;
            }
            return payment.copy(str, d, str2);
        }

        @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        public static /* synthetic */ void getAmount$annotations() {
        }

        @SerialName("bankAccountId")
        public static /* synthetic */ void getBankAccountId$annotations() {
        }

        @SerialName(TypedValues.Custom.S_REFERENCE)
        public static /* synthetic */ void getReference$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getBankAccountId() {
            return this.bankAccountId;
        }

        /* renamed from: component2, reason: from getter */
        public final Double getAmount() {
            return this.amount;
        }

        /* renamed from: component3, reason: from getter */
        public final String getReference() {
            return this.reference;
        }

        public final Payment copy(String bankAccountId, Double amount, String reference) {
            return new Payment(bankAccountId, amount, reference);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payment)) {
                return false;
            }
            Payment payment = (Payment) other;
            return Intrinsics.areEqual(this.bankAccountId, payment.bankAccountId) && Intrinsics.areEqual((Object) this.amount, (Object) payment.amount) && Intrinsics.areEqual(this.reference, payment.reference);
        }

        public int hashCode() {
            String str = this.bankAccountId;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            Double d = this.amount;
            int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
            String str2 = this.reference;
            return hashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Payment(bankAccountId=" + this.bankAccountId + ", amount=" + this.amount + ", reference=" + this.reference + ")";
        }

        /* compiled from: LifeInsuranceResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Payment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Payment;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Payment> serializer() {
                return LifeInsuranceResponse$Payment$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Payment(int i, String str, Double d, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, LifeInsuranceResponse$Payment$$serializer.INSTANCE.getDescriptor());
            }
            this.bankAccountId = str;
            this.amount = d;
            this.reference = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Payment self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.bankAccountId);
            output.encodeNullableSerializableElement(serialDesc, 1, DoubleSerializer.INSTANCE, self.amount);
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.reference);
        }

        public Payment(String str, Double d, String str2) {
            this.bankAccountId = str;
            this.amount = d;
            this.reference = str2;
        }

        public final String getBankAccountId() {
            return this.bankAccountId;
        }

        public final Double getAmount() {
            return this.amount;
        }

        public final String getReference() {
            return this.reference;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: LifeInsuranceResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Draft", "ProposalFilled", "ProposalNotEligible", "ProposalEligible", "ProposalReady", "ProposalRejected", "ApplicationDraft", "ApplicationReadyToSign", "ApplicationSigned", "ApplicationExpired", "PaymentCreated", "PaymentCompleted", "Converted", "Cancelled", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;

        @SerializedName("draft")
        @SerialName("draft")
        public static final Status Draft = new Status("Draft", 0);

        @SerializedName("proposal-filled")
        @SerialName("proposal-filled")
        public static final Status ProposalFilled = new Status("ProposalFilled", 1);

        @SerializedName("proposal-not-eligible")
        @SerialName("proposal-not-eligible")
        public static final Status ProposalNotEligible = new Status("ProposalNotEligible", 2);

        @SerializedName("proposal-eligible")
        @SerialName("proposal-eligible")
        public static final Status ProposalEligible = new Status("ProposalEligible", 3);

        @SerializedName("proposal-ready")
        @SerialName("proposal-ready")
        public static final Status ProposalReady = new Status("ProposalReady", 4);

        @SerializedName("proposal-rejected")
        @SerialName("proposal-rejected")
        public static final Status ProposalRejected = new Status("ProposalRejected", 5);

        @SerializedName("application-draft")
        @SerialName("application-draft")
        public static final Status ApplicationDraft = new Status("ApplicationDraft", 6);

        @SerializedName("application-ready-to-sign")
        @SerialName("application-ready-to-sign")
        public static final Status ApplicationReadyToSign = new Status("ApplicationReadyToSign", 7);

        @SerializedName("application-signed")
        @SerialName("application-signed")
        public static final Status ApplicationSigned = new Status("ApplicationSigned", 8);

        @SerializedName("application-expired")
        @SerialName("application-expired")
        public static final Status ApplicationExpired = new Status("ApplicationExpired", 9);

        @SerializedName("payment-created")
        @SerialName("payment-created")
        public static final Status PaymentCreated = new Status("PaymentCreated", 10);

        @SerializedName("payment-completed")
        @SerialName("payment-completed")
        public static final Status PaymentCompleted = new Status("PaymentCompleted", 11);

        @SerializedName("converted")
        @SerialName("converted")
        public static final Status Converted = new Status("Converted", 12);

        @SerializedName("cancelled")
        @SerialName("cancelled")
        public static final Status Cancelled = new Status("Cancelled", 13);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Draft, ProposalFilled, ProposalNotEligible, ProposalEligible, ProposalReady, ProposalRejected, ApplicationDraft, ApplicationReadyToSign, ApplicationSigned, ApplicationExpired, PaymentCreated, PaymentCompleted, Converted, Cancelled};
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        private Status(String str, int i) {
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
