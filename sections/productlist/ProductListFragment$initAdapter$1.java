package com.moneyfarm.sections.productlist;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryProductListHeaderBinding;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.dashboard.shared.models.AdvantagesStoryRow;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import com.moneyfarm.sections.dashboard.shared.models.FaqsRow;
import com.moneyfarm.sections.dashboard.shared.models.HighlightedRow;
import com.moneyfarm.sections.dashboard.shared.models.InfoSmallCardRow;
import com.moneyfarm.sections.dashboard.shared.models.ProductListHeaderRow;
import com.moneyfarm.sections.dashboard.shared.models.SectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.models.SelectionDetailedRow;
import com.moneyfarm.sections.dashboard.shared.utils.DashboardViewHolderDiffUtil;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderActionCard;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderAdvantagesStory;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderAlert;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqs;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHighlight;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderInfoSmallCard;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderProductListHeader;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderSectionTitle;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderSelectionDetailed;
import com.moneyfarm.sections.productlist.ProductListFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListFragment.kt */
@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u000e"}, d2 = {"com/moneyfarm/sections/productlist/ProductListFragment$initAdapter$1", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductListFragment$initAdapter$1 extends ListAdapter<AbsDashboardViewHolderModel, RecyclerView.ViewHolder> {
    final /* synthetic */ ProductListFragment this$0;

    /* compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductListFragment.ViewHolderType.values().length];
            try {
                iArr[ProductListFragment.ViewHolderType.ActionCard.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductListFragment.ViewHolderType.AdvantagesStory.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductListFragment.ViewHolderType.Alert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductListFragment.ViewHolderType.Faqs.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProductListFragment.ViewHolderType.Highlight.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProductListFragment.ViewHolderType.InfoSmallCard.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProductListFragment.ViewHolderType.ProductListHeader.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProductListFragment.ViewHolderType.SectionTitle.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProductListFragment.ViewHolderType.SelectionDetailed.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductListFragment$initAdapter$1(ProductListFragment productListFragment, DashboardViewHolderDiffUtil dashboardViewHolderDiffUtil) {
        super(dashboardViewHolderDiffUtil);
        this.this$0 = productListFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ProductListFragment.ViewHolderType viewHolderType;
        ProductListFragment.Companion companion = ProductListFragment.INSTANCE;
        AbsDashboardViewHolderModel item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        viewHolderType = companion.getViewHolderType(item);
        return viewHolderType.ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (WhenMappings.$EnumSwitchMapping$0[((ProductListFragment.ViewHolderType) ProductListFragment.ViewHolderType.getEntries().get(viewType)).ordinal()]) {
            case 1:
                return ViewHolderActionCard.INSTANCE.get(parent);
            case 2:
                return ViewHolderAdvantagesStory.INSTANCE.get(parent);
            case 3:
                return ViewHolderAlert.INSTANCE.get(parent);
            case 4:
                return ViewHolderFaqs.INSTANCE.get(parent);
            case 5:
                return ViewHolderHighlight.INSTANCE.get(parent);
            case 6:
                return ViewHolderInfoSmallCard.INSTANCE.get(parent);
            case 7:
                EntryProductListHeaderBinding inflate = EntryProductListHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                return new ViewHolderProductListHeader(inflate);
            case 8:
                return ViewHolderSectionTitle.INSTANCE.get(parent);
            case 9:
                return ViewHolderSelectionDetailed.INSTANCE.get(parent);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ViewHolderActionCard) {
            AbsDashboardViewHolderModel item = getItem(position);
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ActionCardRow");
            ((ViewHolderActionCard) holder).bind((ActionCardRow) item);
            return;
        }
        if (holder instanceof ViewHolderAdvantagesStory) {
            AbsDashboardViewHolderModel item2 = getItem(position);
            Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.AdvantagesStoryRow");
            final ProductListFragment productListFragment = this.this$0;
            ((ViewHolderAdvantagesStory) holder).setup((AdvantagesStoryRow) item2, new Function0() { // from class: com.moneyfarm.sections.productlist.ProductListFragment$initAdapter$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    FragmentActivity onBindViewHolder$lambda$0;
                    onBindViewHolder$lambda$0 = ProductListFragment$initAdapter$1.onBindViewHolder$lambda$0(ProductListFragment.this);
                    return onBindViewHolder$lambda$0;
                }
            });
            return;
        }
        if (holder instanceof ViewHolderAlert) {
            AbsDashboardViewHolderModel item3 = getItem(position);
            Intrinsics.checkNotNull(item3, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.AlertRow");
            ((ViewHolderAlert) holder).setItem((AlertRow) item3);
            return;
        }
        if (holder instanceof ViewHolderFaqs) {
            AbsDashboardViewHolderModel item4 = getItem(position);
            Intrinsics.checkNotNull(item4, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.FaqsRow");
            ((ViewHolderFaqs) holder).setItem((FaqsRow) item4);
            return;
        }
        if (holder instanceof ViewHolderHighlight) {
            AbsDashboardViewHolderModel item5 = getItem(position);
            Intrinsics.checkNotNull(item5, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.HighlightedRow");
            ((ViewHolderHighlight) holder).bind((HighlightedRow) item5);
            return;
        }
        if (holder instanceof ViewHolderInfoSmallCard) {
            AbsDashboardViewHolderModel item6 = getItem(position);
            Intrinsics.checkNotNull(item6, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.InfoSmallCardRow");
            ((ViewHolderInfoSmallCard) holder).bind((InfoSmallCardRow) item6);
            return;
        }
        if (holder instanceof ViewHolderProductListHeader) {
            AbsDashboardViewHolderModel item7 = getItem(position);
            Intrinsics.checkNotNull(item7, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ProductListHeaderRow");
            ((ViewHolderProductListHeader) holder).setItem((ProductListHeaderRow) item7);
        } else if (holder instanceof ViewHolderSectionTitle) {
            AbsDashboardViewHolderModel item8 = getItem(position);
            Intrinsics.checkNotNull(item8, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.SectionTitleRow");
            ((ViewHolderSectionTitle) holder).setItem((SectionTitleRow) item8);
        } else if (holder instanceof ViewHolderSelectionDetailed) {
            AbsDashboardViewHolderModel item9 = getItem(position);
            Intrinsics.checkNotNull(item9, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.SelectionDetailedRow");
            ((ViewHolderSelectionDetailed) holder).setItem((SelectionDetailedRow) item9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FragmentActivity onBindViewHolder$lambda$0(ProductListFragment productListFragment) {
        FragmentActivity requireActivity = productListFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        return requireActivity;
    }
}
