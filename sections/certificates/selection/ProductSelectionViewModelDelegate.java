package com.moneyfarm.sections.certificates.selection;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.selection.models.AbsProductSelectViewHolderModel;
import com.moneyfarm.sections.certificates.selection.models.GSProductCategoryTab;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* compiled from: ProductSelectionViewModelDelegate.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u001e\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/ProductSelectionViewModelDelegate;", "", "setGSProductType", "", "type", "Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "uiState", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/moneyfarm/sections/certificates/selection/models/AbsProductSelectViewHolderModel;", "getUiState", "()Lkotlinx/coroutines/flow/Flow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface ProductSelectionViewModelDelegate {
    Flow<List<AbsProductSelectViewHolderModel>> getUiState();

    void setGSProductType(GSProductCategoryTab type);
}
