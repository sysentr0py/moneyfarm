package com.moneyfarm.domain.entities.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.BooleanUtils;

/* compiled from: FindCheckTransferRequestEntity.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001d\u001e\u001fB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity;", "", "isEmployerContributing", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$EmployerContribution;", "isProviderNameManual", "", "pensionProviderDetails", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$PensionProviderDetails;", "employerDetails", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$EmployerDetails;", "<init>", "(Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$EmployerContribution;ZLcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$PensionProviderDetails;Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$EmployerDetails;)V", "()Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$EmployerContribution;", "()Z", "getPensionProviderDetails", "()Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$PensionProviderDetails;", "getEmployerDetails", "()Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$EmployerDetails;", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "EmployerContribution", "PensionProviderDetails", "EmployerDetails", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class FindCheckTransferRequestEntity {
    private final EmployerDetails employerDetails;
    private final EmployerContribution isEmployerContributing;
    private final boolean isProviderNameManual;
    private final PensionProviderDetails pensionProviderDetails;

    public static /* synthetic */ FindCheckTransferRequestEntity copy$default(FindCheckTransferRequestEntity findCheckTransferRequestEntity, EmployerContribution employerContribution, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            employerContribution = findCheckTransferRequestEntity.isEmployerContributing;
        }
        if ((i & 2) != 0) {
            z = findCheckTransferRequestEntity.isProviderNameManual;
        }
        if ((i & 4) != 0) {
            pensionProviderDetails = findCheckTransferRequestEntity.pensionProviderDetails;
        }
        if ((i & 8) != 0) {
            employerDetails = findCheckTransferRequestEntity.employerDetails;
        }
        return findCheckTransferRequestEntity.copy(employerContribution, z, pensionProviderDetails, employerDetails);
    }

    /* renamed from: component1, reason: from getter */
    public final EmployerContribution getIsEmployerContributing() {
        return this.isEmployerContributing;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsProviderNameManual() {
        return this.isProviderNameManual;
    }

    /* renamed from: component3, reason: from getter */
    public final PensionProviderDetails getPensionProviderDetails() {
        return this.pensionProviderDetails;
    }

    /* renamed from: component4, reason: from getter */
    public final EmployerDetails getEmployerDetails() {
        return this.employerDetails;
    }

    public final FindCheckTransferRequestEntity copy(EmployerContribution isEmployerContributing, boolean isProviderNameManual, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails) {
        Intrinsics.checkNotNullParameter(isEmployerContributing, "isEmployerContributing");
        return new FindCheckTransferRequestEntity(isEmployerContributing, isProviderNameManual, pensionProviderDetails, employerDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FindCheckTransferRequestEntity)) {
            return false;
        }
        FindCheckTransferRequestEntity findCheckTransferRequestEntity = (FindCheckTransferRequestEntity) other;
        return this.isEmployerContributing == findCheckTransferRequestEntity.isEmployerContributing && this.isProviderNameManual == findCheckTransferRequestEntity.isProviderNameManual && Intrinsics.areEqual(this.pensionProviderDetails, findCheckTransferRequestEntity.pensionProviderDetails) && Intrinsics.areEqual(this.employerDetails, findCheckTransferRequestEntity.employerDetails);
    }

    public int hashCode() {
        int hashCode = ((this.isEmployerContributing.hashCode() * 31) + Boolean.hashCode(this.isProviderNameManual)) * 31;
        PensionProviderDetails pensionProviderDetails = this.pensionProviderDetails;
        int hashCode2 = (hashCode + (pensionProviderDetails == null ? 0 : pensionProviderDetails.hashCode())) * 31;
        EmployerDetails employerDetails = this.employerDetails;
        return hashCode2 + (employerDetails != null ? employerDetails.hashCode() : 0);
    }

    public String toString() {
        return "FindCheckTransferRequestEntity(isEmployerContributing=" + this.isEmployerContributing + ", isProviderNameManual=" + this.isProviderNameManual + ", pensionProviderDetails=" + this.pensionProviderDetails + ", employerDetails=" + this.employerDetails + ")";
    }

    public FindCheckTransferRequestEntity(EmployerContribution isEmployerContributing, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails) {
        Intrinsics.checkNotNullParameter(isEmployerContributing, "isEmployerContributing");
        this.isEmployerContributing = isEmployerContributing;
        this.isProviderNameManual = z;
        this.pensionProviderDetails = pensionProviderDetails;
        this.employerDetails = employerDetails;
    }

    public /* synthetic */ FindCheckTransferRequestEntity(EmployerContribution employerContribution, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(employerContribution, z, (i & 4) != 0 ? null : pensionProviderDetails, (i & 8) != 0 ? null : employerDetails);
    }

    public final EmployerContribution isEmployerContributing() {
        return this.isEmployerContributing;
    }

    public final boolean isProviderNameManual() {
        return this.isProviderNameManual;
    }

    public final PensionProviderDetails getPensionProviderDetails() {
        return this.pensionProviderDetails;
    }

    public final EmployerDetails getEmployerDetails() {
        return this.employerDetails;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FindCheckTransferRequestEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$EmployerContribution;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "YES", "NO", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class EmployerContribution implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EmployerContribution[] $VALUES;
        private final String key;
        public static final EmployerContribution YES = new EmployerContribution("YES", 0, BooleanUtils.YES);
        public static final EmployerContribution NO = new EmployerContribution("NO", 1, "no");

        private static final /* synthetic */ EmployerContribution[] $values() {
            return new EmployerContribution[]{YES, NO};
        }

        public static EnumEntries<EmployerContribution> getEntries() {
            return $ENTRIES;
        }

        public static EmployerContribution valueOf(String str) {
            return (EmployerContribution) Enum.valueOf(EmployerContribution.class, str);
        }

        public static EmployerContribution[] values() {
            return (EmployerContribution[]) $VALUES.clone();
        }

        private EmployerContribution(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            EmployerContribution[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: FindCheckTransferRequestEntity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$PensionProviderDetails;", "", "pensionProvider", "", "policyReference", "estimatedPensionValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getPensionProvider", "()Ljava/lang/String;", "getPolicyReference", "getEstimatedPensionValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$PensionProviderDetails;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class PensionProviderDetails {
        private final Double estimatedPensionValue;
        private final String pensionProvider;
        private final String policyReference;

        public static /* synthetic */ PensionProviderDetails copy$default(PensionProviderDetails pensionProviderDetails, String str, String str2, Double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pensionProviderDetails.pensionProvider;
            }
            if ((i & 2) != 0) {
                str2 = pensionProviderDetails.policyReference;
            }
            if ((i & 4) != 0) {
                d = pensionProviderDetails.estimatedPensionValue;
            }
            return pensionProviderDetails.copy(str, str2, d);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPensionProvider() {
            return this.pensionProvider;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPolicyReference() {
            return this.policyReference;
        }

        /* renamed from: component3, reason: from getter */
        public final Double getEstimatedPensionValue() {
            return this.estimatedPensionValue;
        }

        public final PensionProviderDetails copy(String pensionProvider, String policyReference, Double estimatedPensionValue) {
            Intrinsics.checkNotNullParameter(pensionProvider, "pensionProvider");
            return new PensionProviderDetails(pensionProvider, policyReference, estimatedPensionValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionProviderDetails)) {
                return false;
            }
            PensionProviderDetails pensionProviderDetails = (PensionProviderDetails) other;
            return Intrinsics.areEqual(this.pensionProvider, pensionProviderDetails.pensionProvider) && Intrinsics.areEqual(this.policyReference, pensionProviderDetails.policyReference) && Intrinsics.areEqual((Object) this.estimatedPensionValue, (Object) pensionProviderDetails.estimatedPensionValue);
        }

        public int hashCode() {
            int hashCode = this.pensionProvider.hashCode() * 31;
            String str = this.policyReference;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Double d = this.estimatedPensionValue;
            return hashCode2 + (d != null ? d.hashCode() : 0);
        }

        public String toString() {
            return "PensionProviderDetails(pensionProvider=" + this.pensionProvider + ", policyReference=" + this.policyReference + ", estimatedPensionValue=" + this.estimatedPensionValue + ")";
        }

        public PensionProviderDetails(String pensionProvider, String str, Double d) {
            Intrinsics.checkNotNullParameter(pensionProvider, "pensionProvider");
            this.pensionProvider = pensionProvider;
            this.policyReference = str;
            this.estimatedPensionValue = d;
        }

        public /* synthetic */ PensionProviderDetails(String str, String str2, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : d);
        }

        public final Double getEstimatedPensionValue() {
            return this.estimatedPensionValue;
        }

        public final String getPensionProvider() {
            return this.pensionProvider;
        }

        public final String getPolicyReference() {
            return this.policyReference;
        }
    }

    /* compiled from: FindCheckTransferRequestEntity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$EmployerDetails;", "", "employerName", "", "employmentLocation", "employmentIndustry", "employmentStartDate", "employmentEndDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmployerName", "()Ljava/lang/String;", "getEmploymentLocation", "getEmploymentIndustry", "getEmploymentStartDate", "getEmploymentEndDate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class EmployerDetails {
        private final String employerName;
        private final String employmentEndDate;
        private final String employmentIndustry;
        private final String employmentLocation;
        private final String employmentStartDate;

        public static /* synthetic */ EmployerDetails copy$default(EmployerDetails employerDetails, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = employerDetails.employerName;
            }
            if ((i & 2) != 0) {
                str2 = employerDetails.employmentLocation;
            }
            if ((i & 4) != 0) {
                str3 = employerDetails.employmentIndustry;
            }
            if ((i & 8) != 0) {
                str4 = employerDetails.employmentStartDate;
            }
            if ((i & 16) != 0) {
                str5 = employerDetails.employmentEndDate;
            }
            String str6 = str5;
            String str7 = str3;
            return employerDetails.copy(str, str2, str7, str4, str6);
        }

        /* renamed from: component1, reason: from getter */
        public final String getEmployerName() {
            return this.employerName;
        }

        /* renamed from: component2, reason: from getter */
        public final String getEmploymentLocation() {
            return this.employmentLocation;
        }

        /* renamed from: component3, reason: from getter */
        public final String getEmploymentIndustry() {
            return this.employmentIndustry;
        }

        /* renamed from: component4, reason: from getter */
        public final String getEmploymentStartDate() {
            return this.employmentStartDate;
        }

        /* renamed from: component5, reason: from getter */
        public final String getEmploymentEndDate() {
            return this.employmentEndDate;
        }

        public final EmployerDetails copy(String employerName, String employmentLocation, String employmentIndustry, String employmentStartDate, String employmentEndDate) {
            Intrinsics.checkNotNullParameter(employerName, "employerName");
            return new EmployerDetails(employerName, employmentLocation, employmentIndustry, employmentStartDate, employmentEndDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmployerDetails)) {
                return false;
            }
            EmployerDetails employerDetails = (EmployerDetails) other;
            return Intrinsics.areEqual(this.employerName, employerDetails.employerName) && Intrinsics.areEqual(this.employmentLocation, employerDetails.employmentLocation) && Intrinsics.areEqual(this.employmentIndustry, employerDetails.employmentIndustry) && Intrinsics.areEqual(this.employmentStartDate, employerDetails.employmentStartDate) && Intrinsics.areEqual(this.employmentEndDate, employerDetails.employmentEndDate);
        }

        public int hashCode() {
            int hashCode = this.employerName.hashCode() * 31;
            String str = this.employmentLocation;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.employmentIndustry;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.employmentStartDate;
            int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.employmentEndDate;
            return hashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "EmployerDetails(employerName=" + this.employerName + ", employmentLocation=" + this.employmentLocation + ", employmentIndustry=" + this.employmentIndustry + ", employmentStartDate=" + this.employmentStartDate + ", employmentEndDate=" + this.employmentEndDate + ")";
        }

        public EmployerDetails(String employerName, String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(employerName, "employerName");
            this.employerName = employerName;
            this.employmentLocation = str;
            this.employmentIndustry = str2;
            this.employmentStartDate = str3;
            this.employmentEndDate = str4;
        }

        public /* synthetic */ EmployerDetails(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }

        public final String getEmployerName() {
            return this.employerName;
        }

        public final String getEmploymentLocation() {
            return this.employmentLocation;
        }

        public final String getEmploymentIndustry() {
            return this.employmentIndustry;
        }

        public final String getEmploymentStartDate() {
            return this.employmentStartDate;
        }

        public final String getEmploymentEndDate() {
            return this.employmentEndDate;
        }
    }
}
