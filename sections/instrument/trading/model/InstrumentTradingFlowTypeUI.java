package com.moneyfarm.sections.instrument.trading.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.slf4j.Marker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InstrumentTradingFlowTypeUI.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0017\u001a\u00020\u000fR\u0013\u0010\u0003\u001a\u00020\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0010\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0011\u0010\u0011\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0011\u0010\u0013\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u0011\u0010\u0015\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nj\u0002\b\fj\u0002\b\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "Lcom/moneyfarm/sections/instrument/trading/model/BaseInstrument;", "", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "limitOrderlabelKey", "resultActionlabelKey", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabelKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "Buy", "Sell", "label", "", "getLabel", "limitOrderLabel", "getLimitOrderLabel", "resultActionlabel", "getResultActionlabel", "pageTitleKey", "getPageTitleKey-JxLJQgU", "toSideSymbol", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingFlowTypeUI implements BaseInstrument {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InstrumentTradingFlowTypeUI[] $VALUES;
    public static final InstrumentTradingFlowTypeUI Buy = new InstrumentTradingFlowTypeUI("Buy", 0, MfSSmithersKey.INSTANCE.m15287getPortfolioAssetsInstrumentTradingBuyJxLJQgU(), MfSSmithersKey.INSTANCE.m15327getPortfolioAssetsInstrumentTradingLimitOrderBuyTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m15397getPortfolioAssetsInstrumentTradingResultBoughtJxLJQgU());
    public static final InstrumentTradingFlowTypeUI Sell = new InstrumentTradingFlowTypeUI("Sell", 1, MfSSmithersKey.INSTANCE.m15508getPortfolioAssetsInstrumentTradingSellJxLJQgU(), MfSSmithersKey.INSTANCE.m15334getPortfolioAssetsInstrumentTradingLimitOrderSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m15445getPortfolioAssetsInstrumentTradingResultSoldJxLJQgU());
    private final String labelKey;
    private final String limitOrderlabelKey;
    private final String resultActionlabelKey;

    /* compiled from: InstrumentTradingFlowTypeUI.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstrumentTradingFlowTypeUI.values().length];
            try {
                iArr[InstrumentTradingFlowTypeUI.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstrumentTradingFlowTypeUI.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ InstrumentTradingFlowTypeUI[] $values() {
        return new InstrumentTradingFlowTypeUI[]{Buy, Sell};
    }

    public static EnumEntries<InstrumentTradingFlowTypeUI> getEntries() {
        return $ENTRIES;
    }

    public static InstrumentTradingFlowTypeUI valueOf(String str) {
        return (InstrumentTradingFlowTypeUI) Enum.valueOf(InstrumentTradingFlowTypeUI.class, str);
    }

    public static InstrumentTradingFlowTypeUI[] values() {
        return (InstrumentTradingFlowTypeUI[]) $VALUES.clone();
    }

    private InstrumentTradingFlowTypeUI(String str, int i, String str2, String str3, String str4) {
        this.labelKey = str2;
        this.limitOrderlabelKey = str3;
        this.resultActionlabelKey = str4;
    }

    /* renamed from: getLabelKey-JxLJQgU, reason: not valid java name and from getter */
    public final String getLabelKey() {
        return this.labelKey;
    }

    static {
        InstrumentTradingFlowTypeUI[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    @Override // com.moneyfarm.sections.instrument.trading.model.BaseInstrument
    public String getLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.labelKey, new MfSParam[0]);
    }

    public final String getLimitOrderLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.limitOrderlabelKey, new MfSParam[0]);
    }

    public final String getResultActionlabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.resultActionlabelKey, new MfSParam[0]);
    }

    /* renamed from: getPageTitleKey-JxLJQgU, reason: not valid java name */
    public final String m19713getPageTitleKeyJxLJQgU() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return MfSSmithersKey.INSTANCE.m15510getPortfolioAssetsInstrumentTradingTitleBuyJxLJQgU();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return MfSSmithersKey.INSTANCE.m15512getPortfolioAssetsInstrumentTradingTitleSellJxLJQgU();
    }

    public final String toSideSymbol() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return Marker.ANY_NON_NULL_MARKER;
    }
}
