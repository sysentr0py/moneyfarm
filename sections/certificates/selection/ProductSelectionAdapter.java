package com.moneyfarm.sections.certificates.selection;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import com.moneyfarm.sections.certificates.selection.models.AbsProductSelectViewHolderModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionFaqListModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionHeaderViewHolderModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionTalkToConsultantModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionViewHolderModel;
import com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionComplexProductViewHolder;
import com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionFaqListViewHolder;
import com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionHeaderViewHolder;
import com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionTalkToConsultantViewHolder;
import com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionViewHolder;
import com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionViewHolderType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSelectionAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/ProductSelectionAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/certificates/selection/models/AbsProductSelectViewHolderModel;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolder;", "<init>", "()V", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSelectionAdapter extends ListAdapter<AbsProductSelectViewHolderModel, ProductSelectionViewHolder> {
    public static final int $stable = 8;

    public ProductSelectionAdapter() {
        super(new DiffUtil.ItemCallback<AbsProductSelectViewHolderModel>() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionAdapter.1
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areItemsTheSame(AbsProductSelectViewHolderModel oldItem, AbsProductSelectViewHolderModel newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.getHash(), newItem.getHash());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areContentsTheSame(AbsProductSelectViewHolderModel oldItem, AbsProductSelectViewHolderModel newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.getHash(), newItem.getHash());
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getItem(position).getViewHolderType().getViewHolderTypeId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ProductSelectionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == ProductSelectionViewHolderType.Header.INSTANCE.getViewHolderTypeId()) {
            return ProductSelectionHeaderViewHolder.INSTANCE.get(parent);
        }
        if (viewType == ProductSelectionViewHolderType.Certificate.INSTANCE.getViewHolderTypeId()) {
            return ProductSelectionComplexProductViewHolder.INSTANCE.get(parent);
        }
        if (viewType == ProductSelectionViewHolderType.TalkToConsultant.INSTANCE.getViewHolderTypeId()) {
            return ProductSelectionTalkToConsultantViewHolder.INSTANCE.get(parent);
        }
        if (viewType == ProductSelectionViewHolderType.FaqList.INSTANCE.getViewHolderTypeId()) {
            return ProductSelectionFaqListViewHolder.INSTANCE.get(parent);
        }
        throw new IllegalStateException("ViewHolder with type " + viewType + " not supported");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ProductSelectionViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ProductSelectionHeaderViewHolder) {
            AbsProductSelectViewHolderModel item = getItem(position);
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.moneyfarm.sections.certificates.selection.models.ProductSelectionHeaderViewHolderModel");
            ((ProductSelectionHeaderViewHolder) holder).setItem((ProductSelectionHeaderViewHolderModel) item);
            return;
        }
        if (holder instanceof ProductSelectionComplexProductViewHolder) {
            AbsProductSelectViewHolderModel item2 = getItem(position);
            Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.moneyfarm.sections.certificates.selection.models.ProductSelectionViewHolderModel");
            ((ProductSelectionComplexProductViewHolder) holder).setItem((ProductSelectionViewHolderModel) item2);
        } else if (holder instanceof ProductSelectionTalkToConsultantViewHolder) {
            AbsProductSelectViewHolderModel item3 = getItem(position);
            Intrinsics.checkNotNull(item3, "null cannot be cast to non-null type com.moneyfarm.sections.certificates.selection.models.ProductSelectionTalkToConsultantModel");
            ((ProductSelectionTalkToConsultantViewHolder) holder).setItem((ProductSelectionTalkToConsultantModel) item3);
        } else {
            if (!(holder instanceof ProductSelectionFaqListViewHolder)) {
                throw new NoWhenBranchMatchedException();
            }
            AbsProductSelectViewHolderModel item4 = getItem(position);
            Intrinsics.checkNotNull(item4, "null cannot be cast to non-null type com.moneyfarm.sections.certificates.selection.models.ProductSelectionFaqListModel");
            ((ProductSelectionFaqListViewHolder) holder).setItem((ProductSelectionFaqListModel) item4);
        }
    }
}
