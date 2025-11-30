package com.moneyfarm.domain.entities.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateLifeInsuranceLegalRequirementsEntity.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ>\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/UpdateLifeInsuranceLegalRequirementsEntity;", "", "digitalSellingAgreement", "", "documentationTransmissionAgreement", LifeInsurancePortfolioApplicationRoute.BIOMETRIC_DATA_USAGE_AGREEMENT, LifeInsurancePortfolioApplicationRoute.TERMS_AND_CONDITIONS_AGREEMENT, "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getDigitalSellingAgreement", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDocumentationTransmissionAgreement", "getBiometricDataUsageAgreement", "getTermsAndConditionsAgreement", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/moneyfarm/domain/entities/lifeinsurance/UpdateLifeInsuranceLegalRequirementsEntity;", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class UpdateLifeInsuranceLegalRequirementsEntity {
    private final Boolean biometricDataUsageAgreement;
    private final Boolean digitalSellingAgreement;
    private final Boolean documentationTransmissionAgreement;
    private final Boolean termsAndConditionsAgreement;

    public UpdateLifeInsuranceLegalRequirementsEntity() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ UpdateLifeInsuranceLegalRequirementsEntity copy$default(UpdateLifeInsuranceLegalRequirementsEntity updateLifeInsuranceLegalRequirementsEntity, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = updateLifeInsuranceLegalRequirementsEntity.digitalSellingAgreement;
        }
        if ((i & 2) != 0) {
            bool2 = updateLifeInsuranceLegalRequirementsEntity.documentationTransmissionAgreement;
        }
        if ((i & 4) != 0) {
            bool3 = updateLifeInsuranceLegalRequirementsEntity.biometricDataUsageAgreement;
        }
        if ((i & 8) != 0) {
            bool4 = updateLifeInsuranceLegalRequirementsEntity.termsAndConditionsAgreement;
        }
        return updateLifeInsuranceLegalRequirementsEntity.copy(bool, bool2, bool3, bool4);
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

    public final UpdateLifeInsuranceLegalRequirementsEntity copy(Boolean digitalSellingAgreement, Boolean documentationTransmissionAgreement, Boolean biometricDataUsageAgreement, Boolean termsAndConditionsAgreement) {
        return new UpdateLifeInsuranceLegalRequirementsEntity(digitalSellingAgreement, documentationTransmissionAgreement, biometricDataUsageAgreement, termsAndConditionsAgreement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateLifeInsuranceLegalRequirementsEntity)) {
            return false;
        }
        UpdateLifeInsuranceLegalRequirementsEntity updateLifeInsuranceLegalRequirementsEntity = (UpdateLifeInsuranceLegalRequirementsEntity) other;
        return Intrinsics.areEqual(this.digitalSellingAgreement, updateLifeInsuranceLegalRequirementsEntity.digitalSellingAgreement) && Intrinsics.areEqual(this.documentationTransmissionAgreement, updateLifeInsuranceLegalRequirementsEntity.documentationTransmissionAgreement) && Intrinsics.areEqual(this.biometricDataUsageAgreement, updateLifeInsuranceLegalRequirementsEntity.biometricDataUsageAgreement) && Intrinsics.areEqual(this.termsAndConditionsAgreement, updateLifeInsuranceLegalRequirementsEntity.termsAndConditionsAgreement);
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
        return "UpdateLifeInsuranceLegalRequirementsEntity(digitalSellingAgreement=" + this.digitalSellingAgreement + ", documentationTransmissionAgreement=" + this.documentationTransmissionAgreement + ", biometricDataUsageAgreement=" + this.biometricDataUsageAgreement + ", termsAndConditionsAgreement=" + this.termsAndConditionsAgreement + ")";
    }

    public UpdateLifeInsuranceLegalRequirementsEntity(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.digitalSellingAgreement = bool;
        this.documentationTransmissionAgreement = bool2;
        this.biometricDataUsageAgreement = bool3;
        this.termsAndConditionsAgreement = bool4;
    }

    public /* synthetic */ UpdateLifeInsuranceLegalRequirementsEntity(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : bool3, (i & 8) != 0 ? null : bool4);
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
