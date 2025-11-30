package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.NextRecurringPurchaseEstimateEntity;
import com.moneyfarm.ds.composables.models.TradingBreakdownSliceTextStyle;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringOrderNextPurchaseEstimateSheetState.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateSheetState;", "", "items", "", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateSheetState$BreakdownItem;", "estimatedVolatilityReserve", "Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$VolatilityReserve;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$VolatilityReserve;)V", "getItems", "()Ljava/util/List;", "getEstimatedVolatilityReserve", "()Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$VolatilityReserve;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "BreakdownItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class RecurringOrderNextPurchaseEstimateSheetState {
    public static final int $stable = 8;
    private final NextRecurringPurchaseEstimateEntity.VolatilityReserve estimatedVolatilityReserve;
    private final List<BreakdownItem> items;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecurringOrderNextPurchaseEstimateSheetState copy$default(RecurringOrderNextPurchaseEstimateSheetState recurringOrderNextPurchaseEstimateSheetState, List list, NextRecurringPurchaseEstimateEntity.VolatilityReserve volatilityReserve, int i, Object obj) {
        if ((i & 1) != 0) {
            list = recurringOrderNextPurchaseEstimateSheetState.items;
        }
        if ((i & 2) != 0) {
            volatilityReserve = recurringOrderNextPurchaseEstimateSheetState.estimatedVolatilityReserve;
        }
        return recurringOrderNextPurchaseEstimateSheetState.copy(list, volatilityReserve);
    }

    public final List<BreakdownItem> component1() {
        return this.items;
    }

    /* renamed from: component2, reason: from getter */
    public final NextRecurringPurchaseEstimateEntity.VolatilityReserve getEstimatedVolatilityReserve() {
        return this.estimatedVolatilityReserve;
    }

    public final RecurringOrderNextPurchaseEstimateSheetState copy(List<BreakdownItem> items, NextRecurringPurchaseEstimateEntity.VolatilityReserve estimatedVolatilityReserve) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new RecurringOrderNextPurchaseEstimateSheetState(items, estimatedVolatilityReserve);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecurringOrderNextPurchaseEstimateSheetState)) {
            return false;
        }
        RecurringOrderNextPurchaseEstimateSheetState recurringOrderNextPurchaseEstimateSheetState = (RecurringOrderNextPurchaseEstimateSheetState) other;
        return Intrinsics.areEqual(this.items, recurringOrderNextPurchaseEstimateSheetState.items) && Intrinsics.areEqual(this.estimatedVolatilityReserve, recurringOrderNextPurchaseEstimateSheetState.estimatedVolatilityReserve);
    }

    public int hashCode() {
        int hashCode = this.items.hashCode() * 31;
        NextRecurringPurchaseEstimateEntity.VolatilityReserve volatilityReserve = this.estimatedVolatilityReserve;
        return hashCode + (volatilityReserve == null ? 0 : volatilityReserve.hashCode());
    }

    public String toString() {
        return "RecurringOrderNextPurchaseEstimateSheetState(items=" + this.items + ", estimatedVolatilityReserve=" + this.estimatedVolatilityReserve + ")";
    }

    public RecurringOrderNextPurchaseEstimateSheetState(List<BreakdownItem> items, NextRecurringPurchaseEstimateEntity.VolatilityReserve volatilityReserve) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.estimatedVolatilityReserve = volatilityReserve;
    }

    public final NextRecurringPurchaseEstimateEntity.VolatilityReserve getEstimatedVolatilityReserve() {
        return this.estimatedVolatilityReserve;
    }

    public final List<BreakdownItem> getItems() {
        return this.items;
    }

    /* compiled from: RecurringOrderNextPurchaseEstimateSheetState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateSheetState$BreakdownItem;", "", "title", "", "value", "dividerVisibility", "", "titleStyle", "Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;", "valueStyle", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;)V", "getTitle", "()Ljava/lang/String;", "getValue", "getDividerVisibility", "()Z", "getTitleStyle", "()Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;", "getValueStyle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class BreakdownItem {
        public static final int $stable = 0;
        private final boolean dividerVisibility;
        private final String title;
        private final TradingBreakdownSliceTextStyle titleStyle;
        private final String value;
        private final TradingBreakdownSliceTextStyle valueStyle;

        public static /* synthetic */ BreakdownItem copy$default(BreakdownItem breakdownItem, String str, String str2, boolean z, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = breakdownItem.title;
            }
            if ((i & 2) != 0) {
                str2 = breakdownItem.value;
            }
            if ((i & 4) != 0) {
                z = breakdownItem.dividerVisibility;
            }
            if ((i & 8) != 0) {
                tradingBreakdownSliceTextStyle = breakdownItem.titleStyle;
            }
            if ((i & 16) != 0) {
                tradingBreakdownSliceTextStyle2 = breakdownItem.valueStyle;
            }
            TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle3 = tradingBreakdownSliceTextStyle2;
            boolean z2 = z;
            return breakdownItem.copy(str, str2, z2, tradingBreakdownSliceTextStyle, tradingBreakdownSliceTextStyle3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getDividerVisibility() {
            return this.dividerVisibility;
        }

        /* renamed from: component4, reason: from getter */
        public final TradingBreakdownSliceTextStyle getTitleStyle() {
            return this.titleStyle;
        }

        /* renamed from: component5, reason: from getter */
        public final TradingBreakdownSliceTextStyle getValueStyle() {
            return this.valueStyle;
        }

        public final BreakdownItem copy(String title, String value, boolean dividerVisibility, TradingBreakdownSliceTextStyle titleStyle, TradingBreakdownSliceTextStyle valueStyle) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(titleStyle, "titleStyle");
            Intrinsics.checkNotNullParameter(valueStyle, "valueStyle");
            return new BreakdownItem(title, value, dividerVisibility, titleStyle, valueStyle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BreakdownItem)) {
                return false;
            }
            BreakdownItem breakdownItem = (BreakdownItem) other;
            return Intrinsics.areEqual(this.title, breakdownItem.title) && Intrinsics.areEqual(this.value, breakdownItem.value) && this.dividerVisibility == breakdownItem.dividerVisibility && Intrinsics.areEqual(this.titleStyle, breakdownItem.titleStyle) && Intrinsics.areEqual(this.valueStyle, breakdownItem.valueStyle);
        }

        public int hashCode() {
            return (((((((this.title.hashCode() * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.dividerVisibility)) * 31) + this.titleStyle.hashCode()) * 31) + this.valueStyle.hashCode();
        }

        public String toString() {
            return "BreakdownItem(title=" + this.title + ", value=" + this.value + ", dividerVisibility=" + this.dividerVisibility + ", titleStyle=" + this.titleStyle + ", valueStyle=" + this.valueStyle + ")";
        }

        public BreakdownItem(String title, String value, boolean z, TradingBreakdownSliceTextStyle titleStyle, TradingBreakdownSliceTextStyle valueStyle) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(titleStyle, "titleStyle");
            Intrinsics.checkNotNullParameter(valueStyle, "valueStyle");
            this.title = title;
            this.value = value;
            this.dividerVisibility = z;
            this.titleStyle = titleStyle;
            this.valueStyle = valueStyle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getValue() {
            return this.value;
        }

        public final boolean getDividerVisibility() {
            return this.dividerVisibility;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ BreakdownItem(String str, String str2, boolean z, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, z, r7, r8);
            TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle3;
            TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle4;
            z = (i & 4) != 0 ? false : z;
            tradingBreakdownSliceTextStyle = (i & 8) != 0 ? new TradingBreakdownSliceTextStyle(false, null, 3, null) : tradingBreakdownSliceTextStyle;
            if ((i & 16) != 0) {
                tradingBreakdownSliceTextStyle4 = tradingBreakdownSliceTextStyle;
                tradingBreakdownSliceTextStyle3 = tradingBreakdownSliceTextStyle4;
            } else {
                tradingBreakdownSliceTextStyle3 = tradingBreakdownSliceTextStyle2;
                tradingBreakdownSliceTextStyle4 = tradingBreakdownSliceTextStyle;
            }
        }

        public final TradingBreakdownSliceTextStyle getTitleStyle() {
            return this.titleStyle;
        }

        public final TradingBreakdownSliceTextStyle getValueStyle() {
            return this.valueStyle;
        }
    }
}
