package com.moneyfarm.sections.contacts.consultant;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConsultantCardViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard;", "", "<init>", "()V", "State", "UserIntent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ConsultantCard {
    public static final int $stable = 0;
    public static final ConsultantCard INSTANCE = new ConsultantCard();

    /* compiled from: ConsultantCardViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State;", "", "Loading", "Upsell", "AwaitingAssignment", "ConsultantAssigned", "UpsellNoCta", "Empty", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$AwaitingAssignment;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$ConsultantAssigned;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$Empty;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$Loading;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$Upsell;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$UpsellNoCta;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface State {

        /* compiled from: ConsultantCardViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$Loading;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Loading implements State {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -789729521;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: ConsultantCardViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$Upsell;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Upsell implements State {
            public static final int $stable = 0;
            public static final Upsell INSTANCE = new Upsell();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Upsell)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1480574010;
            }

            public String toString() {
                return "Upsell";
            }

            private Upsell() {
            }
        }

        /* compiled from: ConsultantCardViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$AwaitingAssignment;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class AwaitingAssignment implements State {
            public static final int $stable = 0;
            public static final AwaitingAssignment INSTANCE = new AwaitingAssignment();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AwaitingAssignment)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -560968954;
            }

            public String toString() {
                return "AwaitingAssignment";
            }

            private AwaitingAssignment() {
            }
        }

        /* compiled from: ConsultantCardViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$ConsultantAssigned;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State;", "consultant", "Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/user/ConsultantEntity;)V", "getConsultant", "()Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ConsultantAssigned implements State {
            public static final int $stable = 8;
            private final ConsultantEntity consultant;

            public static /* synthetic */ ConsultantAssigned copy$default(ConsultantAssigned consultantAssigned, ConsultantEntity consultantEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    consultantEntity = consultantAssigned.consultant;
                }
                return consultantAssigned.copy(consultantEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final ConsultantEntity getConsultant() {
                return this.consultant;
            }

            public final ConsultantAssigned copy(ConsultantEntity consultant) {
                Intrinsics.checkNotNullParameter(consultant, "consultant");
                return new ConsultantAssigned(consultant);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ConsultantAssigned) && Intrinsics.areEqual(this.consultant, ((ConsultantAssigned) other).consultant);
            }

            public int hashCode() {
                return this.consultant.hashCode();
            }

            public String toString() {
                return "ConsultantAssigned(consultant=" + this.consultant + ")";
            }

            public ConsultantAssigned(ConsultantEntity consultant) {
                Intrinsics.checkNotNullParameter(consultant, "consultant");
                this.consultant = consultant;
            }

            public final ConsultantEntity getConsultant() {
                return this.consultant;
            }
        }

        /* compiled from: ConsultantCardViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$UpsellNoCta;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class UpsellNoCta implements State {
            public static final int $stable = 0;
            public static final UpsellNoCta INSTANCE = new UpsellNoCta();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpsellNoCta)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -730695563;
            }

            public String toString() {
                return "UpsellNoCta";
            }

            private UpsellNoCta() {
            }
        }

        /* compiled from: ConsultantCardViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State$Empty;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Empty implements State {
            public static final int $stable = 0;
            public static final Empty INSTANCE = new Empty();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Empty)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1695460320;
            }

            public String toString() {
                return "Empty";
            }

            private Empty() {
            }
        }
    }

    private ConsultantCard() {
    }

    /* compiled from: ConsultantCardViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$UserIntent;", "", "ShowConsultantInfo", "PackageTypeChanged", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$UserIntent$PackageTypeChanged;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$UserIntent$ShowConsultantInfo;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UserIntent {

        /* compiled from: ConsultantCardViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$UserIntent$ShowConsultantInfo;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$UserIntent;", "reason", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;", "<init>", "(Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;)V", "getReason", "()Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ShowConsultantInfo implements UserIntent {
            public static final int $stable = 0;
            private final ContactUsBottomSheet.Holder reason;

            public static /* synthetic */ ShowConsultantInfo copy$default(ShowConsultantInfo showConsultantInfo, ContactUsBottomSheet.Holder holder, int i, Object obj) {
                if ((i & 1) != 0) {
                    holder = showConsultantInfo.reason;
                }
                return showConsultantInfo.copy(holder);
            }

            /* renamed from: component1, reason: from getter */
            public final ContactUsBottomSheet.Holder getReason() {
                return this.reason;
            }

            public final ShowConsultantInfo copy(ContactUsBottomSheet.Holder reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new ShowConsultantInfo(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowConsultantInfo) && this.reason == ((ShowConsultantInfo) other).reason;
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "ShowConsultantInfo(reason=" + this.reason + ")";
            }

            public ShowConsultantInfo(ContactUsBottomSheet.Holder reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final ContactUsBottomSheet.Holder getReason() {
                return this.reason;
            }
        }

        /* compiled from: ConsultantCardViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$UserIntent$PackageTypeChanged;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$UserIntent;", "packageType", "Lcom/moneyfarm/domain/entities/packages/PackageType;", "<init>", "(Lcom/moneyfarm/domain/entities/packages/PackageType;)V", "getPackageType", "()Lcom/moneyfarm/domain/entities/packages/PackageType;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PackageTypeChanged implements UserIntent {
            public static final int $stable = 0;
            private final PackageType packageType;

            public static /* synthetic */ PackageTypeChanged copy$default(PackageTypeChanged packageTypeChanged, PackageType packageType, int i, Object obj) {
                if ((i & 1) != 0) {
                    packageType = packageTypeChanged.packageType;
                }
                return packageTypeChanged.copy(packageType);
            }

            /* renamed from: component1, reason: from getter */
            public final PackageType getPackageType() {
                return this.packageType;
            }

            public final PackageTypeChanged copy(PackageType packageType) {
                Intrinsics.checkNotNullParameter(packageType, "packageType");
                return new PackageTypeChanged(packageType);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PackageTypeChanged) && this.packageType == ((PackageTypeChanged) other).packageType;
            }

            public int hashCode() {
                return this.packageType.hashCode();
            }

            public String toString() {
                return "PackageTypeChanged(packageType=" + this.packageType + ")";
            }

            public PackageTypeChanged(PackageType packageType) {
                Intrinsics.checkNotNullParameter(packageType, "packageType");
                this.packageType = packageType;
            }

            public final PackageType getPackageType() {
                return this.packageType;
            }
        }
    }
}
