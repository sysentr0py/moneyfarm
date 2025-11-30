package com.moneyfarm.sections.instrument.trading.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.AnimationUtilsKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InstrumentTradingResultUI.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B)\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingResultUI;", "Lcom/moneyfarm/sections/instrument/trading/model/BaseInstrument;", "", "animation", "", "customAnimationParam", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;II[Lcom/moneyfarm/ds/LottieAnimationParam;Ljava/lang/String;)V", "getAnimation", "()I", "getCustomAnimationParam", "()[Lcom/moneyfarm/ds/LottieAnimationParam;", "[Lcom/moneyfarm/ds/LottieAnimationParam;", "getLabelKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "Executed", "Pending", "Rejected", "Accepted", "label", "", "getLabel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingResultUI implements BaseInstrument {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InstrumentTradingResultUI[] $VALUES;
    private final int animation;
    private final LottieAnimationParam[] customAnimationParam;
    private final String labelKey;
    public static final InstrumentTradingResultUI Executed = new InstrumentTradingResultUI("Executed", 0, R.raw.ic_animated_confirmation, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackPositiveStrong, R.color.InterfaceFeedbackPositiveLightest), MfSSmithersKey.INSTANCE.m15400getPortfolioAssetsInstrumentTradingResultExecutedJxLJQgU());
    public static final InstrumentTradingResultUI Pending = new InstrumentTradingResultUI("Pending", 1, R.raw.ic_animated_confirmation, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackInfoStrong, R.color.InterfaceFeedbackInfoLightest), MfSSmithersKey.INSTANCE.m15408getPortfolioAssetsInstrumentTradingResultPendingJxLJQgU());
    public static final InstrumentTradingResultUI Rejected = new InstrumentTradingResultUI("Rejected", 2, R.raw.ic_animated_error, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackNegativeStrong, R.color.InterfaceFeedbackNegativeLightest), MfSSmithersKey.INSTANCE.m15421getPortfolioAssetsInstrumentTradingResultRejectedJxLJQgU());
    public static final InstrumentTradingResultUI Accepted = new InstrumentTradingResultUI("Accepted", 3, R.raw.ic_animated_confirmation, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackInfoStrong, R.color.InterfaceFeedbackInfoLightest), MfSSmithersKey.INSTANCE.m15395getPortfolioAssetsInstrumentTradingResultAcceptedJxLJQgU());

    private static final /* synthetic */ InstrumentTradingResultUI[] $values() {
        return new InstrumentTradingResultUI[]{Executed, Pending, Rejected, Accepted};
    }

    public static EnumEntries<InstrumentTradingResultUI> getEntries() {
        return $ENTRIES;
    }

    public static InstrumentTradingResultUI valueOf(String str) {
        return (InstrumentTradingResultUI) Enum.valueOf(InstrumentTradingResultUI.class, str);
    }

    public static InstrumentTradingResultUI[] values() {
        return (InstrumentTradingResultUI[]) $VALUES.clone();
    }

    private InstrumentTradingResultUI(String str, int i, int i2, LottieAnimationParam[] lottieAnimationParamArr, String str2) {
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

    /* renamed from: getLabelKey-JxLJQgU, reason: not valid java name and from getter */
    public final String getLabelKey() {
        return this.labelKey;
    }

    static {
        InstrumentTradingResultUI[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    @Override // com.moneyfarm.sections.instrument.trading.model.BaseInstrument
    public String getLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.labelKey, new MfSParam[0]);
    }
}
