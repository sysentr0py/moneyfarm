package com.moneyfarm.domain.entities.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;

/* compiled from: DocumentEntityType.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000f\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0082\u0001\u000f\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "", "JisaApplicationForm", "ExAnteReport", "ExAnteSuitabilityAssessmentReport", "ExAnteSuitabilityAndCostsAssessmentReport", "PipCostSheetDocument", "LifeInsuranceInvestmentLifeProposal", "LifeInsuranceContractKitMoneyfarm", "LifeInsuranceContractKitProposal", "SippV2KeyFeatures", "SippV2PreSaleIllustration", "SippV2WelcomePack", "SippV2DisclosureIllustration", "SippV2PostSaleTransferIllustration", "W8BenReport", "Unknown", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$ExAnteReport;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$ExAnteSuitabilityAndCostsAssessmentReport;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$ExAnteSuitabilityAssessmentReport;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$JisaApplicationForm;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$LifeInsuranceContractKitMoneyfarm;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$LifeInsuranceContractKitProposal;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$LifeInsuranceInvestmentLifeProposal;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$PipCostSheetDocument;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$SippV2DisclosureIllustration;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$SippV2KeyFeatures;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$SippV2PostSaleTransferIllustration;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$SippV2PreSaleIllustration;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$SippV2WelcomePack;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$Unknown;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType$W8BenReport;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface DocumentEntityType {

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$JisaApplicationForm;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class JisaApplicationForm implements DocumentEntityType {
        public static final JisaApplicationForm INSTANCE = new JisaApplicationForm();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JisaApplicationForm)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 470965516;
        }

        public String toString() {
            return "JisaApplicationForm";
        }

        private JisaApplicationForm() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$ExAnteReport;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ExAnteReport implements DocumentEntityType {
        public static final ExAnteReport INSTANCE = new ExAnteReport();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExAnteReport)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1738088320;
        }

        public String toString() {
            return "ExAnteReport";
        }

        private ExAnteReport() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$ExAnteSuitabilityAssessmentReport;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ExAnteSuitabilityAssessmentReport implements DocumentEntityType {
        public static final ExAnteSuitabilityAssessmentReport INSTANCE = new ExAnteSuitabilityAssessmentReport();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExAnteSuitabilityAssessmentReport)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -147401113;
        }

        public String toString() {
            return "ExAnteSuitabilityAssessmentReport";
        }

        private ExAnteSuitabilityAssessmentReport() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$ExAnteSuitabilityAndCostsAssessmentReport;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ExAnteSuitabilityAndCostsAssessmentReport implements DocumentEntityType {
        public static final ExAnteSuitabilityAndCostsAssessmentReport INSTANCE = new ExAnteSuitabilityAndCostsAssessmentReport();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExAnteSuitabilityAndCostsAssessmentReport)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1505891786;
        }

        public String toString() {
            return "ExAnteSuitabilityAndCostsAssessmentReport";
        }

        private ExAnteSuitabilityAndCostsAssessmentReport() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$PipCostSheetDocument;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class PipCostSheetDocument implements DocumentEntityType {
        public static final PipCostSheetDocument INSTANCE = new PipCostSheetDocument();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PipCostSheetDocument)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1000590799;
        }

        public String toString() {
            return "PipCostSheetDocument";
        }

        private PipCostSheetDocument() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$LifeInsuranceInvestmentLifeProposal;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class LifeInsuranceInvestmentLifeProposal implements DocumentEntityType {
        public static final LifeInsuranceInvestmentLifeProposal INSTANCE = new LifeInsuranceInvestmentLifeProposal();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LifeInsuranceInvestmentLifeProposal)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 687618500;
        }

        public String toString() {
            return "LifeInsuranceInvestmentLifeProposal";
        }

        private LifeInsuranceInvestmentLifeProposal() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$LifeInsuranceContractKitMoneyfarm;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class LifeInsuranceContractKitMoneyfarm implements DocumentEntityType {
        public static final LifeInsuranceContractKitMoneyfarm INSTANCE = new LifeInsuranceContractKitMoneyfarm();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LifeInsuranceContractKitMoneyfarm)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2024853237;
        }

        public String toString() {
            return "LifeInsuranceContractKitMoneyfarm";
        }

        private LifeInsuranceContractKitMoneyfarm() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$LifeInsuranceContractKitProposal;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class LifeInsuranceContractKitProposal implements DocumentEntityType {
        public static final LifeInsuranceContractKitProposal INSTANCE = new LifeInsuranceContractKitProposal();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LifeInsuranceContractKitProposal)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 651753747;
        }

        public String toString() {
            return "LifeInsuranceContractKitProposal";
        }

        private LifeInsuranceContractKitProposal() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$SippV2KeyFeatures;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class SippV2KeyFeatures implements DocumentEntityType {
        public static final SippV2KeyFeatures INSTANCE = new SippV2KeyFeatures();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SippV2KeyFeatures)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2145927183;
        }

        public String toString() {
            return "SippV2KeyFeatures";
        }

        private SippV2KeyFeatures() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$SippV2PreSaleIllustration;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class SippV2PreSaleIllustration implements DocumentEntityType {
        public static final SippV2PreSaleIllustration INSTANCE = new SippV2PreSaleIllustration();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SippV2PreSaleIllustration)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -819151539;
        }

        public String toString() {
            return "SippV2PreSaleIllustration";
        }

        private SippV2PreSaleIllustration() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$SippV2WelcomePack;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class SippV2WelcomePack implements DocumentEntityType {
        public static final SippV2WelcomePack INSTANCE = new SippV2WelcomePack();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SippV2WelcomePack)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -599975698;
        }

        public String toString() {
            return "SippV2WelcomePack";
        }

        private SippV2WelcomePack() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$SippV2DisclosureIllustration;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class SippV2DisclosureIllustration implements DocumentEntityType {
        public static final SippV2DisclosureIllustration INSTANCE = new SippV2DisclosureIllustration();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SippV2DisclosureIllustration)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -252437078;
        }

        public String toString() {
            return "SippV2DisclosureIllustration";
        }

        private SippV2DisclosureIllustration() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$SippV2PostSaleTransferIllustration;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class SippV2PostSaleTransferIllustration implements DocumentEntityType {
        public static final SippV2PostSaleTransferIllustration INSTANCE = new SippV2PostSaleTransferIllustration();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SippV2PostSaleTransferIllustration)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 307624079;
        }

        public String toString() {
            return "SippV2PostSaleTransferIllustration";
        }

        private SippV2PostSaleTransferIllustration() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$W8BenReport;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class W8BenReport implements DocumentEntityType {
        public static final W8BenReport INSTANCE = new W8BenReport();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof W8BenReport)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 751327075;
        }

        public String toString() {
            return "W8BenReport";
        }

        private W8BenReport() {
        }
    }

    /* compiled from: DocumentEntityType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntityType$Unknown;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Unknown implements DocumentEntityType {
        public static final Unknown INSTANCE = new Unknown();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unknown)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1679400495;
        }

        public String toString() {
            return "Unknown";
        }

        private Unknown() {
        }
    }
}
