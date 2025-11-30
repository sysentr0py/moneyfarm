package com.moneyfarm.domain.entities.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RequiredActionEntity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/user/RequiredActionEntity;", "", "resourceId", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId;", "dueDate", "", "Lcom/moneyfarm/domain/entities/DateTime;", "claimType", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ClaimType;", "<init>", "(Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId;JLcom/moneyfarm/domain/entities/user/RequiredActionEntity$ClaimType;)V", "getResourceId", "()Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId;", "getDueDate", "()J", "getClaimType", "()Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ClaimType;", "ClaimType", "ResourceId", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RequiredActionEntity {
    private final ClaimType claimType;
    private final long dueDate;
    private final ResourceId resourceId;

    public RequiredActionEntity(ResourceId resourceId, long j, ClaimType claimType) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(claimType, "claimType");
        this.resourceId = resourceId;
        this.dueDate = j;
        this.claimType = claimType;
    }

    public final ClaimType getClaimType() {
        return this.claimType;
    }

    public final long getDueDate() {
        return this.dueDate;
    }

    public final ResourceId getResourceId() {
        return this.resourceId;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RequiredActionEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ClaimType;", "", "<init>", "(Ljava/lang/String;I)V", HttpHeaders.WARNING, "Required", "Undefined", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ClaimType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ClaimType[] $VALUES;
        public static final ClaimType Warning = new ClaimType(HttpHeaders.WARNING, 0);
        public static final ClaimType Required = new ClaimType("Required", 1);
        public static final ClaimType Undefined = new ClaimType("Undefined", 2);

        private static final /* synthetic */ ClaimType[] $values() {
            return new ClaimType[]{Warning, Required, Undefined};
        }

        public static EnumEntries<ClaimType> getEntries() {
            return $ENTRIES;
        }

        public static ClaimType valueOf(String str) {
            return (ClaimType) Enum.valueOf(ClaimType.class, str);
        }

        public static ClaimType[] values() {
            return (ClaimType[]) $VALUES.clone();
        }

        static {
            ClaimType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ClaimType(String str, int i) {
        }
    }

    /* compiled from: RequiredActionEntity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId;", "", "InvestorProfileQuestionnaire", "AntiMoneyLaunderingQuestionnaire", "PersonalDetailsTaxCitizenshipUpdate", "PipDirectDebitMigration", "SuitabilityAssessmentReview", "W8BenForm", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$AntiMoneyLaunderingQuestionnaire;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$InvestorProfileQuestionnaire;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$PersonalDetailsTaxCitizenshipUpdate;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$PipDirectDebitMigration;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$SuitabilityAssessmentReview;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$W8BenForm;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface ResourceId {

        /* compiled from: RequiredActionEntity.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$InvestorProfileQuestionnaire;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class InvestorProfileQuestionnaire implements ResourceId {
            public static final InvestorProfileQuestionnaire INSTANCE = new InvestorProfileQuestionnaire();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InvestorProfileQuestionnaire)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1835391548;
            }

            public String toString() {
                return "InvestorProfileQuestionnaire";
            }

            private InvestorProfileQuestionnaire() {
            }
        }

        /* compiled from: RequiredActionEntity.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$AntiMoneyLaunderingQuestionnaire;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class AntiMoneyLaunderingQuestionnaire implements ResourceId {
            public static final AntiMoneyLaunderingQuestionnaire INSTANCE = new AntiMoneyLaunderingQuestionnaire();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AntiMoneyLaunderingQuestionnaire)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -532840688;
            }

            public String toString() {
                return "AntiMoneyLaunderingQuestionnaire";
            }

            private AntiMoneyLaunderingQuestionnaire() {
            }
        }

        /* compiled from: RequiredActionEntity.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$PersonalDetailsTaxCitizenshipUpdate;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class PersonalDetailsTaxCitizenshipUpdate implements ResourceId {
            public static final PersonalDetailsTaxCitizenshipUpdate INSTANCE = new PersonalDetailsTaxCitizenshipUpdate();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PersonalDetailsTaxCitizenshipUpdate)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -932748326;
            }

            public String toString() {
                return "PersonalDetailsTaxCitizenshipUpdate";
            }

            private PersonalDetailsTaxCitizenshipUpdate() {
            }
        }

        /* compiled from: RequiredActionEntity.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$PipDirectDebitMigration;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class PipDirectDebitMigration implements ResourceId {
            public static final PipDirectDebitMigration INSTANCE = new PipDirectDebitMigration();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PipDirectDebitMigration)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 230255480;
            }

            public String toString() {
                return "PipDirectDebitMigration";
            }

            private PipDirectDebitMigration() {
            }
        }

        /* compiled from: RequiredActionEntity.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$SuitabilityAssessmentReview;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class SuitabilityAssessmentReview implements ResourceId {
            public static final SuitabilityAssessmentReview INSTANCE = new SuitabilityAssessmentReview();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SuitabilityAssessmentReview)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 697320461;
            }

            public String toString() {
                return "SuitabilityAssessmentReview";
            }

            private SuitabilityAssessmentReview() {
            }
        }

        /* compiled from: RequiredActionEntity.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId$W8BenForm;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class W8BenForm implements ResourceId {
            public static final W8BenForm INSTANCE = new W8BenForm();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof W8BenForm)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1424091972;
            }

            public String toString() {
                return "W8BenForm";
            }

            private W8BenForm() {
            }
        }
    }
}
