package com.moneyfarm.sections.certificates.selection;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.selection.models.AbsProductSelectViewHolderModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionFaqListModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionHeaderViewHolderModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionTalkToConsultantModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionViewHolderModel;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductSelectionViewModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00012\u0006\u0010\u0007\u001a\u00020\bH\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/sections/certificates/selection/models/AbsProductSelectViewHolderModel;", "header", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionHeaderViewHolderModel;", "certificates", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel;", "faqList", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionFaqListModel;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$uiState$2", f = "ProductSelectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductSelectionViewModel$uiState$2 extends SuspendLambda implements Function4<ProductSelectionHeaderViewHolderModel, List<? extends ProductSelectionViewHolderModel>, ProductSelectionFaqListModel, Continuation<? super List<? extends AbsProductSelectViewHolderModel>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ ProductSelectionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductSelectionViewModel$uiState$2(ProductSelectionViewModel productSelectionViewModel, Continuation<? super ProductSelectionViewModel$uiState$2> continuation) {
        super(4, continuation);
        this.this$0 = productSelectionViewModel;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProductSelectionHeaderViewHolderModel productSelectionHeaderViewHolderModel, List<ProductSelectionViewHolderModel> list, ProductSelectionFaqListModel productSelectionFaqListModel, Continuation<? super List<? extends AbsProductSelectViewHolderModel>> continuation) {
        ProductSelectionViewModel$uiState$2 productSelectionViewModel$uiState$2 = new ProductSelectionViewModel$uiState$2(this.this$0, continuation);
        productSelectionViewModel$uiState$2.L$0 = productSelectionHeaderViewHolderModel;
        productSelectionViewModel$uiState$2.L$1 = list;
        productSelectionViewModel$uiState$2.L$2 = productSelectionFaqListModel;
        return productSelectionViewModel$uiState$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(ProductSelectionHeaderViewHolderModel productSelectionHeaderViewHolderModel, List<? extends ProductSelectionViewHolderModel> list, ProductSelectionFaqListModel productSelectionFaqListModel, Continuation<? super List<? extends AbsProductSelectViewHolderModel>> continuation) {
        return invoke2(productSelectionHeaderViewHolderModel, (List<ProductSelectionViewHolderModel>) list, productSelectionFaqListModel, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductSelectionTalkToConsultantModel callTalkToConsultantViewHolderModel;
        ProductSelectionHeaderViewHolderModel productSelectionHeaderViewHolderModel = (ProductSelectionHeaderViewHolderModel) this.L$0;
        List list = (List) this.L$1;
        ProductSelectionFaqListModel productSelectionFaqListModel = (ProductSelectionFaqListModel) this.L$2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ProductSelectionViewHolderModel productSelectionViewHolderModel = (ProductSelectionViewHolderModel) CollectionsKt.firstOrNull(list);
        List listOf = CollectionsKt.listOf(ProductSelectionHeaderViewHolderModel.copy$default(productSelectionHeaderViewHolderModel, null, null, 0, productSelectionViewHolderModel != null ? productSelectionViewHolderModel.getComplexProduct() : null, null, list.isEmpty(), 23, null));
        if (!list.isEmpty()) {
            list = CollectionsKt.slice(list, new IntRange(1, CollectionsKt.getLastIndex(list)));
        }
        List plus = CollectionsKt.plus((Collection) listOf, (Iterable) list);
        callTalkToConsultantViewHolderModel = this.this$0.getCallTalkToConsultantViewHolderModel();
        return CollectionsKt.plus((Collection<? extends ProductSelectionFaqListModel>) CollectionsKt.plus((Collection<? extends ProductSelectionTalkToConsultantModel>) plus, callTalkToConsultantViewHolderModel), productSelectionFaqListModel);
    }
}
