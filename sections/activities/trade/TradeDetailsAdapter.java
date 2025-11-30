package com.moneyfarm.sections.activities.trade;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.UiComponentTradeDetailsHeaderBinding;
import com.moneyfarm.databinding.UiComponentTradeDetailsInfoCtaBinding;
import com.moneyfarm.databinding.UiComponentTradeDetailsSectionBinding;
import com.moneyfarm.sections.activities.trade.models.TradeDetailsSection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradeDetailsAdapter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/TradeDetailsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "tradeDetailsList", "", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection;", "<init>", "(Ljava/util/List;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "getItemViewType", "ViewType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TradeDetailsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int $stable = 8;
    private final List<TradeDetailsSection> tradeDetailsList;

    /* compiled from: TradeDetailsAdapter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewType.values().length];
            try {
                iArr[ViewType.Header.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewType.Trades.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewType.CorporateActionsInfo.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ViewType.InfoCta.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TradeDetailsAdapter(List<? extends TradeDetailsSection> tradeDetailsList) {
        Intrinsics.checkNotNullParameter(tradeDetailsList, "tradeDetailsList");
        this.tradeDetailsList = tradeDetailsList;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TradeDetailsAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/TradeDetailsAdapter$ViewType;", "", "<init>", "(Ljava/lang/String;I)V", "Header", "Trades", "CorporateActionsInfo", "InfoCta", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class ViewType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ViewType[] $VALUES;
        public static final ViewType Header = new ViewType("Header", 0);
        public static final ViewType Trades = new ViewType("Trades", 1);
        public static final ViewType CorporateActionsInfo = new ViewType("CorporateActionsInfo", 2);
        public static final ViewType InfoCta = new ViewType("InfoCta", 3);

        private static final /* synthetic */ ViewType[] $values() {
            return new ViewType[]{Header, Trades, CorporateActionsInfo, InfoCta};
        }

        public static EnumEntries<ViewType> getEntries() {
            return $ENTRIES;
        }

        public static ViewType valueOf(String str) {
            return (ViewType) Enum.valueOf(ViewType.class, str);
        }

        public static ViewType[] values() {
            return (ViewType[]) $VALUES.clone();
        }

        private ViewType(String str, int i) {
        }

        static {
            ViewType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        int i = WhenMappings.$EnumSwitchMapping$0[((ViewType) ViewType.getEntries().get(viewType)).ordinal()];
        if (i == 1) {
            UiComponentTradeDetailsHeaderBinding inflate = UiComponentTradeDetailsHeaderBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new HeaderViewHolder(inflate);
        }
        if (i == 2) {
            UiComponentTradeDetailsSectionBinding inflate2 = UiComponentTradeDetailsSectionBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new SectionViewHolder(inflate2);
        }
        if (i == 3) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new CorporateActionsInfoViewHolder(context);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        UiComponentTradeDetailsInfoCtaBinding inflate3 = UiComponentTradeDetailsInfoCtaBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
        return new InfoCtaViewHolder(inflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        TradeDetailsSection tradeDetailsSection = this.tradeDetailsList.get(position);
        if (tradeDetailsSection instanceof TradeDetailsSection.Header) {
            ((HeaderViewHolder) holder).bind((TradeDetailsSection.Header) tradeDetailsSection);
            return;
        }
        if (tradeDetailsSection instanceof TradeDetailsSection.Trades) {
            ((SectionViewHolder) holder).bind((TradeDetailsSection.Trades) tradeDetailsSection);
        } else {
            if (Intrinsics.areEqual(tradeDetailsSection, TradeDetailsSection.CorporateActionsInfo.INSTANCE)) {
                return;
            }
            if (!(tradeDetailsSection instanceof TradeDetailsSection.InfoCta)) {
                throw new NoWhenBranchMatchedException();
            }
            ((InfoCtaViewHolder) holder).bind((TradeDetailsSection.InfoCta) tradeDetailsSection);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getGlobalSize() {
        return this.tradeDetailsList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ViewType viewType;
        TradeDetailsSection tradeDetailsSection = this.tradeDetailsList.get(position);
        if (tradeDetailsSection instanceof TradeDetailsSection.Header) {
            viewType = ViewType.Header;
        } else if (tradeDetailsSection instanceof TradeDetailsSection.Trades) {
            viewType = ViewType.Trades;
        } else if (Intrinsics.areEqual(tradeDetailsSection, TradeDetailsSection.CorporateActionsInfo.INSTANCE)) {
            viewType = ViewType.CorporateActionsInfo;
        } else {
            if (!(tradeDetailsSection instanceof TradeDetailsSection.InfoCta)) {
                throw new NoWhenBranchMatchedException();
            }
            viewType = ViewType.InfoCta;
        }
        return viewType.ordinal();
    }
}
