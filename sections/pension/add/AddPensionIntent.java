package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddPensionIntent.kt */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u001f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u001f#$%&'()*+,-./0123456789:;<=>?@A¨\u0006B"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "", "<init>", "()V", "PensionJourneyStart", "PensionProviderSave", "PensionProviderManualSave", "PensionProviderManual", "PensionProviderSkip", "PensionPolicyNumberSave", "PensionPolicyNumberSkip", "PensionEstimatedValueSave", "PensionEstimatedValueSkip", "PensionOldProviderSave", "EmployerCurrentContributionSave", "EmployerNameSave", "EmployerNameUnknown", "EmployerLocationSave", "EmployerIndustrySave", "EmployerIndustrySkip", "EmploymentTimeSave", "CancelRequest", "EditRequest", "AddAnotherFctRequest", "LoadSignature", "ConfirmFctRequests", "NavigateBack", "BackToDashboard", "TryLoadingAgain", "TryApplicationDraftAgain", "ShowSignatureBottomSheet", "TermsAccepted", "ConfirmedFctRequestGoToSipp", "ConfirmedFctRequestBackToDashboard", "ConfirmedFctRequestAddNewRequest", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$AddAnotherFctRequest;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$BackToDashboard;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$CancelRequest;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$ConfirmFctRequests;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$ConfirmedFctRequestAddNewRequest;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$ConfirmedFctRequestBackToDashboard;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$ConfirmedFctRequestGoToSipp;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EditRequest;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerCurrentContributionSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerIndustrySave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerIndustrySkip;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerLocationSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerNameSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerNameUnknown;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmploymentTimeSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$LoadSignature;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$NavigateBack;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionEstimatedValueSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionEstimatedValueSkip;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionJourneyStart;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionOldProviderSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionPolicyNumberSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionPolicyNumberSkip;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionProviderManual;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionProviderManualSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionProviderSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionProviderSkip;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$ShowSignatureBottomSheet;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$TermsAccepted;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$TryApplicationDraftAgain;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent$TryLoadingAgain;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AddPensionIntent {
    public static final int $stable = 0;

    public /* synthetic */ AddPensionIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionJourneyStart;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionJourneyStart extends AddPensionIntent {
        public static final int $stable = 0;
        public static final PensionJourneyStart INSTANCE = new PensionJourneyStart();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionJourneyStart)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 142931091;
        }

        public String toString() {
            return "PensionJourneyStart";
        }

        private PensionJourneyStart() {
            super(null);
        }
    }

    private AddPensionIntent() {
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionProviderSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionProviderSave extends AddPensionIntent {
        public static final int $stable = 0;
        private final String value;

        public static /* synthetic */ PensionProviderSave copy$default(PensionProviderSave pensionProviderSave, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pensionProviderSave.value;
            }
            return pensionProviderSave.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final PensionProviderSave copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new PensionProviderSave(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PensionProviderSave) && Intrinsics.areEqual(this.value, ((PensionProviderSave) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "PensionProviderSave(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PensionProviderSave(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionProviderManualSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionProviderManualSave extends AddPensionIntent {
        public static final int $stable = 0;
        private final String value;

        public static /* synthetic */ PensionProviderManualSave copy$default(PensionProviderManualSave pensionProviderManualSave, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pensionProviderManualSave.value;
            }
            return pensionProviderManualSave.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final PensionProviderManualSave copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new PensionProviderManualSave(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PensionProviderManualSave) && Intrinsics.areEqual(this.value, ((PensionProviderManualSave) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "PensionProviderManualSave(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PensionProviderManualSave(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionProviderManual;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionProviderManual extends AddPensionIntent {
        public static final int $stable = 0;
        public static final PensionProviderManual INSTANCE = new PensionProviderManual();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionProviderManual)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -448390936;
        }

        public String toString() {
            return "PensionProviderManual";
        }

        private PensionProviderManual() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionProviderSkip;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionProviderSkip extends AddPensionIntent {
        public static final int $stable = 0;
        public static final PensionProviderSkip INSTANCE = new PensionProviderSkip();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionProviderSkip)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 804189985;
        }

        public String toString() {
            return "PensionProviderSkip";
        }

        private PensionProviderSkip() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionPolicyNumberSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionPolicyNumberSave extends AddPensionIntent {
        public static final int $stable = 0;
        private final String value;

        public static /* synthetic */ PensionPolicyNumberSave copy$default(PensionPolicyNumberSave pensionPolicyNumberSave, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pensionPolicyNumberSave.value;
            }
            return pensionPolicyNumberSave.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final PensionPolicyNumberSave copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new PensionPolicyNumberSave(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PensionPolicyNumberSave) && Intrinsics.areEqual(this.value, ((PensionPolicyNumberSave) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "PensionPolicyNumberSave(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PensionPolicyNumberSave(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionPolicyNumberSkip;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionPolicyNumberSkip extends AddPensionIntent {
        public static final int $stable = 0;
        public static final PensionPolicyNumberSkip INSTANCE = new PensionPolicyNumberSkip();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionPolicyNumberSkip)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -795010357;
        }

        public String toString() {
            return "PensionPolicyNumberSkip";
        }

        private PensionPolicyNumberSkip() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionEstimatedValueSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "value", "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getValue", "()Ljava/math/BigDecimal;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionEstimatedValueSave extends AddPensionIntent {
        public static final int $stable = 8;
        private final BigDecimal value;

        public static /* synthetic */ PensionEstimatedValueSave copy$default(PensionEstimatedValueSave pensionEstimatedValueSave, BigDecimal bigDecimal, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = pensionEstimatedValueSave.value;
            }
            return pensionEstimatedValueSave.copy(bigDecimal);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getValue() {
            return this.value;
        }

        public final PensionEstimatedValueSave copy(BigDecimal value) {
            return new PensionEstimatedValueSave(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PensionEstimatedValueSave) && Intrinsics.areEqual(this.value, ((PensionEstimatedValueSave) other).value);
        }

        public int hashCode() {
            BigDecimal bigDecimal = this.value;
            if (bigDecimal == null) {
                return 0;
            }
            return bigDecimal.hashCode();
        }

        public String toString() {
            return "PensionEstimatedValueSave(value=" + this.value + ")";
        }

        public PensionEstimatedValueSave(BigDecimal bigDecimal) {
            super(null);
            this.value = bigDecimal;
        }

        public final BigDecimal getValue() {
            return this.value;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionEstimatedValueSkip;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionEstimatedValueSkip extends AddPensionIntent {
        public static final int $stable = 0;
        public static final PensionEstimatedValueSkip INSTANCE = new PensionEstimatedValueSkip();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionEstimatedValueSkip)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 437900549;
        }

        public String toString() {
            return "PensionEstimatedValueSkip";
        }

        private PensionEstimatedValueSkip() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$PensionOldProviderSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "oldPensionProvider", "", "<init>", "(Z)V", "getOldPensionProvider", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionOldProviderSave extends AddPensionIntent {
        public static final int $stable = 0;
        private final boolean oldPensionProvider;

        public static /* synthetic */ PensionOldProviderSave copy$default(PensionOldProviderSave pensionOldProviderSave, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = pensionOldProviderSave.oldPensionProvider;
            }
            return pensionOldProviderSave.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getOldPensionProvider() {
            return this.oldPensionProvider;
        }

        public final PensionOldProviderSave copy(boolean oldPensionProvider) {
            return new PensionOldProviderSave(oldPensionProvider);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PensionOldProviderSave) && this.oldPensionProvider == ((PensionOldProviderSave) other).oldPensionProvider;
        }

        public int hashCode() {
            return Boolean.hashCode(this.oldPensionProvider);
        }

        public String toString() {
            return "PensionOldProviderSave(oldPensionProvider=" + this.oldPensionProvider + ")";
        }

        public PensionOldProviderSave(boolean z) {
            super(null);
            this.oldPensionProvider = z;
        }

        public final boolean getOldPensionProvider() {
            return this.oldPensionProvider;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerCurrentContributionSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "currentlyContributing", "", "<init>", "(Z)V", "getCurrentlyContributing", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmployerCurrentContributionSave extends AddPensionIntent {
        public static final int $stable = 0;
        private final boolean currentlyContributing;

        public static /* synthetic */ EmployerCurrentContributionSave copy$default(EmployerCurrentContributionSave employerCurrentContributionSave, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = employerCurrentContributionSave.currentlyContributing;
            }
            return employerCurrentContributionSave.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCurrentlyContributing() {
            return this.currentlyContributing;
        }

        public final EmployerCurrentContributionSave copy(boolean currentlyContributing) {
            return new EmployerCurrentContributionSave(currentlyContributing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EmployerCurrentContributionSave) && this.currentlyContributing == ((EmployerCurrentContributionSave) other).currentlyContributing;
        }

        public int hashCode() {
            return Boolean.hashCode(this.currentlyContributing);
        }

        public String toString() {
            return "EmployerCurrentContributionSave(currentlyContributing=" + this.currentlyContributing + ")";
        }

        public EmployerCurrentContributionSave(boolean z) {
            super(null);
            this.currentlyContributing = z;
        }

        public final boolean getCurrentlyContributing() {
            return this.currentlyContributing;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerNameSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmployerNameSave extends AddPensionIntent {
        public static final int $stable = 0;
        private final String value;

        public static /* synthetic */ EmployerNameSave copy$default(EmployerNameSave employerNameSave, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = employerNameSave.value;
            }
            return employerNameSave.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final EmployerNameSave copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new EmployerNameSave(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EmployerNameSave) && Intrinsics.areEqual(this.value, ((EmployerNameSave) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "EmployerNameSave(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmployerNameSave(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerNameUnknown;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmployerNameUnknown extends AddPensionIntent {
        public static final int $stable = 0;
        public static final EmployerNameUnknown INSTANCE = new EmployerNameUnknown();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmployerNameUnknown)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1488683815;
        }

        public String toString() {
            return "EmployerNameUnknown";
        }

        private EmployerNameUnknown() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerLocationSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmployerLocationSave extends AddPensionIntent {
        public static final int $stable = 0;
        private final String value;

        public static /* synthetic */ EmployerLocationSave copy$default(EmployerLocationSave employerLocationSave, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = employerLocationSave.value;
            }
            return employerLocationSave.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final EmployerLocationSave copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new EmployerLocationSave(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EmployerLocationSave) && Intrinsics.areEqual(this.value, ((EmployerLocationSave) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "EmployerLocationSave(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmployerLocationSave(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerIndustrySave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmployerIndustrySave extends AddPensionIntent {
        public static final int $stable = 0;
        private final String value;

        public static /* synthetic */ EmployerIndustrySave copy$default(EmployerIndustrySave employerIndustrySave, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = employerIndustrySave.value;
            }
            return employerIndustrySave.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final EmployerIndustrySave copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new EmployerIndustrySave(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EmployerIndustrySave) && Intrinsics.areEqual(this.value, ((EmployerIndustrySave) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "EmployerIndustrySave(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmployerIndustrySave(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmployerIndustrySkip;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmployerIndustrySkip extends AddPensionIntent {
        public static final int $stable = 0;
        public static final EmployerIndustrySkip INSTANCE = new EmployerIndustrySkip();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmployerIndustrySkip)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1272208789;
        }

        public String toString() {
            return "EmployerIndustrySkip";
        }

        private EmployerIndustrySkip() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EmploymentTimeSave;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "valueFrom", "", "valueTo", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getValueFrom", "()Ljava/lang/String;", "getValueTo", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmploymentTimeSave extends AddPensionIntent {
        public static final int $stable = 0;
        private final String valueFrom;
        private final String valueTo;

        public static /* synthetic */ EmploymentTimeSave copy$default(EmploymentTimeSave employmentTimeSave, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = employmentTimeSave.valueFrom;
            }
            if ((i & 2) != 0) {
                str2 = employmentTimeSave.valueTo;
            }
            return employmentTimeSave.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getValueFrom() {
            return this.valueFrom;
        }

        /* renamed from: component2, reason: from getter */
        public final String getValueTo() {
            return this.valueTo;
        }

        public final EmploymentTimeSave copy(String valueFrom, String valueTo) {
            Intrinsics.checkNotNullParameter(valueFrom, "valueFrom");
            Intrinsics.checkNotNullParameter(valueTo, "valueTo");
            return new EmploymentTimeSave(valueFrom, valueTo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmploymentTimeSave)) {
                return false;
            }
            EmploymentTimeSave employmentTimeSave = (EmploymentTimeSave) other;
            return Intrinsics.areEqual(this.valueFrom, employmentTimeSave.valueFrom) && Intrinsics.areEqual(this.valueTo, employmentTimeSave.valueTo);
        }

        public int hashCode() {
            return (this.valueFrom.hashCode() * 31) + this.valueTo.hashCode();
        }

        public String toString() {
            return "EmploymentTimeSave(valueFrom=" + this.valueFrom + ", valueTo=" + this.valueTo + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmploymentTimeSave(String valueFrom, String valueTo) {
            super(null);
            Intrinsics.checkNotNullParameter(valueFrom, "valueFrom");
            Intrinsics.checkNotNullParameter(valueTo, "valueTo");
            this.valueFrom = valueFrom;
            this.valueTo = valueTo;
        }

        public final String getValueFrom() {
            return this.valueFrom;
        }

        public final String getValueTo() {
            return this.valueTo;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$CancelRequest;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "fctRequestId", "", "<init>", "(Ljava/lang/String;)V", "getFctRequestId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CancelRequest extends AddPensionIntent {
        public static final int $stable = 0;
        private final String fctRequestId;

        public static /* synthetic */ CancelRequest copy$default(CancelRequest cancelRequest, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cancelRequest.fctRequestId;
            }
            return cancelRequest.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFctRequestId() {
            return this.fctRequestId;
        }

        public final CancelRequest copy(String fctRequestId) {
            Intrinsics.checkNotNullParameter(fctRequestId, "fctRequestId");
            return new CancelRequest(fctRequestId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CancelRequest) && Intrinsics.areEqual(this.fctRequestId, ((CancelRequest) other).fctRequestId);
        }

        public int hashCode() {
            return this.fctRequestId.hashCode();
        }

        public String toString() {
            return "CancelRequest(fctRequestId=" + this.fctRequestId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CancelRequest(String fctRequestId) {
            super(null);
            Intrinsics.checkNotNullParameter(fctRequestId, "fctRequestId");
            this.fctRequestId = fctRequestId;
        }

        public final String getFctRequestId() {
            return this.fctRequestId;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$EditRequest;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "fctRequestId", "", "<init>", "(Ljava/lang/String;)V", "getFctRequestId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EditRequest extends AddPensionIntent {
        public static final int $stable = 0;
        private final String fctRequestId;

        public static /* synthetic */ EditRequest copy$default(EditRequest editRequest, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = editRequest.fctRequestId;
            }
            return editRequest.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFctRequestId() {
            return this.fctRequestId;
        }

        public final EditRequest copy(String fctRequestId) {
            Intrinsics.checkNotNullParameter(fctRequestId, "fctRequestId");
            return new EditRequest(fctRequestId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EditRequest) && Intrinsics.areEqual(this.fctRequestId, ((EditRequest) other).fctRequestId);
        }

        public int hashCode() {
            return this.fctRequestId.hashCode();
        }

        public String toString() {
            return "EditRequest(fctRequestId=" + this.fctRequestId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditRequest(String fctRequestId) {
            super(null);
            Intrinsics.checkNotNullParameter(fctRequestId, "fctRequestId");
            this.fctRequestId = fctRequestId;
        }

        public final String getFctRequestId() {
            return this.fctRequestId;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$AddAnotherFctRequest;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AddAnotherFctRequest extends AddPensionIntent {
        public static final int $stable = 0;
        public static final AddAnotherFctRequest INSTANCE = new AddAnotherFctRequest();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddAnotherFctRequest)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1644167497;
        }

        public String toString() {
            return "AddAnotherFctRequest";
        }

        private AddAnotherFctRequest() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$LoadSignature;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class LoadSignature extends AddPensionIntent {
        public static final int $stable = 0;
        public static final LoadSignature INSTANCE = new LoadSignature();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadSignature)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1760074325;
        }

        public String toString() {
            return "LoadSignature";
        }

        private LoadSignature() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$ConfirmFctRequests;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ConfirmFctRequests extends AddPensionIntent {
        public static final int $stable = 0;
        public static final ConfirmFctRequests INSTANCE = new ConfirmFctRequests();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfirmFctRequests)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1488814936;
        }

        public String toString() {
            return "ConfirmFctRequests";
        }

        private ConfirmFctRequests() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$NavigateBack;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class NavigateBack extends AddPensionIntent {
        public static final int $stable = 0;
        public static final NavigateBack INSTANCE = new NavigateBack();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateBack)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1911148981;
        }

        public String toString() {
            return "NavigateBack";
        }

        private NavigateBack() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$BackToDashboard;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class BackToDashboard extends AddPensionIntent {
        public static final int $stable = 0;
        public static final BackToDashboard INSTANCE = new BackToDashboard();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BackToDashboard)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1825933845;
        }

        public String toString() {
            return "BackToDashboard";
        }

        private BackToDashboard() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$TryLoadingAgain;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TryLoadingAgain extends AddPensionIntent {
        public static final int $stable = 0;
        public static final TryLoadingAgain INSTANCE = new TryLoadingAgain();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TryLoadingAgain)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1650865154;
        }

        public String toString() {
            return "TryLoadingAgain";
        }

        private TryLoadingAgain() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$TryApplicationDraftAgain;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TryApplicationDraftAgain extends AddPensionIntent {
        public static final int $stable = 0;
        public static final TryApplicationDraftAgain INSTANCE = new TryApplicationDraftAgain();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TryApplicationDraftAgain)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -491985679;
        }

        public String toString() {
            return "TryApplicationDraftAgain";
        }

        private TryApplicationDraftAgain() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$ShowSignatureBottomSheet;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ShowSignatureBottomSheet extends AddPensionIntent {
        public static final int $stable = 0;
        public static final ShowSignatureBottomSheet INSTANCE = new ShowSignatureBottomSheet();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowSignatureBottomSheet)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1196970230;
        }

        public String toString() {
            return "ShowSignatureBottomSheet";
        }

        private ShowSignatureBottomSheet() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$TermsAccepted;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "accepted", "", "<init>", "(Z)V", "getAccepted", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TermsAccepted extends AddPensionIntent {
        public static final int $stable = 0;
        private final boolean accepted;

        public static /* synthetic */ TermsAccepted copy$default(TermsAccepted termsAccepted, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = termsAccepted.accepted;
            }
            return termsAccepted.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getAccepted() {
            return this.accepted;
        }

        public final TermsAccepted copy(boolean accepted) {
            return new TermsAccepted(accepted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TermsAccepted) && this.accepted == ((TermsAccepted) other).accepted;
        }

        public int hashCode() {
            return Boolean.hashCode(this.accepted);
        }

        public String toString() {
            return "TermsAccepted(accepted=" + this.accepted + ")";
        }

        public TermsAccepted(boolean z) {
            super(null);
            this.accepted = z;
        }

        public final boolean getAccepted() {
            return this.accepted;
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$ConfirmedFctRequestGoToSipp;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ConfirmedFctRequestGoToSipp extends AddPensionIntent {
        public static final int $stable = 0;
        public static final ConfirmedFctRequestGoToSipp INSTANCE = new ConfirmedFctRequestGoToSipp();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfirmedFctRequestGoToSipp)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -579083597;
        }

        public String toString() {
            return "ConfirmedFctRequestGoToSipp";
        }

        private ConfirmedFctRequestGoToSipp() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$ConfirmedFctRequestBackToDashboard;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ConfirmedFctRequestBackToDashboard extends AddPensionIntent {
        public static final int $stable = 0;
        public static final ConfirmedFctRequestBackToDashboard INSTANCE = new ConfirmedFctRequestBackToDashboard();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfirmedFctRequestBackToDashboard)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1960255992;
        }

        public String toString() {
            return "ConfirmedFctRequestBackToDashboard";
        }

        private ConfirmedFctRequestBackToDashboard() {
            super(null);
        }
    }

    /* compiled from: AddPensionIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionIntent$ConfirmedFctRequestAddNewRequest;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ConfirmedFctRequestAddNewRequest extends AddPensionIntent {
        public static final int $stable = 0;
        public static final ConfirmedFctRequestAddNewRequest INSTANCE = new ConfirmedFctRequestAddNewRequest();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfirmedFctRequestAddNewRequest)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -251444010;
        }

        public String toString() {
            return "ConfirmedFctRequestAddNewRequest";
        }

        private ConfirmedFctRequestAddNewRequest() {
            super(null);
        }
    }
}
