package com.moneyfarm.sections.instrument.trading.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.Formatters;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InstrumentTradingInputTypeUI.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "Lcom/moneyfarm/sections/instrument/trading/model/BaseInstrument;", "", "<init>", "(Ljava/lang/String;I)V", "Unit", "Amount", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class InstrumentTradingInputTypeUI implements BaseInstrument {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InstrumentTradingInputTypeUI[] $VALUES;
    public static final InstrumentTradingInputTypeUI Unit = new InstrumentTradingInputTypeUI("Unit", 0) { // from class: com.moneyfarm.sections.instrument.trading.model.InstrumentTradingInputTypeUI.Unit
        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.BaseInstrument
        public String getLabel() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15313getPortfolioAssetsInstrumentTradingInputOrderUnitJxLJQgU(), new MfSParam[0]);
        }
    };
    public static final InstrumentTradingInputTypeUI Amount = new InstrumentTradingInputTypeUI("Amount", 1) { // from class: com.moneyfarm.sections.instrument.trading.model.InstrumentTradingInputTypeUI.Amount
        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.BaseInstrument
        public String getLabel() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15310getPortfolioAssetsInstrumentTradingInputOrderAmountJxLJQgU(), new MfSParam[0]) + " (" + Formatters.CURRENCY.Simple.getSymbol() + ")";
        }
    };

    private static final /* synthetic */ InstrumentTradingInputTypeUI[] $values() {
        return new InstrumentTradingInputTypeUI[]{Unit, Amount};
    }

    public /* synthetic */ InstrumentTradingInputTypeUI(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i);
    }

    public static EnumEntries<InstrumentTradingInputTypeUI> getEntries() {
        return $ENTRIES;
    }

    public static InstrumentTradingInputTypeUI valueOf(String str) {
        return (InstrumentTradingInputTypeUI) Enum.valueOf(InstrumentTradingInputTypeUI.class, str);
    }

    public static InstrumentTradingInputTypeUI[] values() {
        return (InstrumentTradingInputTypeUI[]) $VALUES.clone();
    }

    private InstrumentTradingInputTypeUI(String str, int i) {
    }

    static {
        InstrumentTradingInputTypeUI[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
