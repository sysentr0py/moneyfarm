package com.moneyfarm.data.mappers.user;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.user.Contacts;
import com.moneyfarm.data.publicApi.user.CustomerPackage;
import com.moneyfarm.data.publicApi.user.FinancialSummary;
import com.moneyfarm.data.publicApi.user.InvestorProfile;
import com.moneyfarm.data.publicApi.user.LoginDetails;
import com.moneyfarm.data.publicApi.user.PersonalDetails;
import com.moneyfarm.data.publicApi.user.User;
import com.moneyfarm.data.utils.MfDateUtils;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.mapper.Mapper;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: UserMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \n2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/user/UserMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/mappers/user/UserMapper$FromWrapper;", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "Companion", "FromWrapper", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class UserMapper implements Mapper<FromWrapper, UserEntity> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SEGMENT_DEFAULT = "unknown";

    /* compiled from: UserMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[User.Status.values().length];
            try {
                iArr[User.Status.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[User.Status.CompleteProfile.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[User.Status.Deactivated.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[User.Status.OpenProfile.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[User.Status.PendingActivation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[User.Status.Rejected.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PersonalDetails.Gender.values().length];
            try {
                iArr2[PersonalDetails.Gender.Male.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PersonalDetails.Gender.Female.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InvestorProfile.Name.values().length];
            try {
                iArr3[InvestorProfile.Name.Conservative.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[InvestorProfile.Name.Focussed.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[InvestorProfile.Name.Driven.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[InvestorProfile.Name.Exploring.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[InvestorProfile.Name.Adventurous.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[InvestorProfile.Name.Pioneering.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[InvestorProfile.Status.values().length];
            try {
                iArr4[InvestorProfile.Status.Valid.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[InvestorProfile.Status.Expired.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    /* compiled from: UserMapper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/mappers/user/UserMapper$Companion;", "", "<init>", "()V", "SEGMENT_DEFAULT", "", "getSEGMENT_DEFAULT$annotations", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getSEGMENT_DEFAULT$annotations() {
        }

        private Companion() {
        }
    }

    /* compiled from: UserMapper.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00018BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0013HÆ\u0003Jm\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u00069"}, d2 = {"Lcom/moneyfarm/data/mappers/user/UserMapper$FromWrapper;", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/data/publicApi/user/User;", "personalDetails", "Lcom/moneyfarm/data/publicApi/user/PersonalDetails;", "loginDetails", "Lcom/moneyfarm/data/publicApi/user/LoginDetails;", "contacts", "Lcom/moneyfarm/data/publicApi/user/Contacts;", "investorProfile", "Lcom/moneyfarm/data/publicApi/user/InvestorProfile;", "financialSummary", "Lcom/moneyfarm/data/publicApi/user/FinancialSummary;", "jwtParams", "Lcom/moneyfarm/data/mappers/user/UserMapper$FromWrapper$JwtParams;", "segment", "", "customerPackage", "Lcom/moneyfarm/data/publicApi/user/CustomerPackage;", "<init>", "(Lcom/moneyfarm/data/publicApi/user/User;Lcom/moneyfarm/data/publicApi/user/PersonalDetails;Lcom/moneyfarm/data/publicApi/user/LoginDetails;Lcom/moneyfarm/data/publicApi/user/Contacts;Lcom/moneyfarm/data/publicApi/user/InvestorProfile;Lcom/moneyfarm/data/publicApi/user/FinancialSummary;Lcom/moneyfarm/data/mappers/user/UserMapper$FromWrapper$JwtParams;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/CustomerPackage;)V", "getUser", "()Lcom/moneyfarm/data/publicApi/user/User;", "getPersonalDetails", "()Lcom/moneyfarm/data/publicApi/user/PersonalDetails;", "getLoginDetails", "()Lcom/moneyfarm/data/publicApi/user/LoginDetails;", "getContacts", "()Lcom/moneyfarm/data/publicApi/user/Contacts;", "getInvestorProfile", "()Lcom/moneyfarm/data/publicApi/user/InvestorProfile;", "getFinancialSummary", "()Lcom/moneyfarm/data/publicApi/user/FinancialSummary;", "getJwtParams", "()Lcom/moneyfarm/data/mappers/user/UserMapper$FromWrapper$JwtParams;", "getSegment", "()Ljava/lang/String;", "getCustomerPackage", "()Lcom/moneyfarm/data/publicApi/user/CustomerPackage;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "JwtParams", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class FromWrapper {
        private final Contacts contacts;
        private final CustomerPackage customerPackage;
        private final FinancialSummary financialSummary;
        private final InvestorProfile investorProfile;
        private final JwtParams jwtParams;
        private final LoginDetails loginDetails;
        private final PersonalDetails personalDetails;
        private final String segment;
        private final User user;

        public static /* synthetic */ FromWrapper copy$default(FromWrapper fromWrapper, User user, PersonalDetails personalDetails, LoginDetails loginDetails, Contacts contacts, InvestorProfile investorProfile, FinancialSummary financialSummary, JwtParams jwtParams, String str, CustomerPackage customerPackage, int i, Object obj) {
            if ((i & 1) != 0) {
                user = fromWrapper.user;
            }
            if ((i & 2) != 0) {
                personalDetails = fromWrapper.personalDetails;
            }
            if ((i & 4) != 0) {
                loginDetails = fromWrapper.loginDetails;
            }
            if ((i & 8) != 0) {
                contacts = fromWrapper.contacts;
            }
            if ((i & 16) != 0) {
                investorProfile = fromWrapper.investorProfile;
            }
            if ((i & 32) != 0) {
                financialSummary = fromWrapper.financialSummary;
            }
            if ((i & 64) != 0) {
                jwtParams = fromWrapper.jwtParams;
            }
            if ((i & 128) != 0) {
                str = fromWrapper.segment;
            }
            if ((i & 256) != 0) {
                customerPackage = fromWrapper.customerPackage;
            }
            String str2 = str;
            CustomerPackage customerPackage2 = customerPackage;
            FinancialSummary financialSummary2 = financialSummary;
            JwtParams jwtParams2 = jwtParams;
            InvestorProfile investorProfile2 = investorProfile;
            LoginDetails loginDetails2 = loginDetails;
            return fromWrapper.copy(user, personalDetails, loginDetails2, contacts, investorProfile2, financialSummary2, jwtParams2, str2, customerPackage2);
        }

        /* renamed from: component1, reason: from getter */
        public final User getUser() {
            return this.user;
        }

        /* renamed from: component2, reason: from getter */
        public final PersonalDetails getPersonalDetails() {
            return this.personalDetails;
        }

        /* renamed from: component3, reason: from getter */
        public final LoginDetails getLoginDetails() {
            return this.loginDetails;
        }

        /* renamed from: component4, reason: from getter */
        public final Contacts getContacts() {
            return this.contacts;
        }

        /* renamed from: component5, reason: from getter */
        public final InvestorProfile getInvestorProfile() {
            return this.investorProfile;
        }

        /* renamed from: component6, reason: from getter */
        public final FinancialSummary getFinancialSummary() {
            return this.financialSummary;
        }

        /* renamed from: component7, reason: from getter */
        public final JwtParams getJwtParams() {
            return this.jwtParams;
        }

        /* renamed from: component8, reason: from getter */
        public final String getSegment() {
            return this.segment;
        }

        /* renamed from: component9, reason: from getter */
        public final CustomerPackage getCustomerPackage() {
            return this.customerPackage;
        }

        public final FromWrapper copy(User user, PersonalDetails personalDetails, LoginDetails loginDetails, Contacts contacts, InvestorProfile investorProfile, FinancialSummary financialSummary, JwtParams jwtParams, String segment, CustomerPackage customerPackage) {
            Intrinsics.checkNotNullParameter(user, "user");
            Intrinsics.checkNotNullParameter(loginDetails, "loginDetails");
            Intrinsics.checkNotNullParameter(financialSummary, "financialSummary");
            Intrinsics.checkNotNullParameter(jwtParams, "jwtParams");
            return new FromWrapper(user, personalDetails, loginDetails, contacts, investorProfile, financialSummary, jwtParams, segment, customerPackage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FromWrapper)) {
                return false;
            }
            FromWrapper fromWrapper = (FromWrapper) other;
            return Intrinsics.areEqual(this.user, fromWrapper.user) && Intrinsics.areEqual(this.personalDetails, fromWrapper.personalDetails) && Intrinsics.areEqual(this.loginDetails, fromWrapper.loginDetails) && Intrinsics.areEqual(this.contacts, fromWrapper.contacts) && Intrinsics.areEqual(this.investorProfile, fromWrapper.investorProfile) && Intrinsics.areEqual(this.financialSummary, fromWrapper.financialSummary) && Intrinsics.areEqual(this.jwtParams, fromWrapper.jwtParams) && Intrinsics.areEqual(this.segment, fromWrapper.segment) && Intrinsics.areEqual(this.customerPackage, fromWrapper.customerPackage);
        }

        public int hashCode() {
            int hashCode = this.user.hashCode() * 31;
            PersonalDetails personalDetails = this.personalDetails;
            int hashCode2 = (((hashCode + (personalDetails == null ? 0 : personalDetails.hashCode())) * 31) + this.loginDetails.hashCode()) * 31;
            Contacts contacts = this.contacts;
            int hashCode3 = (hashCode2 + (contacts == null ? 0 : contacts.hashCode())) * 31;
            InvestorProfile investorProfile = this.investorProfile;
            int hashCode4 = (((((hashCode3 + (investorProfile == null ? 0 : investorProfile.hashCode())) * 31) + this.financialSummary.hashCode()) * 31) + this.jwtParams.hashCode()) * 31;
            String str = this.segment;
            int hashCode5 = (hashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            CustomerPackage customerPackage = this.customerPackage;
            return hashCode5 + (customerPackage != null ? customerPackage.hashCode() : 0);
        }

        public String toString() {
            return "FromWrapper(user=" + this.user + ", personalDetails=" + this.personalDetails + ", loginDetails=" + this.loginDetails + ", contacts=" + this.contacts + ", investorProfile=" + this.investorProfile + ", financialSummary=" + this.financialSummary + ", jwtParams=" + this.jwtParams + ", segment=" + this.segment + ", customerPackage=" + this.customerPackage + ")";
        }

        public FromWrapper(User user, PersonalDetails personalDetails, LoginDetails loginDetails, Contacts contacts, InvestorProfile investorProfile, FinancialSummary financialSummary, JwtParams jwtParams, String str, CustomerPackage customerPackage) {
            Intrinsics.checkNotNullParameter(user, "user");
            Intrinsics.checkNotNullParameter(loginDetails, "loginDetails");
            Intrinsics.checkNotNullParameter(financialSummary, "financialSummary");
            Intrinsics.checkNotNullParameter(jwtParams, "jwtParams");
            this.user = user;
            this.personalDetails = personalDetails;
            this.loginDetails = loginDetails;
            this.contacts = contacts;
            this.investorProfile = investorProfile;
            this.financialSummary = financialSummary;
            this.jwtParams = jwtParams;
            this.segment = str;
            this.customerPackage = customerPackage;
        }

        public final User getUser() {
            return this.user;
        }

        public final PersonalDetails getPersonalDetails() {
            return this.personalDetails;
        }

        public final LoginDetails getLoginDetails() {
            return this.loginDetails;
        }

        public final Contacts getContacts() {
            return this.contacts;
        }

        public final InvestorProfile getInvestorProfile() {
            return this.investorProfile;
        }

        public final FinancialSummary getFinancialSummary() {
            return this.financialSummary;
        }

        public final JwtParams getJwtParams() {
            return this.jwtParams;
        }

        public final String getSegment() {
            return this.segment;
        }

        public final CustomerPackage getCustomerPackage() {
            return this.customerPackage;
        }

        /* compiled from: UserMapper.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/data/mappers/user/UserMapper$FromWrapper$JwtParams;", "", "userLegacyId", "", "platform", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUserLegacyId", "()Ljava/lang/String;", "getPlatform", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class JwtParams {
            private final String platform;
            private final String userLegacyId;

            public static /* synthetic */ JwtParams copy$default(JwtParams jwtParams, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = jwtParams.userLegacyId;
                }
                if ((i & 2) != 0) {
                    str2 = jwtParams.platform;
                }
                return jwtParams.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getUserLegacyId() {
                return this.userLegacyId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getPlatform() {
                return this.platform;
            }

            public final JwtParams copy(String userLegacyId, String platform) {
                return new JwtParams(userLegacyId, platform);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof JwtParams)) {
                    return false;
                }
                JwtParams jwtParams = (JwtParams) other;
                return Intrinsics.areEqual(this.userLegacyId, jwtParams.userLegacyId) && Intrinsics.areEqual(this.platform, jwtParams.platform);
            }

            public int hashCode() {
                String str = this.userLegacyId;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.platform;
                return hashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "JwtParams(userLegacyId=" + this.userLegacyId + ", platform=" + this.platform + ")";
            }

            public JwtParams(String str, String str2) {
                this.userLegacyId = str;
                this.platform = str2;
            }

            public final String getPlatform() {
                return this.platform;
            }

            public final String getUserLegacyId() {
                return this.userLegacyId;
            }
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public UserEntity mapFrom(FromWrapper from) {
        PackageType packageType;
        Number number;
        String str;
        UserEntity.Status status;
        UserEntity.PersonalDetails.Gender gender;
        UserEntity.InvestorProfile investorProfile;
        UserEntity.InvestorProfile.Type type;
        UserEntity.InvestorProfile.Status status2;
        PersonalDetails.BirthPlace birthPlace;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getUser().getId();
        String externalId = from.getUser().getExternalId();
        if (externalId == null) {
            externalId = from.getJwtParams().getUserLegacyId();
        }
        String str2 = externalId;
        String segment = from.getSegment();
        if (segment == null) {
            segment = "unknown";
        }
        String str3 = segment;
        CustomerPackage customerPackage = from.getCustomerPackage();
        String packageId = customerPackage != null ? customerPackage.getPackageId() : null;
        PackageType[] values = PackageType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                packageType = null;
                break;
            }
            packageType = values[i];
            PackageType packageType2 = packageType;
            if (packageId != null && StringsKt.equals(packageId, packageType2.getKey(), true)) {
                break;
            }
            i++;
        }
        PackageType packageType3 = packageType;
        if (packageType3 == null) {
            packageType3 = PackageType.Undefined;
        }
        CustomerPackage customerPackage2 = from.getCustomerPackage();
        if (customerPackage2 != null) {
            number = customerPackage2.getInvestedAmount();
            str = null;
        } else {
            number = null;
            str = null;
        }
        UserEntity.CustomerPackage customerPackage3 = new UserEntity.CustomerPackage(packageType3, number);
        PlatformEntity platformEntity = Intrinsics.areEqual(from.getJwtParams().getPlatform(), "IT") ? PlatformEntity.IT : PlatformEntity.GB;
        User.Status status3 = from.getUser().getStatus();
        switch (status3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status3.ordinal()]) {
            case -1:
                status = UserEntity.Status.Undefined;
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                status = UserEntity.Status.Active;
                break;
            case 2:
                status = UserEntity.Status.CompleteProfile;
                break;
            case 3:
                status = UserEntity.Status.Deactivated;
                break;
            case 4:
                status = UserEntity.Status.OpenProfile;
                break;
            case 5:
                status = UserEntity.Status.PendingActivation;
                break;
            case 6:
                status = UserEntity.Status.Rejected;
                break;
        }
        PersonalDetails personalDetails = from.getPersonalDetails();
        String firstName = personalDetails != null ? personalDetails.getFirstName() : str;
        String str4 = firstName;
        String str5 = (str4 == null || str4.length() == 0) ? str : firstName;
        PersonalDetails personalDetails2 = from.getPersonalDetails();
        String middleName = personalDetails2 != null ? personalDetails2.getMiddleName() : str;
        String str6 = middleName;
        String str7 = (str6 == null || str6.length() == 0) ? str : middleName;
        PersonalDetails personalDetails3 = from.getPersonalDetails();
        String lastName = personalDetails3 != null ? personalDetails3.getLastName() : str;
        String str8 = lastName;
        String str9 = (str8 == null || str8.length() == 0) ? str : lastName;
        PersonalDetails personalDetails4 = from.getPersonalDetails();
        PersonalDetails.Gender gender2 = personalDetails4 != null ? personalDetails4.getGender() : str;
        int i2 = gender2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[gender2.ordinal()];
        if (i2 == -1) {
            gender = UserEntity.PersonalDetails.Gender.Undefined;
        } else if (i2 == 1) {
            gender = UserEntity.PersonalDetails.Gender.Male;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            gender = UserEntity.PersonalDetails.Gender.Female;
        }
        UserEntity.PersonalDetails.Gender gender3 = gender;
        PersonalDetails personalDetails5 = from.getPersonalDetails();
        String dateOfBirth = personalDetails5 != null ? personalDetails5.getDateOfBirth() : str;
        String str10 = dateOfBirth;
        String str11 = (str10 == null || str10.length() == 0) ? str : dateOfBirth;
        PersonalDetails personalDetails6 = from.getPersonalDetails();
        UserEntity.PersonalDetails.BirthPlace birthPlace2 = (personalDetails6 == null || (birthPlace = personalDetails6.getBirthPlace()) == null) ? null : new UserEntity.PersonalDetails.BirthPlace(birthPlace.getCountry(), birthPlace.getGeographicRegion(), birthPlace.getCity());
        PersonalDetails personalDetails7 = from.getPersonalDetails();
        UserEntity.PersonalDetails personalDetails8 = new UserEntity.PersonalDetails(str5, str7, str9, gender3, str11, birthPlace2, personalDetails7 != null ? personalDetails7.isUsPerson() : null);
        String email = from.getLoginDetails().getEmail();
        Contacts contacts = from.getContacts();
        String phoneNumber = contacts != null ? contacts.getPhoneNumber() : null;
        String str12 = phoneNumber;
        if (str12 == null || str12.length() == 0) {
            phoneNumber = null;
        }
        UserEntity.Contacts contacts2 = new UserEntity.Contacts(email, phoneNumber);
        UserEntity.FinancialInfo financialInfo = new UserEntity.FinancialInfo(from.getFinancialSummary().getAvailableCash(), from.getFinancialSummary().getInvestibleCash(), from.getFinancialSummary().getNetContribution(), from.getFinancialSummary().getTotalMarketValue());
        InvestorProfile investorProfile2 = from.getInvestorProfile();
        if (investorProfile2 != null) {
            String questionnaireAnswersId = investorProfile2.getQuestionnaireAnswersId();
            InvestorProfile.Name name = investorProfile2.getName();
            switch (name == null ? -1 : WhenMappings.$EnumSwitchMapping$2[name.ordinal()]) {
                case -1:
                    type = UserEntity.InvestorProfile.Type.Undefined;
                    break;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    type = UserEntity.InvestorProfile.Type.Conservative;
                    break;
                case 2:
                    type = UserEntity.InvestorProfile.Type.Focussed;
                    break;
                case 3:
                    type = UserEntity.InvestorProfile.Type.Driven;
                    break;
                case 4:
                    type = UserEntity.InvestorProfile.Type.Exploring;
                    break;
                case 5:
                    type = UserEntity.InvestorProfile.Type.Adventurous;
                    break;
                case 6:
                    type = UserEntity.InvestorProfile.Type.Pioneering;
                    break;
            }
            UserEntity.InvestorProfile.Type type2 = type;
            int level = investorProfile2.getLevel();
            int maxLevel = investorProfile2.getMaxLevel();
            InvestorProfile.Status status4 = investorProfile2.getStatus();
            int i3 = status4 == null ? -1 : WhenMappings.$EnumSwitchMapping$3[status4.ordinal()];
            if (i3 == -1) {
                status2 = UserEntity.InvestorProfile.Status.Undefined;
            } else if (i3 == 1) {
                status2 = UserEntity.InvestorProfile.Status.Valid;
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                status2 = UserEntity.InvestorProfile.Status.Expired;
            }
            UserEntity.InvestorProfile.Status status5 = status2;
            Long parseServerDateToLong = MfDateUtils.INSTANCE.parseServerDateToLong(investorProfile2.getUpdatedAt());
            long longValue = parseServerDateToLong != null ? parseServerDateToLong.longValue() : -1L;
            Long parseServerDateToLong2 = MfDateUtils.INSTANCE.parseServerDateToLong(investorProfile2.getExpirationDate());
            investorProfile = new UserEntity.InvestorProfile(questionnaireAnswersId, type2, level, maxLevel, status5, longValue, parseServerDateToLong2 != null ? parseServerDateToLong2.longValue() : -1L);
        } else {
            investorProfile = null;
        }
        List<User.Account> accounts = from.getUser().getAccounts();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = accounts.iterator();
        while (it.hasNext()) {
            String id2 = ((User.Account) it.next()).getId();
            if (id2 != null) {
                arrayList.add(id2);
            }
        }
        return new UserEntity(id, str2, str3, customerPackage3, platformEntity, status, personalDetails8, contacts2, financialInfo, investorProfile, arrayList);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public FromWrapper mapTo(UserEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The UserMapper doesn't support this mapping direction");
    }
}
