package com.moneyfarm.sections.newproductintro.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.discovery.XOAssetItemUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", "collectionSection", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;", "baseProductIntro"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$productIntroFlow$1", f = "ProductIntroDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class ProductIntroDetailViewModel$productIntroFlow$1 extends SuspendLambda implements Function3<ProductIntro.InstrumentsCollection, ProductIntro, Continuation<? super ProductIntro>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProductIntroDetailViewModel$productIntroFlow$1(Continuation<? super ProductIntroDetailViewModel$productIntroFlow$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(ProductIntro.InstrumentsCollection instrumentsCollection, ProductIntro productIntro, Continuation<? super ProductIntro> continuation) {
        ProductIntroDetailViewModel$productIntroFlow$1 productIntroDetailViewModel$productIntroFlow$1 = new ProductIntroDetailViewModel$productIntroFlow$1(continuation);
        productIntroDetailViewModel$productIntroFlow$1.L$0 = instrumentsCollection;
        productIntroDetailViewModel$productIntroFlow$1.L$1 = productIntro;
        return productIntroDetailViewModel$productIntroFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductIntro.InstrumentsCollection instrumentsCollection = (ProductIntro.InstrumentsCollection) this.L$0;
        ProductIntro productIntro = (ProductIntro) this.L$1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (instrumentsCollection == null || productIntro == null) {
            return productIntro;
        }
        List mutableList = CollectionsKt.toMutableList((Collection) productIntro.getSections());
        Iterator it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            ProductIntro.Section section = (ProductIntro.Section) it.next();
            if ((section instanceof ProductIntro.InstrumentsCollection) && ((ProductIntro.InstrumentsCollection) section).getProduct() == instrumentsCollection.getProduct()) {
                break;
            }
            i++;
        }
        XODiscoveryHomeUIModel.SectionUIModel.SingleCollection collectionUIModel = instrumentsCollection.getCollectionUIModel();
        XOUIStateModel<List<? extends XOAssetItemUIModel>> state = collectionUIModel != null ? collectionUIModel.getState() : null;
        if (Intrinsics.areEqual(state, XOUIStateModel.Error.INSTANCE)) {
            mutableList.remove(i);
        } else {
            if (!Intrinsics.areEqual(state, XOUIStateModel.Loading.INSTANCE) && !(state instanceof XOUIStateModel.Success) && state != null) {
                throw new NoWhenBranchMatchedException();
            }
            mutableList.set(i, instrumentsCollection);
        }
        return ProductIntro.copy$default(productIntro, null, null, mutableList, null, null, 27, null);
    }
}
