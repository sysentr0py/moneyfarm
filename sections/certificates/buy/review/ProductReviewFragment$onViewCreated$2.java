package com.moneyfarm.sections.certificates.buy.review;

import android.net.Uri;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.ScreenGsProductReviewBinding;
import com.moneyfarm.domain.entities.trading.AdvisoryFeesEntity;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$onViewCreated$2;
import com.moneyfarm.sections.certificates.buy.review.models.ProductReviewState;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.ui.CellSelectionDetailed;
import java.math.BigDecimal;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: ProductReviewFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$onViewCreated$2", f = "ProductReviewFragment.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class ProductReviewFragment$onViewCreated$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ProductReviewFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductReviewFragment$onViewCreated$2(ProductReviewFragment productReviewFragment, Continuation<? super ProductReviewFragment$onViewCreated$2> continuation) {
        super(2, continuation);
        this.this$0 = productReviewFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductReviewFragment$onViewCreated$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductReviewFragment$onViewCreated$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProductReviewFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$onViewCreated$2$1", f = "ProductReviewFragment.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$onViewCreated$2$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ProductReviewFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ProductReviewFragment productReviewFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = productReviewFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ProductReviewFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* renamed from: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$onViewCreated$2$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C02361<T> implements FlowCollector {
            final /* synthetic */ ProductReviewFragment this$0;

            C02361(ProductReviewFragment productReviewFragment) {
                this.this$0 = productReviewFragment;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((ProductReviewState) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(ProductReviewState productReviewState, Continuation<? super Unit> continuation) {
                ScreenGsProductReviewBinding screenGsProductReviewBinding;
                boolean z;
                ScreenGsProductReviewBinding screenGsProductReviewBinding2;
                ScreenGsProductReviewBinding screenGsProductReviewBinding3;
                this.this$0.setLoading(productReviewState.isLoading());
                ProductReviewFragment productReviewFragment = this.this$0;
                String name = productReviewState.getName();
                String logoUrl = productReviewState.getLogoUrl();
                int quantity = productReviewState.getQuantity();
                BigDecimal amount = productReviewState.getAmount();
                String formatInstrumentPrice$default = InstrumentUtils.formatInstrumentPrice$default(InstrumentUtils.INSTANCE, productReviewState.getPricePerUnit(), productReviewState.getAssetTypeEntity(), null, 4, null);
                String issuerFormattedDate = productReviewState.getIssuerFormattedDate();
                String maturityFormattedDate = productReviewState.getMaturityFormattedDate();
                AdvisoryFeesEntity advisoryFees = productReviewState.getAdvisoryFees();
                ProductReviewState.OutComeContent certificateOutcomeContent = productReviewState.getCertificateOutcomeContent();
                ScreenGsProductReviewBinding screenGsProductReviewBinding4 = null;
                String label = certificateOutcomeContent != null ? certificateOutcomeContent.getLabel() : null;
                ProductReviewState.OutComeContent certificateOutcomeContent2 = productReviewState.getCertificateOutcomeContent();
                productReviewFragment.updateProductDetails(name, logoUrl, quantity, amount, formatInstrumentPrice$default, issuerFormattedDate, maturityFormattedDate, advisoryFees, label, certificateOutcomeContent2 != null ? certificateOutcomeContent2.getValue() : null, productReviewState.getTotalCost());
                boolean z2 = true;
                this.this$0.updateCheckBox(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13172getCertificateBuyPageReviewCheckboxTimeHorizonJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, productReviewState.getTimeHorizonInYears())), productReviewState.isTimeHorizonNoticeChecked());
                screenGsProductReviewBinding = this.this$0.binding;
                if (screenGsProductReviewBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenGsProductReviewBinding = null;
                }
                CellSelectionDetailed cellSelectionDetailed = screenGsProductReviewBinding.complexProductRiskCheck;
                Intrinsics.checkNotNull(cellSelectionDetailed);
                CellSelectionDetailed cellSelectionDetailed2 = cellSelectionDetailed;
                Boolean isComplexProductRiskNoticeChecked = productReviewState.isComplexProductRiskNoticeChecked();
                if (isComplexProductRiskNoticeChecked != null) {
                    cellSelectionDetailed.showCheckbox(isComplexProductRiskNoticeChecked.booleanValue());
                    z = true;
                } else {
                    z = false;
                }
                cellSelectionDetailed2.setVisibility(z ? 0 : 8);
                screenGsProductReviewBinding2 = this.this$0.binding;
                if (screenGsProductReviewBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenGsProductReviewBinding2 = null;
                }
                LinkSimple linkSimple = screenGsProductReviewBinding2.pageLinkCta;
                Intrinsics.checkNotNull(linkSimple);
                LinkSimple linkSimple2 = linkSimple;
                final String kiidUrl = productReviewState.getKiidUrl();
                if (kiidUrl != null) {
                    linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$onViewCreated$2$1$1$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ProductReviewFragment$onViewCreated$2.AnonymousClass1.C02361.emit$lambda$4$lambda$3$lambda$2(kiidUrl, view);
                        }
                    });
                } else {
                    z2 = false;
                }
                linkSimple2.setVisibility(z2 ? 0 : 8);
                screenGsProductReviewBinding3 = this.this$0.binding;
                if (screenGsProductReviewBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenGsProductReviewBinding4 = screenGsProductReviewBinding3;
                }
                screenGsProductReviewBinding4.productReviewBuyCta.setEnabled(productReviewState.isConfirmEnabled());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$4$lambda$3$lambda$2(String str, View view) {
                CommonUtils.INSTANCE.startActivityPDF(view.getContext(), Uri.parse(str));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProductReviewViewModel productPurchaseViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                productPurchaseViewModel = this.this$0.getProductPurchaseViewModel();
                this.label = 1;
                if (productPurchaseViewModel.getProductReviewStateFlow().collect(new C02361(this.this$0), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.this$0, Lifecycle.State.CREATED, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
