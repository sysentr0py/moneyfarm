package com.moneyfarm.sections.transferout.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.AnimationUtilsKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TransferOutResultStatus.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/transferout/model/TransferOutResultStatus;", "", "animation", "", "customAnimationParam", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "subLabelKey", "<init>", "(Ljava/lang/String;II[Lcom/moneyfarm/ds/LottieAnimationParam;Ljava/lang/String;Ljava/lang/String;)V", "getAnimation", "()I", "getCustomAnimationParam", "()[Lcom/moneyfarm/ds/LottieAnimationParam;", "[Lcom/moneyfarm/ds/LottieAnimationParam;", "Ljava/lang/String;", "Executed", "Rejected", "label", "", "getLabel", "()Ljava/lang/String;", "subtitle", "amountValue", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferOutResultStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransferOutResultStatus[] $VALUES;
    public static final TransferOutResultStatus Executed = new TransferOutResultStatus("Executed", 0, R.raw.ic_animated_confirmation, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackPositiveStrong, R.color.InterfaceFeedbackPositiveLightest), MfSSmithersKey.INSTANCE.m17559getTransferToWithdrawResultExecutedTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m17558getTransferToWithdrawResultExecutedSubtitleJxLJQgU());
    public static final TransferOutResultStatus Rejected = new TransferOutResultStatus("Rejected", 1, R.raw.ic_animated_error, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackNegativeStrong, R.color.InterfaceFeedbackNegativeLightest), MfSSmithersKey.INSTANCE.m17561getTransferToWithdrawResultRejectedTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m17560getTransferToWithdrawResultRejectedSubtitleJxLJQgU());
    private final int animation;
    private final LottieAnimationParam[] customAnimationParam;
    private final String labelKey;
    private final String subLabelKey;

    private static final /* synthetic */ TransferOutResultStatus[] $values() {
        return new TransferOutResultStatus[]{Executed, Rejected};
    }

    public static EnumEntries<TransferOutResultStatus> getEntries() {
        return $ENTRIES;
    }

    public static TransferOutResultStatus valueOf(String str) {
        return (TransferOutResultStatus) Enum.valueOf(TransferOutResultStatus.class, str);
    }

    public static TransferOutResultStatus[] values() {
        return (TransferOutResultStatus[]) $VALUES.clone();
    }

    private TransferOutResultStatus(String str, int i, int i2, LottieAnimationParam[] lottieAnimationParamArr, String str2, String str3) {
        this.animation = i2;
        this.customAnimationParam = lottieAnimationParamArr;
        this.labelKey = str2;
        this.subLabelKey = str3;
    }

    public final int getAnimation() {
        return this.animation;
    }

    public final LottieAnimationParam[] getCustomAnimationParam() {
        return this.customAnimationParam;
    }

    static {
        TransferOutResultStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final String getLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.labelKey, new MfSParam[0]);
    }

    public final String subtitle(double amountValue) {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.subLabelKey, new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, amountValue, false, false, (String) null, false, 30, (Object) null)));
    }
}
