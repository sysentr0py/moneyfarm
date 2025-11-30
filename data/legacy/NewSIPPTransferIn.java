package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: SIPPTransferIn.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0002CDB[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010Bw\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\t\u00104\u001a\u00020\u000bHÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003Jm\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000bHÆ\u0001J\u0013\u00107\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0012HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001J%\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001¢\u0006\u0002\bBR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u001eR\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0017\u001a\u0004\b$\u0010\u0019R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0017\u001a\u0004\b\n\u0010&R\u001c\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0017\u001a\u0004\b\f\u0010&R\u001c\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0017\u001a\u0004\b)\u0010&R\u001c\u0010\u000e\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010&¨\u0006E"}, d2 = {"Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;", "", "supportedSubmissionType", "", TransferOnlyRoute.ARG_POLICY_NUMBER, LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "fullAmount", TransferOnlyRoute.ARG_VALUATION_DATE, "externalProviderId", "isFullTransfer", "", "isCrystallised", "hasBankruptcyOrder", "hasSafeguardedBenefits", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;ZZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSupportedSubmissionType$annotations", "()V", "getSupportedSubmissionType", "()Ljava/lang/String;", "getPolicyNumber$annotations", "getPolicyNumber", "getAmount$annotations", "getAmount", "()Ljava/math/BigDecimal;", "getFullAmount$annotations", "getFullAmount", "getValuationDate$annotations", "getValuationDate", "getExternalProviderId$annotations", "getExternalProviderId", "isFullTransfer$annotations", "()Z", "isCrystallised$annotations", "getHasBankruptcyOrder$annotations", "getHasBankruptcyOrder", "getHasSafeguardedBenefits$annotations", "getHasSafeguardedBenefits", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class NewSIPPTransferIn {

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final BigDecimal amount;

    @SerializedName("externalProviderId")
    private final String externalProviderId;

    @SerializedName("fullAmount")
    private final BigDecimal fullAmount;

    @SerializedName("hasBankruptcyOrder")
    private final boolean hasBankruptcyOrder;

    @SerializedName("hasSafeguardedBenefits")
    private final boolean hasSafeguardedBenefits;

    @SerializedName("isCrystallised")
    private final boolean isCrystallised;

    @SerializedName("isFullTransfer")
    private final boolean isFullTransfer;

    @SerializedName(TransferOnlyRoute.ARG_POLICY_NUMBER)
    private final String policyNumber;

    @SerializedName("supportedSubmissionType")
    private final String supportedSubmissionType;

    @SerializedName(TransferOnlyRoute.ARG_VALUATION_DATE)
    private final String valuationDate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.NewSIPPTransferIn$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = NewSIPPTransferIn._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.NewSIPPTransferIn$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = NewSIPPTransferIn._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ NewSIPPTransferIn copy$default(NewSIPPTransferIn newSIPPTransferIn, String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newSIPPTransferIn.supportedSubmissionType;
        }
        if ((i & 2) != 0) {
            str2 = newSIPPTransferIn.policyNumber;
        }
        if ((i & 4) != 0) {
            bigDecimal = newSIPPTransferIn.amount;
        }
        if ((i & 8) != 0) {
            bigDecimal2 = newSIPPTransferIn.fullAmount;
        }
        if ((i & 16) != 0) {
            str3 = newSIPPTransferIn.valuationDate;
        }
        if ((i & 32) != 0) {
            str4 = newSIPPTransferIn.externalProviderId;
        }
        if ((i & 64) != 0) {
            z = newSIPPTransferIn.isFullTransfer;
        }
        if ((i & 128) != 0) {
            z2 = newSIPPTransferIn.isCrystallised;
        }
        if ((i & 256) != 0) {
            z3 = newSIPPTransferIn.hasBankruptcyOrder;
        }
        if ((i & 512) != 0) {
            z4 = newSIPPTransferIn.hasSafeguardedBenefits;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        boolean z7 = z;
        boolean z8 = z2;
        String str5 = str3;
        String str6 = str4;
        return newSIPPTransferIn.copy(str, str2, bigDecimal, bigDecimal2, str5, str6, z7, z8, z5, z6);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName("externalProviderId")
    public static /* synthetic */ void getExternalProviderId$annotations() {
    }

    @SerialName("fullAmount")
    public static /* synthetic */ void getFullAmount$annotations() {
    }

    @SerialName("hasBankruptcyOrder")
    public static /* synthetic */ void getHasBankruptcyOrder$annotations() {
    }

    @SerialName("hasSafeguardedBenefits")
    public static /* synthetic */ void getHasSafeguardedBenefits$annotations() {
    }

    @SerialName(TransferOnlyRoute.ARG_POLICY_NUMBER)
    public static /* synthetic */ void getPolicyNumber$annotations() {
    }

    @SerialName("supportedSubmissionType")
    public static /* synthetic */ void getSupportedSubmissionType$annotations() {
    }

    @SerialName(TransferOnlyRoute.ARG_VALUATION_DATE)
    public static /* synthetic */ void getValuationDate$annotations() {
    }

    @SerialName("isCrystallised")
    public static /* synthetic */ void isCrystallised$annotations() {
    }

    @SerialName("isFullTransfer")
    public static /* synthetic */ void isFullTransfer$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getSupportedSubmissionType() {
        return this.supportedSubmissionType;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getHasSafeguardedBenefits() {
        return this.hasSafeguardedBenefits;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPolicyNumber() {
        return this.policyNumber;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getFullAmount() {
        return this.fullAmount;
    }

    /* renamed from: component5, reason: from getter */
    public final String getValuationDate() {
        return this.valuationDate;
    }

    /* renamed from: component6, reason: from getter */
    public final String getExternalProviderId() {
        return this.externalProviderId;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsFullTransfer() {
        return this.isFullTransfer;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsCrystallised() {
        return this.isCrystallised;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getHasBankruptcyOrder() {
        return this.hasBankruptcyOrder;
    }

    public final NewSIPPTransferIn copy(String supportedSubmissionType, String policyNumber, BigDecimal amount, BigDecimal fullAmount, String valuationDate, String externalProviderId, boolean isFullTransfer, boolean isCrystallised, boolean hasBankruptcyOrder, boolean hasSafeguardedBenefits) {
        Intrinsics.checkNotNullParameter(supportedSubmissionType, "supportedSubmissionType");
        Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(fullAmount, "fullAmount");
        Intrinsics.checkNotNullParameter(valuationDate, "valuationDate");
        Intrinsics.checkNotNullParameter(externalProviderId, "externalProviderId");
        return new NewSIPPTransferIn(supportedSubmissionType, policyNumber, amount, fullAmount, valuationDate, externalProviderId, isFullTransfer, isCrystallised, hasBankruptcyOrder, hasSafeguardedBenefits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewSIPPTransferIn)) {
            return false;
        }
        NewSIPPTransferIn newSIPPTransferIn = (NewSIPPTransferIn) other;
        return Intrinsics.areEqual(this.supportedSubmissionType, newSIPPTransferIn.supportedSubmissionType) && Intrinsics.areEqual(this.policyNumber, newSIPPTransferIn.policyNumber) && Intrinsics.areEqual(this.amount, newSIPPTransferIn.amount) && Intrinsics.areEqual(this.fullAmount, newSIPPTransferIn.fullAmount) && Intrinsics.areEqual(this.valuationDate, newSIPPTransferIn.valuationDate) && Intrinsics.areEqual(this.externalProviderId, newSIPPTransferIn.externalProviderId) && this.isFullTransfer == newSIPPTransferIn.isFullTransfer && this.isCrystallised == newSIPPTransferIn.isCrystallised && this.hasBankruptcyOrder == newSIPPTransferIn.hasBankruptcyOrder && this.hasSafeguardedBenefits == newSIPPTransferIn.hasSafeguardedBenefits;
    }

    public int hashCode() {
        return (((((((((((((((((this.supportedSubmissionType.hashCode() * 31) + this.policyNumber.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.fullAmount.hashCode()) * 31) + this.valuationDate.hashCode()) * 31) + this.externalProviderId.hashCode()) * 31) + Boolean.hashCode(this.isFullTransfer)) * 31) + Boolean.hashCode(this.isCrystallised)) * 31) + Boolean.hashCode(this.hasBankruptcyOrder)) * 31) + Boolean.hashCode(this.hasSafeguardedBenefits);
    }

    public String toString() {
        return "NewSIPPTransferIn(supportedSubmissionType=" + this.supportedSubmissionType + ", policyNumber=" + this.policyNumber + ", amount=" + this.amount + ", fullAmount=" + this.fullAmount + ", valuationDate=" + this.valuationDate + ", externalProviderId=" + this.externalProviderId + ", isFullTransfer=" + this.isFullTransfer + ", isCrystallised=" + this.isCrystallised + ", hasBankruptcyOrder=" + this.hasBankruptcyOrder + ", hasSafeguardedBenefits=" + this.hasSafeguardedBenefits + ")";
    }

    /* compiled from: SIPPTransferIn.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/NewSIPPTransferIn$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<NewSIPPTransferIn> serializer() {
            return NewSIPPTransferIn$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ NewSIPPTransferIn(int i, String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, SerializationConstructorMarker serializationConstructorMarker) {
        if (894 != (i & 894)) {
            PluginExceptionsKt.throwMissingFieldException(i, 894, NewSIPPTransferIn$$serializer.INSTANCE.getDescriptor());
        }
        this.supportedSubmissionType = (i & 1) == 0 ? "electronicTransfer" : str;
        this.policyNumber = str2;
        this.amount = bigDecimal;
        this.fullAmount = bigDecimal2;
        this.valuationDate = str3;
        this.externalProviderId = str4;
        this.isFullTransfer = z;
        if ((i & 128) == 0) {
            this.isCrystallised = false;
        } else {
            this.isCrystallised = z2;
        }
        this.hasBankruptcyOrder = z3;
        this.hasSafeguardedBenefits = z4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(NewSIPPTransferIn self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.supportedSubmissionType, "electronicTransfer")) {
            output.encodeStringElement(serialDesc, 0, self.supportedSubmissionType);
        }
        output.encodeStringElement(serialDesc, 1, self.policyNumber);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.amount);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.fullAmount);
        output.encodeStringElement(serialDesc, 4, self.valuationDate);
        output.encodeStringElement(serialDesc, 5, self.externalProviderId);
        output.encodeBooleanElement(serialDesc, 6, self.isFullTransfer);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.isCrystallised) {
            output.encodeBooleanElement(serialDesc, 7, self.isCrystallised);
        }
        output.encodeBooleanElement(serialDesc, 8, self.hasBankruptcyOrder);
        output.encodeBooleanElement(serialDesc, 9, self.hasSafeguardedBenefits);
    }

    public NewSIPPTransferIn(String supportedSubmissionType, String policyNumber, BigDecimal amount, BigDecimal fullAmount, String valuationDate, String externalProviderId, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(supportedSubmissionType, "supportedSubmissionType");
        Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(fullAmount, "fullAmount");
        Intrinsics.checkNotNullParameter(valuationDate, "valuationDate");
        Intrinsics.checkNotNullParameter(externalProviderId, "externalProviderId");
        this.supportedSubmissionType = supportedSubmissionType;
        this.policyNumber = policyNumber;
        this.amount = amount;
        this.fullAmount = fullAmount;
        this.valuationDate = valuationDate;
        this.externalProviderId = externalProviderId;
        this.isFullTransfer = z;
        this.isCrystallised = z2;
        this.hasBankruptcyOrder = z3;
        this.hasSafeguardedBenefits = z4;
    }

    public final String getSupportedSubmissionType() {
        return this.supportedSubmissionType;
    }

    public /* synthetic */ NewSIPPTransferIn(String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "electronicTransfer" : str, str2, bigDecimal, bigDecimal2, str3, str4, z, (i & 128) != 0 ? false : z2, z3, z4);
    }

    public final String getPolicyNumber() {
        return this.policyNumber;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final BigDecimal getFullAmount() {
        return this.fullAmount;
    }

    public final String getValuationDate() {
        return this.valuationDate;
    }

    public final String getExternalProviderId() {
        return this.externalProviderId;
    }

    public final boolean isFullTransfer() {
        return this.isFullTransfer;
    }

    public final boolean isCrystallised() {
        return this.isCrystallised;
    }

    public final boolean getHasBankruptcyOrder() {
        return this.hasBankruptcyOrder;
    }

    public final boolean getHasSafeguardedBenefits() {
        return this.hasSafeguardedBenefits;
    }
}
