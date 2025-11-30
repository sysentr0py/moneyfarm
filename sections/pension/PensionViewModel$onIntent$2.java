package com.moneyfarm.sections.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PensionViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.PensionViewModel$onIntent$2", f = "PensionViewModel.kt", i = {2, 3, 3}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG, 58, 59}, m = "invokeSuspend", n = {"sippVersion", "sippVersion", "applicationId"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class PensionViewModel$onIntent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PensionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionViewModel$onIntent$2(PensionViewModel pensionViewModel, Continuation<? super PensionViewModel$onIntent$2> continuation) {
        super(2, continuation);
        this.this$0 = pensionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PensionViewModel$onIntent$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PensionViewModel$onIntent$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0102, code lost:
    
        if (r9.send(new com.moneyfarm.sections.pension.PensionInfoEvent.GoToSiPPIntro(r2), r8) == r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0098, code lost:
    
        if (r9.send(com.moneyfarm.sections.pension.PensionInfoEvent.GoToTransferOnly.INSTANCE, r8) == r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c9, code lost:
    
        if (r9 == r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0050, code lost:
    
        if (r9 == r0) goto L40;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PensionViewModel pensionViewModel;
        Trackers trackers;
        ProductEntity productEntity;
        ProductEntity productEntity2;
        Channel channel;
        Channel channel2;
        PortfolioApplicationEntity portfolioApplicationEntity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pensionViewModel = this.this$0;
            this.L$0 = pensionViewModel;
            this.label = 1;
            obj = pensionViewModel.userDataSource.getAccounts(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        productEntity2 = (ProductEntity) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        List list = (List) ((Either) obj).getOrNull();
                        if (list != null && (portfolioApplicationEntity = (PortfolioApplicationEntity) CollectionsKt.firstOrNull(list)) != null) {
                            str = portfolioApplicationEntity.getApplicationId();
                        }
                        channel2 = this.this$0._event;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(productEntity2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                        this.label = 4;
                    } else {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            pensionViewModel = (PensionViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        List list2 = (List) ((Either) obj).getOrNull();
        pensionViewModel.sippAccounts = list2 != null ? isNotAttached.countFor((List<AccountEntity>) list2, PortfolioTypeEntity.SIPP) : 0;
        trackers = this.this$0.trackers;
        trackers.trackEvent(new TrackableEvent.PensionFctExploreCtaSelected("sipp-transfer", "transfer only"));
        if (this.this$0.sippAccounts > 0) {
            channel = this.this$0._event;
            this.L$0 = null;
            this.label = 2;
        } else {
            if (FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                productEntity = ProductEntity.SIPPDiscretionaryV2;
            } else {
                productEntity = ProductEntity.SIPPDiscretionary;
            }
            productEntity2 = productEntity;
            this.L$0 = SpillingKt.nullOutSpilledVariable(productEntity2);
            this.label = 3;
            obj = this.this$0.userDataSource.getActivePortfolioApplications(CollectionsKt.listOf(productEntity2), this);
        }
        return coroutine_suspended;
    }
}
