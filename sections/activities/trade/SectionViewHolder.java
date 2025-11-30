package com.moneyfarm.sections.activities.trade;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.databinding.UiComponentTradeDetailsSectionBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.activities.models.ActivityData;
import com.moneyfarm.sections.activities.trade.models.TradeDetailsSection;
import com.moneyfarm.sections.instrument.InstrumentDetailActivity;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailedCardSlice;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionViewHolder.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f*\u0004\u0018\u00010\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/SectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/UiComponentTradeDetailsSectionBinding;", "<init>", "(Lcom/moneyfarm/databinding/UiComponentTradeDetailsSectionBinding;)V", "bind", "", "section", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Trades;", "getTradeDescription", "", "entry", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "normalizeToString", "", "Ljava/math/BigDecimal;", "TradeSectionEntryAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SectionViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final UiComponentTradeDetailsSectionBinding binding;

    /* compiled from: SectionViewHolder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ActivityData.PriceUnit.values().length];
            try {
                iArr[ActivityData.PriceUnit.Amount.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActivityData.PriceUnit.Percentage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionViewHolder(UiComponentTradeDetailsSectionBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final void bind(TradeDetailsSection.Trades section) {
        Intrinsics.checkNotNullParameter(section, "section");
        ArrayList arrayList = new ArrayList();
        for (final ActivityData activityData : section.getEntries()) {
            String instrumentName = activityData.getInstrumentName();
            CharSequence tradeDescription = getTradeDescription(activityData);
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            BigDecimal amount = activityData.getAmount();
            Number fxRate = activityData.getFxRate();
            if (fxRate == null) {
                fxRate = (Number) 1;
            }
            BigDecimal multiply = amount.multiply(new BigDecimal(String.valueOf(fxRate.doubleValue())));
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
            String formatAmount$default = MfStringUtils.formatAmount$default(mfStringUtils, multiply, false, null, 6, null);
            Number fxRate2 = activityData.getFxRate();
            arrayList.add(new ViewHolderCellSelectionDetailedCardSlice.EntryWithValueAndFooterValue(instrumentName, tradeDescription, 0, null, false, formatAmount$default, null, null, null, fxRate2 != null ? MfStringUtils.INSTANCE.formatFxRateBase(activityData.getCurrency(), fxRate2) : null, null, null, null, null, null, null, null, null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.activities.trade.SectionViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SectionViewHolder.bind$lambda$2$lambda$1(ActivityData.this, view);
                }
            }, 523736, null));
        }
        UiComponentTradeDetailsSectionBinding uiComponentTradeDetailsSectionBinding = this.binding;
        uiComponentTradeDetailsSectionBinding.headerLabel.setTitle(section.getTitle());
        uiComponentTradeDetailsSectionBinding.recyclerViewEntries.setAdapter(new TradeSectionEntryAdapter(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$2$lambda$1(ActivityData activityData, View view) {
        InstrumentDetailActivity.INSTANCE.launch(view.getContext(), activityData.getInstrumentId(), activityData.getPortfolioId());
    }

    private final CharSequence getTradeDescription(ActivityData entry) {
        int i = WhenMappings.$EnumSwitchMapping$0[entry.getPriceUnit().ordinal()];
        if (i == 1) {
            MfS.Companion companion = MfS.INSTANCE;
            String m12929getActivityDetailTradeDescriptionAmountJxLJQgU = MfSSmithersKey.INSTANCE.m12929getActivityDetailTradeDescriptionAmountJxLJQgU();
            MfSParam[] mfSParamArr = new MfSParam[2];
            mfSParamArr[0] = new MfSParam(MfSParam.Key.Shares.INSTANCE, normalizeToString(entry.getQuantity()));
            MfSParam.Key.Price price = MfSParam.Key.Price.INSTANCE;
            InstrumentUtils instrumentUtils = InstrumentUtils.INSTANCE;
            BigDecimal price2 = entry.getPrice();
            if (price2 == null) {
                price2 = BigDecimal.ZERO;
            }
            Intrinsics.checkNotNull(price2);
            mfSParamArr[1] = new MfSParam(price, InstrumentUtils.formatCurrencyBasedInstrumentPrice$default(instrumentUtils, price2, 0, 0, entry.getCurrency(), 6, null));
            return companion.m12700smithersCeaDx_A(m12929getActivityDetailTradeDescriptionAmountJxLJQgU, mfSParamArr);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        MfS.Companion companion2 = MfS.INSTANCE;
        String m12930getActivityDetailTradeDescriptionPercentageJxLJQgU = MfSSmithersKey.INSTANCE.m12930getActivityDetailTradeDescriptionPercentageJxLJQgU();
        MfSParam[] mfSParamArr2 = new MfSParam[2];
        mfSParamArr2[0] = new MfSParam(MfSParam.Key.Quantity.INSTANCE, normalizeToString(entry.getQuantity()));
        MfSParam.Key.Percentage percentage = MfSParam.Key.Percentage.INSTANCE;
        InstrumentUtils instrumentUtils2 = InstrumentUtils.INSTANCE;
        BigDecimal price3 = entry.getPrice();
        if (price3 == null) {
            price3 = BigDecimal.ZERO;
        }
        Intrinsics.checkNotNull(price3);
        mfSParamArr2[1] = new MfSParam(percentage, InstrumentUtils.formatPercentageBasedInstrumentPrice$default(instrumentUtils2, price3, 0, 0, 6, null));
        return companion2.m12700smithersCeaDx_A(m12930getActivityDetailTradeDescriptionPercentageJxLJQgU, mfSParamArr2);
    }

    private final String normalizeToString(BigDecimal bigDecimal) {
        if (bigDecimal != null) {
            Double valueOf = Double.valueOf(bigDecimal.doubleValue());
            if (valueOf.doubleValue() >= 0.001d) {
                valueOf = null;
            }
            if (valueOf != null) {
                valueOf.doubleValue();
                String str = "<" + MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(0.001d), 0, 0, 6, null);
                if (str != null) {
                    return str;
                }
            }
        }
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        if (bigDecimal == null) {
            bigDecimal = BigDecimal.ONE;
        }
        Intrinsics.checkNotNull(bigDecimal);
        return MfStringUtils.formatNumber$default(mfStringUtils, bigDecimal, 0, 0, 6, null);
    }

    /* compiled from: SectionViewHolder.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/SectionViewHolder$TradeSectionEntryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$EntryWithValueAndFooterValue;", "<init>", "(Ljava/util/List;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class TradeSectionEntryAdapter extends RecyclerView.Adapter<ViewHolderCellSelectionDetailedCardSlice> {
        private final List<ViewHolderCellSelectionDetailedCardSlice.EntryWithValueAndFooterValue> entries;

        public TradeSectionEntryAdapter(List<ViewHolderCellSelectionDetailedCardSlice.EntryWithValueAndFooterValue> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.entries = entries;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolderCellSelectionDetailedCardSlice onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new ViewHolderCellSelectionDetailedCardSlice(parent);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolderCellSelectionDetailedCardSlice holder, int position) {
            int i;
            Intrinsics.checkNotNullParameter(holder, "holder");
            ViewHolderCellSelectionDetailedCardSlice.EntryWithValueAndFooterValue entryWithValueAndFooterValue = this.entries.get(position);
            boolean z = true;
            if (position - 1 < 0) {
                i = 1;
            } else {
                i = 1;
                z = false;
            }
            ViewHolderCellSelectionDetailedCardSlice.setItem$default(holder, entryWithValueAndFooterValue, z, position + i > CollectionsKt.getLastIndex(this.entries) ? i : 0, true, false, true, true, 16, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.entries.size();
        }
    }
}
