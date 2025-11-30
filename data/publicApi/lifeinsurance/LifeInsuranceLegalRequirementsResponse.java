package com.moneyfarm.data.publicApi.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: LifeInsuranceLegalRequirementsResponse.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011¨\u0006,"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceLegalRequirementsResponse;", "", "digitalSellingAgreement", "", "documentationTransmissionAgreement", LifeInsurancePortfolioApplicationRoute.BIOMETRIC_DATA_USAGE_AGREEMENT, LifeInsurancePortfolioApplicationRoute.TERMS_AND_CONDITIONS_AGREEMENT, "<init>", "(ZZZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDigitalSellingAgreement$annotations", "()V", "getDigitalSellingAgreement", "()Z", "getDocumentationTransmissionAgreement$annotations", "getDocumentationTransmissionAgreement", "getBiometricDataUsageAgreement$annotations", "getBiometricDataUsageAgreement", "getTermsAndConditionsAgreement$annotations", "getTermsAndConditionsAgreement", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class LifeInsuranceLegalRequirementsResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BIOMETRIC_DATA_USAGE_AGREEMENT)
    private final boolean biometricDataUsageAgreement;

    @SerializedName("digitalSellingAgreement")
    private final boolean digitalSellingAgreement;

    @SerializedName("documentationTransmissionAgreement")
    private final boolean documentationTransmissionAgreement;

    @SerializedName(LifeInsurancePortfolioApplicationRoute.TERMS_AND_CONDITIONS_AGREEMENT)
    private final boolean termsAndConditionsAgreement;

    public static /* synthetic */ LifeInsuranceLegalRequirementsResponse copy$default(LifeInsuranceLegalRequirementsResponse lifeInsuranceLegalRequirementsResponse, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = lifeInsuranceLegalRequirementsResponse.digitalSellingAgreement;
        }
        if ((i & 2) != 0) {
            z2 = lifeInsuranceLegalRequirementsResponse.documentationTransmissionAgreement;
        }
        if ((i & 4) != 0) {
            z3 = lifeInsuranceLegalRequirementsResponse.biometricDataUsageAgreement;
        }
        if ((i & 8) != 0) {
            z4 = lifeInsuranceLegalRequirementsResponse.termsAndConditionsAgreement;
        }
        return lifeInsuranceLegalRequirementsResponse.copy(z, z2, z3, z4);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BIOMETRIC_DATA_USAGE_AGREEMENT)
    public static /* synthetic */ void getBiometricDataUsageAgreement$annotations() {
    }

    @SerialName("digitalSellingAgreement")
    public static /* synthetic */ void getDigitalSellingAgreement$annotations() {
    }

    @SerialName("documentationTransmissionAgreement")
    public static /* synthetic */ void getDocumentationTransmissionAgreement$annotations() {
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.TERMS_AND_CONDITIONS_AGREEMENT)
    public static /* synthetic */ void getTermsAndConditionsAgreement$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getDigitalSellingAgreement() {
        return this.digitalSellingAgreement;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getDocumentationTransmissionAgreement() {
        return this.documentationTransmissionAgreement;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getBiometricDataUsageAgreement() {
        return this.biometricDataUsageAgreement;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getTermsAndConditionsAgreement() {
        return this.termsAndConditionsAgreement;
    }

    public final LifeInsuranceLegalRequirementsResponse copy(boolean digitalSellingAgreement, boolean documentationTransmissionAgreement, boolean biometricDataUsageAgreement, boolean termsAndConditionsAgreement) {
        return new LifeInsuranceLegalRequirementsResponse(digitalSellingAgreement, documentationTransmissionAgreement, biometricDataUsageAgreement, termsAndConditionsAgreement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LifeInsuranceLegalRequirementsResponse)) {
            return false;
        }
        LifeInsuranceLegalRequirementsResponse lifeInsuranceLegalRequirementsResponse = (LifeInsuranceLegalRequirementsResponse) other;
        return this.digitalSellingAgreement == lifeInsuranceLegalRequirementsResponse.digitalSellingAgreement && this.documentationTransmissionAgreement == lifeInsuranceLegalRequirementsResponse.documentationTransmissionAgreement && this.biometricDataUsageAgreement == lifeInsuranceLegalRequirementsResponse.biometricDataUsageAgreement && this.termsAndConditionsAgreement == lifeInsuranceLegalRequirementsResponse.termsAndConditionsAgreement;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.digitalSellingAgreement) * 31) + Boolean.hashCode(this.documentationTransmissionAgreement)) * 31) + Boolean.hashCode(this.biometricDataUsageAgreement)) * 31) + Boolean.hashCode(this.termsAndConditionsAgreement);
    }

    public String toString() {
        return "LifeInsuranceLegalRequirementsResponse(digitalSellingAgreement=" + this.digitalSellingAgreement + ", documentationTransmissionAgreement=" + this.documentationTransmissionAgreement + ", biometricDataUsageAgreement=" + this.biometricDataUsageAgreement + ", termsAndConditionsAgreement=" + this.termsAndConditionsAgreement + ")";
    }

    /* compiled from: LifeInsuranceLegalRequirementsResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceLegalRequirementsResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceLegalRequirementsResponse;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<LifeInsuranceLegalRequirementsResponse> serializer() {
            return LifeInsuranceLegalRequirementsResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ LifeInsuranceLegalRequirementsResponse(int i, boolean z, boolean z2, boolean z3, boolean z4, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, LifeInsuranceLegalRequirementsResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.digitalSellingAgreement = z;
        this.documentationTransmissionAgreement = z2;
        this.biometricDataUsageAgreement = z3;
        this.termsAndConditionsAgreement = z4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(LifeInsuranceLegalRequirementsResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeBooleanElement(serialDesc, 0, self.digitalSellingAgreement);
        output.encodeBooleanElement(serialDesc, 1, self.documentationTransmissionAgreement);
        output.encodeBooleanElement(serialDesc, 2, self.biometricDataUsageAgreement);
        output.encodeBooleanElement(serialDesc, 3, self.termsAndConditionsAgreement);
    }

    public LifeInsuranceLegalRequirementsResponse(boolean z, boolean z2, boolean z3, boolean z4) {
        this.digitalSellingAgreement = z;
        this.documentationTransmissionAgreement = z2;
        this.biometricDataUsageAgreement = z3;
        this.termsAndConditionsAgreement = z4;
    }

    public final boolean getDigitalSellingAgreement() {
        return this.digitalSellingAgreement;
    }

    public final boolean getDocumentationTransmissionAgreement() {
        return this.documentationTransmissionAgreement;
    }

    public final boolean getBiometricDataUsageAgreement() {
        return this.biometricDataUsageAgreement;
    }

    public final boolean getTermsAndConditionsAgreement() {
        return this.termsAndConditionsAgreement;
    }
}
