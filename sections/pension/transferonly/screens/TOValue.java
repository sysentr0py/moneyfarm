package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOValueViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue;", "", "<init>", "()V", "State", "UserIntent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOValue {
    public static final int $stable = 0;
    public static final TOValue INSTANCE = new TOValue();

    /* compiled from: TOValueViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003Ja\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\bHÆ\u0001J\u0013\u0010\"\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0015R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$State;", "", TransferOnlyRoute.ARG_TOTAL_VALUE, "Ljava/math/BigDecimal;", "totalValueError", "", TransferOnlyRoute.ARG_VALUATION_DATE, "transferEverything", "", TransferOnlyRoute.ARG_PART_VALUE, "partValueError", "isContinueButtonEnabled", "working", "<init>", "(Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;ZLjava/math/BigDecimal;Ljava/lang/String;ZZ)V", "getTotalValue", "()Ljava/math/BigDecimal;", "getTotalValueError", "()Ljava/lang/String;", "getValuationDate", "getTransferEverything", "()Z", "getPartValue", "getPartValueError", "getWorking", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class State {
        public static final int $stable = 8;
        private final boolean isContinueButtonEnabled;
        private final BigDecimal partValue;
        private final String partValueError;
        private final BigDecimal totalValue;
        private final String totalValueError;
        private final boolean transferEverything;
        private final String valuationDate;
        private final boolean working;

        public State() {
            this(null, null, null, false, null, null, false, false, 255, null);
        }

        public static /* synthetic */ State copy$default(State state, BigDecimal bigDecimal, String str, String str2, boolean z, BigDecimal bigDecimal2, String str3, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = state.totalValue;
            }
            if ((i & 2) != 0) {
                str = state.totalValueError;
            }
            if ((i & 4) != 0) {
                str2 = state.valuationDate;
            }
            if ((i & 8) != 0) {
                z = state.transferEverything;
            }
            if ((i & 16) != 0) {
                bigDecimal2 = state.partValue;
            }
            if ((i & 32) != 0) {
                str3 = state.partValueError;
            }
            if ((i & 64) != 0) {
                z2 = state.isContinueButtonEnabled;
            }
            if ((i & 128) != 0) {
                z3 = state.working;
            }
            boolean z4 = z2;
            boolean z5 = z3;
            BigDecimal bigDecimal3 = bigDecimal2;
            String str4 = str3;
            return state.copy(bigDecimal, str, str2, z, bigDecimal3, str4, z4, z5);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getTotalValue() {
            return this.totalValue;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTotalValueError() {
            return this.totalValueError;
        }

        /* renamed from: component3, reason: from getter */
        public final String getValuationDate() {
            return this.valuationDate;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getTransferEverything() {
            return this.transferEverything;
        }

        /* renamed from: component5, reason: from getter */
        public final BigDecimal getPartValue() {
            return this.partValue;
        }

        /* renamed from: component6, reason: from getter */
        public final String getPartValueError() {
            return this.partValueError;
        }

        /* renamed from: component7, reason: from getter */
        public final boolean getIsContinueButtonEnabled() {
            return this.isContinueButtonEnabled;
        }

        /* renamed from: component8, reason: from getter */
        public final boolean getWorking() {
            return this.working;
        }

        public final State copy(BigDecimal totalValue, String totalValueError, String valuationDate, boolean transferEverything, BigDecimal partValue, String partValueError, boolean isContinueButtonEnabled, boolean working) {
            Intrinsics.checkNotNullParameter(valuationDate, "valuationDate");
            return new State(totalValue, totalValueError, valuationDate, transferEverything, partValue, partValueError, isContinueButtonEnabled, working);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.totalValue, state.totalValue) && Intrinsics.areEqual(this.totalValueError, state.totalValueError) && Intrinsics.areEqual(this.valuationDate, state.valuationDate) && this.transferEverything == state.transferEverything && Intrinsics.areEqual(this.partValue, state.partValue) && Intrinsics.areEqual(this.partValueError, state.partValueError) && this.isContinueButtonEnabled == state.isContinueButtonEnabled && this.working == state.working;
        }

        public int hashCode() {
            BigDecimal bigDecimal = this.totalValue;
            int hashCode = (bigDecimal == null ? 0 : bigDecimal.hashCode()) * 31;
            String str = this.totalValueError;
            int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.valuationDate.hashCode()) * 31) + Boolean.hashCode(this.transferEverything)) * 31;
            BigDecimal bigDecimal2 = this.partValue;
            int hashCode3 = (hashCode2 + (bigDecimal2 == null ? 0 : bigDecimal2.hashCode())) * 31;
            String str2 = this.partValueError;
            return ((((hashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isContinueButtonEnabled)) * 31) + Boolean.hashCode(this.working);
        }

        public String toString() {
            return "State(totalValue=" + this.totalValue + ", totalValueError=" + this.totalValueError + ", valuationDate=" + this.valuationDate + ", transferEverything=" + this.transferEverything + ", partValue=" + this.partValue + ", partValueError=" + this.partValueError + ", isContinueButtonEnabled=" + this.isContinueButtonEnabled + ", working=" + this.working + ")";
        }

        public State(BigDecimal bigDecimal, String str, String valuationDate, boolean z, BigDecimal bigDecimal2, String str2, boolean z2, boolean z3) {
            Intrinsics.checkNotNullParameter(valuationDate, "valuationDate");
            this.totalValue = bigDecimal;
            this.totalValueError = str;
            this.valuationDate = valuationDate;
            this.transferEverything = z;
            this.partValue = bigDecimal2;
            this.partValueError = str2;
            this.isContinueButtonEnabled = z2;
            this.working = z3;
        }

        public final BigDecimal getTotalValue() {
            return this.totalValue;
        }

        public final String getTotalValueError() {
            return this.totalValueError;
        }

        public /* synthetic */ State(BigDecimal bigDecimal, String str, String str2, boolean z, BigDecimal bigDecimal2, String str3, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bigDecimal, (i & 2) != 0 ? null : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? true : z, (i & 16) != 0 ? null : bigDecimal2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3);
        }

        public final String getValuationDate() {
            return this.valuationDate;
        }

        public final boolean getTransferEverything() {
            return this.transferEverything;
        }

        public final BigDecimal getPartValue() {
            return this.partValue;
        }

        public final String getPartValueError() {
            return this.partValueError;
        }

        public final boolean isContinueButtonEnabled() {
            return this.isContinueButtonEnabled;
        }

        public final boolean getWorking() {
            return this.working;
        }
    }

    private TOValue() {
    }

    /* compiled from: TOValueViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent;", "", "TotalValueUpdated", "TransferEverythingUpdated", "PartValueUpdated", "NavigateToDateDialog", "Submit", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent$NavigateToDateDialog;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent$PartValueUpdated;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent$Submit;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent$TotalValueUpdated;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent$TransferEverythingUpdated;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UserIntent {

        /* compiled from: TOValueViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent$TotalValueUpdated;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent;", TransferOnlyRoute.ARG_TOTAL_VALUE, "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getTotalValue", "()Ljava/math/BigDecimal;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class TotalValueUpdated implements UserIntent {
            public static final int $stable = 8;
            private final BigDecimal totalValue;

            public static /* synthetic */ TotalValueUpdated copy$default(TotalValueUpdated totalValueUpdated, BigDecimal bigDecimal, int i, Object obj) {
                if ((i & 1) != 0) {
                    bigDecimal = totalValueUpdated.totalValue;
                }
                return totalValueUpdated.copy(bigDecimal);
            }

            /* renamed from: component1, reason: from getter */
            public final BigDecimal getTotalValue() {
                return this.totalValue;
            }

            public final TotalValueUpdated copy(BigDecimal totalValue) {
                return new TotalValueUpdated(totalValue);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TotalValueUpdated) && Intrinsics.areEqual(this.totalValue, ((TotalValueUpdated) other).totalValue);
            }

            public int hashCode() {
                BigDecimal bigDecimal = this.totalValue;
                if (bigDecimal == null) {
                    return 0;
                }
                return bigDecimal.hashCode();
            }

            public String toString() {
                return "TotalValueUpdated(totalValue=" + this.totalValue + ")";
            }

            public TotalValueUpdated(BigDecimal bigDecimal) {
                this.totalValue = bigDecimal;
            }

            public final BigDecimal getTotalValue() {
                return this.totalValue;
            }
        }

        /* compiled from: TOValueViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent$TransferEverythingUpdated;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent;", "transferEverything", "", "<init>", "(Z)V", "getTransferEverything", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class TransferEverythingUpdated implements UserIntent {
            public static final int $stable = 0;
            private final boolean transferEverything;

            public static /* synthetic */ TransferEverythingUpdated copy$default(TransferEverythingUpdated transferEverythingUpdated, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = transferEverythingUpdated.transferEverything;
                }
                return transferEverythingUpdated.copy(z);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getTransferEverything() {
                return this.transferEverything;
            }

            public final TransferEverythingUpdated copy(boolean transferEverything) {
                return new TransferEverythingUpdated(transferEverything);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TransferEverythingUpdated) && this.transferEverything == ((TransferEverythingUpdated) other).transferEverything;
            }

            public int hashCode() {
                return Boolean.hashCode(this.transferEverything);
            }

            public String toString() {
                return "TransferEverythingUpdated(transferEverything=" + this.transferEverything + ")";
            }

            public TransferEverythingUpdated(boolean z) {
                this.transferEverything = z;
            }

            public final boolean getTransferEverything() {
                return this.transferEverything;
            }
        }

        /* compiled from: TOValueViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent$PartValueUpdated;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent;", TransferOnlyRoute.ARG_PART_VALUE, "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getPartValue", "()Ljava/math/BigDecimal;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PartValueUpdated implements UserIntent {
            public static final int $stable = 8;
            private final BigDecimal partValue;

            public static /* synthetic */ PartValueUpdated copy$default(PartValueUpdated partValueUpdated, BigDecimal bigDecimal, int i, Object obj) {
                if ((i & 1) != 0) {
                    bigDecimal = partValueUpdated.partValue;
                }
                return partValueUpdated.copy(bigDecimal);
            }

            /* renamed from: component1, reason: from getter */
            public final BigDecimal getPartValue() {
                return this.partValue;
            }

            public final PartValueUpdated copy(BigDecimal partValue) {
                return new PartValueUpdated(partValue);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PartValueUpdated) && Intrinsics.areEqual(this.partValue, ((PartValueUpdated) other).partValue);
            }

            public int hashCode() {
                BigDecimal bigDecimal = this.partValue;
                if (bigDecimal == null) {
                    return 0;
                }
                return bigDecimal.hashCode();
            }

            public String toString() {
                return "PartValueUpdated(partValue=" + this.partValue + ")";
            }

            public PartValueUpdated(BigDecimal bigDecimal) {
                this.partValue = bigDecimal;
            }

            public final BigDecimal getPartValue() {
                return this.partValue;
            }
        }

        /* compiled from: TOValueViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent$NavigateToDateDialog;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NavigateToDateDialog implements UserIntent {
            public static final int $stable = 0;
            public static final NavigateToDateDialog INSTANCE = new NavigateToDateDialog();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavigateToDateDialog)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 639271246;
            }

            public String toString() {
                return "NavigateToDateDialog";
            }

            private NavigateToDateDialog() {
            }
        }

        /* compiled from: TOValueViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent$Submit;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Submit implements UserIntent {
            public static final int $stable = 0;
            public static final Submit INSTANCE = new Submit();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Submit)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -505072924;
            }

            public String toString() {
                return "Submit";
            }

            private Submit() {
            }
        }
    }
}
