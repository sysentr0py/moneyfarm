package com.moneyfarm.sections.productintrov3.sippv2;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroIntent;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SippV2IntroViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$onIntent$1", f = "SippV2IntroViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {95, 97}, m = "invokeSuspend", n = {"$this$launch", g.h, "$i$a$-let-SippV2IntroViewModel$onIntent$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u241", "$i$a$-run-SippV2IntroViewModel$onIntent$1$2"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class SippV2IntroViewModel$onIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SippV2IntroIntent $intent;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SippV2IntroViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SippV2IntroViewModel$onIntent$1(SippV2IntroIntent sippV2IntroIntent, SippV2IntroViewModel sippV2IntroViewModel, Continuation<? super SippV2IntroViewModel$onIntent$1> continuation) {
        super(2, continuation);
        this.$intent = sippV2IntroIntent;
        this.this$0 = sippV2IntroViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SippV2IntroViewModel$onIntent$1 sippV2IntroViewModel$onIntent$1 = new SippV2IntroViewModel$onIntent$1(this.$intent, this.this$0, continuation);
        sippV2IntroViewModel$onIntent$1.L$0 = obj;
        return sippV2IntroViewModel$onIntent$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SippV2IntroViewModel$onIntent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (r3.send(r5, r11) == r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007f, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007d, code lost:
    
        if (r12.send(r4, r11) == r1) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Channel channel;
        Channel channel2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            AccountEntity.PortfolioPreview portfolioPreview = ((SippV2IntroIntent.OnPrimaryCtaClick) this.$intent).getPortfolioPreview();
            if (portfolioPreview != null) {
                channel2 = this.this$0._navigationEvents;
                AppRoute.RouteToPortfolioDetail routeToPortfolioDetail = new AppRoute.RouteToPortfolioDetail(portfolioPreview.getId(), portfolioPreview.getName(), null, 4, null);
                this.L$0 = coroutineScope;
                this.L$1 = SpillingKt.nullOutSpilledVariable(portfolioPreview);
                this.I$0 = 0;
                this.label = 1;
            } else {
                channel = this.this$0._navigationEvents;
                AppRoute.RouteToCreatePensionLandingPage routeToCreatePensionLandingPage = new AppRoute.RouteToCreatePensionLandingPage();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 2;
            }
        }
        return Unit.INSTANCE;
    }
}
