package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.BookACallContext;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddPensionState.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0014\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0014\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./¨\u00060"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState;", "", "canGoBack", "", "<init>", "(Z)V", "getCanGoBack", "()Z", "Loading", "PensionProviderSelect", "PensionProviderManual", "PensionProviderPolicyNumber", "PensionEstimatedValue", "PensionOldProvider", "EmployerName", "EmployerLocation", "EmployerIndustry", "EmploymentTime", "EmployerCurrentContribution", "Review", "Error", "ErrorDraftApplication", "Empty", "MoreInfoNeeded", "FinishActivity", "TransferInProgressNoSIPP", "TransferInProgressSIPP", "TransferInProgressMiniJourney", "Lcom/moneyfarm/sections/pension/add/AddPensionState$EmployerCurrentContribution;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$EmployerIndustry;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$EmployerLocation;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$EmployerName;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$EmploymentTime;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$Empty;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$Error;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$ErrorDraftApplication;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$FinishActivity;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$Loading;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$MoreInfoNeeded;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$PensionEstimatedValue;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$PensionOldProvider;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$PensionProviderManual;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$PensionProviderPolicyNumber;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$PensionProviderSelect;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$Review;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$TransferInProgressMiniJourney;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$TransferInProgressNoSIPP;", "Lcom/moneyfarm/sections/pension/add/AddPensionState$TransferInProgressSIPP;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AddPensionState {
    public static final int $stable = 0;
    private final boolean canGoBack;

    public /* synthetic */ AddPensionState(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$Loading;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "canGoBack", "", "<init>", "(Z)V", "getCanGoBack", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Loading extends AddPensionState {
        public static final int $stable = 0;
        private final boolean canGoBack;

        public static /* synthetic */ Loading copy$default(Loading loading, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = loading.canGoBack;
            }
            return loading.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Loading copy(boolean canGoBack) {
            return new Loading(canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && this.canGoBack == ((Loading) other).canGoBack;
        }

        public int hashCode() {
            return Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "Loading(canGoBack=" + this.canGoBack + ")";
        }

        public Loading(boolean z) {
            super(z, null);
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }
    }

    private AddPensionState(boolean z) {
        this.canGoBack = z;
    }

    public boolean getCanGoBack() {
        return this.canGoBack;
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$PensionProviderSelect;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "canGoBack", "", "<init>", "(Lcom/moneyfarm/sections/pension/add/Pension;Z)V", "getPension", "()Lcom/moneyfarm/sections/pension/add/Pension;", "getCanGoBack", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionProviderSelect extends AddPensionState {
        public static final int $stable = 8;
        private final boolean canGoBack;
        private final Pension pension;

        public static /* synthetic */ PensionProviderSelect copy$default(PensionProviderSelect pensionProviderSelect, Pension pension, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                pension = pensionProviderSelect.pension;
            }
            if ((i & 2) != 0) {
                z = pensionProviderSelect.canGoBack;
            }
            return pensionProviderSelect.copy(pension, z);
        }

        /* renamed from: component1, reason: from getter */
        public final Pension getPension() {
            return this.pension;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final PensionProviderSelect copy(Pension pension, boolean canGoBack) {
            Intrinsics.checkNotNullParameter(pension, "pension");
            return new PensionProviderSelect(pension, canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionProviderSelect)) {
                return false;
            }
            PensionProviderSelect pensionProviderSelect = (PensionProviderSelect) other;
            return Intrinsics.areEqual(this.pension, pensionProviderSelect.pension) && this.canGoBack == pensionProviderSelect.canGoBack;
        }

        public int hashCode() {
            return (this.pension.hashCode() * 31) + Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "PensionProviderSelect(pension=" + this.pension + ", canGoBack=" + this.canGoBack + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PensionProviderSelect(Pension pension, boolean z) {
            super(z, null);
            Intrinsics.checkNotNullParameter(pension, "pension");
            this.pension = pension;
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Pension getPension() {
            return this.pension;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$PensionProviderManual;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "canGoBack", "", "<init>", "(Lcom/moneyfarm/sections/pension/add/Pension;Z)V", "getPension", "()Lcom/moneyfarm/sections/pension/add/Pension;", "getCanGoBack", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionProviderManual extends AddPensionState {
        public static final int $stable = 8;
        private final boolean canGoBack;
        private final Pension pension;

        public static /* synthetic */ PensionProviderManual copy$default(PensionProviderManual pensionProviderManual, Pension pension, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                pension = pensionProviderManual.pension;
            }
            if ((i & 2) != 0) {
                z = pensionProviderManual.canGoBack;
            }
            return pensionProviderManual.copy(pension, z);
        }

        /* renamed from: component1, reason: from getter */
        public final Pension getPension() {
            return this.pension;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final PensionProviderManual copy(Pension pension, boolean canGoBack) {
            Intrinsics.checkNotNullParameter(pension, "pension");
            return new PensionProviderManual(pension, canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionProviderManual)) {
                return false;
            }
            PensionProviderManual pensionProviderManual = (PensionProviderManual) other;
            return Intrinsics.areEqual(this.pension, pensionProviderManual.pension) && this.canGoBack == pensionProviderManual.canGoBack;
        }

        public int hashCode() {
            return (this.pension.hashCode() * 31) + Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "PensionProviderManual(pension=" + this.pension + ", canGoBack=" + this.canGoBack + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PensionProviderManual(Pension pension, boolean z) {
            super(z, null);
            Intrinsics.checkNotNullParameter(pension, "pension");
            this.pension = pension;
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Pension getPension() {
            return this.pension;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$PensionProviderPolicyNumber;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "canGoBack", "", "<init>", "(Lcom/moneyfarm/sections/pension/add/Pension;Z)V", "getPension", "()Lcom/moneyfarm/sections/pension/add/Pension;", "getCanGoBack", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionProviderPolicyNumber extends AddPensionState {
        public static final int $stable = 8;
        private final boolean canGoBack;
        private final Pension pension;

        public static /* synthetic */ PensionProviderPolicyNumber copy$default(PensionProviderPolicyNumber pensionProviderPolicyNumber, Pension pension, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                pension = pensionProviderPolicyNumber.pension;
            }
            if ((i & 2) != 0) {
                z = pensionProviderPolicyNumber.canGoBack;
            }
            return pensionProviderPolicyNumber.copy(pension, z);
        }

        /* renamed from: component1, reason: from getter */
        public final Pension getPension() {
            return this.pension;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final PensionProviderPolicyNumber copy(Pension pension, boolean canGoBack) {
            Intrinsics.checkNotNullParameter(pension, "pension");
            return new PensionProviderPolicyNumber(pension, canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionProviderPolicyNumber)) {
                return false;
            }
            PensionProviderPolicyNumber pensionProviderPolicyNumber = (PensionProviderPolicyNumber) other;
            return Intrinsics.areEqual(this.pension, pensionProviderPolicyNumber.pension) && this.canGoBack == pensionProviderPolicyNumber.canGoBack;
        }

        public int hashCode() {
            return (this.pension.hashCode() * 31) + Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "PensionProviderPolicyNumber(pension=" + this.pension + ", canGoBack=" + this.canGoBack + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PensionProviderPolicyNumber(Pension pension, boolean z) {
            super(z, null);
            Intrinsics.checkNotNullParameter(pension, "pension");
            this.pension = pension;
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Pension getPension() {
            return this.pension;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$PensionEstimatedValue;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "canGoBack", "", "<init>", "(Lcom/moneyfarm/sections/pension/add/Pension;Z)V", "getPension", "()Lcom/moneyfarm/sections/pension/add/Pension;", "getCanGoBack", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionEstimatedValue extends AddPensionState {
        public static final int $stable = 8;
        private final boolean canGoBack;
        private final Pension pension;

        public static /* synthetic */ PensionEstimatedValue copy$default(PensionEstimatedValue pensionEstimatedValue, Pension pension, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                pension = pensionEstimatedValue.pension;
            }
            if ((i & 2) != 0) {
                z = pensionEstimatedValue.canGoBack;
            }
            return pensionEstimatedValue.copy(pension, z);
        }

        /* renamed from: component1, reason: from getter */
        public final Pension getPension() {
            return this.pension;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final PensionEstimatedValue copy(Pension pension, boolean canGoBack) {
            Intrinsics.checkNotNullParameter(pension, "pension");
            return new PensionEstimatedValue(pension, canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionEstimatedValue)) {
                return false;
            }
            PensionEstimatedValue pensionEstimatedValue = (PensionEstimatedValue) other;
            return Intrinsics.areEqual(this.pension, pensionEstimatedValue.pension) && this.canGoBack == pensionEstimatedValue.canGoBack;
        }

        public int hashCode() {
            return (this.pension.hashCode() * 31) + Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "PensionEstimatedValue(pension=" + this.pension + ", canGoBack=" + this.canGoBack + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PensionEstimatedValue(Pension pension, boolean z) {
            super(z, null);
            Intrinsics.checkNotNullParameter(pension, "pension");
            this.pension = pension;
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Pension getPension() {
            return this.pension;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$PensionOldProvider;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "canGoBack", "", "<init>", "(Lcom/moneyfarm/sections/pension/add/Pension;Z)V", "getPension", "()Lcom/moneyfarm/sections/pension/add/Pension;", "getCanGoBack", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionOldProvider extends AddPensionState {
        public static final int $stable = 8;
        private final boolean canGoBack;
        private final Pension pension;

        public static /* synthetic */ PensionOldProvider copy$default(PensionOldProvider pensionOldProvider, Pension pension, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                pension = pensionOldProvider.pension;
            }
            if ((i & 2) != 0) {
                z = pensionOldProvider.canGoBack;
            }
            return pensionOldProvider.copy(pension, z);
        }

        /* renamed from: component1, reason: from getter */
        public final Pension getPension() {
            return this.pension;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final PensionOldProvider copy(Pension pension, boolean canGoBack) {
            Intrinsics.checkNotNullParameter(pension, "pension");
            return new PensionOldProvider(pension, canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionOldProvider)) {
                return false;
            }
            PensionOldProvider pensionOldProvider = (PensionOldProvider) other;
            return Intrinsics.areEqual(this.pension, pensionOldProvider.pension) && this.canGoBack == pensionOldProvider.canGoBack;
        }

        public int hashCode() {
            return (this.pension.hashCode() * 31) + Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "PensionOldProvider(pension=" + this.pension + ", canGoBack=" + this.canGoBack + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PensionOldProvider(Pension pension, boolean z) {
            super(z, null);
            Intrinsics.checkNotNullParameter(pension, "pension");
            this.pension = pension;
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Pension getPension() {
            return this.pension;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$EmployerName;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "showLinkUnknown", "", "canGoBack", "<init>", "(Lcom/moneyfarm/sections/pension/add/Pension;ZZ)V", "getPension", "()Lcom/moneyfarm/sections/pension/add/Pension;", "getShowLinkUnknown", "()Z", "getCanGoBack", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmployerName extends AddPensionState {
        public static final int $stable = 8;
        private final boolean canGoBack;
        private final Pension pension;
        private final boolean showLinkUnknown;

        public static /* synthetic */ EmployerName copy$default(EmployerName employerName, Pension pension, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                pension = employerName.pension;
            }
            if ((i & 2) != 0) {
                z = employerName.showLinkUnknown;
            }
            if ((i & 4) != 0) {
                z2 = employerName.canGoBack;
            }
            return employerName.copy(pension, z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final Pension getPension() {
            return this.pension;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getShowLinkUnknown() {
            return this.showLinkUnknown;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final EmployerName copy(Pension pension, boolean showLinkUnknown, boolean canGoBack) {
            Intrinsics.checkNotNullParameter(pension, "pension");
            return new EmployerName(pension, showLinkUnknown, canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmployerName)) {
                return false;
            }
            EmployerName employerName = (EmployerName) other;
            return Intrinsics.areEqual(this.pension, employerName.pension) && this.showLinkUnknown == employerName.showLinkUnknown && this.canGoBack == employerName.canGoBack;
        }

        public int hashCode() {
            return (((this.pension.hashCode() * 31) + Boolean.hashCode(this.showLinkUnknown)) * 31) + Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "EmployerName(pension=" + this.pension + ", showLinkUnknown=" + this.showLinkUnknown + ", canGoBack=" + this.canGoBack + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmployerName(Pension pension, boolean z, boolean z2) {
            super(z2, null);
            Intrinsics.checkNotNullParameter(pension, "pension");
            this.pension = pension;
            this.showLinkUnknown = z;
            this.canGoBack = z2;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Pension getPension() {
            return this.pension;
        }

        public final boolean getShowLinkUnknown() {
            return this.showLinkUnknown;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$EmployerLocation;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "canGoBack", "", "<init>", "(Lcom/moneyfarm/sections/pension/add/Pension;Z)V", "getPension", "()Lcom/moneyfarm/sections/pension/add/Pension;", "getCanGoBack", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmployerLocation extends AddPensionState {
        public static final int $stable = 8;
        private final boolean canGoBack;
        private final Pension pension;

        public static /* synthetic */ EmployerLocation copy$default(EmployerLocation employerLocation, Pension pension, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                pension = employerLocation.pension;
            }
            if ((i & 2) != 0) {
                z = employerLocation.canGoBack;
            }
            return employerLocation.copy(pension, z);
        }

        /* renamed from: component1, reason: from getter */
        public final Pension getPension() {
            return this.pension;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final EmployerLocation copy(Pension pension, boolean canGoBack) {
            Intrinsics.checkNotNullParameter(pension, "pension");
            return new EmployerLocation(pension, canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmployerLocation)) {
                return false;
            }
            EmployerLocation employerLocation = (EmployerLocation) other;
            return Intrinsics.areEqual(this.pension, employerLocation.pension) && this.canGoBack == employerLocation.canGoBack;
        }

        public int hashCode() {
            return (this.pension.hashCode() * 31) + Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "EmployerLocation(pension=" + this.pension + ", canGoBack=" + this.canGoBack + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmployerLocation(Pension pension, boolean z) {
            super(z, null);
            Intrinsics.checkNotNullParameter(pension, "pension");
            this.pension = pension;
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Pension getPension() {
            return this.pension;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$EmployerIndustry;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "canGoBack", "", "<init>", "(Lcom/moneyfarm/sections/pension/add/Pension;Z)V", "getPension", "()Lcom/moneyfarm/sections/pension/add/Pension;", "getCanGoBack", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmployerIndustry extends AddPensionState {
        public static final int $stable = 8;
        private final boolean canGoBack;
        private final Pension pension;

        public static /* synthetic */ EmployerIndustry copy$default(EmployerIndustry employerIndustry, Pension pension, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                pension = employerIndustry.pension;
            }
            if ((i & 2) != 0) {
                z = employerIndustry.canGoBack;
            }
            return employerIndustry.copy(pension, z);
        }

        /* renamed from: component1, reason: from getter */
        public final Pension getPension() {
            return this.pension;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final EmployerIndustry copy(Pension pension, boolean canGoBack) {
            Intrinsics.checkNotNullParameter(pension, "pension");
            return new EmployerIndustry(pension, canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmployerIndustry)) {
                return false;
            }
            EmployerIndustry employerIndustry = (EmployerIndustry) other;
            return Intrinsics.areEqual(this.pension, employerIndustry.pension) && this.canGoBack == employerIndustry.canGoBack;
        }

        public int hashCode() {
            return (this.pension.hashCode() * 31) + Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "EmployerIndustry(pension=" + this.pension + ", canGoBack=" + this.canGoBack + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmployerIndustry(Pension pension, boolean z) {
            super(z, null);
            Intrinsics.checkNotNullParameter(pension, "pension");
            this.pension = pension;
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Pension getPension() {
            return this.pension;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$EmploymentTime;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "canGoBack", "", "<init>", "(Lcom/moneyfarm/sections/pension/add/Pension;Z)V", "getPension", "()Lcom/moneyfarm/sections/pension/add/Pension;", "getCanGoBack", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmploymentTime extends AddPensionState {
        public static final int $stable = 8;
        private final boolean canGoBack;
        private final Pension pension;

        public static /* synthetic */ EmploymentTime copy$default(EmploymentTime employmentTime, Pension pension, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                pension = employmentTime.pension;
            }
            if ((i & 2) != 0) {
                z = employmentTime.canGoBack;
            }
            return employmentTime.copy(pension, z);
        }

        /* renamed from: component1, reason: from getter */
        public final Pension getPension() {
            return this.pension;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final EmploymentTime copy(Pension pension, boolean canGoBack) {
            Intrinsics.checkNotNullParameter(pension, "pension");
            return new EmploymentTime(pension, canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmploymentTime)) {
                return false;
            }
            EmploymentTime employmentTime = (EmploymentTime) other;
            return Intrinsics.areEqual(this.pension, employmentTime.pension) && this.canGoBack == employmentTime.canGoBack;
        }

        public int hashCode() {
            return (this.pension.hashCode() * 31) + Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "EmploymentTime(pension=" + this.pension + ", canGoBack=" + this.canGoBack + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmploymentTime(Pension pension, boolean z) {
            super(z, null);
            Intrinsics.checkNotNullParameter(pension, "pension");
            this.pension = pension;
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Pension getPension() {
            return this.pension;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$EmployerCurrentContribution;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "canGoBack", "", "<init>", "(Lcom/moneyfarm/sections/pension/add/Pension;Z)V", "getPension", "()Lcom/moneyfarm/sections/pension/add/Pension;", "getCanGoBack", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmployerCurrentContribution extends AddPensionState {
        public static final int $stable = 8;
        private final boolean canGoBack;
        private final Pension pension;

        public static /* synthetic */ EmployerCurrentContribution copy$default(EmployerCurrentContribution employerCurrentContribution, Pension pension, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                pension = employerCurrentContribution.pension;
            }
            if ((i & 2) != 0) {
                z = employerCurrentContribution.canGoBack;
            }
            return employerCurrentContribution.copy(pension, z);
        }

        /* renamed from: component1, reason: from getter */
        public final Pension getPension() {
            return this.pension;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final EmployerCurrentContribution copy(Pension pension, boolean canGoBack) {
            Intrinsics.checkNotNullParameter(pension, "pension");
            return new EmployerCurrentContribution(pension, canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmployerCurrentContribution)) {
                return false;
            }
            EmployerCurrentContribution employerCurrentContribution = (EmployerCurrentContribution) other;
            return Intrinsics.areEqual(this.pension, employerCurrentContribution.pension) && this.canGoBack == employerCurrentContribution.canGoBack;
        }

        public int hashCode() {
            return (this.pension.hashCode() * 31) + Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "EmployerCurrentContribution(pension=" + this.pension + ", canGoBack=" + this.canGoBack + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmployerCurrentContribution(Pension pension, boolean z) {
            super(z, null);
            Intrinsics.checkNotNullParameter(pension, "pension");
            this.pension = pension;
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Pension getPension() {
            return this.pension;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$Review;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "canGoBack", "", "showTransferInfoItem", "<init>", "(ZZ)V", "getCanGoBack", "()Z", "getShowTransferInfoItem", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Review extends AddPensionState {
        public static final int $stable = 0;
        private final boolean canGoBack;
        private final boolean showTransferInfoItem;

        public static /* synthetic */ Review copy$default(Review review, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = review.canGoBack;
            }
            if ((i & 2) != 0) {
                z2 = review.showTransferInfoItem;
            }
            return review.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getShowTransferInfoItem() {
            return this.showTransferInfoItem;
        }

        public final Review copy(boolean canGoBack, boolean showTransferInfoItem) {
            return new Review(canGoBack, showTransferInfoItem);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Review)) {
                return false;
            }
            Review review = (Review) other;
            return this.canGoBack == review.canGoBack && this.showTransferInfoItem == review.showTransferInfoItem;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.canGoBack) * 31) + Boolean.hashCode(this.showTransferInfoItem);
        }

        public String toString() {
            return "Review(canGoBack=" + this.canGoBack + ", showTransferInfoItem=" + this.showTransferInfoItem + ")";
        }

        public Review(boolean z, boolean z2) {
            super(z, null);
            this.canGoBack = z;
            this.showTransferInfoItem = z2;
        }

        public /* synthetic */ Review(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? false : z2);
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final boolean getShowTransferInfoItem() {
            return this.showTransferInfoItem;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$Error;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "canGoBack", "", "<init>", "(Z)V", "getCanGoBack", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error extends AddPensionState {
        public static final int $stable = 0;
        private final boolean canGoBack;

        public static /* synthetic */ Error copy$default(Error error, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = error.canGoBack;
            }
            return error.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Error copy(boolean canGoBack) {
            return new Error(canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && this.canGoBack == ((Error) other).canGoBack;
        }

        public int hashCode() {
            return Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "Error(canGoBack=" + this.canGoBack + ")";
        }

        public Error(boolean z) {
            super(z, null);
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$ErrorDraftApplication;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "canGoBack", "", "<init>", "(Z)V", "getCanGoBack", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ErrorDraftApplication extends AddPensionState {
        public static final int $stable = 0;
        private final boolean canGoBack;

        public static /* synthetic */ ErrorDraftApplication copy$default(ErrorDraftApplication errorDraftApplication, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = errorDraftApplication.canGoBack;
            }
            return errorDraftApplication.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final ErrorDraftApplication copy(boolean canGoBack) {
            return new ErrorDraftApplication(canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorDraftApplication) && this.canGoBack == ((ErrorDraftApplication) other).canGoBack;
        }

        public int hashCode() {
            return Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "ErrorDraftApplication(canGoBack=" + this.canGoBack + ")";
        }

        public ErrorDraftApplication(boolean z) {
            super(z, null);
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$Empty;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "canGoBack", "", "<init>", "(Z)V", "getCanGoBack", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Empty extends AddPensionState {
        public static final int $stable = 0;
        private final boolean canGoBack;

        public static /* synthetic */ Empty copy$default(Empty empty, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = empty.canGoBack;
            }
            return empty.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final Empty copy(boolean canGoBack) {
            return new Empty(canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Empty) && this.canGoBack == ((Empty) other).canGoBack;
        }

        public int hashCode() {
            return Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "Empty(canGoBack=" + this.canGoBack + ")";
        }

        public Empty(boolean z) {
            super(z, null);
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$MoreInfoNeeded;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "canGoBack", "", "<init>", "(Z)V", "getCanGoBack", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class MoreInfoNeeded extends AddPensionState {
        public static final int $stable = 0;
        private final boolean canGoBack;

        public static /* synthetic */ MoreInfoNeeded copy$default(MoreInfoNeeded moreInfoNeeded, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = moreInfoNeeded.canGoBack;
            }
            return moreInfoNeeded.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final MoreInfoNeeded copy(boolean canGoBack) {
            return new MoreInfoNeeded(canGoBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MoreInfoNeeded) && this.canGoBack == ((MoreInfoNeeded) other).canGoBack;
        }

        public int hashCode() {
            return Boolean.hashCode(this.canGoBack);
        }

        public String toString() {
            return "MoreInfoNeeded(canGoBack=" + this.canGoBack + ")";
        }

        public MoreInfoNeeded(boolean z) {
            super(z, null);
            this.canGoBack = z;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$FinishActivity;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "canGoBack", "", "finishWithResult", "<init>", "(ZZ)V", "getCanGoBack", "()Z", "getFinishWithResult", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class FinishActivity extends AddPensionState {
        public static final int $stable = 0;
        private final boolean canGoBack;
        private final boolean finishWithResult;

        public static /* synthetic */ FinishActivity copy$default(FinishActivity finishActivity, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = finishActivity.canGoBack;
            }
            if ((i & 2) != 0) {
                z2 = finishActivity.finishWithResult;
            }
            return finishActivity.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getFinishWithResult() {
            return this.finishWithResult;
        }

        public final FinishActivity copy(boolean canGoBack, boolean finishWithResult) {
            return new FinishActivity(canGoBack, finishWithResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FinishActivity)) {
                return false;
            }
            FinishActivity finishActivity = (FinishActivity) other;
            return this.canGoBack == finishActivity.canGoBack && this.finishWithResult == finishActivity.finishWithResult;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.canGoBack) * 31) + Boolean.hashCode(this.finishWithResult);
        }

        public String toString() {
            return "FinishActivity(canGoBack=" + this.canGoBack + ", finishWithResult=" + this.finishWithResult + ")";
        }

        public FinishActivity(boolean z, boolean z2) {
            super(z, null);
            this.canGoBack = z;
            this.finishWithResult = z2;
        }

        public /* synthetic */ FinishActivity(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? false : z2);
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final boolean getFinishWithResult() {
            return this.finishWithResult;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$TransferInProgressNoSIPP;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "canGoBack", "", "numberOfFCTs", "", "applicationId", "", "<init>", "(ZILjava/lang/String;)V", "getCanGoBack", "()Z", "getNumberOfFCTs", "()I", "getApplicationId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TransferInProgressNoSIPP extends AddPensionState {
        public static final int $stable = 0;
        private final String applicationId;
        private final boolean canGoBack;
        private final int numberOfFCTs;

        public static /* synthetic */ TransferInProgressNoSIPP copy$default(TransferInProgressNoSIPP transferInProgressNoSIPP, boolean z, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = transferInProgressNoSIPP.canGoBack;
            }
            if ((i2 & 2) != 0) {
                i = transferInProgressNoSIPP.numberOfFCTs;
            }
            if ((i2 & 4) != 0) {
                str = transferInProgressNoSIPP.applicationId;
            }
            return transferInProgressNoSIPP.copy(z, i, str);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        /* renamed from: component2, reason: from getter */
        public final int getNumberOfFCTs() {
            return this.numberOfFCTs;
        }

        /* renamed from: component3, reason: from getter */
        public final String getApplicationId() {
            return this.applicationId;
        }

        public final TransferInProgressNoSIPP copy(boolean canGoBack, int numberOfFCTs, String applicationId) {
            return new TransferInProgressNoSIPP(canGoBack, numberOfFCTs, applicationId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TransferInProgressNoSIPP)) {
                return false;
            }
            TransferInProgressNoSIPP transferInProgressNoSIPP = (TransferInProgressNoSIPP) other;
            return this.canGoBack == transferInProgressNoSIPP.canGoBack && this.numberOfFCTs == transferInProgressNoSIPP.numberOfFCTs && Intrinsics.areEqual(this.applicationId, transferInProgressNoSIPP.applicationId);
        }

        public int hashCode() {
            int hashCode = ((Boolean.hashCode(this.canGoBack) * 31) + Integer.hashCode(this.numberOfFCTs)) * 31;
            String str = this.applicationId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "TransferInProgressNoSIPP(canGoBack=" + this.canGoBack + ", numberOfFCTs=" + this.numberOfFCTs + ", applicationId=" + this.applicationId + ")";
        }

        public TransferInProgressNoSIPP(boolean z, int i, String str) {
            super(z, null);
            this.canGoBack = z;
            this.numberOfFCTs = i;
            this.applicationId = str;
        }

        public final String getApplicationId() {
            return this.applicationId;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final int getNumberOfFCTs() {
            return this.numberOfFCTs;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$TransferInProgressSIPP;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "canGoBack", "", "numberOfFCTs", "", "<init>", "(ZI)V", "getCanGoBack", "()Z", "getNumberOfFCTs", "()I", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TransferInProgressSIPP extends AddPensionState {
        public static final int $stable = 0;
        private final boolean canGoBack;
        private final int numberOfFCTs;

        public static /* synthetic */ TransferInProgressSIPP copy$default(TransferInProgressSIPP transferInProgressSIPP, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = transferInProgressSIPP.canGoBack;
            }
            if ((i2 & 2) != 0) {
                i = transferInProgressSIPP.numberOfFCTs;
            }
            return transferInProgressSIPP.copy(z, i);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        /* renamed from: component2, reason: from getter */
        public final int getNumberOfFCTs() {
            return this.numberOfFCTs;
        }

        public final TransferInProgressSIPP copy(boolean canGoBack, int numberOfFCTs) {
            return new TransferInProgressSIPP(canGoBack, numberOfFCTs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TransferInProgressSIPP)) {
                return false;
            }
            TransferInProgressSIPP transferInProgressSIPP = (TransferInProgressSIPP) other;
            return this.canGoBack == transferInProgressSIPP.canGoBack && this.numberOfFCTs == transferInProgressSIPP.numberOfFCTs;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.canGoBack) * 31) + Integer.hashCode(this.numberOfFCTs);
        }

        public String toString() {
            return "TransferInProgressSIPP(canGoBack=" + this.canGoBack + ", numberOfFCTs=" + this.numberOfFCTs + ")";
        }

        public TransferInProgressSIPP(boolean z, int i) {
            super(z, null);
            this.canGoBack = z;
            this.numberOfFCTs = i;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }

        public final int getNumberOfFCTs() {
            return this.numberOfFCTs;
        }
    }

    /* compiled from: AddPensionState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionState$TransferInProgressMiniJourney;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "canGoBack", "", "applicationId", "", "<init>", "(ZLjava/lang/String;)V", "getCanGoBack", "()Z", "getApplicationId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TransferInProgressMiniJourney extends AddPensionState {
        public static final int $stable = 0;
        private final String applicationId;
        private final boolean canGoBack;

        public static /* synthetic */ TransferInProgressMiniJourney copy$default(TransferInProgressMiniJourney transferInProgressMiniJourney, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = transferInProgressMiniJourney.canGoBack;
            }
            if ((i & 2) != 0) {
                str = transferInProgressMiniJourney.applicationId;
            }
            return transferInProgressMiniJourney.copy(z, str);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCanGoBack() {
            return this.canGoBack;
        }

        /* renamed from: component2, reason: from getter */
        public final String getApplicationId() {
            return this.applicationId;
        }

        public final TransferInProgressMiniJourney copy(boolean canGoBack, String applicationId) {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            return new TransferInProgressMiniJourney(canGoBack, applicationId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TransferInProgressMiniJourney)) {
                return false;
            }
            TransferInProgressMiniJourney transferInProgressMiniJourney = (TransferInProgressMiniJourney) other;
            return this.canGoBack == transferInProgressMiniJourney.canGoBack && Intrinsics.areEqual(this.applicationId, transferInProgressMiniJourney.applicationId);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.canGoBack) * 31) + this.applicationId.hashCode();
        }

        public String toString() {
            return "TransferInProgressMiniJourney(canGoBack=" + this.canGoBack + ", applicationId=" + this.applicationId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransferInProgressMiniJourney(boolean z, String applicationId) {
            super(z, null);
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            this.canGoBack = z;
            this.applicationId = applicationId;
        }

        public final String getApplicationId() {
            return this.applicationId;
        }

        @Override // com.moneyfarm.sections.pension.add.AddPensionState
        public boolean getCanGoBack() {
            return this.canGoBack;
        }
    }
}
