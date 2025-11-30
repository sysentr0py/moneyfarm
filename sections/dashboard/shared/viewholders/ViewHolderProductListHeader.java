package com.moneyfarm.sections.dashboard.shared.viewholders;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryProductListHeaderBinding;
import com.moneyfarm.sections.dashboard.shared.models.ProductListHeaderRow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderProductListHeader.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderProductListHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryProductListHeaderBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryProductListHeaderBinding;)V", "setItem", "", "headerRow", "Lcom/moneyfarm/sections/dashboard/shared/models/ProductListHeaderRow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderProductListHeader extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryProductListHeaderBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderProductListHeader(EntryProductListHeaderBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final void setItem(ProductListHeaderRow headerRow) {
        Intrinsics.checkNotNullParameter(headerRow, "headerRow");
        EntryProductListHeaderBinding entryProductListHeaderBinding = this.binding;
        entryProductListHeaderBinding.productListHeaderTitle.setText(headerRow.getTitle());
        entryProductListHeaderBinding.productListHeaderSubtitle.setText(headerRow.getSubtitle());
    }
}
