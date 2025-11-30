package com.moneyfarm.sections.certificates.detail;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import com.moneyfarm.sections.certificates.detail.models.AbsProductDetailViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailFaqListModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailFeaturesViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailHeaderViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailSpecsViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailTalkToConsultantModel;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailFaqListViewHolder;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailFeaturesViewHolder;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailHeaderViewHolder;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailSpecsViewHolder;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailTalkToConsultantViewHolder;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailViewHolder;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailViewHolderType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDetailAdapter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J\u001f\u0010\u0012\u001a\u0002H\u0013\"\b\b\u0000\u0010\u0013*\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/ProductDetailAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/certificates/detail/models/AbsProductDetailViewHolderModel;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolder;", "delegate", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModelDelegate;", "<init>", "(Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModelDelegate;)V", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "getViewHolderModel", "M", "(I)Lcom/moneyfarm/sections/certificates/detail/models/AbsProductDetailViewHolderModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductDetailAdapter extends ListAdapter<AbsProductDetailViewHolderModel, ProductDetailViewHolder> {
    public static final int $stable = 8;
    private final ProductDetailViewModelDelegate delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailAdapter(ProductDetailViewModelDelegate delegate) {
        super(new DiffUtil.ItemCallback<AbsProductDetailViewHolderModel>() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailAdapter.1
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areItemsTheSame(AbsProductDetailViewHolderModel oldItem, AbsProductDetailViewHolderModel newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.getHash(), newItem.getHash());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areContentsTheSame(AbsProductDetailViewHolderModel oldItem, AbsProductDetailViewHolderModel newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.getHash(), newItem.getHash());
            }
        });
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getItem(position).getViewHolderType().getId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ProductDetailViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == ProductDetailViewHolderType.Header.INSTANCE.getId()) {
            return ProductDetailHeaderViewHolder.INSTANCE.get(parent);
        }
        if (viewType == ProductDetailViewHolderType.Specifications.INSTANCE.getId()) {
            return ProductDetailSpecsViewHolder.INSTANCE.get(parent);
        }
        if (viewType == ProductDetailViewHolderType.Features.INSTANCE.getId()) {
            return ProductDetailFeaturesViewHolder.INSTANCE.get(parent);
        }
        if (viewType == ProductDetailViewHolderType.TalkToConsultant.INSTANCE.getId()) {
            return ProductDetailTalkToConsultantViewHolder.INSTANCE.get(parent);
        }
        if (viewType == ProductDetailViewHolderType.FaqList.INSTANCE.getId()) {
            return ProductDetailFaqListViewHolder.INSTANCE.get(parent);
        }
        throw new IllegalStateException("The viewType " + viewType + " is not supported");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ProductDetailViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ProductDetailHeaderViewHolder) {
            ((ProductDetailHeaderViewHolder) holder).setItem((ProductDetailHeaderViewHolderModel) getViewHolderModel(position));
            return;
        }
        if (holder instanceof ProductDetailSpecsViewHolder) {
            ((ProductDetailSpecsViewHolder) holder).setItem((ProductDetailSpecsViewHolderModel) getViewHolderModel(position), this.delegate);
            return;
        }
        if (holder instanceof ProductDetailFeaturesViewHolder) {
            ((ProductDetailFeaturesViewHolder) holder).setItem((ProductDetailFeaturesViewHolderModel) getViewHolderModel(position));
        } else if (holder instanceof ProductDetailTalkToConsultantViewHolder) {
            ((ProductDetailTalkToConsultantViewHolder) holder).setItem((ProductDetailTalkToConsultantModel) getViewHolderModel(position));
        } else {
            if (!(holder instanceof ProductDetailFaqListViewHolder)) {
                throw new NoWhenBranchMatchedException();
            }
            ((ProductDetailFaqListViewHolder) holder).setItem((ProductDetailFaqListModel) getViewHolderModel(position));
        }
    }

    private final <M extends AbsProductDetailViewHolderModel> M getViewHolderModel(int position) {
        AbsProductDetailViewHolderModel item = getItem(position);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type M of com.moneyfarm.sections.certificates.detail.ProductDetailAdapter.getViewHolderModel");
        return (M) item;
    }
}
