package com.moneyfarm.sections.investiblecash.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderUiModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/models/HeaderUiModel;", "Lcom/moneyfarm/sections/investiblecash/models/AbsInvestibleCashUiModel;", "investibleCashLabel", "", "investibleCashValue", "availableCashLabel", "availableCashValue", "shareInvestingCashLabel", "shareInvestingCashValue", "addFundsCta", "Lcom/moneyfarm/ui/models/UiModelCta;", "privateMode", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/UiModelCta;Z)V", "getInvestibleCashLabel", "()Ljava/lang/String;", "getInvestibleCashValue", "getAvailableCashLabel", "getAvailableCashValue", "getShareInvestingCashLabel", "getShareInvestingCashValue", "getAddFundsCta", "()Lcom/moneyfarm/ui/models/UiModelCta;", "getPrivateMode", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class HeaderUiModel extends AbsInvestibleCashUiModel {
    public static final int $stable = 8;
    private final UiModelCta addFundsCta;
    private final String availableCashLabel;
    private final String availableCashValue;
    private final String investibleCashLabel;
    private final String investibleCashValue;
    private final boolean privateMode;
    private final String shareInvestingCashLabel;
    private final String shareInvestingCashValue;

    public static /* synthetic */ HeaderUiModel copy$default(HeaderUiModel headerUiModel, String str, String str2, String str3, String str4, String str5, String str6, UiModelCta uiModelCta, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = headerUiModel.investibleCashLabel;
        }
        if ((i & 2) != 0) {
            str2 = headerUiModel.investibleCashValue;
        }
        if ((i & 4) != 0) {
            str3 = headerUiModel.availableCashLabel;
        }
        if ((i & 8) != 0) {
            str4 = headerUiModel.availableCashValue;
        }
        if ((i & 16) != 0) {
            str5 = headerUiModel.shareInvestingCashLabel;
        }
        if ((i & 32) != 0) {
            str6 = headerUiModel.shareInvestingCashValue;
        }
        if ((i & 64) != 0) {
            uiModelCta = headerUiModel.addFundsCta;
        }
        if ((i & 128) != 0) {
            z = headerUiModel.privateMode;
        }
        UiModelCta uiModelCta2 = uiModelCta;
        boolean z2 = z;
        String str7 = str5;
        String str8 = str6;
        return headerUiModel.copy(str, str2, str3, str4, str7, str8, uiModelCta2, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getInvestibleCashLabel() {
        return this.investibleCashLabel;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInvestibleCashValue() {
        return this.investibleCashValue;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAvailableCashLabel() {
        return this.availableCashLabel;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAvailableCashValue() {
        return this.availableCashValue;
    }

    /* renamed from: component5, reason: from getter */
    public final String getShareInvestingCashLabel() {
        return this.shareInvestingCashLabel;
    }

    /* renamed from: component6, reason: from getter */
    public final String getShareInvestingCashValue() {
        return this.shareInvestingCashValue;
    }

    /* renamed from: component7, reason: from getter */
    public final UiModelCta getAddFundsCta() {
        return this.addFundsCta;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getPrivateMode() {
        return this.privateMode;
    }

    public final HeaderUiModel copy(String investibleCashLabel, String investibleCashValue, String availableCashLabel, String availableCashValue, String shareInvestingCashLabel, String shareInvestingCashValue, UiModelCta addFundsCta, boolean privateMode) {
        Intrinsics.checkNotNullParameter(investibleCashLabel, "investibleCashLabel");
        Intrinsics.checkNotNullParameter(investibleCashValue, "investibleCashValue");
        Intrinsics.checkNotNullParameter(availableCashLabel, "availableCashLabel");
        Intrinsics.checkNotNullParameter(availableCashValue, "availableCashValue");
        Intrinsics.checkNotNullParameter(shareInvestingCashLabel, "shareInvestingCashLabel");
        Intrinsics.checkNotNullParameter(shareInvestingCashValue, "shareInvestingCashValue");
        Intrinsics.checkNotNullParameter(addFundsCta, "addFundsCta");
        return new HeaderUiModel(investibleCashLabel, investibleCashValue, availableCashLabel, availableCashValue, shareInvestingCashLabel, shareInvestingCashValue, addFundsCta, privateMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderUiModel)) {
            return false;
        }
        HeaderUiModel headerUiModel = (HeaderUiModel) other;
        return Intrinsics.areEqual(this.investibleCashLabel, headerUiModel.investibleCashLabel) && Intrinsics.areEqual(this.investibleCashValue, headerUiModel.investibleCashValue) && Intrinsics.areEqual(this.availableCashLabel, headerUiModel.availableCashLabel) && Intrinsics.areEqual(this.availableCashValue, headerUiModel.availableCashValue) && Intrinsics.areEqual(this.shareInvestingCashLabel, headerUiModel.shareInvestingCashLabel) && Intrinsics.areEqual(this.shareInvestingCashValue, headerUiModel.shareInvestingCashValue) && Intrinsics.areEqual(this.addFundsCta, headerUiModel.addFundsCta) && this.privateMode == headerUiModel.privateMode;
    }

    public int hashCode() {
        return (((((((((((((this.investibleCashLabel.hashCode() * 31) + this.investibleCashValue.hashCode()) * 31) + this.availableCashLabel.hashCode()) * 31) + this.availableCashValue.hashCode()) * 31) + this.shareInvestingCashLabel.hashCode()) * 31) + this.shareInvestingCashValue.hashCode()) * 31) + this.addFundsCta.hashCode()) * 31) + Boolean.hashCode(this.privateMode);
    }

    public String toString() {
        return "HeaderUiModel(investibleCashLabel=" + this.investibleCashLabel + ", investibleCashValue=" + this.investibleCashValue + ", availableCashLabel=" + this.availableCashLabel + ", availableCashValue=" + this.availableCashValue + ", shareInvestingCashLabel=" + this.shareInvestingCashLabel + ", shareInvestingCashValue=" + this.shareInvestingCashValue + ", addFundsCta=" + this.addFundsCta + ", privateMode=" + this.privateMode + ")";
    }

    public final String getInvestibleCashLabel() {
        return this.investibleCashLabel;
    }

    public final String getInvestibleCashValue() {
        return this.investibleCashValue;
    }

    public final String getAvailableCashLabel() {
        return this.availableCashLabel;
    }

    public final String getAvailableCashValue() {
        return this.availableCashValue;
    }

    public final String getShareInvestingCashLabel() {
        return this.shareInvestingCashLabel;
    }

    public final String getShareInvestingCashValue() {
        return this.shareInvestingCashValue;
    }

    public final UiModelCta getAddFundsCta() {
        return this.addFundsCta;
    }

    public final boolean getPrivateMode() {
        return this.privateMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderUiModel(String investibleCashLabel, String investibleCashValue, String availableCashLabel, String availableCashValue, String shareInvestingCashLabel, String shareInvestingCashValue, UiModelCta addFundsCta, boolean z) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(investibleCashLabel, "investibleCashLabel");
        Intrinsics.checkNotNullParameter(investibleCashValue, "investibleCashValue");
        Intrinsics.checkNotNullParameter(availableCashLabel, "availableCashLabel");
        Intrinsics.checkNotNullParameter(availableCashValue, "availableCashValue");
        Intrinsics.checkNotNullParameter(shareInvestingCashLabel, "shareInvestingCashLabel");
        Intrinsics.checkNotNullParameter(shareInvestingCashValue, "shareInvestingCashValue");
        Intrinsics.checkNotNullParameter(addFundsCta, "addFundsCta");
        this.investibleCashLabel = investibleCashLabel;
        this.investibleCashValue = investibleCashValue;
        this.availableCashLabel = availableCashLabel;
        this.availableCashValue = availableCashValue;
        this.shareInvestingCashLabel = shareInvestingCashLabel;
        this.shareInvestingCashValue = shareInvestingCashValue;
        this.addFundsCta = addFundsCta;
        this.privateMode = z;
    }
}
