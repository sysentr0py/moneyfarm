package com.moneyfarm.sections.certificates.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.GsProductShareViewModel;
import com.moneyfarm.sections.certificates.detail.ProductDetailViewModel;
import com.moneyfarm.sections.certificates.detail.models.AbsProductDetailViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailInfoViewHolderModel;
import com.salesforce.marketingcloud.UrlHandler;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* compiled from: ProductDetailViewModelDelegate.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&R\u001e\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModelDelegate;", "", "loadProductDetail", "", "onClickTab", "position", "", "onClickBuy", UrlHandler.ACTION, "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction$Purchase;", "handleSharedSideEffect", "effect", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect;", "uiProductDetailState", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/moneyfarm/sections/certificates/detail/models/AbsProductDetailViewHolderModel;", "getUiProductDetailState", "()Lkotlinx/coroutines/flow/Flow;", "uiCommonDetailState", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState;", "getUiCommonDetailState", "uiProductDetailInfoBarState", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailInfoViewHolderModel;", "getUiProductDetailInfoBarState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface ProductDetailViewModelDelegate {
    Flow<ProductDetailViewModel.UiCommonState> getUiCommonDetailState();

    Flow<ProductDetailInfoViewHolderModel> getUiProductDetailInfoBarState();

    Flow<List<AbsProductDetailViewHolderModel>> getUiProductDetailState();

    void handleSharedSideEffect(GsProductShareViewModel.SideEffect effect);

    void loadProductDetail();

    void onClickBuy(ProductDetailViewModel.UiCommonState.CtaAction.Purchase action);

    void onClickTab(int position);
}
