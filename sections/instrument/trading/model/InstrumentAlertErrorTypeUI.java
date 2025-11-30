package com.moneyfarm.sections.instrument.trading.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentAlertErrorTypeUI.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B#\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f\u0082\u0001\b\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", "label", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "ctaLabel", "<init>", "(Lcom/moneyfarm/ds/composables/AlertStyle;Ljava/lang/String;Ljava/lang/String;)V", "getStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "getLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getCtaLabel-2ABpdfo", "NoFunds", "NoAvailable", "GenericError", "AmountUnderValue", "RecurringAmountInsufficient", "NoMultiplesAmount", "BondBelowMinimumAmount", "QuantityLessThanMinimum", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$AmountUnderValue;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$BondBelowMinimumAmount;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$GenericError;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$NoAvailable;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$NoFunds;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$NoMultiplesAmount;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$QuantityLessThanMinimum;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$RecurringAmountInsufficient;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class InstrumentAlertErrorTypeUI {
    public static final int $stable = 8;
    private final String ctaLabel;
    private final String label;
    private final AlertStyle style;

    public /* synthetic */ InstrumentAlertErrorTypeUI(AlertStyle alertStyle, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(alertStyle, str, str2);
    }

    private InstrumentAlertErrorTypeUI(AlertStyle style, String label, String str) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(label, "label");
        this.style = style;
        this.label = label;
        this.ctaLabel = str;
    }

    /* renamed from: getCtaLabel-2ABpdfo, reason: not valid java name and from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    /* renamed from: getLabel-JxLJQgU, reason: not valid java name and from getter */
    public final String getLabel() {
        return this.label;
    }

    public final AlertStyle getStyle() {
        return this.style;
    }

    /* compiled from: InstrumentAlertErrorTypeUI.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$NoFunds;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class NoFunds extends InstrumentAlertErrorTypeUI {
        public static final NoFunds INSTANCE = new NoFunds();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoFunds)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 338932510;
        }

        public String toString() {
            return "NoFunds";
        }

        private NoFunds() {
            super(AlertStyle.Error.INSTANCE, MfSSmithersKey.INSTANCE.m15278getPortfolioAssetsInstrumentTradingAlertNoEnoughFundsJxLJQgU(), MfSSmithersKey.INSTANCE.m15273getPortfolioAssetsInstrumentTradingAddFundsJxLJQgU(), null);
        }
    }

    /* compiled from: InstrumentAlertErrorTypeUI.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$NoAvailable;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class NoAvailable extends InstrumentAlertErrorTypeUI {
        public static final NoAvailable INSTANCE = new NoAvailable();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoAvailable)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2046173081;
        }

        public String toString() {
            return "NoAvailable";
        }

        /* JADX WARN: Multi-variable type inference failed */
        private NoAvailable() {
            super(AlertStyle.Error.INSTANCE, MfSSmithersKey.INSTANCE.m15277x6482282b(), null, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: InstrumentAlertErrorTypeUI.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$GenericError;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GenericError extends InstrumentAlertErrorTypeUI {
        public static final GenericError INSTANCE = new GenericError();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GenericError)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1418330368;
        }

        public String toString() {
            return "GenericError";
        }

        /* JADX WARN: Multi-variable type inference failed */
        private GenericError() {
            super(AlertStyle.Error.INSTANCE, MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), null, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: InstrumentAlertErrorTypeUI.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$AmountUnderValue;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AmountUnderValue extends InstrumentAlertErrorTypeUI {
        public static final AmountUnderValue INSTANCE = new AmountUnderValue();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AmountUnderValue)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1852064512;
        }

        public String toString() {
            return "AmountUnderValue";
        }

        /* JADX WARN: Multi-variable type inference failed */
        private AmountUnderValue() {
            super(AlertStyle.Error.INSTANCE, MfSSmithersKey.INSTANCE.m15337getPortfolioAssetsInstrumentTradingLowAmountJxLJQgU(), null, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: InstrumentAlertErrorTypeUI.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$RecurringAmountInsufficient;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class RecurringAmountInsufficient extends InstrumentAlertErrorTypeUI {
        public static final RecurringAmountInsufficient INSTANCE = new RecurringAmountInsufficient();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecurringAmountInsufficient)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1581013559;
        }

        public String toString() {
            return "RecurringAmountInsufficient";
        }

        /* JADX WARN: Multi-variable type inference failed */
        private RecurringAmountInsufficient() {
            super(AlertStyle.Error.INSTANCE, MfSSmithersKey.INSTANCE.m15280xe2657287(), null, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: InstrumentAlertErrorTypeUI.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$NoMultiplesAmount;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "nominalAmount", "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getNominalAmount", "()Ljava/math/BigDecimal;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class NoMultiplesAmount extends InstrumentAlertErrorTypeUI {
        public static final int $stable = 8;
        private final BigDecimal nominalAmount;

        public static /* synthetic */ NoMultiplesAmount copy$default(NoMultiplesAmount noMultiplesAmount, BigDecimal bigDecimal, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = noMultiplesAmount.nominalAmount;
            }
            return noMultiplesAmount.copy(bigDecimal);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getNominalAmount() {
            return this.nominalAmount;
        }

        public final NoMultiplesAmount copy(BigDecimal nominalAmount) {
            Intrinsics.checkNotNullParameter(nominalAmount, "nominalAmount");
            return new NoMultiplesAmount(nominalAmount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NoMultiplesAmount) && Intrinsics.areEqual(this.nominalAmount, ((NoMultiplesAmount) other).nominalAmount);
        }

        public int hashCode() {
            return this.nominalAmount.hashCode();
        }

        public String toString() {
            return "NoMultiplesAmount(nominalAmount=" + this.nominalAmount + ")";
        }

        public final BigDecimal getNominalAmount() {
            return this.nominalAmount;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public NoMultiplesAmount(BigDecimal nominalAmount) {
            super(AlertStyle.Error.INSTANCE, MfSSmithersKey.INSTANCE.m15276x904e20c8(), null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(nominalAmount, "nominalAmount");
            this.nominalAmount = nominalAmount;
        }
    }

    /* compiled from: InstrumentAlertErrorTypeUI.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$BondBelowMinimumAmount;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class BondBelowMinimumAmount extends InstrumentAlertErrorTypeUI {
        public static final BondBelowMinimumAmount INSTANCE = new BondBelowMinimumAmount();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BondBelowMinimumAmount)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1074733895;
        }

        public String toString() {
            return "BondBelowMinimumAmount";
        }

        /* JADX WARN: Multi-variable type inference failed */
        private BondBelowMinimumAmount() {
            super(AlertStyle.Error.INSTANCE, MfSSmithersKey.INSTANCE.m15274xad1685ab(), null, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: InstrumentAlertErrorTypeUI.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI$QuantityLessThanMinimum;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class QuantityLessThanMinimum extends InstrumentAlertErrorTypeUI {
        public static final QuantityLessThanMinimum INSTANCE = new QuantityLessThanMinimum();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuantityLessThanMinimum)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 331269082;
        }

        public String toString() {
            return "QuantityLessThanMinimum";
        }

        /* JADX WARN: Multi-variable type inference failed */
        private QuantityLessThanMinimum() {
            super(AlertStyle.Error.INSTANCE, MfSSmithersKey.INSTANCE.m15279xdbf3fb98(), null, 0 == true ? 1 : 0);
        }
    }
}
