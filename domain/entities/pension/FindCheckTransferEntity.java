package com.moneyfarm.domain.entities.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import io.sentry.protocol.Request;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.BooleanUtils;

/* compiled from: FindCheckTransferEntity.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0004+,-.BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000fHÆ\u0003JU\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, d2 = {"Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity;", "", "id", "Ljava/util/UUID;", "status", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$Status;", "cancellationReason", "", "isEmployerContributing", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$EmployerContribution;", "isProviderNameManual", "", "pensionProviderDetails", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$PensionProviderDetails;", "employerDetails", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$EmployerDetails;", "<init>", "(Ljava/util/UUID;Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$Status;Ljava/lang/String;Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$EmployerContribution;ZLcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$PensionProviderDetails;Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$EmployerDetails;)V", "getId", "()Ljava/util/UUID;", "getStatus", "()Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$Status;", "getCancellationReason", "()Ljava/lang/String;", "()Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$EmployerContribution;", "()Z", "getPensionProviderDetails", "()Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$PensionProviderDetails;", "getEmployerDetails", "()Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$EmployerDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Status", "EmployerContribution", "PensionProviderDetails", "EmployerDetails", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class FindCheckTransferEntity {
    private final String cancellationReason;
    private final EmployerDetails employerDetails;
    private final UUID id;
    private final EmployerContribution isEmployerContributing;
    private final boolean isProviderNameManual;
    private final PensionProviderDetails pensionProviderDetails;
    private final Status status;

    public static /* synthetic */ FindCheckTransferEntity copy$default(FindCheckTransferEntity findCheckTransferEntity, UUID uuid, Status status, String str, EmployerContribution employerContribution, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = findCheckTransferEntity.id;
        }
        if ((i & 2) != 0) {
            status = findCheckTransferEntity.status;
        }
        if ((i & 4) != 0) {
            str = findCheckTransferEntity.cancellationReason;
        }
        if ((i & 8) != 0) {
            employerContribution = findCheckTransferEntity.isEmployerContributing;
        }
        if ((i & 16) != 0) {
            z = findCheckTransferEntity.isProviderNameManual;
        }
        if ((i & 32) != 0) {
            pensionProviderDetails = findCheckTransferEntity.pensionProviderDetails;
        }
        if ((i & 64) != 0) {
            employerDetails = findCheckTransferEntity.employerDetails;
        }
        PensionProviderDetails pensionProviderDetails2 = pensionProviderDetails;
        EmployerDetails employerDetails2 = employerDetails;
        boolean z2 = z;
        String str2 = str;
        return findCheckTransferEntity.copy(uuid, status, str2, employerContribution, z2, pensionProviderDetails2, employerDetails2);
    }

    /* renamed from: component1, reason: from getter */
    public final UUID getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCancellationReason() {
        return this.cancellationReason;
    }

    /* renamed from: component4, reason: from getter */
    public final EmployerContribution getIsEmployerContributing() {
        return this.isEmployerContributing;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsProviderNameManual() {
        return this.isProviderNameManual;
    }

    /* renamed from: component6, reason: from getter */
    public final PensionProviderDetails getPensionProviderDetails() {
        return this.pensionProviderDetails;
    }

    /* renamed from: component7, reason: from getter */
    public final EmployerDetails getEmployerDetails() {
        return this.employerDetails;
    }

    public final FindCheckTransferEntity copy(UUID id, Status status, String cancellationReason, EmployerContribution isEmployerContributing, boolean isProviderNameManual, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(isEmployerContributing, "isEmployerContributing");
        return new FindCheckTransferEntity(id, status, cancellationReason, isEmployerContributing, isProviderNameManual, pensionProviderDetails, employerDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FindCheckTransferEntity)) {
            return false;
        }
        FindCheckTransferEntity findCheckTransferEntity = (FindCheckTransferEntity) other;
        return Intrinsics.areEqual(this.id, findCheckTransferEntity.id) && this.status == findCheckTransferEntity.status && Intrinsics.areEqual(this.cancellationReason, findCheckTransferEntity.cancellationReason) && this.isEmployerContributing == findCheckTransferEntity.isEmployerContributing && this.isProviderNameManual == findCheckTransferEntity.isProviderNameManual && Intrinsics.areEqual(this.pensionProviderDetails, findCheckTransferEntity.pensionProviderDetails) && Intrinsics.areEqual(this.employerDetails, findCheckTransferEntity.employerDetails);
    }

    public int hashCode() {
        int hashCode = ((this.id.hashCode() * 31) + this.status.hashCode()) * 31;
        String str = this.cancellationReason;
        int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.isEmployerContributing.hashCode()) * 31) + Boolean.hashCode(this.isProviderNameManual)) * 31;
        PensionProviderDetails pensionProviderDetails = this.pensionProviderDetails;
        int hashCode3 = (hashCode2 + (pensionProviderDetails == null ? 0 : pensionProviderDetails.hashCode())) * 31;
        EmployerDetails employerDetails = this.employerDetails;
        return hashCode3 + (employerDetails != null ? employerDetails.hashCode() : 0);
    }

    public String toString() {
        return "FindCheckTransferEntity(id=" + this.id + ", status=" + this.status + ", cancellationReason=" + this.cancellationReason + ", isEmployerContributing=" + this.isEmployerContributing + ", isProviderNameManual=" + this.isProviderNameManual + ", pensionProviderDetails=" + this.pensionProviderDetails + ", employerDetails=" + this.employerDetails + ")";
    }

    public FindCheckTransferEntity(UUID id, Status status, String str, EmployerContribution isEmployerContributing, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(isEmployerContributing, "isEmployerContributing");
        this.id = id;
        this.status = status;
        this.cancellationReason = str;
        this.isEmployerContributing = isEmployerContributing;
        this.isProviderNameManual = z;
        this.pensionProviderDetails = pensionProviderDetails;
        this.employerDetails = employerDetails;
    }

    public /* synthetic */ FindCheckTransferEntity(UUID uuid, Status status, String str, EmployerContribution employerContribution, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, status, str, employerContribution, z, (i & 32) != 0 ? null : pensionProviderDetails, (i & 64) != 0 ? null : employerDetails);
    }

    public final UUID getId() {
        return this.id;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final String getCancellationReason() {
        return this.cancellationReason;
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
    /* compiled from: FindCheckTransferEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$Status;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "DRAFT", "CONFIRMED", "PROCESSING", "CANCELLED", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        private final String key;
        public static final Status DRAFT = new Status("DRAFT", 0, "draft");
        public static final Status CONFIRMED = new Status("CONFIRMED", 1, "confirmed");
        public static final Status PROCESSING = new Status("PROCESSING", 2, "processing");
        public static final Status CANCELLED = new Status("CANCELLED", 3, "cancelled");

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{DRAFT, CONFIRMED, PROCESSING, CANCELLED};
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

        private Status(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FindCheckTransferEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$EmployerContribution;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "YES", "NO", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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

    /* compiled from: FindCheckTransferEntity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$PensionProviderDetails;", "", "pensionProvider", "", "policyReference", "estimatedPensionValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getPensionProvider", "()Ljava/lang/String;", "getPolicyReference", "getEstimatedPensionValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$PensionProviderDetails;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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

    /* compiled from: FindCheckTransferEntity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$EmployerDetails;", "", "employerName", "", "employmentLocation", "employmentIndustry", "employmentStartDate", "employmentEndDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmployerName", "()Ljava/lang/String;", "getEmploymentLocation", "getEmploymentIndustry", "getEmploymentStartDate", "getEmploymentEndDate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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
