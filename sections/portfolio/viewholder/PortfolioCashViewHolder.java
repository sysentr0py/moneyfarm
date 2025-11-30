package com.moneyfarm.sections.portfolio.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.databinding.EntryPortfolioDetailCashBinding;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCashViewHolderModel;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.CellSelectionDetailedCardSlice;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioCashViewHolder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioCashViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailCashBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/databinding/EntryPortfolioDetailCashBinding;Landroid/view/ViewGroup;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryPortfolioDetailCashBinding;", "setItem", "", "item", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCashViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioCashViewHolder extends AbsPortfolioViewHolder {
    private final EntryPortfolioDetailCashBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PortfolioCashViewHolder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Platform.values().length];
            try {
                iArr[Platform.UK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Platform.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioCashViewHolder(EntryPortfolioDetailCashBinding binding, ViewGroup parent) {
        super(binding.getRoot(), parent);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.binding = binding;
    }

    public final EntryPortfolioDetailCashBinding getBinding() {
        return this.binding;
    }

    /* compiled from: PortfolioCashViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioCashViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioCashViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioCashViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryPortfolioDetailCashBinding inflate = EntryPortfolioDetailCashBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new PortfolioCashViewHolder(inflate, parent);
        }
    }

    public final void setItem(PortfolioCashViewHolderModel item) {
        HugeIcons icon;
        Intrinsics.checkNotNullParameter(item, "item");
        super.setItem((AbsPortfolioViewHolderModel) item);
        CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice = this.binding.availableCash;
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        BigDecimal tradeableCash = item.getTradeableCash();
        if (tradeableCash == null) {
            tradeableCash = BigDecimal.ZERO;
        }
        cellSelectionDetailedCardSlice.setHeader(MfStringUtils.formatAmount$default(mfStringUtils, tradeableCash, false, null, 6, null), true);
        cellSelectionDetailedCardSlice.getContent().getContent().setForceTextDividerHidden(true);
        CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2 = cellSelectionDetailedCardSlice;
        CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15537getPortfolioCashTextJxLJQgU(), new MfSParam[0]), false, 2, null);
        CellSelectionDetailed.setupInnerMargins$default(cellSelectionDetailedCardSlice2, null, Integer.valueOf(R.dimen.CommonMargin8), null, Integer.valueOf(R.dimen.CommonMargin8), 5, null);
        CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice, true, true, false, 4, null);
        cellSelectionDetailedCardSlice.showChevron();
        cellSelectionDetailedCardSlice.setOnClickListener(item.getCtaAction());
        int i = WhenMappings.$EnumSwitchMapping$0[Datamanager.INSTANCE.getPlatform().ordinal()];
        if (i == 1) {
            icon = HugeIcons.INSTANCE.getIcon("pound-square");
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            icon = HugeIcons.INSTANCE.getIcon("euro-square");
        }
        CellSelectionDetailed.setUniconsIconWithRoundBG$default(cellSelectionDetailedCardSlice2, icon, 16, 32, 0, 0, null, 56, null);
    }
}
