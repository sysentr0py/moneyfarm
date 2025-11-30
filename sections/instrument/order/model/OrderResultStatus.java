package com.moneyfarm.sections.instrument.order.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.AnimationUtilsKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OrderResultStatus.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderResultStatus;", "", "animation", "", "customAnimationParam", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;II[Lcom/moneyfarm/ds/LottieAnimationParam;Ljava/lang/String;)V", "getAnimation", "()I", "getCustomAnimationParam", "()[Lcom/moneyfarm/ds/LottieAnimationParam;", "[Lcom/moneyfarm/ds/LottieAnimationParam;", "Ljava/lang/String;", "Executed", "Pending", "Accepted", "Rejected", "label", "", "getLabel", "()Ljava/lang/String;", "cancelResultDescription", "side", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderResultStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OrderResultStatus[] $VALUES;
    private final int animation;
    private final LottieAnimationParam[] customAnimationParam;
    private final String labelKey;
    public static final OrderResultStatus Executed = new OrderResultStatus("Executed", 0, R.raw.ic_animated_confirmation, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackPositiveStrong, R.color.InterfaceFeedbackPositiveLightest), MfSSmithersKey.INSTANCE.m14047getInstrumentOrderResultExecutedJxLJQgU());
    public static final OrderResultStatus Pending = new OrderResultStatus("Pending", 1, R.raw.ic_animated_confirmation, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackInfoStrong, R.color.InterfaceFeedbackInfoLightest), MfSSmithersKey.INSTANCE.m14050getInstrumentOrderResultRequestedJxLJQgU());
    public static final OrderResultStatus Accepted = new OrderResultStatus("Accepted", 2, R.raw.ic_animated_confirmation, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackInfoStrong, R.color.InterfaceFeedbackInfoLightest), MfSSmithersKey.INSTANCE.m14046getInstrumentOrderResultAcknowledgedJxLJQgU());
    public static final OrderResultStatus Rejected = new OrderResultStatus("Rejected", 3, R.raw.ic_animated_error, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackNegativeStrong, R.color.InterfaceFeedbackNegativeLightest), MfSSmithersKey.INSTANCE.m14049getInstrumentOrderResultRejectedJxLJQgU());

    /* compiled from: OrderResultStatus.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrderResultStatus.values().length];
            try {
                iArr[OrderResultStatus.Executed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderResultStatus.Pending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderResultStatus.Rejected.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrderResultStatus.Accepted.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ OrderResultStatus[] $values() {
        return new OrderResultStatus[]{Executed, Pending, Accepted, Rejected};
    }

    public static EnumEntries<OrderResultStatus> getEntries() {
        return $ENTRIES;
    }

    public static OrderResultStatus valueOf(String str) {
        return (OrderResultStatus) Enum.valueOf(OrderResultStatus.class, str);
    }

    public static OrderResultStatus[] values() {
        return (OrderResultStatus[]) $VALUES.clone();
    }

    private OrderResultStatus(String str, int i, int i2, LottieAnimationParam[] lottieAnimationParamArr, String str2) {
        this.animation = i2;
        this.customAnimationParam = lottieAnimationParamArr;
        this.labelKey = str2;
    }

    public final int getAnimation() {
        return this.animation;
    }

    public final LottieAnimationParam[] getCustomAnimationParam() {
        return this.customAnimationParam;
    }

    static {
        OrderResultStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final String getLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.labelKey, new MfSParam[0]);
    }

    public final String cancelResultDescription(String side) {
        String m13985getInstrumentOrderCancelResultCompleteDescriptionJxLJQgU;
        Intrinsics.checkNotNullParameter(side, "side");
        MfS.Companion companion = MfS.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            m13985getInstrumentOrderCancelResultCompleteDescriptionJxLJQgU = MfSSmithersKey.INSTANCE.m13985getInstrumentOrderCancelResultCompleteDescriptionJxLJQgU();
        } else if (i == 2) {
            m13985getInstrumentOrderCancelResultCompleteDescriptionJxLJQgU = MfSSmithersKey.INSTANCE.m13988getInstrumentOrderCancelResultRequestedDescriptionJxLJQgU();
        } else if (i == 3) {
            m13985getInstrumentOrderCancelResultCompleteDescriptionJxLJQgU = MfSSmithersKey.INSTANCE.m13987getInstrumentOrderCancelResultRejectedDescriptionJxLJQgU();
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            m13985getInstrumentOrderCancelResultCompleteDescriptionJxLJQgU = MfSSmithersKey.INSTANCE.m13984getInstrumentOrderCancelResultAcknowledgedDescriptionJxLJQgU();
        }
        return companion.m12700smithersCeaDx_A(m13985getInstrumentOrderCancelResultCompleteDescriptionJxLJQgU, new MfSParam(MfSParam.Key.Action.INSTANCE, side));
    }
}
