package com.moneyfarm.data.publicApi.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: UpdateLifeInsuranceLegalRequirementsRequest.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J>\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\nHÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0012\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0012\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0012\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0012\u0012\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011¨\u0006."}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest;", "", "digitalSellingAgreement", "", "documentationTransmissionAgreement", LifeInsurancePortfolioApplicationRoute.BIOMETRIC_DATA_USAGE_AGREEMENT, LifeInsurancePortfolioApplicationRoute.TERMS_AND_CONDITIONS_AGREEMENT, "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDigitalSellingAgreement$annotations", "()V", "getDigitalSellingAgreement", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDocumentationTransmissionAgreement$annotations", "getDocumentationTransmissionAgreement", "getBiometricDataUsageAgreement$annotations", "getBiometricDataUsageAgreement", "getTermsAndConditionsAgreement$annotations", "getTermsAndConditionsAgreement", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class UpdateLifeInsuranceLegalRequirementsRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BIOMETRIC_DATA_USAGE_AGREEMENT)
    private final Boolean biometricDataUsageAgreement;

    @SerializedName("digitalSellingAgreement")
    private final Boolean digitalSellingAgreement;

    @SerializedName("documentationTransmissionAgreement")
    private final Boolean documentationTransmissionAgreement;

    @SerializedName(LifeInsurancePortfolioApplicationRoute.TERMS_AND_CONDITIONS_AGREEMENT)
    private final Boolean termsAndConditionsAgreement;

    public static /* synthetic */ UpdateLifeInsuranceLegalRequirementsRequest copy$default(UpdateLifeInsuranceLegalRequirementsRequest updateLifeInsuranceLegalRequirementsRequest, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = updateLifeInsuranceLegalRequirementsRequest.digitalSellingAgreement;
        }
        if ((i & 2) != 0) {
            bool2 = updateLifeInsuranceLegalRequirementsRequest.documentationTransmissionAgreement;
        }
        if ((i & 4) != 0) {
            bool3 = updateLifeInsuranceLegalRequirementsRequest.biometricDataUsageAgreement;
        }
        if ((i & 8) != 0) {
            bool4 = updateLifeInsuranceLegalRequirementsRequest.termsAndConditionsAgreement;
        }
        return updateLifeInsuranceLegalRequirementsRequest.copy(bool, bool2, bool3, bool4);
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
    public final Boolean getDigitalSellingAgreement() {
        return this.digitalSellingAgreement;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getDocumentationTransmissionAgreement() {
        return this.documentationTransmissionAgreement;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getBiometricDataUsageAgreement() {
        return this.biometricDataUsageAgreement;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getTermsAndConditionsAgreement() {
        return this.termsAndConditionsAgreement;
    }

    public final UpdateLifeInsuranceLegalRequirementsRequest copy(Boolean digitalSellingAgreement, Boolean documentationTransmissionAgreement, Boolean biometricDataUsageAgreement, Boolean termsAndConditionsAgreement) {
        return new UpdateLifeInsuranceLegalRequirementsRequest(digitalSellingAgreement, documentationTransmissionAgreement, biometricDataUsageAgreement, termsAndConditionsAgreement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateLifeInsuranceLegalRequirementsRequest)) {
            return false;
        }
        UpdateLifeInsuranceLegalRequirementsRequest updateLifeInsuranceLegalRequirementsRequest = (UpdateLifeInsuranceLegalRequirementsRequest) other;
        return Intrinsics.areEqual(this.digitalSellingAgreement, updateLifeInsuranceLegalRequirementsRequest.digitalSellingAgreement) && Intrinsics.areEqual(this.documentationTransmissionAgreement, updateLifeInsuranceLegalRequirementsRequest.documentationTransmissionAgreement) && Intrinsics.areEqual(this.biometricDataUsageAgreement, updateLifeInsuranceLegalRequirementsRequest.biometricDataUsageAgreement) && Intrinsics.areEqual(this.termsAndConditionsAgreement, updateLifeInsuranceLegalRequirementsRequest.termsAndConditionsAgreement);
    }

    public int hashCode() {
        Boolean bool = this.digitalSellingAgreement;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.documentationTransmissionAgreement;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.biometricDataUsageAgreement;
        int hashCode3 = (hashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.termsAndConditionsAgreement;
        return hashCode3 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public String toString() {
        return "UpdateLifeInsuranceLegalRequirementsRequest(digitalSellingAgreement=" + this.digitalSellingAgreement + ", documentationTransmissionAgreement=" + this.documentationTransmissionAgreement + ", biometricDataUsageAgreement=" + this.biometricDataUsageAgreement + ", termsAndConditionsAgreement=" + this.termsAndConditionsAgreement + ")";
    }

    /* compiled from: UpdateLifeInsuranceLegalRequirementsRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<UpdateLifeInsuranceLegalRequirementsRequest> serializer() {
            return UpdateLifeInsuranceLegalRequirementsRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UpdateLifeInsuranceLegalRequirementsRequest(int i, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, UpdateLifeInsuranceLegalRequirementsRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.digitalSellingAgreement = bool;
        this.documentationTransmissionAgreement = bool2;
        this.biometricDataUsageAgreement = bool3;
        this.termsAndConditionsAgreement = bool4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(UpdateLifeInsuranceLegalRequirementsRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeNullableSerializableElement(serialDesc, 0, BooleanSerializer.INSTANCE, self.digitalSellingAgreement);
        output.encodeNullableSerializableElement(serialDesc, 1, BooleanSerializer.INSTANCE, self.documentationTransmissionAgreement);
        output.encodeNullableSerializableElement(serialDesc, 2, BooleanSerializer.INSTANCE, self.biometricDataUsageAgreement);
        output.encodeNullableSerializableElement(serialDesc, 3, BooleanSerializer.INSTANCE, self.termsAndConditionsAgreement);
    }

    public UpdateLifeInsuranceLegalRequirementsRequest(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.digitalSellingAgreement = bool;
        this.documentationTransmissionAgreement = bool2;
        this.biometricDataUsageAgreement = bool3;
        this.termsAndConditionsAgreement = bool4;
    }

    public final Boolean getDigitalSellingAgreement() {
        return this.digitalSellingAgreement;
    }

    public final Boolean getDocumentationTransmissionAgreement() {
        return this.documentationTransmissionAgreement;
    }

    public final Boolean getBiometricDataUsageAgreement() {
        return this.biometricDataUsageAgreement;
    }

    public final Boolean getTermsAndConditionsAgreement() {
        return this.termsAndConditionsAgreement;
    }
}
