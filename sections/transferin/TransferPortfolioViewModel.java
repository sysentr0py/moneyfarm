package com.moneyfarm.sections.transferin;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.ui.common.FormCellSelection;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: TransferPortfolioViewModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00070\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/transferin/TransferPortfolioViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "enabledSortedProducts", "", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "mLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/ui/common/FormCellSelection;", "liveData", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "getCells", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferPortfolioViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final List<ProductEntity> enabledSortedProducts;
    private final MutableLiveData<List<FormCellSelection>> mLiveData;
    private final UserDataSource userDataSource;

    public TransferPortfolioViewModel(UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.userDataSource = userDataSource;
        this.enabledSortedProducts = CollectionsKt.listOf((Object[]) new ProductEntity[]{ProductEntity.IsaCash, ProductEntity.IsaDiscretionary, ProductEntity.SIPPDiscretionary, ProductEntity.JisaDiscretionary});
        this.mLiveData = new MutableLiveData<>();
    }

    public final LiveData<List<FormCellSelection>> getLiveData() {
        return this.mLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCells$addCell(TransferPortfolioViewModel transferPortfolioViewModel, List<FormCellSelection> list, CharSequence charSequence, CharSequence charSequence2, int i, ProductEntity productEntity, List<ProductsEntity.Product> list2, int i2) {
        ProductEntity productEntity2;
        boolean z;
        boolean z2 = true;
        if (i2 <= 0) {
            if (productEntity != ProductEntity.JisaDiscretionary) {
                List<ProductsEntity.Product> list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    for (ProductsEntity.Product product : list3) {
                        String id = product.getId();
                        ProductEntity[] values = ProductEntity.values();
                        int length = values.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                productEntity2 = null;
                                break;
                            }
                            productEntity2 = values[i3];
                            ProductEntity productEntity3 = productEntity2;
                            if (id != null && StringsKt.equals(id, productEntity3.getKey(), true)) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                        if (productEntity2 != productEntity || !product.getCanBeCreated()) {
                        }
                    }
                }
                z = false;
                list.add(new TransferPortfolioViewModel$getCells$addCell$1(charSequence, charSequence2, i, z, transferPortfolioViewModel, i2, productEntity));
            }
            z2 = FeatureProviders.INSTANCE.isEnabled(new Feature.JisaEnabled());
        }
        z = z2;
        list.add(new TransferPortfolioViewModel$getCells$addCell$1(charSequence, charSequence2, i, z, transferPortfolioViewModel, i2, productEntity));
    }

    public final void getCells() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TransferPortfolioViewModel$getCells$1(this, null), 3, null);
    }
}
