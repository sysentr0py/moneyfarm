package com.moneyfarm.sections.instrument.order.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OrderResultStatus.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderHistoryStatus;", "", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", TypedValues.Custom.S_COLOR, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getColor", "()I", "PartiallyFilled", "Filled", "Rejected", "Expired", "PartiallyFilledExpired", "Cancelled", "PartiallyFilledCancelled", "Accepted", "Pending", "label", "", "getLabel", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderHistoryStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OrderHistoryStatus[] $VALUES;
    private final int color;
    private final String labelKey;
    public static final OrderHistoryStatus PartiallyFilled = new OrderHistoryStatus("PartiallyFilled", 0, MfSSmithersKey.INSTANCE.m14489getOrdersStatusPartiallyFilledJxLJQgU(), R.color.TextLabelInfo);
    public static final OrderHistoryStatus Filled = new OrderHistoryStatus("Filled", 1, MfSSmithersKey.INSTANCE.m14488getOrdersStatusFilledJxLJQgU(), R.color.TextLabelPositive);
    public static final OrderHistoryStatus Rejected = new OrderHistoryStatus("Rejected", 2, MfSSmithersKey.INSTANCE.m14493getOrdersStatusRejectedJxLJQgU(), R.color.TextLabelNegative);
    public static final OrderHistoryStatus Expired = new OrderHistoryStatus("Expired", 3, MfSSmithersKey.INSTANCE.m14487getOrdersStatusExpiredJxLJQgU(), R.color.TextLabelLight);
    public static final OrderHistoryStatus PartiallyFilledExpired = new OrderHistoryStatus("PartiallyFilledExpired", 4, MfSSmithersKey.INSTANCE.m14491getOrdersStatusPartiallyFilledExpiredJxLJQgU(), R.color.TextLabelLight);
    public static final OrderHistoryStatus Cancelled = new OrderHistoryStatus("Cancelled", 5, MfSSmithersKey.INSTANCE.m14486getOrdersStatusCancelledJxLJQgU(), R.color.TextLabelLight);
    public static final OrderHistoryStatus PartiallyFilledCancelled = new OrderHistoryStatus("PartiallyFilledCancelled", 6, MfSSmithersKey.INSTANCE.m14490getOrdersStatusPartiallyFilledCancelledJxLJQgU(), R.color.TextLabelLight);
    public static final OrderHistoryStatus Accepted = new OrderHistoryStatus("Accepted", 7, MfSSmithersKey.INSTANCE.m14485getOrdersStatusAcceptedJxLJQgU(), R.color.TextLabelInfo);
    public static final OrderHistoryStatus Pending = new OrderHistoryStatus("Pending", 8, MfSSmithersKey.INSTANCE.m14492getOrdersStatusPendingJxLJQgU(), R.color.TextLabelInfo);

    private static final /* synthetic */ OrderHistoryStatus[] $values() {
        return new OrderHistoryStatus[]{PartiallyFilled, Filled, Rejected, Expired, PartiallyFilledExpired, Cancelled, PartiallyFilledCancelled, Accepted, Pending};
    }

    public static EnumEntries<OrderHistoryStatus> getEntries() {
        return $ENTRIES;
    }

    public static OrderHistoryStatus valueOf(String str) {
        return (OrderHistoryStatus) Enum.valueOf(OrderHistoryStatus.class, str);
    }

    public static OrderHistoryStatus[] values() {
        return (OrderHistoryStatus[]) $VALUES.clone();
    }

    private OrderHistoryStatus(String str, int i, String str2, int i2) {
        this.labelKey = str2;
        this.color = i2;
    }

    public final int getColor() {
        return this.color;
    }

    static {
        OrderHistoryStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final String getLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.labelKey, new MfSParam[0]);
    }
}
