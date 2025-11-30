package com.moneyfarm.domain.entities.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import io.sentry.protocol.Geo;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserEntity.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b#\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0006EFGHIJBi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\rHÆ\u0003J\t\u00103\u001a\u00020\u000fHÆ\u0003J\t\u00104\u001a\u00020\u0011HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015HÆ\u0003J\u0081\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015HÆ\u0001J\u0006\u00108\u001a\u000209J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u000209HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\u0016\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u000209R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006K"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserEntity;", "Landroid/os/Parcelable;", "id", "", "externalId", "segment", "customerPackage", "Lcom/moneyfarm/domain/entities/user/UserEntity$CustomerPackage;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "status", "Lcom/moneyfarm/domain/entities/user/UserEntity$Status;", "personalDetails", "Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails;", "contacts", "Lcom/moneyfarm/domain/entities/user/UserEntity$Contacts;", "financialInfo", "Lcom/moneyfarm/domain/entities/user/UserEntity$FinancialInfo;", "investorProfile", "Lcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile;", "accountIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/user/UserEntity$CustomerPackage;Lcom/moneyfarm/domain/entities/PlatformEntity;Lcom/moneyfarm/domain/entities/user/UserEntity$Status;Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails;Lcom/moneyfarm/domain/entities/user/UserEntity$Contacts;Lcom/moneyfarm/domain/entities/user/UserEntity$FinancialInfo;Lcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getExternalId", "getSegment", "getCustomerPackage", "()Lcom/moneyfarm/domain/entities/user/UserEntity$CustomerPackage;", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getStatus", "()Lcom/moneyfarm/domain/entities/user/UserEntity$Status;", "getPersonalDetails", "()Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails;", "getContacts", "()Lcom/moneyfarm/domain/entities/user/UserEntity$Contacts;", "getFinancialInfo", "()Lcom/moneyfarm/domain/entities/user/UserEntity$FinancialInfo;", "getInvestorProfile", "()Lcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile;", "getAccountIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Status", "PersonalDetails", "Contacts", "FinancialInfo", "InvestorProfile", "CustomerPackage", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class UserEntity implements Parcelable {
    public static final Parcelable.Creator<UserEntity> CREATOR = new Creator();
    private final List<String> accountIds;
    private final Contacts contacts;
    private final CustomerPackage customerPackage;
    private final String externalId;
    private final FinancialInfo financialInfo;
    private final String id;
    private final InvestorProfile investorProfile;
    private final PersonalDetails personalDetails;
    private final PlatformEntity platform;
    private final String segment;
    private final Status status;

    /* compiled from: UserEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<UserEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserEntity(parcel.readString(), parcel.readString(), parcel.readString(), CustomerPackage.CREATOR.createFromParcel(parcel), PlatformEntity.valueOf(parcel.readString()), Status.valueOf(parcel.readString()), PersonalDetails.CREATOR.createFromParcel(parcel), Contacts.CREATOR.createFromParcel(parcel), FinancialInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : InvestorProfile.CREATOR.createFromParcel(parcel), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserEntity[] newArray(int i) {
            return new UserEntity[i];
        }
    }

    public static /* synthetic */ UserEntity copy$default(UserEntity userEntity, String str, String str2, String str3, CustomerPackage customerPackage, PlatformEntity platformEntity, Status status, PersonalDetails personalDetails, Contacts contacts, FinancialInfo financialInfo, InvestorProfile investorProfile, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = userEntity.externalId;
        }
        if ((i & 4) != 0) {
            str3 = userEntity.segment;
        }
        if ((i & 8) != 0) {
            customerPackage = userEntity.customerPackage;
        }
        if ((i & 16) != 0) {
            platformEntity = userEntity.platform;
        }
        if ((i & 32) != 0) {
            status = userEntity.status;
        }
        if ((i & 64) != 0) {
            personalDetails = userEntity.personalDetails;
        }
        if ((i & 128) != 0) {
            contacts = userEntity.contacts;
        }
        if ((i & 256) != 0) {
            financialInfo = userEntity.financialInfo;
        }
        if ((i & 512) != 0) {
            investorProfile = userEntity.investorProfile;
        }
        if ((i & 1024) != 0) {
            list = userEntity.accountIds;
        }
        InvestorProfile investorProfile2 = investorProfile;
        List list2 = list;
        Contacts contacts2 = contacts;
        FinancialInfo financialInfo2 = financialInfo;
        Status status2 = status;
        PersonalDetails personalDetails2 = personalDetails;
        PlatformEntity platformEntity2 = platformEntity;
        String str4 = str3;
        return userEntity.copy(str, str2, str4, customerPackage, platformEntity2, status2, personalDetails2, contacts2, financialInfo2, investorProfile2, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final InvestorProfile getInvestorProfile() {
        return this.investorProfile;
    }

    public final List<String> component11() {
        return this.accountIds;
    }

    /* renamed from: component2, reason: from getter */
    public final String getExternalId() {
        return this.externalId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSegment() {
        return this.segment;
    }

    /* renamed from: component4, reason: from getter */
    public final CustomerPackage getCustomerPackage() {
        return this.customerPackage;
    }

    /* renamed from: component5, reason: from getter */
    public final PlatformEntity getPlatform() {
        return this.platform;
    }

    /* renamed from: component6, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component7, reason: from getter */
    public final PersonalDetails getPersonalDetails() {
        return this.personalDetails;
    }

    /* renamed from: component8, reason: from getter */
    public final Contacts getContacts() {
        return this.contacts;
    }

    /* renamed from: component9, reason: from getter */
    public final FinancialInfo getFinancialInfo() {
        return this.financialInfo;
    }

    public final UserEntity copy(String id, String externalId, String segment, CustomerPackage customerPackage, PlatformEntity platform, Status status, PersonalDetails personalDetails, Contacts contacts, FinancialInfo financialInfo, InvestorProfile investorProfile, List<String> accountIds) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(customerPackage, "customerPackage");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(personalDetails, "personalDetails");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(financialInfo, "financialInfo");
        Intrinsics.checkNotNullParameter(accountIds, "accountIds");
        return new UserEntity(id, externalId, segment, customerPackage, platform, status, personalDetails, contacts, financialInfo, investorProfile, accountIds);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserEntity)) {
            return false;
        }
        UserEntity userEntity = (UserEntity) other;
        return Intrinsics.areEqual(this.id, userEntity.id) && Intrinsics.areEqual(this.externalId, userEntity.externalId) && Intrinsics.areEqual(this.segment, userEntity.segment) && Intrinsics.areEqual(this.customerPackage, userEntity.customerPackage) && this.platform == userEntity.platform && this.status == userEntity.status && Intrinsics.areEqual(this.personalDetails, userEntity.personalDetails) && Intrinsics.areEqual(this.contacts, userEntity.contacts) && Intrinsics.areEqual(this.financialInfo, userEntity.financialInfo) && Intrinsics.areEqual(this.investorProfile, userEntity.investorProfile) && Intrinsics.areEqual(this.accountIds, userEntity.accountIds);
    }

    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        String str = this.externalId;
        int hashCode2 = (((((((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.segment.hashCode()) * 31) + this.customerPackage.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.status.hashCode()) * 31) + this.personalDetails.hashCode()) * 31) + this.contacts.hashCode()) * 31) + this.financialInfo.hashCode()) * 31;
        InvestorProfile investorProfile = this.investorProfile;
        return ((hashCode2 + (investorProfile != null ? investorProfile.hashCode() : 0)) * 31) + this.accountIds.hashCode();
    }

    public String toString() {
        return "UserEntity(id=" + this.id + ", externalId=" + this.externalId + ", segment=" + this.segment + ", customerPackage=" + this.customerPackage + ", platform=" + this.platform + ", status=" + this.status + ", personalDetails=" + this.personalDetails + ", contacts=" + this.contacts + ", financialInfo=" + this.financialInfo + ", investorProfile=" + this.investorProfile + ", accountIds=" + this.accountIds + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.externalId);
        dest.writeString(this.segment);
        this.customerPackage.writeToParcel(dest, flags);
        dest.writeString(this.platform.name());
        dest.writeString(this.status.name());
        this.personalDetails.writeToParcel(dest, flags);
        this.contacts.writeToParcel(dest, flags);
        this.financialInfo.writeToParcel(dest, flags);
        InvestorProfile investorProfile = this.investorProfile;
        if (investorProfile == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            investorProfile.writeToParcel(dest, flags);
        }
        dest.writeStringList(this.accountIds);
    }

    public UserEntity(String id, String str, String segment, CustomerPackage customerPackage, PlatformEntity platform, Status status, PersonalDetails personalDetails, Contacts contacts, FinancialInfo financialInfo, InvestorProfile investorProfile, List<String> accountIds) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(customerPackage, "customerPackage");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(personalDetails, "personalDetails");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(financialInfo, "financialInfo");
        Intrinsics.checkNotNullParameter(accountIds, "accountIds");
        this.id = id;
        this.externalId = str;
        this.segment = segment;
        this.customerPackage = customerPackage;
        this.platform = platform;
        this.status = status;
        this.personalDetails = personalDetails;
        this.contacts = contacts;
        this.financialInfo = financialInfo;
        this.investorProfile = investorProfile;
        this.accountIds = accountIds;
    }

    public final String getId() {
        return this.id;
    }

    public final String getExternalId() {
        return this.externalId;
    }

    public final String getSegment() {
        return this.segment;
    }

    public final CustomerPackage getCustomerPackage() {
        return this.customerPackage;
    }

    public final PlatformEntity getPlatform() {
        return this.platform;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final PersonalDetails getPersonalDetails() {
        return this.personalDetails;
    }

    public final Contacts getContacts() {
        return this.contacts;
    }

    public final FinancialInfo getFinancialInfo() {
        return this.financialInfo;
    }

    public final InvestorProfile getInvestorProfile() {
        return this.investorProfile;
    }

    public final List<String> getAccountIds() {
        return this.accountIds;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UserEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Undefined", "OpenProfile", "CompleteProfile", "PendingActivation", "Rejected", "Active", "Deactivated", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Undefined = new Status("Undefined", 0);
        public static final Status OpenProfile = new Status("OpenProfile", 1);
        public static final Status CompleteProfile = new Status("CompleteProfile", 2);
        public static final Status PendingActivation = new Status("PendingActivation", 3);
        public static final Status Rejected = new Status("Rejected", 4);
        public static final Status Active = new Status("Active", 5);
        public static final Status Deactivated = new Status("Deactivated", 6);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Undefined, OpenProfile, CompleteProfile, PendingActivation, Rejected, Active, Deactivated};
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
    }

    /* compiled from: UserEntity.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002/0BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0018J`\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020$J\u0013\u0010%\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020$HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020$R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u000b\u0010\u0018¨\u00061"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails;", "Landroid/os/Parcelable;", "firstName", "", "middleName", "lastName", HintConstants.AUTOFILL_HINT_GENDER, "Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails$Gender;", "dateOfBirth", "birthPlace", "Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails$BirthPlace;", "isUsPerson", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails$Gender;Ljava/lang/String;Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails$BirthPlace;Ljava/lang/Boolean;)V", "getFirstName", "()Ljava/lang/String;", "getMiddleName", "getLastName", "getGender", "()Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails$Gender;", "getDateOfBirth", "getBirthPlace", "()Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails$BirthPlace;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails$Gender;Ljava/lang/String;Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails$BirthPlace;Ljava/lang/Boolean;)Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails;", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Gender", "BirthPlace", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class PersonalDetails implements Parcelable {
        public static final Parcelable.Creator<PersonalDetails> CREATOR = new Creator();
        private final BirthPlace birthPlace;
        private final String dateOfBirth;
        private final String firstName;
        private final Gender gender;
        private final Boolean isUsPerson;
        private final String lastName;
        private final String middleName;

        /* compiled from: UserEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<PersonalDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PersonalDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                Gender valueOf = Gender.valueOf(parcel.readString());
                String readString4 = parcel.readString();
                Boolean bool = null;
                BirthPlace createFromParcel = parcel.readInt() == 0 ? null : BirthPlace.CREATOR.createFromParcel(parcel);
                if (parcel.readInt() != 0) {
                    bool = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new PersonalDetails(readString, readString2, readString3, valueOf, readString4, createFromParcel, bool);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PersonalDetails[] newArray(int i) {
                return new PersonalDetails[i];
            }
        }

        public static /* synthetic */ PersonalDetails copy$default(PersonalDetails personalDetails, String str, String str2, String str3, Gender gender, String str4, BirthPlace birthPlace, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = personalDetails.firstName;
            }
            if ((i & 2) != 0) {
                str2 = personalDetails.middleName;
            }
            if ((i & 4) != 0) {
                str3 = personalDetails.lastName;
            }
            if ((i & 8) != 0) {
                gender = personalDetails.gender;
            }
            if ((i & 16) != 0) {
                str4 = personalDetails.dateOfBirth;
            }
            if ((i & 32) != 0) {
                birthPlace = personalDetails.birthPlace;
            }
            if ((i & 64) != 0) {
                bool = personalDetails.isUsPerson;
            }
            BirthPlace birthPlace2 = birthPlace;
            Boolean bool2 = bool;
            String str5 = str4;
            String str6 = str3;
            return personalDetails.copy(str, str2, str6, gender, str5, birthPlace2, bool2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMiddleName() {
            return this.middleName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        /* renamed from: component4, reason: from getter */
        public final Gender getGender() {
            return this.gender;
        }

        /* renamed from: component5, reason: from getter */
        public final String getDateOfBirth() {
            return this.dateOfBirth;
        }

        /* renamed from: component6, reason: from getter */
        public final BirthPlace getBirthPlace() {
            return this.birthPlace;
        }

        /* renamed from: component7, reason: from getter */
        public final Boolean getIsUsPerson() {
            return this.isUsPerson;
        }

        public final PersonalDetails copy(String firstName, String middleName, String lastName, Gender gender, String dateOfBirth, BirthPlace birthPlace, Boolean isUsPerson) {
            Intrinsics.checkNotNullParameter(gender, "gender");
            return new PersonalDetails(firstName, middleName, lastName, gender, dateOfBirth, birthPlace, isUsPerson);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PersonalDetails)) {
                return false;
            }
            PersonalDetails personalDetails = (PersonalDetails) other;
            return Intrinsics.areEqual(this.firstName, personalDetails.firstName) && Intrinsics.areEqual(this.middleName, personalDetails.middleName) && Intrinsics.areEqual(this.lastName, personalDetails.lastName) && this.gender == personalDetails.gender && Intrinsics.areEqual(this.dateOfBirth, personalDetails.dateOfBirth) && Intrinsics.areEqual(this.birthPlace, personalDetails.birthPlace) && Intrinsics.areEqual(this.isUsPerson, personalDetails.isUsPerson);
        }

        public int hashCode() {
            String str = this.firstName;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.middleName;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.lastName;
            int hashCode3 = (((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.gender.hashCode()) * 31;
            String str4 = this.dateOfBirth;
            int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            BirthPlace birthPlace = this.birthPlace;
            int hashCode5 = (hashCode4 + (birthPlace == null ? 0 : birthPlace.hashCode())) * 31;
            Boolean bool = this.isUsPerson;
            return hashCode5 + (bool != null ? bool.hashCode() : 0);
        }

        public String toString() {
            return "PersonalDetails(firstName=" + this.firstName + ", middleName=" + this.middleName + ", lastName=" + this.lastName + ", gender=" + this.gender + ", dateOfBirth=" + this.dateOfBirth + ", birthPlace=" + this.birthPlace + ", isUsPerson=" + this.isUsPerson + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.firstName);
            dest.writeString(this.middleName);
            dest.writeString(this.lastName);
            dest.writeString(this.gender.name());
            dest.writeString(this.dateOfBirth);
            BirthPlace birthPlace = this.birthPlace;
            if (birthPlace == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                birthPlace.writeToParcel(dest, flags);
            }
            Boolean bool = this.isUsPerson;
            if (bool == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(bool.booleanValue() ? 1 : 0);
            }
        }

        public PersonalDetails(String str, String str2, String str3, Gender gender, String str4, BirthPlace birthPlace, Boolean bool) {
            Intrinsics.checkNotNullParameter(gender, "gender");
            this.firstName = str;
            this.middleName = str2;
            this.lastName = str3;
            this.gender = gender;
            this.dateOfBirth = str4;
            this.birthPlace = birthPlace;
            this.isUsPerson = bool;
        }

        public final String getFirstName() {
            return this.firstName;
        }

        public final String getMiddleName() {
            return this.middleName;
        }

        public final String getLastName() {
            return this.lastName;
        }

        public final Gender getGender() {
            return this.gender;
        }

        public final String getDateOfBirth() {
            return this.dateOfBirth;
        }

        public final BirthPlace getBirthPlace() {
            return this.birthPlace;
        }

        public final Boolean isUsPerson() {
            return this.isUsPerson;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: UserEntity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails$Gender;", "", "<init>", "(Ljava/lang/String;I)V", "Undefined", "Male", "Female", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Gender {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Gender[] $VALUES;
            public static final Gender Undefined = new Gender("Undefined", 0);
            public static final Gender Male = new Gender("Male", 1);
            public static final Gender Female = new Gender("Female", 2);

            private static final /* synthetic */ Gender[] $values() {
                return new Gender[]{Undefined, Male, Female};
            }

            public static EnumEntries<Gender> getEntries() {
                return $ENTRIES;
            }

            public static Gender valueOf(String str) {
                return (Gender) Enum.valueOf(Gender.class, str);
            }

            public static Gender[] values() {
                return (Gender[]) $VALUES.clone();
            }

            private Gender(String str, int i) {
            }

            static {
                Gender[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        /* compiled from: UserEntity.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserEntity$PersonalDetails$BirthPlace;", "Landroid/os/Parcelable;", MediaCallbackResultReceiver.KEY_COUNTRY, "", "geographicRegion", Geo.JsonKeys.CITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountry", "()Ljava/lang/String;", "getGeographicRegion", "getCity", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class BirthPlace implements Parcelable {
            public static final Parcelable.Creator<BirthPlace> CREATOR = new Creator();
            private final String city;
            private final String country;
            private final String geographicRegion;

            /* compiled from: UserEntity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<BirthPlace> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BirthPlace createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new BirthPlace(parcel.readString(), parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BirthPlace[] newArray(int i) {
                    return new BirthPlace[i];
                }
            }

            public static /* synthetic */ BirthPlace copy$default(BirthPlace birthPlace, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = birthPlace.country;
                }
                if ((i & 2) != 0) {
                    str2 = birthPlace.geographicRegion;
                }
                if ((i & 4) != 0) {
                    str3 = birthPlace.city;
                }
                return birthPlace.copy(str, str2, str3);
            }

            /* renamed from: component1, reason: from getter */
            public final String getCountry() {
                return this.country;
            }

            /* renamed from: component2, reason: from getter */
            public final String getGeographicRegion() {
                return this.geographicRegion;
            }

            /* renamed from: component3, reason: from getter */
            public final String getCity() {
                return this.city;
            }

            public final BirthPlace copy(String country, String geographicRegion, String city) {
                Intrinsics.checkNotNullParameter(country, "country");
                Intrinsics.checkNotNullParameter(city, "city");
                return new BirthPlace(country, geographicRegion, city);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BirthPlace)) {
                    return false;
                }
                BirthPlace birthPlace = (BirthPlace) other;
                return Intrinsics.areEqual(this.country, birthPlace.country) && Intrinsics.areEqual(this.geographicRegion, birthPlace.geographicRegion) && Intrinsics.areEqual(this.city, birthPlace.city);
            }

            public int hashCode() {
                int hashCode = this.country.hashCode() * 31;
                String str = this.geographicRegion;
                return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.city.hashCode();
            }

            public String toString() {
                return "BirthPlace(country=" + this.country + ", geographicRegion=" + this.geographicRegion + ", city=" + this.city + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.country);
                dest.writeString(this.geographicRegion);
                dest.writeString(this.city);
            }

            public BirthPlace(String country, String str, String city) {
                Intrinsics.checkNotNullParameter(country, "country");
                Intrinsics.checkNotNullParameter(city, "city");
                this.country = country;
                this.geographicRegion = str;
                this.city = city;
            }

            public final String getCity() {
                return this.city;
            }

            public final String getCountry() {
                return this.country;
            }

            public final String getGeographicRegion() {
                return this.geographicRegion;
            }
        }
    }

    /* compiled from: UserEntity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserEntity$Contacts;", "Landroid/os/Parcelable;", "email", "", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPhoneNumber", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Contacts implements Parcelable {
        public static final Parcelable.Creator<Contacts> CREATOR = new Creator();
        private final String email;
        private final String phoneNumber;

        /* compiled from: UserEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<Contacts> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Contacts createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Contacts(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Contacts[] newArray(int i) {
                return new Contacts[i];
            }
        }

        public static /* synthetic */ Contacts copy$default(Contacts contacts, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = contacts.email;
            }
            if ((i & 2) != 0) {
                str2 = contacts.phoneNumber;
            }
            return contacts.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public final Contacts copy(String email, String phoneNumber) {
            Intrinsics.checkNotNullParameter(email, "email");
            return new Contacts(email, phoneNumber);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Contacts)) {
                return false;
            }
            Contacts contacts = (Contacts) other;
            return Intrinsics.areEqual(this.email, contacts.email) && Intrinsics.areEqual(this.phoneNumber, contacts.phoneNumber);
        }

        public int hashCode() {
            int hashCode = this.email.hashCode() * 31;
            String str = this.phoneNumber;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Contacts(email=" + this.email + ", phoneNumber=" + this.phoneNumber + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.email);
            dest.writeString(this.phoneNumber);
        }

        public Contacts(String email, String str) {
            Intrinsics.checkNotNullParameter(email, "email");
            this.email = email;
            this.phoneNumber = str;
        }

        public final String getEmail() {
            return this.email;
        }

        public final String getPhoneNumber() {
            return this.phoneNumber;
        }
    }

    /* compiled from: UserEntity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserEntity$FinancialInfo;", "Landroid/os/Parcelable;", "availableCash", "", "investibleCash", "netContribution", "totalMarketValue", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V", "getAvailableCash", "()Ljava/lang/Number;", "getInvestibleCash", "getNetContribution", "getTotalMarketValue", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class FinancialInfo implements Parcelable {
        public static final Parcelable.Creator<FinancialInfo> CREATOR = new Creator();
        private final Number availableCash;
        private final Number investibleCash;
        private final Number netContribution;
        private final Number totalMarketValue;

        /* compiled from: UserEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<FinancialInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FinancialInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new FinancialInfo((Number) parcel.readSerializable(), (Number) parcel.readSerializable(), (Number) parcel.readSerializable(), (Number) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FinancialInfo[] newArray(int i) {
                return new FinancialInfo[i];
            }
        }

        public static /* synthetic */ FinancialInfo copy$default(FinancialInfo financialInfo, Number number, Number number2, Number number3, Number number4, int i, Object obj) {
            if ((i & 1) != 0) {
                number = financialInfo.availableCash;
            }
            if ((i & 2) != 0) {
                number2 = financialInfo.investibleCash;
            }
            if ((i & 4) != 0) {
                number3 = financialInfo.netContribution;
            }
            if ((i & 8) != 0) {
                number4 = financialInfo.totalMarketValue;
            }
            return financialInfo.copy(number, number2, number3, number4);
        }

        /* renamed from: component1, reason: from getter */
        public final Number getAvailableCash() {
            return this.availableCash;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getInvestibleCash() {
            return this.investibleCash;
        }

        /* renamed from: component3, reason: from getter */
        public final Number getNetContribution() {
            return this.netContribution;
        }

        /* renamed from: component4, reason: from getter */
        public final Number getTotalMarketValue() {
            return this.totalMarketValue;
        }

        public final FinancialInfo copy(Number availableCash, Number investibleCash, Number netContribution, Number totalMarketValue) {
            Intrinsics.checkNotNullParameter(availableCash, "availableCash");
            Intrinsics.checkNotNullParameter(investibleCash, "investibleCash");
            Intrinsics.checkNotNullParameter(netContribution, "netContribution");
            Intrinsics.checkNotNullParameter(totalMarketValue, "totalMarketValue");
            return new FinancialInfo(availableCash, investibleCash, netContribution, totalMarketValue);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FinancialInfo)) {
                return false;
            }
            FinancialInfo financialInfo = (FinancialInfo) other;
            return Intrinsics.areEqual(this.availableCash, financialInfo.availableCash) && Intrinsics.areEqual(this.investibleCash, financialInfo.investibleCash) && Intrinsics.areEqual(this.netContribution, financialInfo.netContribution) && Intrinsics.areEqual(this.totalMarketValue, financialInfo.totalMarketValue);
        }

        public int hashCode() {
            return (((((this.availableCash.hashCode() * 31) + this.investibleCash.hashCode()) * 31) + this.netContribution.hashCode()) * 31) + this.totalMarketValue.hashCode();
        }

        public String toString() {
            return "FinancialInfo(availableCash=" + this.availableCash + ", investibleCash=" + this.investibleCash + ", netContribution=" + this.netContribution + ", totalMarketValue=" + this.totalMarketValue + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.availableCash);
            dest.writeSerializable(this.investibleCash);
            dest.writeSerializable(this.netContribution);
            dest.writeSerializable(this.totalMarketValue);
        }

        public FinancialInfo(Number availableCash, Number investibleCash, Number netContribution, Number totalMarketValue) {
            Intrinsics.checkNotNullParameter(availableCash, "availableCash");
            Intrinsics.checkNotNullParameter(investibleCash, "investibleCash");
            Intrinsics.checkNotNullParameter(netContribution, "netContribution");
            Intrinsics.checkNotNullParameter(totalMarketValue, "totalMarketValue");
            this.availableCash = availableCash;
            this.investibleCash = investibleCash;
            this.netContribution = netContribution;
            this.totalMarketValue = totalMarketValue;
        }

        public final Number getAvailableCash() {
            return this.availableCash;
        }

        public final Number getInvestibleCash() {
            return this.investibleCash;
        }

        public final Number getNetContribution() {
            return this.netContribution;
        }

        public final Number getTotalMarketValue() {
            return this.totalMarketValue;
        }
    }

    /* compiled from: UserEntity.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u000212BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\u0010\u000b\u001a\u00060\fj\u0002`\r\u0012\n\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\r\u0010\"\u001a\u00060\fj\u0002`\rHÆ\u0003J\r\u0010#\u001a\u00060\fj\u0002`\rHÆ\u0003JW\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\f\b\u0002\u0010\u000b\u001a\u00060\fj\u0002`\r2\f\b\u0002\u0010\u000e\u001a\u00060\fj\u0002`\rHÆ\u0001J\u0006\u0010%\u001a\u00020\u0007J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\u0007HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u000b\u001a\u00060\fj\u0002`\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u00063"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile;", "Landroid/os/Parcelable;", "questionnaireAnswersId", "", "type", "Lcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile$Type;", "level", "", "maxLevel", "status", "Lcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile$Status;", "updatedAt", "", "Lcom/moneyfarm/domain/entities/DateTime;", "expirationDate", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile$Type;IILcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile$Status;JJ)V", "getQuestionnaireAnswersId", "()Ljava/lang/String;", "getType", "()Lcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile$Type;", "getLevel", "()I", "getMaxLevel", "getStatus", "()Lcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile$Status;", "getUpdatedAt", "()J", "getExpirationDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Type", "Status", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class InvestorProfile implements Parcelable {
        public static final Parcelable.Creator<InvestorProfile> CREATOR = new Creator();
        private final long expirationDate;
        private final int level;
        private final int maxLevel;
        private final String questionnaireAnswersId;
        private final Status status;
        private final Type type;
        private final long updatedAt;

        /* compiled from: UserEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<InvestorProfile> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InvestorProfile createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new InvestorProfile(parcel.readString(), Type.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt(), Status.valueOf(parcel.readString()), parcel.readLong(), parcel.readLong());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InvestorProfile[] newArray(int i) {
                return new InvestorProfile[i];
            }
        }

        public static /* synthetic */ InvestorProfile copy$default(InvestorProfile investorProfile, String str, Type type, int i, int i2, Status status, long j, long j2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = investorProfile.questionnaireAnswersId;
            }
            if ((i3 & 2) != 0) {
                type = investorProfile.type;
            }
            if ((i3 & 4) != 0) {
                i = investorProfile.level;
            }
            if ((i3 & 8) != 0) {
                i2 = investorProfile.maxLevel;
            }
            if ((i3 & 16) != 0) {
                status = investorProfile.status;
            }
            if ((i3 & 32) != 0) {
                j = investorProfile.updatedAt;
            }
            if ((i3 & 64) != 0) {
                j2 = investorProfile.expirationDate;
            }
            long j3 = j2;
            long j4 = j;
            Status status2 = status;
            int i4 = i;
            return investorProfile.copy(str, type, i4, i2, status2, j4, j3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getQuestionnaireAnswersId() {
            return this.questionnaireAnswersId;
        }

        /* renamed from: component2, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        /* renamed from: component3, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        /* renamed from: component4, reason: from getter */
        public final int getMaxLevel() {
            return this.maxLevel;
        }

        /* renamed from: component5, reason: from getter */
        public final Status getStatus() {
            return this.status;
        }

        /* renamed from: component6, reason: from getter */
        public final long getUpdatedAt() {
            return this.updatedAt;
        }

        /* renamed from: component7, reason: from getter */
        public final long getExpirationDate() {
            return this.expirationDate;
        }

        public final InvestorProfile copy(String questionnaireAnswersId, Type type, int level, int maxLevel, Status status, long updatedAt, long expirationDate) {
            Intrinsics.checkNotNullParameter(questionnaireAnswersId, "questionnaireAnswersId");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(status, "status");
            return new InvestorProfile(questionnaireAnswersId, type, level, maxLevel, status, updatedAt, expirationDate);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvestorProfile)) {
                return false;
            }
            InvestorProfile investorProfile = (InvestorProfile) other;
            return Intrinsics.areEqual(this.questionnaireAnswersId, investorProfile.questionnaireAnswersId) && this.type == investorProfile.type && this.level == investorProfile.level && this.maxLevel == investorProfile.maxLevel && this.status == investorProfile.status && this.updatedAt == investorProfile.updatedAt && this.expirationDate == investorProfile.expirationDate;
        }

        public int hashCode() {
            return (((((((((((this.questionnaireAnswersId.hashCode() * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.level)) * 31) + Integer.hashCode(this.maxLevel)) * 31) + this.status.hashCode()) * 31) + Long.hashCode(this.updatedAt)) * 31) + Long.hashCode(this.expirationDate);
        }

        public String toString() {
            return "InvestorProfile(questionnaireAnswersId=" + this.questionnaireAnswersId + ", type=" + this.type + ", level=" + this.level + ", maxLevel=" + this.maxLevel + ", status=" + this.status + ", updatedAt=" + this.updatedAt + ", expirationDate=" + this.expirationDate + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.questionnaireAnswersId);
            dest.writeString(this.type.name());
            dest.writeInt(this.level);
            dest.writeInt(this.maxLevel);
            dest.writeString(this.status.name());
            dest.writeLong(this.updatedAt);
            dest.writeLong(this.expirationDate);
        }

        public InvestorProfile(String questionnaireAnswersId, Type type, int i, int i2, Status status, long j, long j2) {
            Intrinsics.checkNotNullParameter(questionnaireAnswersId, "questionnaireAnswersId");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(status, "status");
            this.questionnaireAnswersId = questionnaireAnswersId;
            this.type = type;
            this.level = i;
            this.maxLevel = i2;
            this.status = status;
            this.updatedAt = j;
            this.expirationDate = j2;
        }

        public final long getExpirationDate() {
            return this.expirationDate;
        }

        public final int getLevel() {
            return this.level;
        }

        public final int getMaxLevel() {
            return this.maxLevel;
        }

        public final String getQuestionnaireAnswersId() {
            return this.questionnaireAnswersId;
        }

        public final Status getStatus() {
            return this.status;
        }

        public final Type getType() {
            return this.type;
        }

        public final long getUpdatedAt() {
            return this.updatedAt;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: UserEntity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Undefined", "Conservative", "Focussed", "Driven", "Exploring", "Adventurous", "Pioneering", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type Undefined = new Type("Undefined", 0);
            public static final Type Conservative = new Type("Conservative", 1);
            public static final Type Focussed = new Type("Focussed", 2);
            public static final Type Driven = new Type("Driven", 3);
            public static final Type Exploring = new Type("Exploring", 4);
            public static final Type Adventurous = new Type("Adventurous", 5);
            public static final Type Pioneering = new Type("Pioneering", 6);

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{Undefined, Conservative, Focussed, Driven, Exploring, Adventurous, Pioneering};
            }

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            private Type(String str, int i) {
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: UserEntity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserEntity$InvestorProfile$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Undefined", "Valid", "Expired", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Status {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Status[] $VALUES;
            public static final Status Undefined = new Status("Undefined", 0);
            public static final Status Valid = new Status("Valid", 1);
            public static final Status Expired = new Status("Expired", 2);

            private static final /* synthetic */ Status[] $values() {
                return new Status[]{Undefined, Valid, Expired};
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
        }
    }

    /* compiled from: UserEntity.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserEntity$CustomerPackage;", "Landroid/os/Parcelable;", "customerPackage", "Lcom/moneyfarm/domain/entities/packages/PackageType;", "investedAmount", "", "<init>", "(Lcom/moneyfarm/domain/entities/packages/PackageType;Ljava/lang/Number;)V", "getCustomerPackage", "()Lcom/moneyfarm/domain/entities/packages/PackageType;", "getInvestedAmount", "()Ljava/lang/Number;", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class CustomerPackage implements Parcelable {
        public static final Parcelable.Creator<CustomerPackage> CREATOR = new Creator();
        private final PackageType customerPackage;
        private final Number investedAmount;

        /* compiled from: UserEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<CustomerPackage> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CustomerPackage createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new CustomerPackage(PackageType.valueOf(parcel.readString()), (Number) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CustomerPackage[] newArray(int i) {
                return new CustomerPackage[i];
            }
        }

        public static /* synthetic */ CustomerPackage copy$default(CustomerPackage customerPackage, PackageType packageType, Number number, int i, Object obj) {
            if ((i & 1) != 0) {
                packageType = customerPackage.customerPackage;
            }
            if ((i & 2) != 0) {
                number = customerPackage.investedAmount;
            }
            return customerPackage.copy(packageType, number);
        }

        /* renamed from: component1, reason: from getter */
        public final PackageType getCustomerPackage() {
            return this.customerPackage;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getInvestedAmount() {
            return this.investedAmount;
        }

        public final CustomerPackage copy(PackageType customerPackage, Number investedAmount) {
            Intrinsics.checkNotNullParameter(customerPackage, "customerPackage");
            return new CustomerPackage(customerPackage, investedAmount);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomerPackage)) {
                return false;
            }
            CustomerPackage customerPackage = (CustomerPackage) other;
            return this.customerPackage == customerPackage.customerPackage && Intrinsics.areEqual(this.investedAmount, customerPackage.investedAmount);
        }

        public int hashCode() {
            int hashCode = this.customerPackage.hashCode() * 31;
            Number number = this.investedAmount;
            return hashCode + (number == null ? 0 : number.hashCode());
        }

        public String toString() {
            return "CustomerPackage(customerPackage=" + this.customerPackage + ", investedAmount=" + this.investedAmount + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.customerPackage.name());
            dest.writeSerializable(this.investedAmount);
        }

        public CustomerPackage(PackageType customerPackage, Number number) {
            Intrinsics.checkNotNullParameter(customerPackage, "customerPackage");
            this.customerPackage = customerPackage;
            this.investedAmount = number;
        }

        public final PackageType getCustomerPackage() {
            return this.customerPackage;
        }

        public final Number getInvestedAmount() {
            return this.investedAmount;
        }
    }
}
