package com.moneyfarm.sections.funding;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.funding.FundingViewModel;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FundingViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.funding.FundingViewModel$fetch$1", f = "FundingViewModel.kt", i = {}, l = {60, 60, 41}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class FundingViewModel$fetch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ FundingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundingViewModel$fetch$1(FundingViewModel fundingViewModel, Continuation<? super FundingViewModel$fetch$1> continuation) {
        super(2, continuation);
        this.this$0 = fundingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FundingViewModel$fetch$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FundingViewModel$fetch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x01b2, code lost:
    
        if (r10.emit(new com.moneyfarm.sections.funding.FundingViewModel.UiState.Success(r9, r8, kotlin.collections.CollectionsKt.listOfNotNull((java.lang.Object[]) r11)), r16) == r1) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        String m12700smithersCeaDx_A;
        Object user;
        MutableStateFlow mutableStateFlow2;
        int i;
        FundingViewModel.UiState.Success.Entry[] entryArr;
        String str;
        FundingViewModel.UiState.Success.Entry[] entryArr2;
        Object availableProducts;
        FundingViewModel.UiState.Success.Entry[] entryArr3;
        String str2;
        String str3;
        MutableStateFlow mutableStateFlow3;
        FundingViewModel.UiState.Success.Entry[] entryArr4;
        FundingViewModel.UiState.Success.Entry entry;
        ProductsEntity productsEntity;
        List<ProductsEntity.Product> products;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._fundingFlow;
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13885getFundingHeaderTitleJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13884getFundingHeaderMarkdownJxLJQgU(), new MfSParam[0]);
            FundingViewModel.UiState.Success.Entry[] entryArr5 = new FundingViewModel.UiState.Success.Entry[3];
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13887getFundingItemOneOffTitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13886getFundingItemOneOffDescriptionJxLJQgU(), new MfSParam[0]);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("energy");
            final FundingViewModel fundingViewModel = this.this$0;
            entryArr5[0] = new FundingViewModel.UiState.Success.Entry(m12700smithersCeaDx_A3, m12700smithersCeaDx_A4, icon, new Function0() { // from class: com.moneyfarm.sections.funding.FundingViewModel$fetch$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = FundingViewModel$fetch$1.invokeSuspend$lambda$0(FundingViewModel.this);
                    return invokeSuspend$lambda$0;
                }
            });
            String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13889getFundingItemRecurringTitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13888getFundingItemRecurringDescriptionJxLJQgU(), new MfSParam[0]);
            HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("exchange-01");
            final FundingViewModel fundingViewModel2 = this.this$0;
            entryArr5[1] = new FundingViewModel.UiState.Success.Entry(m12700smithersCeaDx_A5, m12700smithersCeaDx_A6, icon2, new Function0() { // from class: com.moneyfarm.sections.funding.FundingViewModel$fetch$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$1;
                    invokeSuspend$lambda$1 = FundingViewModel$fetch$1.invokeSuspend$lambda$1(FundingViewModel.this);
                    return invokeSuspend$lambda$1;
                }
            });
            this.L$0 = entryArr5;
            this.L$1 = mutableStateFlow;
            this.L$2 = m12700smithersCeaDx_A2;
            this.L$3 = m12700smithersCeaDx_A;
            this.L$4 = entryArr5;
            this.I$0 = 2;
            this.label = 1;
            user = this.this$0.getUserDataSource().getUser(this);
            if (user != coroutine_suspended) {
                mutableStateFlow2 = mutableStateFlow;
                i = 2;
                entryArr = entryArr5;
                str = m12700smithersCeaDx_A2;
                entryArr2 = entryArr;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            i = this.I$0;
            entryArr2 = (FundingViewModel.UiState.Success.Entry[]) this.L$4;
            m12700smithersCeaDx_A = (String) this.L$3;
            str = (String) this.L$2;
            mutableStateFlow2 = (MutableStateFlow) this.L$1;
            entryArr = (FundingViewModel.UiState.Success.Entry[]) this.L$0;
            ResultKt.throwOnFailure(obj);
            user = obj;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            i = this.I$0;
            entryArr3 = (FundingViewModel.UiState.Success.Entry[]) this.L$4;
            str2 = (String) this.L$3;
            str3 = (String) this.L$2;
            mutableStateFlow3 = (MutableStateFlow) this.L$1;
            entryArr4 = (FundingViewModel.UiState.Success.Entry[]) this.L$0;
            ResultKt.throwOnFailure(obj);
            availableProducts = obj;
            productsEntity = (ProductsEntity) ((Either) availableProducts).getOrNull();
            if (productsEntity == null && (products = productsEntity.getProducts()) != null && isNotAttached.canTransfer(products)) {
                String m12700smithersCeaDx_A7 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13891getFundingItemTransferTitleJxLJQgU(), new MfSParam[0]);
                String m12700smithersCeaDx_A8 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13890getFundingItemTransferDescriptionJxLJQgU(), new MfSParam[0]);
                HugeIcons icon3 = HugeIcons.INSTANCE.getIcon("money-remove-01");
                final FundingViewModel fundingViewModel3 = this.this$0;
                entry = new FundingViewModel.UiState.Success.Entry(m12700smithersCeaDx_A7, m12700smithersCeaDx_A8, icon3, new Function0() { // from class: com.moneyfarm.sections.funding.FundingViewModel$fetch$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$2;
                        invokeSuspend$lambda$2 = FundingViewModel$fetch$1.invokeSuspend$lambda$2(FundingViewModel.this);
                        return invokeSuspend$lambda$2;
                    }
                });
                entryArr3[i] = entry;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
            } else {
                entryArr = entryArr4;
                mutableStateFlow2 = mutableStateFlow3;
                str = str3;
                m12700smithersCeaDx_A = str2;
                entryArr2 = entryArr3;
                entry = null;
                entryArr3 = entryArr2;
                str2 = m12700smithersCeaDx_A;
                str3 = str;
                mutableStateFlow3 = mutableStateFlow2;
                entryArr4 = entryArr;
                entryArr3[i] = entry;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
            }
        }
        if (((Either) user).isRight()) {
            this.L$0 = entryArr;
            this.L$1 = mutableStateFlow2;
            this.L$2 = str;
            this.L$3 = m12700smithersCeaDx_A;
            this.L$4 = entryArr2;
            this.I$0 = i;
            this.label = 2;
            availableProducts = this.this$0.getUserDataSource().getAvailableProducts(DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts(), this);
            if (availableProducts != coroutine_suspended) {
                entryArr3 = entryArr2;
                str2 = m12700smithersCeaDx_A;
                str3 = str;
                mutableStateFlow3 = mutableStateFlow2;
                entryArr4 = entryArr;
                productsEntity = (ProductsEntity) ((Either) availableProducts).getOrNull();
                if (productsEntity == null) {
                }
                entryArr = entryArr4;
                mutableStateFlow2 = mutableStateFlow3;
                str = str3;
                m12700smithersCeaDx_A = str2;
                entryArr2 = entryArr3;
            }
            return coroutine_suspended;
        }
        entry = null;
        entryArr3 = entryArr2;
        str2 = m12700smithersCeaDx_A;
        str3 = str;
        mutableStateFlow3 = mutableStateFlow2;
        entryArr4 = entryArr;
        entryArr3[i] = entry;
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.label = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(FundingViewModel fundingViewModel) {
        LiveEvent mAppRouterNavigationLiveEvent;
        mAppRouterNavigationLiveEvent = fundingViewModel.getMAppRouterNavigationLiveEvent();
        mAppRouterNavigationLiveEvent.postValue(new AppRoute.RouteToAddMoneyTopUp(null, AppRoute.RouteToAddMoneyTopUp.FundingFrequency.ONE_OFF, null, null, null, null, 61, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(FundingViewModel fundingViewModel) {
        LiveEvent mAppRouterNavigationLiveEvent;
        mAppRouterNavigationLiveEvent = fundingViewModel.getMAppRouterNavigationLiveEvent();
        mAppRouterNavigationLiveEvent.postValue(new AppRoute.RouteToAddMoneyTopUp(null, AppRoute.RouteToAddMoneyTopUp.FundingFrequency.MONTHLY, null, null, null, null, 61, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(FundingViewModel fundingViewModel) {
        LiveEvent mAppRouterNavigationLiveEvent;
        mAppRouterNavigationLiveEvent = fundingViewModel.getMAppRouterNavigationLiveEvent();
        mAppRouterNavigationLiveEvent.postValue(new AppRoute.RouteToTransferPortfolio());
        return Unit.INSTANCE;
    }
}
