package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddPensionViewModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010*J\u0010\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010*J\u0090\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\u00052\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0013\"\u0004\b&\u0010\u0015R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0013\"\u0004\b(\u0010\u0015R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b\u000f\u0010*\"\u0004\b.\u0010,¨\u0006A"}, d2 = {"Lcom/moneyfarm/sections/pension/add/Pension;", "", "provider", "", "isProviderManual", "", TransferOnlyRoute.ARG_POLICY_NUMBER, "estimatedValue", "Ljava/math/BigDecimal;", "employerName", "employerLocation", "employerIndustry", "employedFrom", "employedTo", "employerCurrentlyContributing", "isOldProvider", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getProvider", "()Ljava/lang/String;", "setProvider", "(Ljava/lang/String;)V", "()Z", "setProviderManual", "(Z)V", "getPolicyNumber", "setPolicyNumber", "getEstimatedValue", "()Ljava/math/BigDecimal;", "setEstimatedValue", "(Ljava/math/BigDecimal;)V", "getEmployerName", "setEmployerName", "getEmployerLocation", "setEmployerLocation", "getEmployerIndustry", "setEmployerIndustry", "getEmployedFrom", "setEmployedFrom", "getEmployedTo", "setEmployedTo", "getEmployerCurrentlyContributing", "()Ljava/lang/Boolean;", "setEmployerCurrentlyContributing", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setOldProvider", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;ZLjava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/moneyfarm/sections/pension/add/Pension;", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class Pension {
    public static final int $stable = 8;
    private String employedFrom;
    private String employedTo;
    private Boolean employerCurrentlyContributing;
    private String employerIndustry;
    private String employerLocation;
    private String employerName;
    private BigDecimal estimatedValue;
    private Boolean isOldProvider;
    private boolean isProviderManual;
    private String policyNumber;
    private String provider;

    public Pension() {
        this(null, false, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ Pension copy$default(Pension pension, String str, boolean z, String str2, BigDecimal bigDecimal, String str3, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pension.provider;
        }
        if ((i & 2) != 0) {
            z = pension.isProviderManual;
        }
        if ((i & 4) != 0) {
            str2 = pension.policyNumber;
        }
        if ((i & 8) != 0) {
            bigDecimal = pension.estimatedValue;
        }
        if ((i & 16) != 0) {
            str3 = pension.employerName;
        }
        if ((i & 32) != 0) {
            str4 = pension.employerLocation;
        }
        if ((i & 64) != 0) {
            str5 = pension.employerIndustry;
        }
        if ((i & 128) != 0) {
            str6 = pension.employedFrom;
        }
        if ((i & 256) != 0) {
            str7 = pension.employedTo;
        }
        if ((i & 512) != 0) {
            bool = pension.employerCurrentlyContributing;
        }
        if ((i & 1024) != 0) {
            bool2 = pension.isOldProvider;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        String str12 = str3;
        String str13 = str2;
        return pension.copy(str, z, str13, bigDecimal, str12, str10, str11, str8, str9, bool3, bool4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* renamed from: component10, reason: from getter */
    public final Boolean getEmployerCurrentlyContributing() {
        return this.employerCurrentlyContributing;
    }

    /* renamed from: component11, reason: from getter */
    public final Boolean getIsOldProvider() {
        return this.isOldProvider;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsProviderManual() {
        return this.isProviderManual;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPolicyNumber() {
        return this.policyNumber;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getEstimatedValue() {
        return this.estimatedValue;
    }

    /* renamed from: component5, reason: from getter */
    public final String getEmployerName() {
        return this.employerName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getEmployerLocation() {
        return this.employerLocation;
    }

    /* renamed from: component7, reason: from getter */
    public final String getEmployerIndustry() {
        return this.employerIndustry;
    }

    /* renamed from: component8, reason: from getter */
    public final String getEmployedFrom() {
        return this.employedFrom;
    }

    /* renamed from: component9, reason: from getter */
    public final String getEmployedTo() {
        return this.employedTo;
    }

    public final Pension copy(String provider, boolean isProviderManual, String policyNumber, BigDecimal estimatedValue, String employerName, String employerLocation, String employerIndustry, String employedFrom, String employedTo, Boolean employerCurrentlyContributing, Boolean isOldProvider) {
        return new Pension(provider, isProviderManual, policyNumber, estimatedValue, employerName, employerLocation, employerIndustry, employedFrom, employedTo, employerCurrentlyContributing, isOldProvider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pension)) {
            return false;
        }
        Pension pension = (Pension) other;
        return Intrinsics.areEqual(this.provider, pension.provider) && this.isProviderManual == pension.isProviderManual && Intrinsics.areEqual(this.policyNumber, pension.policyNumber) && Intrinsics.areEqual(this.estimatedValue, pension.estimatedValue) && Intrinsics.areEqual(this.employerName, pension.employerName) && Intrinsics.areEqual(this.employerLocation, pension.employerLocation) && Intrinsics.areEqual(this.employerIndustry, pension.employerIndustry) && Intrinsics.areEqual(this.employedFrom, pension.employedFrom) && Intrinsics.areEqual(this.employedTo, pension.employedTo) && Intrinsics.areEqual(this.employerCurrentlyContributing, pension.employerCurrentlyContributing) && Intrinsics.areEqual(this.isOldProvider, pension.isOldProvider);
    }

    public int hashCode() {
        String str = this.provider;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isProviderManual)) * 31;
        String str2 = this.policyNumber;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        BigDecimal bigDecimal = this.estimatedValue;
        int hashCode3 = (hashCode2 + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
        String str3 = this.employerName;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.employerLocation;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.employerIndustry;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.employedFrom;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.employedTo;
        int hashCode8 = (hashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.employerCurrentlyContributing;
        int hashCode9 = (hashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isOldProvider;
        return hashCode9 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "Pension(provider=" + this.provider + ", isProviderManual=" + this.isProviderManual + ", policyNumber=" + this.policyNumber + ", estimatedValue=" + this.estimatedValue + ", employerName=" + this.employerName + ", employerLocation=" + this.employerLocation + ", employerIndustry=" + this.employerIndustry + ", employedFrom=" + this.employedFrom + ", employedTo=" + this.employedTo + ", employerCurrentlyContributing=" + this.employerCurrentlyContributing + ", isOldProvider=" + this.isOldProvider + ")";
    }

    public Pension(String str, boolean z, String str2, BigDecimal bigDecimal, String str3, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2) {
        this.provider = str;
        this.isProviderManual = z;
        this.policyNumber = str2;
        this.estimatedValue = bigDecimal;
        this.employerName = str3;
        this.employerLocation = str4;
        this.employerIndustry = str5;
        this.employedFrom = str6;
        this.employedTo = str7;
        this.employerCurrentlyContributing = bool;
        this.isOldProvider = bool2;
    }

    public /* synthetic */ Pension(String str, boolean z, String str2, BigDecimal bigDecimal, String str3, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : bigDecimal, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : bool, (i & 1024) != 0 ? null : bool2);
    }

    public final String getProvider() {
        return this.provider;
    }

    public final void setProvider(String str) {
        this.provider = str;
    }

    public final boolean isProviderManual() {
        return this.isProviderManual;
    }

    public final void setProviderManual(boolean z) {
        this.isProviderManual = z;
    }

    public final String getPolicyNumber() {
        return this.policyNumber;
    }

    public final void setPolicyNumber(String str) {
        this.policyNumber = str;
    }

    public final BigDecimal getEstimatedValue() {
        return this.estimatedValue;
    }

    public final void setEstimatedValue(BigDecimal bigDecimal) {
        this.estimatedValue = bigDecimal;
    }

    public final String getEmployerName() {
        return this.employerName;
    }

    public final void setEmployerName(String str) {
        this.employerName = str;
    }

    public final String getEmployerLocation() {
        return this.employerLocation;
    }

    public final void setEmployerLocation(String str) {
        this.employerLocation = str;
    }

    public final String getEmployerIndustry() {
        return this.employerIndustry;
    }

    public final void setEmployerIndustry(String str) {
        this.employerIndustry = str;
    }

    public final String getEmployedFrom() {
        return this.employedFrom;
    }

    public final void setEmployedFrom(String str) {
        this.employedFrom = str;
    }

    public final String getEmployedTo() {
        return this.employedTo;
    }

    public final void setEmployedTo(String str) {
        this.employedTo = str;
    }

    public final Boolean getEmployerCurrentlyContributing() {
        return this.employerCurrentlyContributing;
    }

    public final void setEmployerCurrentlyContributing(Boolean bool) {
        this.employerCurrentlyContributing = bool;
    }

    public final Boolean isOldProvider() {
        return this.isOldProvider;
    }

    public final void setOldProvider(Boolean bool) {
        this.isOldProvider = bool;
    }
}
