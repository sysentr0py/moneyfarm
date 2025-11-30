package com.moneyfarm.domain.entities.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;

/* compiled from: LifeInsuranceLegalRequirementsEntity.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLegalRequirementsEntity;", "", "digitalSellingAgreement", "", "documentationTransmissionAgreement", LifeInsurancePortfolioApplicationRoute.BIOMETRIC_DATA_USAGE_AGREEMENT, LifeInsurancePortfolioApplicationRoute.TERMS_AND_CONDITIONS_AGREEMENT, "<init>", "(ZZZZ)V", "getDigitalSellingAgreement", "()Z", "getDocumentationTransmissionAgreement", "getBiometricDataUsageAgreement", "getTermsAndConditionsAgreement", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class LifeInsuranceLegalRequirementsEntity {
    private final boolean biometricDataUsageAgreement;
    private final boolean digitalSellingAgreement;
    private final boolean documentationTransmissionAgreement;
    private final boolean termsAndConditionsAgreement;

    public static /* synthetic */ LifeInsuranceLegalRequirementsEntity copy$default(LifeInsuranceLegalRequirementsEntity lifeInsuranceLegalRequirementsEntity, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = lifeInsuranceLegalRequirementsEntity.digitalSellingAgreement;
        }
        if ((i & 2) != 0) {
            z2 = lifeInsuranceLegalRequirementsEntity.documentationTransmissionAgreement;
        }
        if ((i & 4) != 0) {
            z3 = lifeInsuranceLegalRequirementsEntity.biometricDataUsageAgreement;
        }
        if ((i & 8) != 0) {
            z4 = lifeInsuranceLegalRequirementsEntity.termsAndConditionsAgreement;
        }
        return lifeInsuranceLegalRequirementsEntity.copy(z, z2, z3, z4);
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

    public final LifeInsuranceLegalRequirementsEntity copy(boolean digitalSellingAgreement, boolean documentationTransmissionAgreement, boolean biometricDataUsageAgreement, boolean termsAndConditionsAgreement) {
        return new LifeInsuranceLegalRequirementsEntity(digitalSellingAgreement, documentationTransmissionAgreement, biometricDataUsageAgreement, termsAndConditionsAgreement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LifeInsuranceLegalRequirementsEntity)) {
            return false;
        }
        LifeInsuranceLegalRequirementsEntity lifeInsuranceLegalRequirementsEntity = (LifeInsuranceLegalRequirementsEntity) other;
        return this.digitalSellingAgreement == lifeInsuranceLegalRequirementsEntity.digitalSellingAgreement && this.documentationTransmissionAgreement == lifeInsuranceLegalRequirementsEntity.documentationTransmissionAgreement && this.biometricDataUsageAgreement == lifeInsuranceLegalRequirementsEntity.biometricDataUsageAgreement && this.termsAndConditionsAgreement == lifeInsuranceLegalRequirementsEntity.termsAndConditionsAgreement;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.digitalSellingAgreement) * 31) + Boolean.hashCode(this.documentationTransmissionAgreement)) * 31) + Boolean.hashCode(this.biometricDataUsageAgreement)) * 31) + Boolean.hashCode(this.termsAndConditionsAgreement);
    }

    public String toString() {
        return "LifeInsuranceLegalRequirementsEntity(digitalSellingAgreement=" + this.digitalSellingAgreement + ", documentationTransmissionAgreement=" + this.documentationTransmissionAgreement + ", biometricDataUsageAgreement=" + this.biometricDataUsageAgreement + ", termsAndConditionsAgreement=" + this.termsAndConditionsAgreement + ")";
    }

    public LifeInsuranceLegalRequirementsEntity(boolean z, boolean z2, boolean z3, boolean z4) {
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
