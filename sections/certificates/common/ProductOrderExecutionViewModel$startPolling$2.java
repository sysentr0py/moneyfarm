package com.moneyfarm.sections.certificates.common;

import android.view.View;
import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$startPolling$2;
import com.moneyfarm.sections.certificates.common.models.ProductReviewExecutionState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductOrderExecutionViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$startPolling$2", f = "ProductOrderExecutionViewModel.kt", i = {0}, l = {73}, m = "invokeSuspend", n = {"tradingOrderStatus"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class ProductOrderExecutionViewModel$startPolling$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ProductOrderExecutionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductOrderExecutionViewModel$startPolling$2(ProductOrderExecutionViewModel productOrderExecutionViewModel, Continuation<? super ProductOrderExecutionViewModel$startPolling$2> continuation) {
        super(2, continuation);
        this.this$0 = productOrderExecutionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductOrderExecutionViewModel$startPolling$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductOrderExecutionViewModel$startPolling$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        final TradingOrderEntity tradingOrderEntity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                this.L$0 = objectRef2;
                this.label = 1;
                if (TimeoutKt.withTimeout(10000L, new AnonymousClass1(this.this$0, objectRef2, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception unused) {
                objectRef = objectRef2;
                tradingOrderEntity = (TradingOrderEntity) objectRef.element;
                if (tradingOrderEntity != null) {
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused2) {
                tradingOrderEntity = (TradingOrderEntity) objectRef.element;
                if (tradingOrderEntity != null) {
                    final ProductOrderExecutionViewModel productOrderExecutionViewModel = this.this$0;
                    productOrderExecutionViewModel.updateState(new Function1() { // from class: com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$startPolling$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            ProductReviewExecutionState access$changeStateByOrderStatus;
                            access$changeStateByOrderStatus = ProductOrderExecutionViewModel.access$changeStateByOrderStatus(ProductOrderExecutionViewModel.this, (ProductReviewExecutionState) obj2, tradingOrderEntity);
                            return access$changeStateByOrderStatus;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProductOrderExecutionViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$startPolling$2$1", f = "ProductOrderExecutionViewModel.kt", i = {0, 1, 1, 1, 1, 1}, l = {MenuKt.OutTransitionDuration, 85}, m = "invokeSuspend", n = {"$this$withTimeout", "$this$withTimeout", "this_$iv", "tradingOrder", "$i$f$fold", "$i$a$-fold-ProductOrderExecutionViewModel$startPolling$2$1$2"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "I$1"})
    /* renamed from: com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$startPolling$2$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<TradingOrderEntity> $tradingOrderStatus;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ ProductOrderExecutionViewModel this$0;

        /* compiled from: ProductOrderExecutionViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* renamed from: com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$startPolling$2$1$WhenMappings */
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TradingStatus.values().length];
                try {
                    iArr[TradingStatus.Pending.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TradingStatus.PartiallyFilled.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ProductOrderExecutionViewModel productOrderExecutionViewModel, Ref.ObjectRef<TradingOrderEntity> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = productOrderExecutionViewModel;
            this.$tradingOrderStatus = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$tradingOrderStatus, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
        
            if (r13 == r1) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x00b0, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00ae, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(1000, r12) == r1) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00d0  */
        /* JADX WARN: Type inference failed for: r7v5, types: [T, com.moneyfarm.domain.entities.trading.TradingOrderEntity, java.lang.Object] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0083 -> B:16:0x002b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00ae -> B:16:0x002b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b5 -> B:16:0x002b). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            TradingRepository tradingRepository;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    Either either = (Either) obj;
                    final ProductOrderExecutionViewModel productOrderExecutionViewModel = this.this$0;
                    Ref.ObjectRef<TradingOrderEntity> objectRef = this.$tradingOrderStatus;
                    if (either instanceof Either.Right) {
                        final ?? r7 = (TradingOrderEntity) ((Either.Right) either).getValue();
                        int i2 = WhenMappings.$EnumSwitchMapping$0[r7.getOrderStatus().getStatus().ordinal()];
                        if (i2 == 1 || i2 == 2) {
                            objectRef.element = r7;
                            this.L$0 = coroutineScope;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(r7);
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.label = 2;
                        } else {
                            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                            objectRef.element = null;
                            productOrderExecutionViewModel.updateState(new Function1() { // from class: com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$startPolling$2$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    ProductReviewExecutionState access$changeStateByOrderStatus;
                                    access$changeStateByOrderStatus = ProductOrderExecutionViewModel.access$changeStateByOrderStatus(ProductOrderExecutionViewModel.this, (ProductReviewExecutionState) obj2, r7);
                                    return access$changeStateByOrderStatus;
                                }
                            });
                        }
                    } else if (either instanceof Either.Left) {
                        CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                        productOrderExecutionViewModel.updateState(new Function1() { // from class: com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$startPolling$2$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                ProductReviewExecutionState invokeSuspend$lambda$2$lambda$1;
                                invokeSuspend$lambda$2$lambda$1 = ProductOrderExecutionViewModel$startPolling$2.AnonymousClass1.invokeSuspend$lambda$2$lambda$1(ProductOrderExecutionViewModel.this, (ProductReviewExecutionState) obj2);
                                return invokeSuspend$lambda$2$lambda$1;
                            }
                        });
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!CoroutineScopeKt.isActive(coroutineScope)) {
                        tradingRepository = this.this$0.tradingRepository;
                        this.L$0 = coroutineScope;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 1;
                        obj = TradingRepository.getTradingOrderById$default(tradingRepository, this.this$0.getProductExecutionStateFlow().getValue().getOrderId(), null, this, 2, null);
                    } else {
                        return Unit.INSTANCE;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            ResultKt.throwOnFailure(obj);
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ProductReviewExecutionState invokeSuspend$lambda$2$lambda$1(final ProductOrderExecutionViewModel productOrderExecutionViewModel, ProductReviewExecutionState productReviewExecutionState) {
            return productReviewExecutionState.copyOrderInFailure(new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$startPolling$2$1$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProductOrderExecutionViewModel$startPolling$2.AnonymousClass1.invokeSuspend$lambda$2$lambda$1$lambda$0(ProductOrderExecutionViewModel.this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2$lambda$1$lambda$0(ProductOrderExecutionViewModel productOrderExecutionViewModel, View view) {
            NavigationFlow navigationFlow;
            navigationFlow = productOrderExecutionViewModel.navigationFlow;
            navigationFlow.goBack();
        }
    }
}
