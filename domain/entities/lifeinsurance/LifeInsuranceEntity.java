package com.moneyfarm.domain.entities.lifeinsurance;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceEntity.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0004$%&'B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "", "id", "", "status", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;", "proposal", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Proposal;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Application;", "payment", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Payment;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Proposal;Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Application;Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Payment;)V", "getId", "()Ljava/lang/String;", "getStatus", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;", "getProposal", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Proposal;", "getApplication", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Application;", "getPayment", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Payment;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Proposal", "Application", "Payment", "Status", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class LifeInsuranceEntity {
    private final Application application;
    private final String id;
    private final Payment payment;
    private final Proposal proposal;
    private final Status status;

    public static /* synthetic */ LifeInsuranceEntity copy$default(LifeInsuranceEntity lifeInsuranceEntity, String str, Status status, Proposal proposal, Application application, Payment payment, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lifeInsuranceEntity.id;
        }
        if ((i & 2) != 0) {
            status = lifeInsuranceEntity.status;
        }
        if ((i & 4) != 0) {
            proposal = lifeInsuranceEntity.proposal;
        }
        if ((i & 8) != 0) {
            application = lifeInsuranceEntity.application;
        }
        if ((i & 16) != 0) {
            payment = lifeInsuranceEntity.payment;
        }
        Payment payment2 = payment;
        Proposal proposal2 = proposal;
        return lifeInsuranceEntity.copy(str, status, proposal2, application, payment2);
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

    public final LifeInsuranceEntity copy(String id, Status status, Proposal proposal, Application application, Payment payment) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        return new LifeInsuranceEntity(id, status, proposal, application, payment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LifeInsuranceEntity)) {
            return false;
        }
        LifeInsuranceEntity lifeInsuranceEntity = (LifeInsuranceEntity) other;
        return Intrinsics.areEqual(this.id, lifeInsuranceEntity.id) && this.status == lifeInsuranceEntity.status && Intrinsics.areEqual(this.proposal, lifeInsuranceEntity.proposal) && Intrinsics.areEqual(this.application, lifeInsuranceEntity.application) && Intrinsics.areEqual(this.payment, lifeInsuranceEntity.payment);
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
        return "LifeInsuranceEntity(id=" + this.id + ", status=" + this.status + ", proposal=" + this.proposal + ", application=" + this.application + ", payment=" + this.payment + ")";
    }

    /* compiled from: LifeInsuranceEntity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Proposal;", "", "investmentLineDocumentId", "", "policyType", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Proposal$PolicyType;", "portfolioModelId", "contributionOneOffAmount", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Proposal$PolicyType;Ljava/lang/String;Ljava/lang/Double;)V", "getInvestmentLineDocumentId", "()Ljava/lang/String;", "getPolicyType", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Proposal$PolicyType;", "getPortfolioModelId", "getContributionOneOffAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Proposal$PolicyType;Ljava/lang/String;Ljava/lang/Double;)Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Proposal;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "PolicyType", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Proposal {
        private final Double contributionOneOffAmount;
        private final String investmentLineDocumentId;
        private final PolicyType policyType;
        private final String portfolioModelId;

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

        public Proposal(String str, PolicyType policyType, String str2, Double d) {
            this.investmentLineDocumentId = str;
            this.policyType = policyType;
            this.portfolioModelId = str2;
            this.contributionOneOffAmount = d;
        }

        public final Double getContributionOneOffAmount() {
            return this.contributionOneOffAmount;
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

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: LifeInsuranceEntity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Proposal$PolicyType;", "", "<init>", "(Ljava/lang/String;I)V", "FirstBranch", "MultiBranch", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class PolicyType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ PolicyType[] $VALUES;
            public static final PolicyType FirstBranch = new PolicyType("FirstBranch", 0);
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

    public LifeInsuranceEntity(String id, Status status, Proposal proposal, Application application, Payment payment) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.status = status;
        this.proposal = proposal;
        this.application = application;
        this.payment = payment;
    }

    public final Application getApplication() {
        return this.application;
    }

    public final String getId() {
        return this.id;
    }

    public final Payment getPayment() {
        return this.payment;
    }

    public final Proposal getProposal() {
        return this.proposal;
    }

    public final Status getStatus() {
        return this.status;
    }

    /* compiled from: LifeInsuranceEntity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Application;", "", "signatureUrl", "", "expirationDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSignatureUrl", "()Ljava/lang/String;", "getExpirationDate", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Application {
        private final String expirationDate;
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

        public Application(String str, String str2) {
            this.signatureUrl = str;
            this.expirationDate = str2;
        }

        public final String getExpirationDate() {
            return this.expirationDate;
        }

        public final String getSignatureUrl() {
            return this.signatureUrl;
        }
    }

    /* compiled from: LifeInsuranceEntity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Payment;", "", "bankAccountId", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", TypedValues.Custom.S_REFERENCE, "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "getBankAccountId", "()Ljava/lang/String;", "getAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getReference", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Payment;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Payment {
        private final Double amount;
        private final String bankAccountId;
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

        public Payment(String str, Double d, String str2) {
            this.bankAccountId = str;
            this.amount = d;
            this.reference = str2;
        }

        public final Double getAmount() {
            return this.amount;
        }

        public final String getBankAccountId() {
            return this.bankAccountId;
        }

        public final String getReference() {
            return this.reference;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: LifeInsuranceEntity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Draft", "Cancelled", "ProposalFilled", "ProposalNotEligible", "ProposalEligible", "ProposalReady", "ProposalRejected", "ApplicationDraft", "ApplicationExpired", "ApplicationReadyToSign", "ApplicationSigned", "PaymentCreated", "PaymentCompleted", "Converted", "isCancellable", "", "()Z", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Draft = new Status("Draft", 0);
        public static final Status Cancelled = new Status("Cancelled", 1);
        public static final Status ProposalFilled = new Status("ProposalFilled", 2);
        public static final Status ProposalNotEligible = new Status("ProposalNotEligible", 3);
        public static final Status ProposalEligible = new Status("ProposalEligible", 4);
        public static final Status ProposalReady = new Status("ProposalReady", 5);
        public static final Status ProposalRejected = new Status("ProposalRejected", 6);
        public static final Status ApplicationDraft = new Status("ApplicationDraft", 7);
        public static final Status ApplicationExpired = new Status("ApplicationExpired", 8);
        public static final Status ApplicationReadyToSign = new Status("ApplicationReadyToSign", 9);
        public static final Status ApplicationSigned = new Status("ApplicationSigned", 10);
        public static final Status PaymentCreated = new Status("PaymentCreated", 11);
        public static final Status PaymentCompleted = new Status("PaymentCompleted", 12);
        public static final Status Converted = new Status("Converted", 13);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Draft, Cancelled, ProposalFilled, ProposalNotEligible, ProposalEligible, ProposalReady, ProposalRejected, ApplicationDraft, ApplicationExpired, ApplicationReadyToSign, ApplicationSigned, PaymentCreated, PaymentCompleted, Converted};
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

        public final boolean isCancellable() {
            return ArraysKt.contains(new Status[]{ProposalNotEligible, ProposalRejected, ApplicationExpired, Cancelled}, this);
        }
    }
}
