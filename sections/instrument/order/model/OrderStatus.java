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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderStatus;", "", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", TypedValues.Custom.S_COLOR, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getColor", "()I", "Pending", "Accepted", "PartiallyFilled", "Filled", "Rejected", "MissingResource", "Expired", "PartiallyFilledExpired", "Cancelled", "PartiallyFilledCancelled", "Unknown", "label", "", "getLabel", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OrderStatus[] $VALUES;
    private final int color;
    private final String labelKey;
    public static final OrderStatus Pending = new OrderStatus("Pending", 0, MfSSmithersKey.INSTANCE.m14492getOrdersStatusPendingJxLJQgU(), R.color.TextLabelInfo);
    public static final OrderStatus Accepted = new OrderStatus("Accepted", 1, MfSSmithersKey.INSTANCE.m14485getOrdersStatusAcceptedJxLJQgU(), R.color.TextLabelInfo);
    public static final OrderStatus PartiallyFilled = new OrderStatus("PartiallyFilled", 2, MfSSmithersKey.INSTANCE.m14489getOrdersStatusPartiallyFilledJxLJQgU(), R.color.TextLabelInfo);
    public static final OrderStatus Filled = new OrderStatus("Filled", 3, MfSSmithersKey.INSTANCE.m14488getOrdersStatusFilledJxLJQgU(), R.color.TextLabelPositive);
    public static final OrderStatus Rejected = new OrderStatus("Rejected", 4, MfSSmithersKey.INSTANCE.m14493getOrdersStatusRejectedJxLJQgU(), R.color.TextLabelNegative);
    public static final OrderStatus MissingResource = new OrderStatus("MissingResource", 5, MfSSmithersKey.INSTANCE.m14493getOrdersStatusRejectedJxLJQgU(), R.color.TextLabelNegative);
    public static final OrderStatus Expired = new OrderStatus("Expired", 6, MfSSmithersKey.INSTANCE.m14487getOrdersStatusExpiredJxLJQgU(), R.color.TextLabelRegular);
    public static final OrderStatus PartiallyFilledExpired = new OrderStatus("PartiallyFilledExpired", 7, MfSSmithersKey.INSTANCE.m14491getOrdersStatusPartiallyFilledExpiredJxLJQgU(), R.color.TextLabelRegular);
    public static final OrderStatus Cancelled = new OrderStatus("Cancelled", 8, MfSSmithersKey.INSTANCE.m14486getOrdersStatusCancelledJxLJQgU(), R.color.TextLabelRegular);
    public static final OrderStatus PartiallyFilledCancelled = new OrderStatus("PartiallyFilledCancelled", 9, MfSSmithersKey.INSTANCE.m14490getOrdersStatusPartiallyFilledCancelledJxLJQgU(), R.color.TextLabelRegular);
    public static final OrderStatus Unknown = new OrderStatus("Unknown", 10, MfSSmithersKey.INSTANCE.m14492getOrdersStatusPendingJxLJQgU(), R.color.TextLabelInfo);

    private static final /* synthetic */ OrderStatus[] $values() {
        return new OrderStatus[]{Pending, Accepted, PartiallyFilled, Filled, Rejected, MissingResource, Expired, PartiallyFilledExpired, Cancelled, PartiallyFilledCancelled, Unknown};
    }

    public static EnumEntries<OrderStatus> getEntries() {
        return $ENTRIES;
    }

    public static OrderStatus valueOf(String str) {
        return (OrderStatus) Enum.valueOf(OrderStatus.class, str);
    }

    public static OrderStatus[] values() {
        return (OrderStatus[]) $VALUES.clone();
    }

    private OrderStatus(String str, int i, String str2, int i2) {
        this.labelKey = str2;
        this.color = i2;
    }

    public final int getColor() {
        return this.color;
    }

    static {
        OrderStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final String getLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.labelKey, new MfSParam[0]);
    }
}
