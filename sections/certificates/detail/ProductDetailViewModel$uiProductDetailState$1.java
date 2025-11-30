package com.moneyfarm.sections.certificates.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.detail.models.AbsProductDetailViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailFaqListModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailFeaturesViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailHeaderViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailSpecsViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailTalkToConsultantModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductDetailViewModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/sections/certificates/detail/models/AbsProductDetailViewHolderModel;", "header", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailHeaderViewHolderModel;", "specs", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailSpecsViewHolderModel;", "features", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailFeaturesViewHolderModel;", "faqList", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailFaqListModel;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.detail.ProductDetailViewModel$uiProductDetailState$1", f = "ProductDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductDetailViewModel$uiProductDetailState$1 extends SuspendLambda implements Function5<ProductDetailHeaderViewHolderModel, ProductDetailSpecsViewHolderModel, ProductDetailFeaturesViewHolderModel, ProductDetailFaqListModel, Continuation<? super List<? extends AbsProductDetailViewHolderModel>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;
    final /* synthetic */ ProductDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailViewModel$uiProductDetailState$1(ProductDetailViewModel productDetailViewModel, Continuation<? super ProductDetailViewModel$uiProductDetailState$1> continuation) {
        super(5, continuation);
        this.this$0 = productDetailViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(ProductDetailHeaderViewHolderModel productDetailHeaderViewHolderModel, ProductDetailSpecsViewHolderModel productDetailSpecsViewHolderModel, ProductDetailFeaturesViewHolderModel productDetailFeaturesViewHolderModel, ProductDetailFaqListModel productDetailFaqListModel, Continuation<? super List<? extends AbsProductDetailViewHolderModel>> continuation) {
        ProductDetailViewModel$uiProductDetailState$1 productDetailViewModel$uiProductDetailState$1 = new ProductDetailViewModel$uiProductDetailState$1(this.this$0, continuation);
        productDetailViewModel$uiProductDetailState$1.L$0 = productDetailHeaderViewHolderModel;
        productDetailViewModel$uiProductDetailState$1.L$1 = productDetailSpecsViewHolderModel;
        productDetailViewModel$uiProductDetailState$1.L$2 = productDetailFeaturesViewHolderModel;
        productDetailViewModel$uiProductDetailState$1.L$3 = productDetailFaqListModel;
        return productDetailViewModel$uiProductDetailState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductDetailTalkToConsultantModel callTalkToConsultantViewHolderModel;
        ProductDetailHeaderViewHolderModel productDetailHeaderViewHolderModel = (ProductDetailHeaderViewHolderModel) this.L$0;
        ProductDetailSpecsViewHolderModel productDetailSpecsViewHolderModel = (ProductDetailSpecsViewHolderModel) this.L$1;
        ProductDetailFeaturesViewHolderModel productDetailFeaturesViewHolderModel = (ProductDetailFeaturesViewHolderModel) this.L$2;
        ProductDetailFaqListModel productDetailFaqListModel = (ProductDetailFaqListModel) this.L$3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        callTalkToConsultantViewHolderModel = this.this$0.getCallTalkToConsultantViewHolderModel();
        return CollectionsKt.listOf((Object[]) new AbsProductDetailViewHolderModel[]{productDetailHeaderViewHolderModel, productDetailSpecsViewHolderModel, productDetailFeaturesViewHolderModel, callTalkToConsultantViewHolderModel, productDetailFaqListModel});
    }
}
