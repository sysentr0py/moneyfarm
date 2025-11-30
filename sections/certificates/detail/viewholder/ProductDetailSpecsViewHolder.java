package com.moneyfarm.sections.certificates.detail.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.EntryGsProductDetailSpecsBinding;
import com.moneyfarm.sections.certificates.detail.ProductDetailViewModelDelegate;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailSpecsViewHolderModel;
import com.moneyfarm.ui.tab.TabItemUiKt;
import com.moneyfarm.ui.tab.TabView;
import com.moneyfarm.ui.tab.TabViewStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDetailSpecsViewHolder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailSpecsViewHolder;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryGsProductDetailSpecsBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryGsProductDetailSpecsBinding;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailSpecsViewHolderModel;", "delegate", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModelDelegate;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductDetailSpecsViewHolder extends ProductDetailViewHolder {
    private final EntryGsProductDetailSpecsBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ProductDetailSpecsViewHolder(EntryGsProductDetailSpecsBinding entryGsProductDetailSpecsBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryGsProductDetailSpecsBinding);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ProductDetailSpecsViewHolder(EntryGsProductDetailSpecsBinding entryGsProductDetailSpecsBinding) {
        super(r0, null);
        LinearLayout root = entryGsProductDetailSpecsBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = entryGsProductDetailSpecsBinding;
        entryGsProductDetailSpecsBinding.productDetailSpecsSelector.setStyle(TabViewStyle.Chart);
    }

    /* compiled from: ProductDetailSpecsViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailSpecsViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailSpecsViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProductDetailSpecsViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryGsProductDetailSpecsBinding inflate = EntryGsProductDetailSpecsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ProductDetailSpecsViewHolder(inflate, null);
        }
    }

    public final void setItem(ProductDetailSpecsViewHolderModel item, final ProductDetailViewModelDelegate delegate) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        handleState(item.getState());
        this.binding.productDetailSpecsTitle.setText(item.getTitle());
        TabView tabView = this.binding.productDetailSpecsSelector;
        List<ProductDetailSpecsViewHolderModel.Tab> tabsList = item.getTabsList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(tabsList, 10));
        Iterator<T> it = tabsList.iterator();
        while (it.hasNext()) {
            arrayList.add(TabItemUiKt.TabItemUi(((ProductDetailSpecsViewHolderModel.Tab) it.next()).getSelectorTitle()));
        }
        tabView.setSegmentItems(arrayList);
        this.binding.productDetailSpecsSelector.setActionOnClick(new Function1() { // from class: com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailSpecsViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit item$lambda$1;
                item$lambda$1 = ProductDetailSpecsViewHolder.setItem$lambda$1(ProductDetailViewModelDelegate.this, ((Integer) obj).intValue());
                return item$lambda$1;
            }
        });
        if (item.getSelectedPosition() < item.getTabsList().size()) {
            this.binding.productDetailSpecsSelector.setSelectedTabItem(this.binding.productDetailSpecsSelector.getSegmentItems().get(item.getSelectedPosition()));
            this.binding.productDetailSpecsTable.setup(CollectionsKt.listOf(item.getSelectedTab().getTableRows()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$1(ProductDetailViewModelDelegate productDetailViewModelDelegate, int i) {
        productDetailViewModelDelegate.onClickTab(i);
        return Unit.INSTANCE;
    }
}
