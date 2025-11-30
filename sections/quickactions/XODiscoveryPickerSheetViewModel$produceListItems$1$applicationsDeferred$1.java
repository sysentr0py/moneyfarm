package com.moneyfarm.sections.quickactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: XODiscoveryPickerSheetViewModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetViewModel$produceListItems$1$applicationsDeferred$1", f = "XODiscoveryPickerSheetViewModel.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class XODiscoveryPickerSheetViewModel$produceListItems$1$applicationsDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioApplicationEntity>>>, Object> {
    int label;
    final /* synthetic */ XODiscoveryPickerSheetViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XODiscoveryPickerSheetViewModel$produceListItems$1$applicationsDeferred$1(XODiscoveryPickerSheetViewModel xODiscoveryPickerSheetViewModel, Continuation<? super XODiscoveryPickerSheetViewModel$produceListItems$1$applicationsDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = xODiscoveryPickerSheetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XODiscoveryPickerSheetViewModel$produceListItems$1$applicationsDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioApplicationEntity>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationEntity>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationEntity>>> continuation) {
        return ((XODiscoveryPickerSheetViewModel$produceListItems$1$applicationsDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        ProductEntity[] productEntityArr;
        ProductEntity[] productEntityArr2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        userDataSource = this.this$0.userDataSource;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        productEntityArr = this.this$0.xoProductTypes;
        spreadBuilder.addSpread(productEntityArr);
        productEntityArr2 = this.this$0.adviceXOProductTypes;
        spreadBuilder.addSpread(productEntityArr2);
        this.label = 1;
        Object activePortfolioApplications = userDataSource.getActivePortfolioApplications(CollectionsKt.listOf(spreadBuilder.toArray(new ProductEntity[spreadBuilder.size()])), this);
        return activePortfolioApplications == coroutine_suspended ? coroutine_suspended : activePortfolioApplications;
    }
}
