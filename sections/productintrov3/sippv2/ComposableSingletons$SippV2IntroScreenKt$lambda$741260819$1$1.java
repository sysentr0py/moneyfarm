package com.moneyfarm.sections.productintrov3.sippv2;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersProvider;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.productintrov3.ProductIntroState;
import com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel;
import com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: SippV2IntroScreen.kt */
@Metadata(d1 = {"\u0000C\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0002H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"com/moneyfarm/sections/productintrov3/sippv2/ComposableSingletons$SippV2IntroScreenKt$lambda$-741260819$1$1", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntroViewModel;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "getProductIntroType", "()Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "navigationEvents", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "getNavigationEvents", "()Lkotlinx/coroutines/flow/Flow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/productintrov3/ProductIntroState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "feesCollector", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "getFeesCollector", "()Lkotlinx/coroutines/flow/FlowCollector;", "onIntent", "", "intent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* renamed from: com.moneyfarm.sections.productintrov3.sippv2.ComposableSingletons$SippV2IntroScreenKt$lambda$-741260819$1$1, reason: invalid class name */
/* loaded from: classes10.dex */
public final class ComposableSingletons$SippV2IntroScreenKt$lambda$741260819$1$1 implements ProductIntroViewModel<SippV2IntroIntent> {
    private final FlowCollector<FeesUtils.FeesUI> feesCollector;
    private final StateFlow<ProductIntroState> state;
    private final ProductIntroType productIntroType = ProductIntroType.SIPPv2;
    private final Flow<AppRoute.RouteTo> navigationEvents = FlowKt.flowOf((Object[]) new AppRoute.RouteTo[0]);

    @Override // com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel
    public void onIntent(SippV2IntroIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ComposableSingletons$SippV2IntroScreenKt$lambda$741260819$1$1(Composer composer, final SmithersContext smithersContext) {
        SippV2IntroViewModel.Companion companion = SippV2IntroViewModel.INSTANCE;
        SmithersProvider smithersProvider = new SmithersProvider() { // from class: com.moneyfarm.sections.productintrov3.sippv2.ComposableSingletons$SippV2IntroScreenKt$lambda$-741260819$1$1$state$1
            @Override // com.moneyfarm.core.strings.SmithersProvider
            /* renamed from: invoke-CeaDx_A */
            public String mo10997invokeCeaDx_A(String key, MfSParam... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return SmithersContext.this.mo10998smithersCeaDx_A(key, (MfSParam[]) Arrays.copyOf(params, params.length));
            }
        };
        ProductIntroType productIntroType = getProductIntroType();
        ComposerKt.sourceInformationMarkerStart(composer, 612951957, "CC(remember):SippV2IntroScreen.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.sections.productintrov3.sippv2.ComposableSingletons$SippV2IntroScreenKt$lambda$-741260819$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit state$lambda$1$lambda$0;
                    state$lambda$1$lambda$0 = ComposableSingletons$SippV2IntroScreenKt$lambda$741260819$1$1.state$lambda$1$lambda$0((SippV2IntroIntent) obj);
                    return state$lambda$1$lambda$0;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        this.state = StateFlowKt.MutableStateFlow(companion.getProductIntroState(smithersProvider, null, productIntroType, (Function1) rememberedValue));
    }

    @Override // com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel
    public ProductIntroType getProductIntroType() {
        return this.productIntroType;
    }

    @Override // com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel
    public Flow<AppRoute.RouteTo> getNavigationEvents() {
        return this.navigationEvents;
    }

    @Override // com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel
    public StateFlow<ProductIntroState> getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit state$lambda$1$lambda$0(SippV2IntroIntent sippV2IntroIntent) {
        Intrinsics.checkNotNullParameter(sippV2IntroIntent, "<unused var>");
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel
    public FlowCollector<FeesUtils.FeesUI> getFeesCollector() {
        return this.feesCollector;
    }
}
