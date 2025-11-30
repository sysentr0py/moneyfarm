package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.model.EtpAlert;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingInputTypeUI;
import com.moneyfarm.sections.instrument.trading.model.MarketAlertModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.InputNumericField;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailTradingState.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b4\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0006QRSTUVB¡\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010>\u001a\u00020\u000bHÆ\u0003J\t\u0010?\u001a\u00020\rHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0010HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010D\u001a\u00020\u0015HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u001aHÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u001aHÆ\u0003JÅ\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001aHÆ\u0001J\u0013\u0010L\u001a\u00020\u001a2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020OHÖ\u0001J\t\u0010P\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u001b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"R\u0011\u0010\u001c\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b9\u00107¨\u0006W"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState;", "", "toolbar", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ToolbarState;", "recurringPlanHeaderMessage", "", "marketAlertModel", "Lcom/moneyfarm/sections/instrument/trading/model/MarketAlertModel;", "etpAlert", "Lcom/moneyfarm/sections/instrument/trading/model/EtpAlert;", "instrumentHeading", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$InstrumentHeading;", "segmentTradingMode", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$SegmentTradingMode;", "minimumText", "availableCash", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ShimmerTextWithIcon;", "estimate", "errorAlert", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ErrorModel;", "inputField", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$InputField;", "limitOrderPriceSelectorText", "limitOrderExpirySelectorText", "buySellMaxLabel", "buySellMaxEnabled", "", "sendLabel", "sendEnabled", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ToolbarState;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/trading/model/MarketAlertModel;Lcom/moneyfarm/sections/instrument/trading/model/EtpAlert;Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$InstrumentHeading;Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$SegmentTradingMode;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ShimmerTextWithIcon;Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ShimmerTextWithIcon;Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ErrorModel;Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$InputField;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V", "getToolbar", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ToolbarState;", "getRecurringPlanHeaderMessage", "()Ljava/lang/String;", "getMarketAlertModel", "()Lcom/moneyfarm/sections/instrument/trading/model/MarketAlertModel;", "getEtpAlert", "()Lcom/moneyfarm/sections/instrument/trading/model/EtpAlert;", "getInstrumentHeading", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$InstrumentHeading;", "getSegmentTradingMode", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$SegmentTradingMode;", "getMinimumText", "getAvailableCash", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ShimmerTextWithIcon;", "getEstimate", "getErrorAlert", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ErrorModel;", "getInputField", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$InputField;", "getLimitOrderPriceSelectorText", "getLimitOrderExpirySelectorText", "getBuySellMaxLabel", "getBuySellMaxEnabled", "()Z", "getSendLabel", "getSendEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "ToolbarState", "SegmentTradingMode", "InstrumentHeading", "ShimmerTextWithIcon", "InputField", "ErrorModel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class InstrumentTradingUiState {
    public static final int $stable = 8;
    private final ShimmerTextWithIcon availableCash;
    private final boolean buySellMaxEnabled;
    private final String buySellMaxLabel;
    private final ErrorModel errorAlert;
    private final ShimmerTextWithIcon estimate;
    private final EtpAlert etpAlert;
    private final InputField inputField;
    private final InstrumentHeading instrumentHeading;
    private final String limitOrderExpirySelectorText;
    private final String limitOrderPriceSelectorText;
    private final MarketAlertModel marketAlertModel;
    private final String minimumText;
    private final String recurringPlanHeaderMessage;
    private final SegmentTradingMode segmentTradingMode;
    private final boolean sendEnabled;
    private final String sendLabel;
    private final ToolbarState toolbar;

    public static /* synthetic */ InstrumentTradingUiState copy$default(InstrumentTradingUiState instrumentTradingUiState, ToolbarState toolbarState, String str, MarketAlertModel marketAlertModel, EtpAlert etpAlert, InstrumentHeading instrumentHeading, SegmentTradingMode segmentTradingMode, String str2, ShimmerTextWithIcon shimmerTextWithIcon, ShimmerTextWithIcon shimmerTextWithIcon2, ErrorModel errorModel, InputField inputField, String str3, String str4, String str5, boolean z, String str6, boolean z2, int i, Object obj) {
        boolean z3;
        String str7;
        ToolbarState toolbarState2;
        InstrumentTradingUiState instrumentTradingUiState2;
        boolean z4;
        String str8;
        MarketAlertModel marketAlertModel2;
        EtpAlert etpAlert2;
        InstrumentHeading instrumentHeading2;
        SegmentTradingMode segmentTradingMode2;
        String str9;
        ShimmerTextWithIcon shimmerTextWithIcon3;
        ShimmerTextWithIcon shimmerTextWithIcon4;
        ErrorModel errorModel2;
        InputField inputField2;
        String str10;
        String str11;
        String str12;
        ToolbarState toolbarState3 = (i & 1) != 0 ? instrumentTradingUiState.toolbar : toolbarState;
        String str13 = (i & 2) != 0 ? instrumentTradingUiState.recurringPlanHeaderMessage : str;
        MarketAlertModel marketAlertModel3 = (i & 4) != 0 ? instrumentTradingUiState.marketAlertModel : marketAlertModel;
        EtpAlert etpAlert3 = (i & 8) != 0 ? instrumentTradingUiState.etpAlert : etpAlert;
        InstrumentHeading instrumentHeading3 = (i & 16) != 0 ? instrumentTradingUiState.instrumentHeading : instrumentHeading;
        SegmentTradingMode segmentTradingMode3 = (i & 32) != 0 ? instrumentTradingUiState.segmentTradingMode : segmentTradingMode;
        String str14 = (i & 64) != 0 ? instrumentTradingUiState.minimumText : str2;
        ShimmerTextWithIcon shimmerTextWithIcon5 = (i & 128) != 0 ? instrumentTradingUiState.availableCash : shimmerTextWithIcon;
        ShimmerTextWithIcon shimmerTextWithIcon6 = (i & 256) != 0 ? instrumentTradingUiState.estimate : shimmerTextWithIcon2;
        ErrorModel errorModel3 = (i & 512) != 0 ? instrumentTradingUiState.errorAlert : errorModel;
        InputField inputField3 = (i & 1024) != 0 ? instrumentTradingUiState.inputField : inputField;
        String str15 = (i & 2048) != 0 ? instrumentTradingUiState.limitOrderPriceSelectorText : str3;
        String str16 = (i & 4096) != 0 ? instrumentTradingUiState.limitOrderExpirySelectorText : str4;
        String str17 = (i & 8192) != 0 ? instrumentTradingUiState.buySellMaxLabel : str5;
        ToolbarState toolbarState4 = toolbarState3;
        boolean z5 = (i & 16384) != 0 ? instrumentTradingUiState.buySellMaxEnabled : z;
        String str18 = (i & 32768) != 0 ? instrumentTradingUiState.sendLabel : str6;
        if ((i & 65536) != 0) {
            str7 = str18;
            z3 = instrumentTradingUiState.sendEnabled;
            z4 = z5;
            str8 = str13;
            marketAlertModel2 = marketAlertModel3;
            etpAlert2 = etpAlert3;
            instrumentHeading2 = instrumentHeading3;
            segmentTradingMode2 = segmentTradingMode3;
            str9 = str14;
            shimmerTextWithIcon3 = shimmerTextWithIcon5;
            shimmerTextWithIcon4 = shimmerTextWithIcon6;
            errorModel2 = errorModel3;
            inputField2 = inputField3;
            str10 = str15;
            str11 = str16;
            str12 = str17;
            toolbarState2 = toolbarState4;
            instrumentTradingUiState2 = instrumentTradingUiState;
        } else {
            z3 = z2;
            str7 = str18;
            toolbarState2 = toolbarState4;
            instrumentTradingUiState2 = instrumentTradingUiState;
            z4 = z5;
            str8 = str13;
            marketAlertModel2 = marketAlertModel3;
            etpAlert2 = etpAlert3;
            instrumentHeading2 = instrumentHeading3;
            segmentTradingMode2 = segmentTradingMode3;
            str9 = str14;
            shimmerTextWithIcon3 = shimmerTextWithIcon5;
            shimmerTextWithIcon4 = shimmerTextWithIcon6;
            errorModel2 = errorModel3;
            inputField2 = inputField3;
            str10 = str15;
            str11 = str16;
            str12 = str17;
        }
        return instrumentTradingUiState2.copy(toolbarState2, str8, marketAlertModel2, etpAlert2, instrumentHeading2, segmentTradingMode2, str9, shimmerTextWithIcon3, shimmerTextWithIcon4, errorModel2, inputField2, str10, str11, str12, z4, str7, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final ToolbarState getToolbar() {
        return this.toolbar;
    }

    /* renamed from: component10, reason: from getter */
    public final ErrorModel getErrorAlert() {
        return this.errorAlert;
    }

    /* renamed from: component11, reason: from getter */
    public final InputField getInputField() {
        return this.inputField;
    }

    /* renamed from: component12, reason: from getter */
    public final String getLimitOrderPriceSelectorText() {
        return this.limitOrderPriceSelectorText;
    }

    /* renamed from: component13, reason: from getter */
    public final String getLimitOrderExpirySelectorText() {
        return this.limitOrderExpirySelectorText;
    }

    /* renamed from: component14, reason: from getter */
    public final String getBuySellMaxLabel() {
        return this.buySellMaxLabel;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getBuySellMaxEnabled() {
        return this.buySellMaxEnabled;
    }

    /* renamed from: component16, reason: from getter */
    public final String getSendLabel() {
        return this.sendLabel;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getSendEnabled() {
        return this.sendEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRecurringPlanHeaderMessage() {
        return this.recurringPlanHeaderMessage;
    }

    /* renamed from: component3, reason: from getter */
    public final MarketAlertModel getMarketAlertModel() {
        return this.marketAlertModel;
    }

    /* renamed from: component4, reason: from getter */
    public final EtpAlert getEtpAlert() {
        return this.etpAlert;
    }

    /* renamed from: component5, reason: from getter */
    public final InstrumentHeading getInstrumentHeading() {
        return this.instrumentHeading;
    }

    /* renamed from: component6, reason: from getter */
    public final SegmentTradingMode getSegmentTradingMode() {
        return this.segmentTradingMode;
    }

    /* renamed from: component7, reason: from getter */
    public final String getMinimumText() {
        return this.minimumText;
    }

    /* renamed from: component8, reason: from getter */
    public final ShimmerTextWithIcon getAvailableCash() {
        return this.availableCash;
    }

    /* renamed from: component9, reason: from getter */
    public final ShimmerTextWithIcon getEstimate() {
        return this.estimate;
    }

    public final InstrumentTradingUiState copy(ToolbarState toolbar, String recurringPlanHeaderMessage, MarketAlertModel marketAlertModel, EtpAlert etpAlert, InstrumentHeading instrumentHeading, SegmentTradingMode segmentTradingMode, String minimumText, ShimmerTextWithIcon availableCash, ShimmerTextWithIcon estimate, ErrorModel errorAlert, InputField inputField, String limitOrderPriceSelectorText, String limitOrderExpirySelectorText, String buySellMaxLabel, boolean buySellMaxEnabled, String sendLabel, boolean sendEnabled) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(instrumentHeading, "instrumentHeading");
        Intrinsics.checkNotNullParameter(segmentTradingMode, "segmentTradingMode");
        Intrinsics.checkNotNullParameter(availableCash, "availableCash");
        Intrinsics.checkNotNullParameter(inputField, "inputField");
        Intrinsics.checkNotNullParameter(sendLabel, "sendLabel");
        return new InstrumentTradingUiState(toolbar, recurringPlanHeaderMessage, marketAlertModel, etpAlert, instrumentHeading, segmentTradingMode, minimumText, availableCash, estimate, errorAlert, inputField, limitOrderPriceSelectorText, limitOrderExpirySelectorText, buySellMaxLabel, buySellMaxEnabled, sendLabel, sendEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTradingUiState)) {
            return false;
        }
        InstrumentTradingUiState instrumentTradingUiState = (InstrumentTradingUiState) other;
        return Intrinsics.areEqual(this.toolbar, instrumentTradingUiState.toolbar) && Intrinsics.areEqual(this.recurringPlanHeaderMessage, instrumentTradingUiState.recurringPlanHeaderMessage) && Intrinsics.areEqual(this.marketAlertModel, instrumentTradingUiState.marketAlertModel) && Intrinsics.areEqual(this.etpAlert, instrumentTradingUiState.etpAlert) && Intrinsics.areEqual(this.instrumentHeading, instrumentTradingUiState.instrumentHeading) && Intrinsics.areEqual(this.segmentTradingMode, instrumentTradingUiState.segmentTradingMode) && Intrinsics.areEqual(this.minimumText, instrumentTradingUiState.minimumText) && Intrinsics.areEqual(this.availableCash, instrumentTradingUiState.availableCash) && Intrinsics.areEqual(this.estimate, instrumentTradingUiState.estimate) && Intrinsics.areEqual(this.errorAlert, instrumentTradingUiState.errorAlert) && Intrinsics.areEqual(this.inputField, instrumentTradingUiState.inputField) && Intrinsics.areEqual(this.limitOrderPriceSelectorText, instrumentTradingUiState.limitOrderPriceSelectorText) && Intrinsics.areEqual(this.limitOrderExpirySelectorText, instrumentTradingUiState.limitOrderExpirySelectorText) && Intrinsics.areEqual(this.buySellMaxLabel, instrumentTradingUiState.buySellMaxLabel) && this.buySellMaxEnabled == instrumentTradingUiState.buySellMaxEnabled && Intrinsics.areEqual(this.sendLabel, instrumentTradingUiState.sendLabel) && this.sendEnabled == instrumentTradingUiState.sendEnabled;
    }

    public int hashCode() {
        int hashCode = this.toolbar.hashCode() * 31;
        String str = this.recurringPlanHeaderMessage;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        MarketAlertModel marketAlertModel = this.marketAlertModel;
        int hashCode3 = (hashCode2 + (marketAlertModel == null ? 0 : marketAlertModel.hashCode())) * 31;
        EtpAlert etpAlert = this.etpAlert;
        int hashCode4 = (((((hashCode3 + (etpAlert == null ? 0 : etpAlert.hashCode())) * 31) + this.instrumentHeading.hashCode()) * 31) + this.segmentTradingMode.hashCode()) * 31;
        String str2 = this.minimumText;
        int hashCode5 = (((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.availableCash.hashCode()) * 31;
        ShimmerTextWithIcon shimmerTextWithIcon = this.estimate;
        int hashCode6 = (hashCode5 + (shimmerTextWithIcon == null ? 0 : shimmerTextWithIcon.hashCode())) * 31;
        ErrorModel errorModel = this.errorAlert;
        int hashCode7 = (((hashCode6 + (errorModel == null ? 0 : errorModel.hashCode())) * 31) + this.inputField.hashCode()) * 31;
        String str3 = this.limitOrderPriceSelectorText;
        int hashCode8 = (hashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.limitOrderExpirySelectorText;
        int hashCode9 = (hashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.buySellMaxLabel;
        return ((((((hashCode9 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.buySellMaxEnabled)) * 31) + this.sendLabel.hashCode()) * 31) + Boolean.hashCode(this.sendEnabled);
    }

    public String toString() {
        return "InstrumentTradingUiState(toolbar=" + this.toolbar + ", recurringPlanHeaderMessage=" + this.recurringPlanHeaderMessage + ", marketAlertModel=" + this.marketAlertModel + ", etpAlert=" + this.etpAlert + ", instrumentHeading=" + this.instrumentHeading + ", segmentTradingMode=" + this.segmentTradingMode + ", minimumText=" + this.minimumText + ", availableCash=" + this.availableCash + ", estimate=" + this.estimate + ", errorAlert=" + this.errorAlert + ", inputField=" + this.inputField + ", limitOrderPriceSelectorText=" + this.limitOrderPriceSelectorText + ", limitOrderExpirySelectorText=" + this.limitOrderExpirySelectorText + ", buySellMaxLabel=" + this.buySellMaxLabel + ", buySellMaxEnabled=" + this.buySellMaxEnabled + ", sendLabel=" + this.sendLabel + ", sendEnabled=" + this.sendEnabled + ")";
    }

    public InstrumentTradingUiState(ToolbarState toolbar, String str, MarketAlertModel marketAlertModel, EtpAlert etpAlert, InstrumentHeading instrumentHeading, SegmentTradingMode segmentTradingMode, String str2, ShimmerTextWithIcon availableCash, ShimmerTextWithIcon shimmerTextWithIcon, ErrorModel errorModel, InputField inputField, String str3, String str4, String str5, boolean z, String sendLabel, boolean z2) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(instrumentHeading, "instrumentHeading");
        Intrinsics.checkNotNullParameter(segmentTradingMode, "segmentTradingMode");
        Intrinsics.checkNotNullParameter(availableCash, "availableCash");
        Intrinsics.checkNotNullParameter(inputField, "inputField");
        Intrinsics.checkNotNullParameter(sendLabel, "sendLabel");
        this.toolbar = toolbar;
        this.recurringPlanHeaderMessage = str;
        this.marketAlertModel = marketAlertModel;
        this.etpAlert = etpAlert;
        this.instrumentHeading = instrumentHeading;
        this.segmentTradingMode = segmentTradingMode;
        this.minimumText = str2;
        this.availableCash = availableCash;
        this.estimate = shimmerTextWithIcon;
        this.errorAlert = errorModel;
        this.inputField = inputField;
        this.limitOrderPriceSelectorText = str3;
        this.limitOrderExpirySelectorText = str4;
        this.buySellMaxLabel = str5;
        this.buySellMaxEnabled = z;
        this.sendLabel = sendLabel;
        this.sendEnabled = z2;
    }

    public final ToolbarState getToolbar() {
        return this.toolbar;
    }

    public final String getRecurringPlanHeaderMessage() {
        return this.recurringPlanHeaderMessage;
    }

    public final MarketAlertModel getMarketAlertModel() {
        return this.marketAlertModel;
    }

    public final EtpAlert getEtpAlert() {
        return this.etpAlert;
    }

    public final InstrumentHeading getInstrumentHeading() {
        return this.instrumentHeading;
    }

    public final SegmentTradingMode getSegmentTradingMode() {
        return this.segmentTradingMode;
    }

    public final String getMinimumText() {
        return this.minimumText;
    }

    public final ShimmerTextWithIcon getAvailableCash() {
        return this.availableCash;
    }

    public final ShimmerTextWithIcon getEstimate() {
        return this.estimate;
    }

    public final ErrorModel getErrorAlert() {
        return this.errorAlert;
    }

    public final InputField getInputField() {
        return this.inputField;
    }

    public final String getLimitOrderPriceSelectorText() {
        return this.limitOrderPriceSelectorText;
    }

    public final String getLimitOrderExpirySelectorText() {
        return this.limitOrderExpirySelectorText;
    }

    public final String getBuySellMaxLabel() {
        return this.buySellMaxLabel;
    }

    public final boolean getBuySellMaxEnabled() {
        return this.buySellMaxEnabled;
    }

    public final String getSendLabel() {
        return this.sendLabel;
    }

    public final boolean getSendEnabled() {
        return this.sendEnabled;
    }

    /* compiled from: InstrumentDetailTradingState.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0004\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ToolbarState;", "", "title", "", "isToolbarWithCta", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getTitle", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ToolbarState;", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ToolbarState {
        public static final int $stable = 0;
        private final Boolean isToolbarWithCta;
        private final String title;

        public static /* synthetic */ ToolbarState copy$default(ToolbarState toolbarState, String str, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toolbarState.title;
            }
            if ((i & 2) != 0) {
                bool = toolbarState.isToolbarWithCta;
            }
            return toolbarState.copy(str, bool);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final Boolean getIsToolbarWithCta() {
            return this.isToolbarWithCta;
        }

        public final ToolbarState copy(String title, Boolean isToolbarWithCta) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new ToolbarState(title, isToolbarWithCta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolbarState)) {
                return false;
            }
            ToolbarState toolbarState = (ToolbarState) other;
            return Intrinsics.areEqual(this.title, toolbarState.title) && Intrinsics.areEqual(this.isToolbarWithCta, toolbarState.isToolbarWithCta);
        }

        public int hashCode() {
            int hashCode = this.title.hashCode() * 31;
            Boolean bool = this.isToolbarWithCta;
            return hashCode + (bool == null ? 0 : bool.hashCode());
        }

        public String toString() {
            return "ToolbarState(title=" + this.title + ", isToolbarWithCta=" + this.isToolbarWithCta + ")";
        }

        public ToolbarState(String title, Boolean bool) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            this.isToolbarWithCta = bool;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Boolean isToolbarWithCta() {
            return this.isToolbarWithCta;
        }
    }

    /* compiled from: InstrumentDetailTradingState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\tHÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$SegmentTradingMode;", "", "selected", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "available", "", "Lkotlin/Pair;", "", "isVisible", "", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;Ljava/util/List;Z)V", "getSelected", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "getAvailable", "()Ljava/util/List;", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SegmentTradingMode {
        public static final int $stable = 8;
        private final List<Pair<InstrumentTradingInputTypeUI, String>> available;
        private final boolean isVisible;
        private final InstrumentTradingInputTypeUI selected;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SegmentTradingMode copy$default(SegmentTradingMode segmentTradingMode, InstrumentTradingInputTypeUI instrumentTradingInputTypeUI, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                instrumentTradingInputTypeUI = segmentTradingMode.selected;
            }
            if ((i & 2) != 0) {
                list = segmentTradingMode.available;
            }
            if ((i & 4) != 0) {
                z = segmentTradingMode.isVisible;
            }
            return segmentTradingMode.copy(instrumentTradingInputTypeUI, list, z);
        }

        /* renamed from: component1, reason: from getter */
        public final InstrumentTradingInputTypeUI getSelected() {
            return this.selected;
        }

        public final List<Pair<InstrumentTradingInputTypeUI, String>> component2() {
            return this.available;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsVisible() {
            return this.isVisible;
        }

        public final SegmentTradingMode copy(InstrumentTradingInputTypeUI selected, List<? extends Pair<? extends InstrumentTradingInputTypeUI, String>> available, boolean isVisible) {
            Intrinsics.checkNotNullParameter(selected, "selected");
            Intrinsics.checkNotNullParameter(available, "available");
            return new SegmentTradingMode(selected, available, isVisible);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SegmentTradingMode)) {
                return false;
            }
            SegmentTradingMode segmentTradingMode = (SegmentTradingMode) other;
            return this.selected == segmentTradingMode.selected && Intrinsics.areEqual(this.available, segmentTradingMode.available) && this.isVisible == segmentTradingMode.isVisible;
        }

        public int hashCode() {
            return (((this.selected.hashCode() * 31) + this.available.hashCode()) * 31) + Boolean.hashCode(this.isVisible);
        }

        public String toString() {
            return "SegmentTradingMode(selected=" + this.selected + ", available=" + this.available + ", isVisible=" + this.isVisible + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SegmentTradingMode(InstrumentTradingInputTypeUI selected, List<? extends Pair<? extends InstrumentTradingInputTypeUI, String>> available, boolean z) {
            Intrinsics.checkNotNullParameter(selected, "selected");
            Intrinsics.checkNotNullParameter(available, "available");
            this.selected = selected;
            this.available = available;
            this.isVisible = z;
        }

        public final List<Pair<InstrumentTradingInputTypeUI, String>> getAvailable() {
            return this.available;
        }

        public final InstrumentTradingInputTypeUI getSelected() {
            return this.selected;
        }

        public final boolean isVisible() {
            return this.isVisible;
        }
    }

    /* compiled from: InstrumentDetailTradingState.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$InstrumentHeading;", "", "name", "", "description", "logoUrl", "logoPlaceholderRes", "", "fxRate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDescription", "getLogoUrl", "getLogoPlaceholderRes", "()I", "getFxRate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InstrumentHeading {
        public static final int $stable = 0;
        private final String description;
        private final String fxRate;
        private final int logoPlaceholderRes;
        private final String logoUrl;
        private final String name;

        public static /* synthetic */ InstrumentHeading copy$default(InstrumentHeading instrumentHeading, String str, String str2, String str3, int i, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = instrumentHeading.name;
            }
            if ((i2 & 2) != 0) {
                str2 = instrumentHeading.description;
            }
            if ((i2 & 4) != 0) {
                str3 = instrumentHeading.logoUrl;
            }
            if ((i2 & 8) != 0) {
                i = instrumentHeading.logoPlaceholderRes;
            }
            if ((i2 & 16) != 0) {
                str4 = instrumentHeading.fxRate;
            }
            String str5 = str4;
            String str6 = str3;
            return instrumentHeading.copy(str, str2, str6, i, str5);
        }

        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: component3, reason: from getter */
        public final String getLogoUrl() {
            return this.logoUrl;
        }

        /* renamed from: component4, reason: from getter */
        public final int getLogoPlaceholderRes() {
            return this.logoPlaceholderRes;
        }

        /* renamed from: component5, reason: from getter */
        public final String getFxRate() {
            return this.fxRate;
        }

        public final InstrumentHeading copy(String name, String description, String logoUrl, int logoPlaceholderRes, String fxRate) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            return new InstrumentHeading(name, description, logoUrl, logoPlaceholderRes, fxRate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstrumentHeading)) {
                return false;
            }
            InstrumentHeading instrumentHeading = (InstrumentHeading) other;
            return Intrinsics.areEqual(this.name, instrumentHeading.name) && Intrinsics.areEqual(this.description, instrumentHeading.description) && Intrinsics.areEqual(this.logoUrl, instrumentHeading.logoUrl) && this.logoPlaceholderRes == instrumentHeading.logoPlaceholderRes && Intrinsics.areEqual(this.fxRate, instrumentHeading.fxRate);
        }

        public int hashCode() {
            int hashCode = ((this.name.hashCode() * 31) + this.description.hashCode()) * 31;
            String str = this.logoUrl;
            int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.logoPlaceholderRes)) * 31;
            String str2 = this.fxRate;
            return hashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "InstrumentHeading(name=" + this.name + ", description=" + this.description + ", logoUrl=" + this.logoUrl + ", logoPlaceholderRes=" + this.logoPlaceholderRes + ", fxRate=" + this.fxRate + ")";
        }

        public InstrumentHeading(String name, String description, String str, int i, String str2) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            this.name = name;
            this.description = description;
            this.logoUrl = str;
            this.logoPlaceholderRes = i;
            this.fxRate = str2;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getFxRate() {
            return this.fxRate;
        }

        public final int getLogoPlaceholderRes() {
            return this.logoPlaceholderRes;
        }

        public final String getLogoUrl() {
            return this.logoUrl;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* compiled from: InstrumentDetailTradingState.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ShimmerTextWithIcon;", "", "label", "", "isLoading", "", "hasIcon", "<init>", "(Ljava/lang/String;ZZ)V", "getLabel", "()Ljava/lang/String;", "()Z", "getHasIcon", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ShimmerTextWithIcon {
        public static final int $stable = 0;
        private final boolean hasIcon;
        private final boolean isLoading;
        private final String label;

        public static /* synthetic */ ShimmerTextWithIcon copy$default(ShimmerTextWithIcon shimmerTextWithIcon, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shimmerTextWithIcon.label;
            }
            if ((i & 2) != 0) {
                z = shimmerTextWithIcon.isLoading;
            }
            if ((i & 4) != 0) {
                z2 = shimmerTextWithIcon.hasIcon;
            }
            return shimmerTextWithIcon.copy(str, z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getHasIcon() {
            return this.hasIcon;
        }

        public final ShimmerTextWithIcon copy(String label, boolean isLoading, boolean hasIcon) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new ShimmerTextWithIcon(label, isLoading, hasIcon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShimmerTextWithIcon)) {
                return false;
            }
            ShimmerTextWithIcon shimmerTextWithIcon = (ShimmerTextWithIcon) other;
            return Intrinsics.areEqual(this.label, shimmerTextWithIcon.label) && this.isLoading == shimmerTextWithIcon.isLoading && this.hasIcon == shimmerTextWithIcon.hasIcon;
        }

        public int hashCode() {
            return (((this.label.hashCode() * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.hasIcon);
        }

        public String toString() {
            return "ShimmerTextWithIcon(label=" + this.label + ", isLoading=" + this.isLoading + ", hasIcon=" + this.hasIcon + ")";
        }

        public ShimmerTextWithIcon(String label, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.isLoading = z;
            this.hasIcon = z2;
        }

        public final boolean getHasIcon() {
            return this.hasIcon;
        }

        public final String getLabel() {
            return this.label;
        }

        public final boolean isLoading() {
            return this.isLoading;
        }
    }

    /* compiled from: InstrumentDetailTradingState.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$InputField;", "", "inputLabel", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "quantity", "amountInputSpec", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;", "quantityInputSpec", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;)V", "getInputLabel", "()Ljava/lang/String;", "getAmount", "()Ljava/math/BigDecimal;", "getQuantity", "getAmountInputSpec", "()Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;", "getQuantityInputSpec", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InputField {
        public static final int $stable = 8;
        private final BigDecimal amount;
        private final InputNumericField.InputFieldSpec amountInputSpec;
        private final String inputLabel;
        private final BigDecimal quantity;
        private final InputNumericField.InputFieldSpec quantityInputSpec;

        public static /* synthetic */ InputField copy$default(InputField inputField, String str, BigDecimal bigDecimal, BigDecimal bigDecimal2, InputNumericField.InputFieldSpec inputFieldSpec, InputNumericField.InputFieldSpec inputFieldSpec2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = inputField.inputLabel;
            }
            if ((i & 2) != 0) {
                bigDecimal = inputField.amount;
            }
            if ((i & 4) != 0) {
                bigDecimal2 = inputField.quantity;
            }
            if ((i & 8) != 0) {
                inputFieldSpec = inputField.amountInputSpec;
            }
            if ((i & 16) != 0) {
                inputFieldSpec2 = inputField.quantityInputSpec;
            }
            InputNumericField.InputFieldSpec inputFieldSpec3 = inputFieldSpec2;
            BigDecimal bigDecimal3 = bigDecimal2;
            return inputField.copy(str, bigDecimal, bigDecimal3, inputFieldSpec, inputFieldSpec3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInputLabel() {
            return this.inputLabel;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getQuantity() {
            return this.quantity;
        }

        /* renamed from: component4, reason: from getter */
        public final InputNumericField.InputFieldSpec getAmountInputSpec() {
            return this.amountInputSpec;
        }

        /* renamed from: component5, reason: from getter */
        public final InputNumericField.InputFieldSpec getQuantityInputSpec() {
            return this.quantityInputSpec;
        }

        public final InputField copy(String inputLabel, BigDecimal amount, BigDecimal quantity, InputNumericField.InputFieldSpec amountInputSpec, InputNumericField.InputFieldSpec quantityInputSpec) {
            Intrinsics.checkNotNullParameter(inputLabel, "inputLabel");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(amountInputSpec, "amountInputSpec");
            Intrinsics.checkNotNullParameter(quantityInputSpec, "quantityInputSpec");
            return new InputField(inputLabel, amount, quantity, amountInputSpec, quantityInputSpec);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InputField)) {
                return false;
            }
            InputField inputField = (InputField) other;
            return Intrinsics.areEqual(this.inputLabel, inputField.inputLabel) && Intrinsics.areEqual(this.amount, inputField.amount) && Intrinsics.areEqual(this.quantity, inputField.quantity) && Intrinsics.areEqual(this.amountInputSpec, inputField.amountInputSpec) && Intrinsics.areEqual(this.quantityInputSpec, inputField.quantityInputSpec);
        }

        public int hashCode() {
            return (((((((this.inputLabel.hashCode() * 31) + this.amount.hashCode()) * 31) + this.quantity.hashCode()) * 31) + this.amountInputSpec.hashCode()) * 31) + this.quantityInputSpec.hashCode();
        }

        public String toString() {
            return "InputField(inputLabel=" + this.inputLabel + ", amount=" + this.amount + ", quantity=" + this.quantity + ", amountInputSpec=" + this.amountInputSpec + ", quantityInputSpec=" + this.quantityInputSpec + ")";
        }

        public InputField(String inputLabel, BigDecimal amount, BigDecimal quantity, InputNumericField.InputFieldSpec amountInputSpec, InputNumericField.InputFieldSpec quantityInputSpec) {
            Intrinsics.checkNotNullParameter(inputLabel, "inputLabel");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(amountInputSpec, "amountInputSpec");
            Intrinsics.checkNotNullParameter(quantityInputSpec, "quantityInputSpec");
            this.inputLabel = inputLabel;
            this.amount = amount;
            this.quantity = quantity;
            this.amountInputSpec = amountInputSpec;
            this.quantityInputSpec = quantityInputSpec;
        }

        public final String getInputLabel() {
            return this.inputLabel;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final BigDecimal getQuantity() {
            return this.quantity;
        }

        public final InputNumericField.InputFieldSpec getAmountInputSpec() {
            return this.amountInputSpec;
        }

        public final InputNumericField.InputFieldSpec getQuantityInputSpec() {
            return this.quantityInputSpec;
        }
    }

    /* compiled from: InstrumentDetailTradingState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ErrorModel;", "", "type", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "formattedLabel", "", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;Ljava/lang/String;)V", "getType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "getFormattedLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ErrorModel {
        public static final int $stable = 8;
        private final String formattedLabel;
        private final InstrumentAlertErrorTypeUI type;

        public static /* synthetic */ ErrorModel copy$default(ErrorModel errorModel, InstrumentAlertErrorTypeUI instrumentAlertErrorTypeUI, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                instrumentAlertErrorTypeUI = errorModel.type;
            }
            if ((i & 2) != 0) {
                str = errorModel.formattedLabel;
            }
            return errorModel.copy(instrumentAlertErrorTypeUI, str);
        }

        /* renamed from: component1, reason: from getter */
        public final InstrumentAlertErrorTypeUI getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final String getFormattedLabel() {
            return this.formattedLabel;
        }

        public final ErrorModel copy(InstrumentAlertErrorTypeUI type, String formattedLabel) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(formattedLabel, "formattedLabel");
            return new ErrorModel(type, formattedLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorModel)) {
                return false;
            }
            ErrorModel errorModel = (ErrorModel) other;
            return Intrinsics.areEqual(this.type, errorModel.type) && Intrinsics.areEqual(this.formattedLabel, errorModel.formattedLabel);
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + this.formattedLabel.hashCode();
        }

        public String toString() {
            return "ErrorModel(type=" + this.type + ", formattedLabel=" + this.formattedLabel + ")";
        }

        public ErrorModel(InstrumentAlertErrorTypeUI type, String formattedLabel) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(formattedLabel, "formattedLabel");
            this.type = type;
            this.formattedLabel = formattedLabel;
        }

        public final String getFormattedLabel() {
            return this.formattedLabel;
        }

        public final InstrumentAlertErrorTypeUI getType() {
            return this.type;
        }
    }
}
